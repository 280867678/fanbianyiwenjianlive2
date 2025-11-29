package com.tencent.liteav.b;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.util.Log;
import com.tencent.liteav.videoediter.audio.TXSkpResample;
import com.tencent.liteav.videoediter.audio.e;

/* compiled from: TXCombineAudioMixer.java */
@TargetApi(16)
/* loaded from: classes2.dex */
public class b {
    private int c;
    private MediaFormat d;
    private MediaFormat e;
    private e f;
    private TXSkpResample g;
    private e h;
    private TXSkpResample i;
    private volatile float a = 1.0f;
    private volatile float b = 1.0f;
    private short[] j = null;

    public void a(int i) {
        this.c = i;
    }

    public void b(MediaFormat mediaFormat) {
        this.e = mediaFormat;
    }

    public void a(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    public void b() {
        this.j = null;
    }

    private short[] b(short[] sArr, short[] sArr2) {
        int i;
        short[] sArr3;
        if (sArr.length > sArr2.length) {
            i = sArr2.length;
            sArr3 = sArr2;
        } else {
            i = sArr.length;
            sArr3 = sArr;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) ((sArr[i2] * this.b) + (sArr2[i2] * this.a));
            short s = Short.MIN_VALUE;
            if (i3 > 32767) {
                s = Short.MAX_VALUE;
            } else if (i3 >= -32768) {
                s = (short) i3;
            }
            sArr3[i2] = s;
        }
        return sArr3;
    }

    public void a() {
        int integer;
        int integer2;
        int integer3;
        int integer4;
        MediaFormat mediaFormat = this.d;
        if (mediaFormat == null || this.e == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioFormat1 :");
            MediaFormat mediaFormat2 = this.d;
            if (mediaFormat2 == null) {
                mediaFormat2 = "not set!!!";
            }
            sb.append(mediaFormat2);
            sb.append(",AudioFormat2:");
            MediaFormat mediaFormat3 = this.e;
            if (mediaFormat3 == null) {
                mediaFormat3 = "not set!!!";
            }
            sb.append(mediaFormat3);
            Log.e("TXCombineAudioMixer", sb.toString());
        } else if (this.c == 0) {
            Log.e("TXCombineAudioMixer", "Target Audio SampleRate is not set!!!");
        } else {
            if (mediaFormat.containsKey("channel-count") && (integer4 = this.d.getInteger("channel-count")) != 1) {
                this.f = new e();
                this.f.a(integer4, 1);
            }
            if (this.d.containsKey("sample-rate") && (integer3 = this.d.getInteger("sample-rate")) != this.c) {
                this.g = new TXSkpResample();
                this.g.init(integer3, this.c);
            }
            if (this.e.containsKey("channel-count") && (integer2 = this.e.getInteger("channel-count")) != 1) {
                this.h = new e();
                this.h.a(integer2, 1);
            }
            if (this.e.containsKey("sample-rate") && (integer = this.e.getInteger("sample-rate")) != this.c) {
                this.i = new TXSkpResample();
                this.i.init(integer, this.c);
            }
        }
    }

    public com.tencent.liteav.d.e a(com.tencent.liteav.d.e eVar, com.tencent.liteav.d.e eVar2) {
        short[] a = com.tencent.liteav.videoediter.audio.b.a(eVar.b(), eVar.g());
        e eVar3 = this.f;
        if (eVar3 != null) {
            a = eVar3.a(a);
        }
        TXSkpResample tXSkpResample = this.g;
        if (tXSkpResample != null) {
            a = tXSkpResample.doResample(a);
        }
        short[] a2 = com.tencent.liteav.videoediter.audio.b.a(eVar2.b(), eVar2.g());
        e eVar4 = this.h;
        if (eVar4 != null) {
            a2 = eVar4.a(a2);
        }
        TXSkpResample tXSkpResample2 = this.i;
        if (tXSkpResample2 != null) {
            a2 = tXSkpResample2.doResample(a2);
        }
        if (a.length == a2.length) {
            short[] b = b(a, a2);
            eVar.a(com.tencent.liteav.videoediter.audio.b.a(eVar.b(), b));
            eVar.d(b.length * 2);
            return eVar;
        } else if (a.length > a2.length) {
            short[] a3 = a(this.j, a);
            short[] b2 = b(a3, a2);
            this.j = a(a3, a2.length, a3.length - a2.length);
            eVar2.a(com.tencent.liteav.videoediter.audio.b.a(eVar2.b(), b2));
            eVar2.d(b2.length * 2);
            return eVar2;
        } else {
            short[] a4 = a(this.j, a2);
            short[] b3 = b(a4, a);
            this.j = a(a4, a.length, a4.length - a.length);
            eVar.a(com.tencent.liteav.videoediter.audio.b.a(eVar.b(), b3));
            eVar.d(b3.length * 2);
            return eVar;
        }
    }

    private short[] a(short[] sArr, short[] sArr2) {
        if (sArr == null || sArr.length == 0) {
            return sArr2;
        }
        short[] sArr3 = new short[sArr.length + sArr2.length];
        System.arraycopy(sArr, 0, sArr3, 0, sArr.length);
        System.arraycopy(sArr2, 0, sArr3, sArr.length, sArr2.length);
        return sArr3;
    }

    private short[] a(short[] sArr, int i, int i2) {
        short[] sArr2 = new short[i2];
        System.arraycopy(sArr, i, sArr2, 0, i2);
        return sArr2;
    }
}
