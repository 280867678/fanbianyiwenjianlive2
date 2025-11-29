package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.a;

/* compiled from: TrackEncryptionBox.java */
/* loaded from: classes.dex */
public final class g {
    private static final String f = "TrackEncryptionBox";

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4807a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f4808b;

    /* renamed from: c  reason: collision with root package name */
    public final o.a f4809c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4810d;
    public final byte[] e;

    public g(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        boolean z2 = true;
        a.a((bArr2 != null ? false : z2) ^ (i == 0));
        this.f4807a = z;
        this.f4808b = str;
        this.f4810d = i;
        this.e = bArr2;
        this.f4809c = new o.a(a(str), bArr, i2, i3);
    }

    private static int a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals(C.e1)) {
                    c2 = 2;
                    break;
                }
                break;
            case 3046671:
                if (str.equals(C.g1)) {
                    c2 = 3;
                    break;
                }
                break;
            case 3049879:
                if (str.equals(C.d1)) {
                    c2 = 0;
                    break;
                }
                break;
            case 3049895:
                if (str.equals(C.f1)) {
                    c2 = 1;
                    break;
                }
                break;
        }
        if (c2 == 0 || c2 == 1) {
            return 1;
        }
        if (c2 == 2 || c2 == 3) {
            return 2;
        }
        Log.w(f, "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
        return 1;
    }
}
