package com.amazonaws.internal;

/* loaded from: classes2.dex */
public class DynamoDBBackoffStrategy extends CustomBackoffStrategy {

    /* renamed from: a */
    public static final CustomBackoffStrategy f6344a = new DynamoDBBackoffStrategy();

    @Override // com.amazonaws.internal.CustomBackoffStrategy
    /* renamed from: a */
    public int mo65914a(int i) {
        if (i <= 0) {
            return 0;
        }
        int pow = ((int) Math.pow(2.0d, i - 1)) * 50;
        if (pow < 0) {
            return Integer.MAX_VALUE;
        }
        return pow;
    }
}
