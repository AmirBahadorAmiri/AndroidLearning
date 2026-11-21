package com.amirbahadoramiri.androidlearning.views.testcoin.process;

public class SubtractOperation extends CoinOperation {

    public SubtractOperation(int j) {
        super(j);
    }

    @Override
    public int invoke(int i) {
        return i-j;
    }

}
