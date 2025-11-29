package com.flurry.sdk;

/* renamed from: com.flurry.sdk.ch */
/* loaded from: classes.dex */
public final class C1126ch {

    /* renamed from: a */
    public final EnumC1127a f2568a;

    /* renamed from: b */
    public int f2569b = m19675b();

    /* renamed from: com.flurry.sdk.ch$a */
    /* loaded from: classes.dex */
    public enum EnumC1127a {
        TEN_SEC(10),
        THIRTY_SEC(30),
        THREE_MIN(180),
        ABANDON(0);
        

        /* renamed from: e */
        public int f2575e;

        EnumC1127a(int i) {
            this.f2575e = i;
        }

        /* renamed from: a */
        public final EnumC1127a m19674a() {
            return ordinal() == values().length + (-1) ? this : values()[ordinal() + 1];
        }
    }

    public C1126ch(EnumC1127a aVar) {
        this.f2568a = aVar;
    }

    /* renamed from: b */
    public static int m19675b() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    /* renamed from: a */
    public final int m19676a() {
        return (this.f2568a.f2575e + this.f2569b) - m19675b();
    }
}
