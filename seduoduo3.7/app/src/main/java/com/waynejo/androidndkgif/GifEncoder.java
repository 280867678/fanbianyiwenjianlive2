package com.waynejo.androidndkgif;

import android.graphics.Bitmap;
import java.io.FileNotFoundException;
import java.util.Locale;

/* loaded from: classes2.dex */
public class GifEncoder {

    /* renamed from: a */
    public long f35011a = 0;

    /* renamed from: b */
    public int f35012b = 1;

    /* renamed from: c */
    public int f35013c;

    /* renamed from: d */
    public int f35014d;

    /* loaded from: classes2.dex */
    public enum EncodingType {
        ENCODING_TYPE_SIMPLE_FAST,
        ENCODING_TYPE_FAST,
        ENCODING_TYPE_NORMAL_LOW_MEMORY,
        ENCODING_TYPE_STABLE_HIGH_MEMORY
    }

    static {
        System.loadLibrary("androidndkgif");
    }

    private native void nativeClose(long j);

    private native boolean nativeEncodeFrame(long j, Bitmap bitmap, int i);

    private native long nativeInit(int i, int i2, String str, int i3, int i4);

    private native void nativeSetDither(long j, boolean z);

    private native void nativeSetThreadCount(long j, int i);

    /* renamed from: a */
    public void m6308a(int i, int i2, String str, EncodingType encodingType) throws FileNotFoundException {
        if (0 != this.f35011a) {
            m6309a();
        }
        this.f35013c = i;
        this.f35014d = i2;
        this.f35011a = nativeInit(i, i2, str, encodingType.ordinal(), this.f35012b);
        if (0 == this.f35011a) {
            throw new FileNotFoundException();
        }
    }

    /* renamed from: a */
    public void m6309a() {
        nativeClose(this.f35011a);
        this.f35011a = 0L;
    }

    /* renamed from: a */
    public boolean m6307a(Bitmap bitmap, int i) {
        if (0 == this.f35011a) {
            return false;
        }
        if (bitmap.getWidth() == this.f35013c && bitmap.getHeight() == this.f35014d) {
            nativeEncodeFrame(this.f35011a, bitmap, i);
            return true;
        }
        throw new RuntimeException(String.format(Locale.ENGLISH, "The size specified at initialization differs from the size of the image.\n expected:(%d, %d) actual:(%d,%d)", Integer.valueOf(this.f35013c), Integer.valueOf(this.f35014d), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight())));
    }
}
