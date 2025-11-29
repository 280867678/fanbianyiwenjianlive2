package com.google.android.exoplayer2.util;

/* compiled from: LibraryLoader.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private String[] f5655a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5656b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5657c;

    public k(String... strArr) {
        this.f5655a = strArr;
    }

    public synchronized void a(String... strArr) {
        a.b(!this.f5656b, "Cannot set libraries after loading");
        this.f5655a = strArr;
    }

    public synchronized boolean a() {
        if (this.f5656b) {
            return this.f5657c;
        }
        this.f5656b = true;
        try {
            for (String str : this.f5655a) {
                System.loadLibrary(str);
            }
            this.f5657c = true;
        } catch (UnsatisfiedLinkError unused) {
        }
        return this.f5657c;
    }
}
