package com.amazonaws.internal;

public class DynamoDBBackoffStrategy extends CustomBackoffStrategy {
    public static final CustomBackoffStrategy DEFAULT = new DynamoDBBackoffStrategy();

    public int getBackoffPeriod(int i) {
        if (i <= 0) {
            return 0;
        }
        i = ((int) Math.pow(2.0d, (double) (i - 1))) * 50;
        if (i < 0) {
            i = Integer.MAX_VALUE;
        }
        return i;
    }
}
