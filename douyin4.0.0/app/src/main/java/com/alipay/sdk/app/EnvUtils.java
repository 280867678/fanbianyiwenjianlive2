package com.alipay.sdk.app;

/* loaded from: classes.dex */
public class EnvUtils {

    /* renamed from: a */
    private static EnvEnum f11148a = EnvEnum.ONLINE;

    /* loaded from: classes.dex */
    public enum EnvEnum {
        ONLINE,
        SANDBOX
    }

    /* renamed from: a */
    public static void m32831a(EnvEnum envEnum) {
        f11148a = envEnum;
    }

    /* renamed from: a */
    public static EnvEnum m32832a() {
        return f11148a;
    }

    /* renamed from: b */
    public static boolean m32830b() {
        return f11148a == EnvEnum.SANDBOX;
    }
}
