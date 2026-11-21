package com.amirbahadoramiri.androidlearning.views.testcoin.process;

public class MultiplyOperation extends CoinOperation {

    public MultiplyOperation(int j) {
        super(j);
    }

    @Override
    public int invoke(int i) {
        return i*j;
    }

}
