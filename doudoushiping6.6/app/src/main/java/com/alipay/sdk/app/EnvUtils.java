package com.alipay.sdk.app;

/* loaded from: classes2.dex */
public class EnvUtils {

    /* renamed from: a */
    private static EnvEnum f5389a = EnvEnum.ONLINE;

    /* loaded from: classes2.dex */
    public enum EnvEnum {
        ONLINE,
        SANDBOX
    }

    /* renamed from: a */
    public static void m66877a(EnvEnum envEnum) {
        f5389a = envEnum;
    }

    /* renamed from: a */
    public static EnvEnum m66878a() {
        return f5389a;
    }

    /* renamed from: b */
    public static boolean m66876b() {
        return f5389a == EnvEnum.SANDBOX;
    }
}
