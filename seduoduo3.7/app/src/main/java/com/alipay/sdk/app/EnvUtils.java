package com.alipay.sdk.app;

/* loaded from: classes.dex */
public class EnvUtils {

    /* renamed from: a */
    public static EnvEnum f8755a = EnvEnum.ONLINE;

    /* loaded from: classes.dex */
    public enum EnvEnum {
        ONLINE,
        SANDBOX
    }

    /* renamed from: a */
    public static boolean m35714a() {
        return f8755a == EnvEnum.SANDBOX;
    }
}
