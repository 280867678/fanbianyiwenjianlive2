package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.k */
/* loaded from: classes4.dex */
public final class C6825k {

    /* renamed from: a */
    private String[] f22528a;

    /* renamed from: b */
    private boolean f22529b;

    /* renamed from: c */
    private boolean f22530c;

    public C6825k(String... strArr) {
        this.f22528a = strArr;
    }

    /* renamed from: a */
    public synchronized void m47662a(String... strArr) {
        C6808a.m47821b(!this.f22529b, "Cannot set libraries after loading");
        this.f22528a = strArr;
    }

    /* renamed from: a */
    public synchronized boolean m47663a() {
        if (this.f22529b) {
            return this.f22530c;
        }
        this.f22529b = true;
        try {
            for (String str : this.f22528a) {
                System.loadLibrary(str);
            }
            this.f22530c = true;
        } catch (UnsatisfiedLinkError unused) {
        }
        return this.f22530c;
    }
}
