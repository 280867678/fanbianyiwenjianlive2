package com.alipay.sdk.app;

/* loaded from: classes.dex */
public class EnvUtils {

    /* renamed from: a */
    private static EnvEnum f9618a = EnvEnum.ONLINE;

    /* loaded from: classes.dex */
    public enum EnvEnum {
        ONLINE,
        SANDBOX
    }

    /* renamed from: a */
    public static void m28987a(EnvEnum envEnum) {
        f9618a = envEnum;
    }

    /* renamed from: a */
    public static EnvEnum m28988a() {
        return f9618a;
    }

    /* renamed from: b */
    public static boolean m28986b() {
        return f9618a == EnvEnum.SANDBOX;
    }
}
