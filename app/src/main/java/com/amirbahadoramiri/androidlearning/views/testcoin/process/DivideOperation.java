package com.amirbahadoramiri.androidlearning.views.testcoin.process;

public class DivideOperation extends CoinOperation {

    public DivideOperation(int j) {
        super(j);
    }

    @Override
    public int invoke(int i) {
        return i/j;
    }

}
