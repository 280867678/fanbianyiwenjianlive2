package com.p137d.p138a.p140b;

import com.googlecode.mp4parser.authoring.tracks.C7293k;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7397d;
import com.googlecode.mp4parser.p249d.p250a.C7448e;
import com.googlecode.mp4parser.p249d.p250a.C7452h;
import com.p117c.p118a.C3926e;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.d.a.b.b */
/* loaded from: classes2.dex */
public class C4326b {

    /* renamed from: a */
    public int f12640a;

    /* renamed from: b */
    public int f12641b;

    /* renamed from: c */
    public int f12642c;

    /* renamed from: d */
    public int f12643d;

    /* renamed from: e */
    public int f12644e;

    /* renamed from: f */
    public List<byte[]> f12645f;

    /* renamed from: g */
    public List<byte[]> f12646g;

    /* renamed from: h */
    public boolean f12647h;

    /* renamed from: i */
    public int f12648i;

    /* renamed from: j */
    public int f12649j;

    /* renamed from: k */
    public int f12650k;

    /* renamed from: l */
    public List<byte[]> f12651l;

    /* renamed from: m */
    public int f12652m;

    /* renamed from: n */
    public int f12653n;

    /* renamed from: o */
    public int f12654o;

    /* renamed from: p */
    public int f12655p;

    /* renamed from: q */
    public int f12656q;

    public C4326b() {
        this.f12645f = new ArrayList();
        this.f12646g = new ArrayList();
        this.f12647h = true;
        this.f12648i = 1;
        this.f12649j = 0;
        this.f12650k = 0;
        this.f12651l = new ArrayList();
        this.f12652m = 63;
        this.f12653n = 7;
        this.f12654o = 31;
        this.f12655p = 31;
        this.f12656q = 31;
    }

    public C4326b(ByteBuffer byteBuffer) {
        int i;
        this.f12645f = new ArrayList();
        this.f12646g = new ArrayList();
        this.f12647h = true;
        this.f12648i = 1;
        this.f12649j = 0;
        this.f12650k = 0;
        this.f12651l = new ArrayList();
        this.f12652m = 63;
        this.f12653n = 7;
        this.f12654o = 31;
        this.f12655p = 31;
        this.f12656q = 31;
        this.f12640a = C3928g.m57276f(byteBuffer);
        this.f12641b = C3928g.m57276f(byteBuffer);
        this.f12642c = C3928g.m57276f(byteBuffer);
        this.f12643d = C3928g.m57276f(byteBuffer);
        C7396c cVar = new C7396c(byteBuffer);
        this.f12652m = cVar.m45403a(6);
        this.f12644e = cVar.m45403a(2);
        this.f12653n = cVar.m45403a(3);
        int a = cVar.m45403a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[C3928g.m57278d(byteBuffer)];
            byteBuffer.get(bArr);
            this.f12645f.add(bArr);
        }
        long f = C3928g.m57276f(byteBuffer);
        for (int i3 = 0; i3 < f; i3++) {
            byte[] bArr2 = new byte[C3928g.m57278d(byteBuffer)];
            byteBuffer.get(bArr2);
            this.f12646g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            this.f12647h = false;
        }
        if (!this.f12647h || !((i = this.f12641b) == 100 || i == 110 || i == 122 || i == 144)) {
            this.f12648i = -1;
            this.f12649j = -1;
            this.f12650k = -1;
            return;
        }
        C7396c cVar2 = new C7396c(byteBuffer);
        this.f12654o = cVar2.m45403a(6);
        this.f12648i = cVar2.m45403a(2);
        this.f12655p = cVar2.m45403a(5);
        this.f12649j = cVar2.m45403a(3);
        this.f12656q = cVar2.m45403a(5);
        this.f12650k = cVar2.m45403a(3);
        long f2 = C3928g.m57276f(byteBuffer);
        for (int i4 = 0; i4 < f2; i4++) {
            byte[] bArr3 = new byte[C3928g.m57278d(byteBuffer)];
            byteBuffer.get(bArr3);
            this.f12651l.add(bArr3);
        }
    }

    /* renamed from: a */
    public void m56186a(ByteBuffer byteBuffer) {
        C3930i.m57254d(byteBuffer, this.f12640a);
        C3930i.m57254d(byteBuffer, this.f12641b);
        C3930i.m57254d(byteBuffer, this.f12642c);
        C3930i.m57254d(byteBuffer, this.f12643d);
        C7397d dVar = new C7397d(byteBuffer);
        dVar.m45399a(this.f12652m, 6);
        dVar.m45399a(this.f12644e, 2);
        dVar.m45399a(this.f12653n, 3);
        dVar.m45399a(this.f12646g.size(), 5);
        for (byte[] bArr : this.f12645f) {
            C3930i.m57261b(byteBuffer, bArr.length);
            byteBuffer.put(bArr);
        }
        C3930i.m57254d(byteBuffer, this.f12646g.size());
        for (byte[] bArr2 : this.f12646g) {
            C3930i.m57261b(byteBuffer, bArr2.length);
            byteBuffer.put(bArr2);
        }
        if (this.f12647h) {
            int i = this.f12641b;
            if (i == 100 || i == 110 || i == 122 || i == 144) {
                C7397d dVar2 = new C7397d(byteBuffer);
                dVar2.m45399a(this.f12654o, 6);
                dVar2.m45399a(this.f12648i, 2);
                dVar2.m45399a(this.f12655p, 5);
                dVar2.m45399a(this.f12649j, 3);
                dVar2.m45399a(this.f12656q, 5);
                dVar2.m45399a(this.f12650k, 3);
                for (byte[] bArr3 : this.f12651l) {
                    C3930i.m57261b(byteBuffer, bArr3.length);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    /* renamed from: a */
    public long m56187a() {
        int i;
        long j = 6;
        for (byte[] bArr : this.f12645f) {
            j = j + 2 + bArr.length;
        }
        long j2 = j + 1;
        for (byte[] bArr2 : this.f12646g) {
            j2 = j2 + 2 + bArr2.length;
        }
        if (this.f12647h && ((i = this.f12641b) == 100 || i == 110 || i == 122 || i == 144)) {
            j2 += 4;
            for (byte[] bArr3 : this.f12651l) {
                j2 = j2 + 2 + bArr3.length;
            }
        }
        return j2;
    }

    /* renamed from: b */
    public String[] m56185b() {
        ArrayList arrayList = new ArrayList();
        for (byte[] bArr : this.f12646g) {
            try {
                arrayList.add(C7448e.m45205a(new ByteArrayInputStream(bArr, 1, bArr.length - 1)).toString());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: c */
    public String[] m56184c() {
        String str;
        ArrayList arrayList = new ArrayList();
        for (byte[] bArr : this.f12645f) {
            try {
                str = C7452h.m45197a(new C7293k(new ByteArrayInputStream(bArr, 1, bArr.length - 1))).toString();
            } catch (IOException unused) {
                str = "not parsable";
            }
            arrayList.add(str);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: d */
    public List<String> m56183d() {
        ArrayList arrayList = new ArrayList(this.f12645f.size());
        for (byte[] bArr : this.f12645f) {
            arrayList.add(C3926e.m57290a(bArr));
        }
        return arrayList;
    }

    /* renamed from: e */
    public List<String> m56182e() {
        ArrayList arrayList = new ArrayList(this.f12651l.size());
        for (byte[] bArr : this.f12651l) {
            arrayList.add(C3926e.m57290a(bArr));
        }
        return arrayList;
    }

    /* renamed from: f */
    public List<String> m56181f() {
        ArrayList arrayList = new ArrayList(this.f12646g.size());
        for (byte[] bArr : this.f12646g) {
            arrayList.add(C3926e.m57290a(bArr));
        }
        return arrayList;
    }

    public String toString() {
        return "AvcDecoderConfigurationRecord{configurationVersion=" + this.f12640a + ", avcProfileIndication=" + this.f12641b + ", profileCompatibility=" + this.f12642c + ", avcLevelIndication=" + this.f12643d + ", lengthSizeMinusOne=" + this.f12644e + ", hasExts=" + this.f12647h + ", chromaFormat=" + this.f12648i + ", bitDepthLumaMinus8=" + this.f12649j + ", bitDepthChromaMinus8=" + this.f12650k + ", lengthSizeMinusOnePaddingBits=" + this.f12652m + ", numberOfSequenceParameterSetsPaddingBits=" + this.f12653n + ", chromaFormatPaddingBits=" + this.f12654o + ", bitDepthLumaMinus8PaddingBits=" + this.f12655p + ", bitDepthChromaMinus8PaddingBits=" + this.f12656q + '}';
    }
}
