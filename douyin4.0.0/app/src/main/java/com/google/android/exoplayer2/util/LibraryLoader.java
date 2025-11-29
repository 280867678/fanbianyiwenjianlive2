package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.k */
/* loaded from: classes.dex */
public final class LibraryLoader {

    /* renamed from: a */
    private String[] f20409a;

    /* renamed from: b */
    private boolean f20410b;

    /* renamed from: c */
    private boolean f20411c;

    public LibraryLoader(String... strArr) {
        this.f20409a = strArr;
    }

    /* renamed from: a */
    public synchronized void m22839a(String... strArr) {
        Assertions.m22984b(!this.f20410b, "Cannot set libraries after loading");
        this.f20409a = strArr;
    }

    /* renamed from: a */
    public synchronized boolean m22840a() {
        if (this.f20410b) {
            return this.f20411c;
        }
        this.f20410b = true;
        try {
            for (String str : this.f20409a) {
                System.loadLibrary(str);
            }
            this.f20411c = true;
        } catch (UnsatisfiedLinkError unused) {
        }
        return this.f20411c;
    }
}
