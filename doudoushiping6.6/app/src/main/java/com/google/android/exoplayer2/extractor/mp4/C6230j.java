package com.google.android.exoplayer2.extractor.mp4;

import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.j */
/* loaded from: classes4.dex */
public final class C6230j {

    /* renamed from: f */
    private static final String f19259f = "TrackEncryptionBox";

    /* renamed from: a */
    public final boolean f19260a;
    @AbstractC0209ag

    /* renamed from: b */
    public final String f19261b;

    /* renamed from: c */
    public final AbstractC6234o.C6235a f19262c;

    /* renamed from: d */
    public final int f19263d;

    /* renamed from: e */
    public final byte[] f19264e;

    public C6230j(boolean z, @AbstractC0209ag String str, int i, byte[] bArr, int i2, int i3, @AbstractC0209ag byte[] bArr2) {
        boolean z2 = true;
        C6808a.m47824a((bArr2 != null ? false : z2) ^ (i == 0));
        this.f19260a = z;
        this.f19261b = str;
        this.f19263d = i;
        this.f19264e = bArr2;
        this.f19262c = new AbstractC6234o.C6235a(m50159a(str), bArr, i2, i3);
    }

    /* renamed from: a */
    private static int m50159a(@AbstractC0209ag String str) {
        if (str == null) {
            return 1;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals(C6011c.f17753be)) {
                    c = 2;
                    break;
                }
                break;
            case 3046671:
                if (str.equals(C6011c.f17755bg)) {
                    c = 3;
                    break;
                }
                break;
            case 3049879:
                if (str.equals(C6011c.f17752bd)) {
                    c = 0;
                    break;
                }
                break;
            case 3049895:
                if (str.equals(C6011c.f17754bf)) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c == 0 || c == 1) {
            return 1;
        }
        if (c == 2 || c == 3) {
            return 2;
        }
        Log.w(f19259f, "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
        return 1;
    }
}
