package com.amirbahadoramiri.androidlearning.views.testcoin.process;

public class AddOperation extends CoinOperation {

    public AddOperation(int j) {
        super(j);
    }

    @Override
    public int invoke(int i) {
        return i+j;
    }

}
