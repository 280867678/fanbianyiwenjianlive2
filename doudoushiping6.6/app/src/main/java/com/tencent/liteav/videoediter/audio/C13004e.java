package com.tencent.liteav.videoediter.audio;

import com.tencent.liteav.basic.log.TXCLog;

/* renamed from: com.tencent.liteav.videoediter.audio.e */
/* loaded from: classes5.dex */
public class C13004e {

    /* renamed from: a */
    private int f45507a;

    /* renamed from: b */
    private int f45508b;

    /* renamed from: c */
    private volatile boolean f45509c;

    /* renamed from: a */
    public void m27509a(int i, int i2) {
        if (this.f45507a != i || this.f45508b != i2) {
            this.f45509c = true;
            this.f45507a = i;
            this.f45508b = i2;
            m27510a();
        }
    }

    /* renamed from: a */
    public short[] m27508a(short[] sArr) {
        int i;
        int i2;
        if (sArr == null || m27510a() || (i = this.f45507a) == (i2 = this.f45508b)) {
            return sArr;
        }
        if (i == 2 && i2 == 1) {
            return m27506c(sArr);
        }
        return (this.f45507a == 1 && this.f45508b == 2) ? m27507b(sArr) : sArr;
    }

    /* renamed from: a */
    private boolean m27510a() {
        int i;
        if (!this.f45509c) {
            TXCLog.m29916e("FaceDetect", "you must set target channel count first");
            return true;
        }
        int i2 = this.f45507a;
        if (i2 >= 1 && i2 <= 2 && (i = this.f45508b) >= 1 && i <= 2) {
            return false;
        }
        TXCLog.m29916e("FaceDetect", "channel count must between 1 and 2");
        return true;
    }

    /* renamed from: b */
    private short[] m27507b(short[] sArr) {
        short[] sArr2 = new short[sArr.length * 2];
        for (int i = 0; i < sArr.length; i++) {
            int i2 = i * 2;
            sArr2[i2] = sArr[i];
            sArr2[i2 + 1] = sArr[i];
        }
        return sArr2;
    }

    /* renamed from: c */
    private short[] m27506c(short[] sArr) {
        int length = sArr.length / 2;
        short[] sArr2 = new short[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            sArr2[i] = sArr[i2];
            i++;
            i2 = i2 + 1 + 1;
        }
        return sArr2;
    }
}
