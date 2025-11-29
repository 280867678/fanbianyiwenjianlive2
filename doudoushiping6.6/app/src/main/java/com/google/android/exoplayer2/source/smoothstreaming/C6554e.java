package com.google.android.exoplayer2.source.smoothstreaming;

import android.support.annotation.AbstractC0209ag;
import android.util.Base64;
import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.extractor.mp4.C6230j;
import com.google.android.exoplayer2.source.AbstractC6466g;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.source.AbstractC6589y;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.p204a.C6363f;
import com.google.android.exoplayer2.source.smoothstreaming.AbstractC6552d;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6798s;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e */
/* loaded from: classes4.dex */
final class C6554e implements AbstractC6539r, AbstractC6589y.AbstractC6590a<C6363f<AbstractC6552d>> {

    /* renamed from: a */
    private static final int f20837a = 8;

    /* renamed from: b */
    private final AbstractC6552d.AbstractC6553a f20838b;

    /* renamed from: c */
    private final AbstractC6798s f20839c;

    /* renamed from: d */
    private final int f20840d;

    /* renamed from: e */
    private final AbstractC6568t.C6569a f20841e;

    /* renamed from: f */
    private final AbstractC6750b f20842f;

    /* renamed from: g */
    private final TrackGroupArray f20843g;

    /* renamed from: h */
    private final C6230j[] f20844h;

    /* renamed from: i */
    private final AbstractC6466g f20845i;
    @AbstractC0209ag

    /* renamed from: j */
    private AbstractC6539r.AbstractC6540a f20846j;

    /* renamed from: k */
    private C6563a f20847k;

    /* renamed from: l */
    private C6363f<AbstractC6552d>[] f20848l;

    /* renamed from: m */
    private AbstractC6589y f20849m;

    /* renamed from: n */
    private boolean f20850n;

    public C6554e(C6563a aVar, AbstractC6552d.AbstractC6553a aVar2, AbstractC6466g gVar, int i, AbstractC6568t.C6569a aVar3, AbstractC6798s sVar, AbstractC6750b bVar) {
        this.f20838b = aVar2;
        this.f20839c = sVar;
        this.f20840d = i;
        this.f20841e = aVar3;
        this.f20842f = bVar;
        this.f20845i = gVar;
        this.f20843g = m48933b(aVar);
        C6563a.C6564a aVar4 = aVar.f20958f;
        if (aVar4 != null) {
            this.f20844h = new C6230j[]{new C6230j(true, null, 8, m48935a(aVar4.f20963b), 0, 0, null)};
        } else {
            this.f20844h = null;
        }
        this.f20847k = aVar;
        this.f20848l = m48939a(0);
        this.f20849m = gVar.mo49048a(this.f20848l);
        aVar3.m48876a();
    }

    /* renamed from: a */
    public void m48937a(C6563a aVar) {
        this.f20847k = aVar;
        for (C6363f<AbstractC6552d> fVar : this.f20848l) {
            fVar.m49616a().mo48941a(aVar);
        }
        this.f20846j.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }

    /* renamed from: f */
    public void m48932f() {
        for (C6363f<AbstractC6552d> fVar : this.f20848l) {
            fVar.m49595f();
        }
        this.f20846j = null;
        this.f20841e.m48859b();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48850a(AbstractC6539r.AbstractC6540a aVar, long j) {
        this.f20846j = aVar;
        aVar.mo48849a((AbstractC6539r) this);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: w_ */
    public void mo48843w_() throws IOException {
        this.f20839c.mo47860a();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public TrackGroupArray mo48847b() {
        return this.f20843g;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48848a(AbstractC6687f[] fVarArr, boolean[] zArr, AbstractC6588x[] xVarArr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] != null) {
                C6363f fVar = (C6363f) xVarArr[i];
                if (fVarArr[i] == null || !zArr[i]) {
                    fVar.m49595f();
                    xVarArr[i] = null;
                } else {
                    arrayList.add(fVar);
                }
            }
            if (xVarArr[i] == null && fVarArr[i] != null) {
                C6363f<AbstractC6552d> a = m48936a(fVarArr[i], j);
                arrayList.add(a);
                xVarArr[i] = a;
                zArr2[i] = true;
            }
        }
        this.f20848l = m48939a(arrayList.size());
        arrayList.toArray(this.f20848l);
        this.f20849m = this.f20845i.mo49048a(this.f20848l);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48851a(long j, boolean z) {
        for (C6363f<AbstractC6552d> fVar : this.f20848l) {
            fVar.m49611a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
        this.f20849m.mo48771a(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        return this.f20849m.mo48770c(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        return this.f20849m.mo48768e();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: c */
    public long mo48844c() {
        if (this.f20850n) {
            return C6011c.f17743b;
        }
        this.f20841e.m48854c();
        this.f20850n = true;
        return C6011c.f17743b;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        return this.f20849m.mo48769d();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public long mo48846b(long j) {
        for (C6363f<AbstractC6552d> fVar : this.f20848l) {
            fVar.m49602b(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48852a(long j, C5954ad adVar) {
        C6363f<AbstractC6552d>[] fVarArr;
        for (C6363f<AbstractC6552d> fVar : this.f20848l) {
            if (fVar.f19940a == 2) {
                return fVar.m49612a(j, adVar);
            }
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48767a(C6363f<AbstractC6552d> fVar) {
        this.f20846j.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }

    /* renamed from: a */
    private C6363f<AbstractC6552d> m48936a(AbstractC6687f fVar, long j) {
        int a = this.f20843g.m49633a(fVar.mo48326f());
        return new C6363f<>(this.f20847k.f20959g[a].f20968a, null, null, this.f20838b.mo48940a(this.f20839c, this.f20847k, a, fVar, this.f20844h), this, this.f20842f, j, this.f20840d, this.f20841e);
    }

    /* renamed from: b */
    private static TrackGroupArray m48933b(C6563a aVar) {
        TrackGroup[] trackGroupArr = new TrackGroup[aVar.f20959g.length];
        for (int i = 0; i < aVar.f20959g.length; i++) {
            trackGroupArr[i] = new TrackGroup(aVar.f20959g[i].f20977j);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: a */
    private static C6363f<AbstractC6552d>[] m48939a(int i) {
        return new C6363f[i];
    }

    /* renamed from: a */
    private static byte[] m48935a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i += 2) {
            sb.append((char) bArr[i]);
        }
        String sb2 = sb.toString();
        byte[] decode = Base64.decode(sb2.substring(sb2.indexOf("<KID>") + 5, sb2.indexOf("</KID>")), 0);
        m48934a(decode, 0, 3);
        m48934a(decode, 1, 2);
        m48934a(decode, 4, 5);
        m48934a(decode, 6, 7);
        return decode;
    }

    /* renamed from: a */
    private static void m48934a(byte[] bArr, int i, int i2) {
        byte b = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b;
    }
}
