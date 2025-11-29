package com.flurry.sdk;

/* loaded from: classes.dex */
public final class cc {

    /* renamed from: a  reason: collision with root package name */
    public static final cc f1767a = new cc(a.SUCCEED, null);

    /* renamed from: b  reason: collision with root package name */
    public static final cc f1768b = new cc(a.NO_CHANGE, null);

    /* renamed from: c  reason: collision with root package name */
    public String f1769c;

    /* renamed from: d  reason: collision with root package name */
    public a f1770d;

    /* loaded from: classes.dex */
    public enum a {
        SUCCEED(1),
        NO_CHANGE(0),
        IO(-1),
        NOT_VALID_JSON(-2),
        AUTHENTICATE(-3),
        UNKNOWN_CERTIFICATE(-4),
        OTHER(-5);
        

        /* renamed from: h  reason: collision with root package name */
        public int f1779h;

        a(int i2) {
            this.f1779h = i2;
        }
    }

    public cc(a aVar, String str) {
        this.f1770d = aVar;
        this.f1769c = str;
    }

    public final String toString() {
        return "[Error:" + this.f1770d.name() + "] " + this.f1769c;
    }
}
