package com.tencent.liteav.p358b;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.util.Log;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.videoediter.audio.C12999b;
import com.tencent.liteav.videoediter.audio.C13004e;
import com.tencent.liteav.videoediter.audio.TXSkpResample;
import kotlin.jvm.internal.C19572an;

@TargetApi(16)
/* renamed from: com.tencent.liteav.b.b */
/* loaded from: classes5.dex */
public class C12372b {

    /* renamed from: c */
    private int f42165c;

    /* renamed from: d */
    private MediaFormat f42166d;

    /* renamed from: e */
    private MediaFormat f42167e;

    /* renamed from: f */
    private C13004e f42168f;

    /* renamed from: g */
    private TXSkpResample f42169g;

    /* renamed from: h */
    private C13004e f42170h;

    /* renamed from: i */
    private TXSkpResample f42171i;

    /* renamed from: a */
    private volatile float f42163a = 1.0f;

    /* renamed from: b */
    private volatile float f42164b = 1.0f;

    /* renamed from: j */
    private short[] f42172j = null;

    /* renamed from: a */
    public void m30326a(int i) {
        this.f42165c = i;
    }

    /* renamed from: a */
    public void m30325a(MediaFormat mediaFormat) {
        this.f42166d = mediaFormat;
    }

    /* renamed from: b */
    public void m30320b(MediaFormat mediaFormat) {
        this.f42167e = mediaFormat;
    }

    /* renamed from: a */
    public void m30327a() {
        int integer;
        int integer2;
        int integer3;
        int integer4;
        MediaFormat mediaFormat = this.f42166d;
        if (mediaFormat == null || this.f42167e == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioFormat1 :");
            MediaFormat mediaFormat2 = this.f42166d;
            if (mediaFormat2 == null) {
                mediaFormat2 = "not set!!!";
            }
            sb.append(mediaFormat2);
            sb.append(",AudioFormat2:");
            MediaFormat mediaFormat3 = this.f42167e;
            if (mediaFormat3 == null) {
                mediaFormat3 = "not set!!!";
            }
            sb.append(mediaFormat3);
            Log.e("TXCombineAudioMixer", sb.toString());
        } else if (this.f42165c == 0) {
            Log.e("TXCombineAudioMixer", "Target Audio SampleRate is not set!!!");
        } else {
            if (mediaFormat.containsKey("channel-count") && (integer4 = this.f42166d.getInteger("channel-count")) != 1) {
                this.f42168f = new C13004e();
                this.f42168f.m27509a(integer4, 1);
            }
            if (this.f42166d.containsKey("sample-rate") && (integer3 = this.f42166d.getInteger("sample-rate")) != this.f42165c) {
                this.f42169g = new TXSkpResample();
                this.f42169g.init(integer3, this.f42165c);
            }
            if (this.f42167e.containsKey("channel-count") && (integer2 = this.f42167e.getInteger("channel-count")) != 1) {
                this.f42170h = new C13004e();
                this.f42170h.m27509a(integer2, 1);
            }
            if (this.f42167e.containsKey("sample-rate") && (integer = this.f42167e.getInteger("sample-rate")) != this.f42165c) {
                this.f42171i = new TXSkpResample();
                this.f42171i.init(integer, this.f42165c);
            }
        }
    }

    /* renamed from: b */
    public void m30321b() {
        this.f42172j = null;
    }

    /* renamed from: a */
    public C12586e m30324a(C12586e eVar, C12586e eVar2) {
        short[] a = C12999b.m27553a(eVar.m29340b(), eVar.m29327g());
        C13004e eVar3 = this.f42168f;
        if (eVar3 != null) {
            a = eVar3.m27508a(a);
        }
        TXSkpResample tXSkpResample = this.f42169g;
        if (tXSkpResample != null) {
            a = tXSkpResample.doResample(a);
        }
        short[] a2 = C12999b.m27553a(eVar2.m29340b(), eVar2.m29327g());
        C13004e eVar4 = this.f42170h;
        if (eVar4 != null) {
            a2 = eVar4.m27508a(a2);
        }
        TXSkpResample tXSkpResample2 = this.f42171i;
        if (tXSkpResample2 != null) {
            a2 = tXSkpResample2.doResample(a2);
        }
        if (a.length == a2.length) {
            short[] b = m30319b(a, a2);
            eVar.m29343a(C12999b.m27552a(eVar.m29340b(), b));
            eVar.m29333d(b.length * 2);
            return eVar;
        } else if (a.length > a2.length) {
            short[] a3 = m30322a(this.f42172j, a);
            short[] b2 = m30319b(a3, a2);
            this.f42172j = m30323a(a3, a2.length, a3.length - a2.length);
            eVar2.m29343a(C12999b.m27552a(eVar2.m29340b(), b2));
            eVar2.m29333d(b2.length * 2);
            return eVar2;
        } else {
            short[] a4 = m30322a(this.f42172j, a2);
            short[] b3 = m30319b(a4, a);
            this.f42172j = m30323a(a4, a.length, a4.length - a.length);
            eVar.m29343a(C12999b.m27552a(eVar.m29340b(), b3));
            eVar.m29333d(b3.length * 2);
            return eVar;
        }
    }

    /* renamed from: a */
    private short[] m30322a(short[] sArr, short[] sArr2) {
        if (sArr == null || sArr.length == 0) {
            return sArr2;
        }
        short[] sArr3 = new short[sArr.length + sArr2.length];
        System.arraycopy(sArr, 0, sArr3, 0, sArr.length);
        System.arraycopy(sArr2, 0, sArr3, sArr.length, sArr2.length);
        return sArr3;
    }

    /* renamed from: a */
    private short[] m30323a(short[] sArr, int i, int i2) {
        short[] sArr2 = new short[i2];
        System.arraycopy(sArr, i, sArr2, 0, i2);
        return sArr2;
    }

    /* renamed from: b */
    private short[] m30319b(short[] sArr, short[] sArr2) {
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
            int i3 = (int) ((sArr[i2] * this.f42164b) + (sArr2[i2] * this.f42163a));
            short s = C19572an.f60109a;
            if (i3 > 32767) {
                s = C19572an.f60110b;
            } else if (i3 >= -32768) {
                s = (short) i3;
            }
            sArr3[i2] = s;
        }
        return sArr3;
    }
}
