package com.amirbahadoramiri.androidlearning.views.testcoin;

import com.amirbahadoramiri.androidlearning.views.testcoin.coin.Coin;
import com.amirbahadoramiri.androidlearning.views.testcoin.process.AddOperation;
import com.amirbahadoramiri.androidlearning.views.testcoin.process.DivideOperation;
import com.amirbahadoramiri.androidlearning.views.testcoin.process.MultiplyOperation;
import com.amirbahadoramiri.androidlearning.views.testcoin.process.SubtractOperation;

public class Main {
    public static void main(String... arg) {
        Coin.process(new AddOperation(6)); // ========> 10
        Coin.process(new SubtractOperation(5)); // =====> 5
        Coin.process(new MultiplyOperation(12)); // ==> 60
        Coin.process(new DivideOperation(10)); // ==> 6
    }
}
