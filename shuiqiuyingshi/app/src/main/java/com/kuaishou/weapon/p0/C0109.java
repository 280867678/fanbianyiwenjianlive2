package com.kuaishou.weapon.p0;

import android.os.Build;

/* renamed from: com.kuaishou.weapon.p0.ʼᴵ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0109 {

    /* renamed from: ʽ  reason: contains not printable characters */
    public static C0109 f120;

    /* renamed from: ʾ  reason: contains not printable characters */
    public static C0109 f121;

    /* renamed from: ʿ  reason: contains not printable characters */
    public static C0109 f122;

    /* renamed from: ʻ  reason: contains not printable characters */
    public long f123;

    /* renamed from: ʼ  reason: contains not printable characters */
    public EnumC0110 f124;

    /* renamed from: com.kuaishou.weapon.p0.ʼᴵ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public enum EnumC0110 {
        DWORD(4),
        QWORD(8);
        

        /* renamed from: ʻ  reason: contains not printable characters */
        public int f128;

        EnumC0110(int i) {
            this.f128 = i;
        }
    }

    static {
        m1598();
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static void m1598() {
        f120 = new C0109();
        f121 = new C0109();
        f122 = new C0109();
        f121.m1601(EnumC0110.DWORD);
        int i = Build.VERSION.SDK_INT;
        if (C0111.m1603()) {
            f120.m1601(EnumC0110.QWORD);
            f122.m1601(EnumC0110.QWORD);
            switch (i) {
                case 19:
                    f120.m1600(32L);
                    f121.m1600(28L);
                    return;
                case 20:
                default:
                    throw new RuntimeException("API LEVEL: " + i + " is not supported now : (");
                case 21:
                    f120.m1600(40L);
                    f120.m1601(EnumC0110.QWORD);
                    f122.m1600(32L);
                    f122.m1601(EnumC0110.QWORD);
                    f121.m1600(56L);
                    return;
                case 22:
                    f120.m1600(52L);
                    f122.m1600(44L);
                    f121.m1600(20L);
                    return;
                case 23:
                    f120.m1600(48L);
                    f122.m1600(40L);
                    f121.m1600(12L);
                    return;
                case 24:
                case 25:
                    f120.m1600(48L);
                    f122.m1600(40L);
                    f121.m1600(4L);
                    return;
                case 26:
                case 27:
                    f120.m1600(40L);
                    f122.m1600(32L);
                    f121.m1600(4L);
                    return;
                case 28:
                case 29:
                    f120.m1600(32L);
                    f122.m1600(24L);
                    f121.m1600(4L);
                    return;
            }
        }
        f120.m1601(EnumC0110.DWORD);
        f122.m1601(EnumC0110.DWORD);
        switch (i) {
            case 19:
                f120.m1600(32L);
                f121.m1600(28L);
                return;
            case 20:
            default:
                throw new RuntimeException("API LEVEL: " + i + " is not supported now : (");
            case 21:
                f120.m1600(40L);
                f120.m1601(EnumC0110.QWORD);
                f122.m1600(32L);
                f122.m1601(EnumC0110.QWORD);
                f121.m1600(56L);
                return;
            case 22:
                f120.m1600(44L);
                f122.m1600(40L);
                f121.m1600(20L);
                return;
            case 23:
                f120.m1600(36L);
                f122.m1600(32L);
                f121.m1600(12L);
                return;
            case 24:
            case 25:
                f120.m1600(32L);
                f122.m1600(28L);
                f121.m1600(4L);
                return;
            case 26:
            case 27:
                f120.m1600(28L);
                f122.m1600(24L);
                f121.m1600(4L);
                return;
            case 28:
            case 29:
                f120.m1600(24L);
                f122.m1600(20L);
                f121.m1600(4L);
                return;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public EnumC0110 m1599() {
        return this.f124;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1600(long j) {
        this.f123 = j;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1601(EnumC0110 enumC0110) {
        this.f124 = enumC0110;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public long m1602() {
        return this.f123;
    }
}
