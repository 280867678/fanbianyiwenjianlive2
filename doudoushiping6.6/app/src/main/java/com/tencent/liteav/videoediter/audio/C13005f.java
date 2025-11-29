package com.tencent.liteav.videoediter.audio;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import kotlin.jvm.internal.C19572an;

/* renamed from: com.tencent.liteav.videoediter.audio.f */
/* loaded from: classes5.dex */
public class C13005f {

    /* renamed from: a */
    private volatile float f45510a = 1.0f;

    /* renamed from: b */
    private volatile float f45511b = 1.0f;

    /* renamed from: a */
    private short m27504a(int i) {
        return i > 32767 ? C19572an.f60110b : i < -32768 ? C19572an.f60109a : (short) i;
    }

    /* renamed from: a */
    public void m27505a(float f) {
        this.f45510a = f;
    }

    /* renamed from: b */
    public void m27502b(float f) {
        this.f45511b = f;
    }

    /* renamed from: a */
    public short[] m27503a(@AbstractC0208af short[] sArr, @AbstractC0209ag short[] sArr2) {
        int i = 0;
        if (sArr2 != null && sArr2.length != 0) {
            while (i < sArr.length) {
                sArr[i] = m27504a((int) ((sArr[i] * this.f45511b) + (sArr2[i] * this.f45510a)));
                i++;
            }
            return sArr;
        } else if (this.f45511b == 1.0f) {
            return sArr;
        } else {
            while (i < sArr.length) {
                sArr[i] = m27504a((int) (sArr[i] * this.f45511b));
                i++;
            }
            return sArr;
        }
    }
}
