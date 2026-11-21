package com.amirbahadoramiri.androidlearning.views.testcoin.process;

public abstract class CoinOperation {

    protected int j;

    public CoinOperation(int j) {
        this.j = j;
    }

    abstract public int invoke(int i);

}
