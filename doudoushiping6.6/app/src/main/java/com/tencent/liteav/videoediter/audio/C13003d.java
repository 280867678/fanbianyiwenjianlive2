package com.tencent.liteav.videoediter.audio;

import kotlin.jvm.internal.C19572an;

/* renamed from: com.tencent.liteav.videoediter.audio.d */
/* loaded from: classes5.dex */
public class C13003d {

    /* renamed from: a */
    private volatile float f45506a = 1.0f;

    /* renamed from: a */
    public void m27512a(float f) {
        this.f45506a = f;
    }

    /* renamed from: a */
    public short[] m27511a(short[] sArr) {
        if (this.f45506a == 1.0f) {
            return sArr;
        }
        for (int i = 0; i < sArr.length; i++) {
            int i2 = (int) (sArr[i] * this.f45506a);
            short s = C19572an.f60109a;
            if (i2 > 32767) {
                s = C19572an.f60110b;
            } else if (i2 >= -32768) {
                s = (short) i2;
            }
            sArr[i] = s;
        }
        return sArr;
    }
}
