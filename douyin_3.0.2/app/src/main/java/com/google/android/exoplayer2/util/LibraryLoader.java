package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.k */
/* loaded from: classes.dex */
public final class LibraryLoader {

    /* renamed from: a */
    private String[] f18383a;

    /* renamed from: b */
    private boolean f18384b;

    /* renamed from: c */
    private boolean f18385c;

    public LibraryLoader(String... strArr) {
        this.f18383a = strArr;
    }

    /* renamed from: a */
    public synchronized void m20254a(String... strArr) {
        Assertions.m20399b(!this.f18384b, "Cannot set libraries after loading");
        this.f18383a = strArr;
    }

    /* renamed from: a */
    public synchronized boolean m20255a() {
        if (this.f18384b) {
            return this.f18385c;
        }
        this.f18384b = true;
        try {
            for (String str : this.f18383a) {
                System.loadLibrary(str);
            }
            this.f18385c = true;
        } catch (UnsatisfiedLinkError unused) {
        }
        return this.f18385c;
    }
}
