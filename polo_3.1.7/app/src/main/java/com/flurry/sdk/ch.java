package com.flurry.sdk;

/* loaded from: classes.dex */
public final class ch {

    /* renamed from: a  reason: collision with root package name */
    public final a f1789a;

    /* renamed from: b  reason: collision with root package name */
    public int f1790b = b();

    /* loaded from: classes.dex */
    public enum a {
        TEN_SEC(10),
        THIRTY_SEC(30),
        THREE_MIN(180),
        ABANDON(0);
        

        /* renamed from: e  reason: collision with root package name */
        public int f1796e;

        a(int i2) {
            this.f1796e = i2;
        }

        public final a a() {
            return ordinal() == values().length + (-1) ? this : values()[ordinal() + 1];
        }
    }

    public ch(a aVar) {
        this.f1789a = aVar;
    }

    public static int b() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    public final int a() {
        return (this.f1789a.f1796e + this.f1790b) - b();
    }
}
