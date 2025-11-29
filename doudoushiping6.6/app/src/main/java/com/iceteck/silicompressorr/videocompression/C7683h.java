package com.iceteck.silicompressorr.videocompression;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.googlecode.mp4parser.p235b.p242g.C7410b;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7392a;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7398e;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7401h;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7408o;
import com.p117c.p118a.p119a.AbstractC3803a;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3840ay;
import com.p117c.p118a.p119a.C3860bm;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.p137d.p138a.p140b.C4325a;
import com.tencent.ugc.TXRecordCommon;
import io.fabric.sdk.android.services.settings.C17720u;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

@TargetApi(16)
/* renamed from: com.iceteck.silicompressorr.videocompression.h */
/* loaded from: classes4.dex */
public class C7683h {

    /* renamed from: o */
    private static Map<Integer, Integer> f25591o = new HashMap();

    /* renamed from: a */
    private long f25592a;

    /* renamed from: c */
    private long f25594c;

    /* renamed from: d */
    private String f25595d;

    /* renamed from: e */
    private AbstractC3803a f25596e;

    /* renamed from: f */
    private C3833as f25597f;

    /* renamed from: g */
    private LinkedList<Integer> f25598g;

    /* renamed from: h */
    private int f25599h;

    /* renamed from: j */
    private int f25601j;

    /* renamed from: k */
    private int f25602k;

    /* renamed from: l */
    private float f25603l;

    /* renamed from: b */
    private ArrayList<C7681f> f25593b = new ArrayList<>();

    /* renamed from: i */
    private Date f25600i = new Date();

    /* renamed from: m */
    private ArrayList<Long> f25604m = new ArrayList<>();

    /* renamed from: n */
    private boolean f25605n = false;

    /* renamed from: p */
    private long f25606p = 0;

    /* renamed from: q */
    private boolean f25607q = true;

    static {
        f25591o.put(96000, 0);
        f25591o.put(88200, 1);
        f25591o.put(Integer.valueOf((int) C17720u.f56317ao), 2);
        f25591o.put(Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_48000), 3);
        f25591o.put(Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_44100), 4);
        f25591o.put(Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_32000), 5);
        f25591o.put(24000, 6);
        f25591o.put(22050, 7);
        f25591o.put(Integer.valueOf((int) TXRecordCommon.AUDIO_SAMPLERATE_16000), 8);
        f25591o.put(12000, 9);
        f25591o.put(11025, 10);
        f25591o.put(8000, 11);
    }

    public C7683h(int i, MediaFormat mediaFormat, boolean z) throws Exception {
        this.f25592a = 0L;
        this.f25594c = 0L;
        this.f25596e = null;
        this.f25597f = null;
        this.f25598g = null;
        this.f25603l = 0.0f;
        this.f25592a = i;
        if (!z) {
            this.f25604m.add(3015L);
            this.f25594c = 3015L;
            this.f25602k = mediaFormat.getInteger("width");
            this.f25601j = mediaFormat.getInteger("height");
            this.f25599h = 90000;
            this.f25598g = new LinkedList<>();
            this.f25595d = "vide";
            this.f25596e = new C3860bm();
            this.f25597f = new C3833as();
            String string = mediaFormat.getString("mime");
            if (string.equals("video/avc")) {
                C3893h hVar = new C3893h(C3893h.f11477d);
                hVar.mo45626a(1);
                hVar.m57399e(24);
                hVar.m57400d(1);
                hVar.m57408a(72.0d);
                hVar.m57405b(72.0d);
                hVar.m57404b(this.f25602k);
                hVar.m57402c(this.f25601j);
                C4325a aVar = new C4325a();
                if (mediaFormat.getByteBuffer("csd-0") != null) {
                    ArrayList arrayList = new ArrayList();
                    ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
                    byteBuffer.position(4);
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    arrayList.add(bArr);
                    ArrayList arrayList2 = new ArrayList();
                    ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-1");
                    byteBuffer2.position(4);
                    byte[] bArr2 = new byte[byteBuffer2.remaining()];
                    byteBuffer2.get(bArr2);
                    arrayList2.add(bArr2);
                    aVar.m56212a(arrayList);
                    aVar.m56208b(arrayList2);
                }
                aVar.m56204d(13);
                aVar.m56209b(100);
                aVar.m56201g(-1);
                aVar.m56200h(-1);
                aVar.m56202f(-1);
                aVar.m56213a(1);
                aVar.m56203e(3);
                aVar.m56206c(0);
                hVar.mo45225a(aVar);
                this.f25597f.mo45225a((AbstractC3879d) hVar);
            } else if (string.equals("video/mp4v")) {
                C3893h hVar2 = new C3893h(C3893h.f11475b);
                hVar2.mo45626a(1);
                hVar2.m57399e(24);
                hVar2.m57400d(1);
                hVar2.m57408a(72.0d);
                hVar2.m57405b(72.0d);
                hVar2.m57404b(this.f25602k);
                hVar2.m57402c(this.f25601j);
                this.f25597f.mo45225a((AbstractC3879d) hVar2);
            }
        } else {
            this.f25604m.add(1024L);
            this.f25594c = 1024L;
            this.f25603l = 1.0f;
            this.f25599h = mediaFormat.getInteger("sample-rate");
            this.f25595d = "soun";
            this.f25596e = new C3840ay();
            this.f25597f = new C3833as();
            C3885c cVar = new C3885c(C3885c.f11427d);
            cVar.m57462b(mediaFormat.getInteger("channel-count"));
            cVar.m57466a(mediaFormat.getInteger("sample-rate"));
            cVar.mo45626a(1);
            cVar.m57460c(16);
            C7410b bVar = new C7410b();
            C7401h hVar3 = new C7401h();
            hVar3.m45370b(0);
            C7408o oVar = new C7408o();
            oVar.m45346a(2);
            hVar3.m45373a(oVar);
            C7398e eVar = new C7398e();
            eVar.m45397a(64);
            eVar.m45393b(5);
            eVar.m45388d(1536);
            eVar.m45396a(96000L);
            eVar.m45392b(96000L);
            C7392a aVar2 = new C7392a();
            aVar2.m45428a(2);
            aVar2.m45424b(f25591o.get(Integer.valueOf((int) cVar.m57450i())).intValue());
            aVar2.m45418d(cVar.m57463b());
            eVar.m45395a(aVar2);
            hVar3.m45374a(eVar);
            ByteBuffer b = hVar3.m45371b();
            bVar.m45342a(hVar3);
            bVar.m45432c(b);
            cVar.mo45225a(bVar);
            this.f25597f.mo45225a((AbstractC3879d) cVar);
        }
    }

    /* renamed from: a */
    public long m44105a() {
        return this.f25592a;
    }

    /* renamed from: a */
    public void m44104a(long j, MediaCodec.BufferInfo bufferInfo) {
        boolean z = !this.f25605n && (bufferInfo.flags & 1) != 0;
        this.f25593b.add(new C7681f(j, bufferInfo.size));
        LinkedList<Integer> linkedList = this.f25598g;
        if (linkedList != null && z) {
            linkedList.add(Integer.valueOf(this.f25593b.size()));
        }
        long j2 = bufferInfo.presentationTimeUs - this.f25606p;
        this.f25606p = bufferInfo.presentationTimeUs;
        long j3 = ((j2 * this.f25599h) + 500000) / 1000000;
        if (!this.f25607q) {
            ArrayList<Long> arrayList = this.f25604m;
            arrayList.add(arrayList.size() - 1, Long.valueOf(j3));
            this.f25594c += j3;
        }
        this.f25607q = false;
    }

    /* renamed from: b */
    public ArrayList<C7681f> m44103b() {
        return this.f25593b;
    }

    /* renamed from: c */
    public long m44102c() {
        return this.f25594c;
    }

    /* renamed from: d */
    public String m44101d() {
        return this.f25595d;
    }

    /* renamed from: e */
    public AbstractC3803a m44100e() {
        return this.f25596e;
    }

    /* renamed from: f */
    public C3833as m44099f() {
        return this.f25597f;
    }

    /* renamed from: g */
    public long[] m44098g() {
        LinkedList<Integer> linkedList = this.f25598g;
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        long[] jArr = new long[this.f25598g.size()];
        for (int i = 0; i < this.f25598g.size(); i++) {
            jArr[i] = this.f25598g.get(i).intValue();
        }
        return jArr;
    }

    /* renamed from: h */
    public int m44097h() {
        return this.f25599h;
    }

    /* renamed from: i */
    public Date m44096i() {
        return this.f25600i;
    }

    /* renamed from: j */
    public int m44095j() {
        return this.f25602k;
    }

    /* renamed from: k */
    public int m44094k() {
        return this.f25601j;
    }

    /* renamed from: l */
    public float m44093l() {
        return this.f25603l;
    }

    /* renamed from: m */
    public ArrayList<Long> m44092m() {
        return this.f25604m;
    }

    /* renamed from: n */
    public boolean m44091n() {
        return this.f25605n;
    }
}
