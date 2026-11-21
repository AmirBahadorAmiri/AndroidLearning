package com.amirbahadoramiri.androidlearning.views.testcoin.coin;

import com.amirbahadoramiri.androidlearning.views.testcoin.process.CoinOperation;

public class Coin {

    private static int coin = 4;

    public static void process(CoinOperation coinOperation) {
        int value = coinOperation.invoke(getCoin());
        Coin.setCoin(value);
        System.out.print("value is: "+value);
    }

    public static int getCoin() {
        return coin;
    }

    public static void setCoin(int coin) {
        Coin.coin = coin;
    }
}
