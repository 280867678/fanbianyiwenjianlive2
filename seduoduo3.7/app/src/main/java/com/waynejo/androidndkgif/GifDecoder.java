package com.waynejo.androidndkgif;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public class GifDecoder {

    /* renamed from: e */
    public int f35007e;

    /* renamed from: a */
    public int f35003a = 0;

    /* renamed from: b */
    public int f35004b = 0;

    /* renamed from: c */
    public Bitmap[] f35005c = new Bitmap[0];

    /* renamed from: d */
    public int[] f35006d = new int[0];

    /* renamed from: f */
    public boolean f35008f = false;

    /* renamed from: com.waynejo.androidndkgif.GifDecoder$1 */
    /* loaded from: classes2.dex */
    public class C51081 extends GifImageIterator {

        /* renamed from: a */
        public final /* synthetic */ long f35009a;

        /* renamed from: b */
        public final /* synthetic */ long f35010b;
        public final /* synthetic */ GifDecoder this$0;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.this$0.nativeBitmapIteratorHasNext(this.f35009a);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.waynejo.androidndkgif.GifImageIterator, java.util.Iterator
        public GifImage next() {
            return this.this$0.nativeBitmapIteratornext(this.f35010b, this.f35009a);
        }
    }

    static {
        System.loadLibrary("androidndkgif");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeBitmapIteratorHasNext(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native GifImage nativeBitmapIteratornext(long j, long j2);

    private native void nativeClose(long j);

    private native int nativeGetDelay(long j, int i);

    private native Bitmap nativeGetFrame(long j, int i);

    private native int nativeGetFrameCount(long j);

    private native int nativeGetHeight(long j);

    private native int nativeGetWidth(long j);

    private native long nativeInit();

    private native boolean nativeLoad(long j, String str);

    private native long nativeLoadUsingIterator(long j, String str);

    /* renamed from: b */
    public Bitmap m6310b(int i) {
        int i2 = this.f35007e;
        if (i2 == 0) {
            return null;
        }
        return this.f35005c[i % i2];
    }

    /* renamed from: a */
    public boolean m6311a(String str) {
        long nativeInit = nativeInit();
        if (!nativeLoad(nativeInit, str)) {
            nativeClose(nativeInit);
            return false;
        }
        this.f35003a = nativeGetWidth(nativeInit);
        this.f35004b = nativeGetHeight(nativeInit);
        this.f35007e = nativeGetFrameCount(nativeInit);
        int i = this.f35007e;
        this.f35005c = new Bitmap[i];
        this.f35006d = new int[i];
        for (int i2 = 0; i2 < this.f35007e; i2++) {
            this.f35005c[i2] = nativeGetFrame(nativeInit, i2);
            this.f35006d[i2] = nativeGetDelay(nativeInit, i2);
        }
        nativeClose(nativeInit);
        return true;
    }

    /* renamed from: a */
    public int m6315a() {
        return this.f35007e;
    }

    /* renamed from: a */
    public int m6314a(int i) {
        int i2 = this.f35007e;
        if (i2 == 0) {
            return 0;
        }
        return this.f35006d[i % i2];
    }
}
