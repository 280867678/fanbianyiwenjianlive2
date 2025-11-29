package com.google.android.exoplayer2.source.hls;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.AbstractC6466g;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.source.AbstractC6589y;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.C6496m;
import com.google.android.exoplayer2.source.hls.playlist.C6507b;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.j */
/* loaded from: classes4.dex */
public final class C6491j implements C6496m.AbstractC6499a, HlsPlaylistTracker.AbstractC6503a, AbstractC6539r {

    /* renamed from: a */
    private final AbstractC6488g f20489a;

    /* renamed from: b */
    private final HlsPlaylistTracker f20490b;

    /* renamed from: c */
    private final AbstractC6487f f20491c;

    /* renamed from: d */
    private final int f20492d;

    /* renamed from: e */
    private final AbstractC6568t.C6569a f20493e;

    /* renamed from: f */
    private final AbstractC6750b f20494f;

    /* renamed from: i */
    private final AbstractC6466g f20497i;

    /* renamed from: j */
    private final boolean f20498j;
    @AbstractC0209ag

    /* renamed from: k */
    private AbstractC6539r.AbstractC6540a f20499k;

    /* renamed from: l */
    private int f20500l;

    /* renamed from: m */
    private TrackGroupArray f20501m;

    /* renamed from: p */
    private AbstractC6589y f20504p;

    /* renamed from: q */
    private boolean f20505q;

    /* renamed from: g */
    private final IdentityHashMap<AbstractC6588x, Integer> f20495g = new IdentityHashMap<>();

    /* renamed from: h */
    private final C6501o f20496h = new C6501o();

    /* renamed from: n */
    private C6496m[] f20502n = new C6496m[0];

    /* renamed from: o */
    private C6496m[] f20503o = new C6496m[0];

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48852a(long j, C5954ad adVar) {
        return j;
    }

    public C6491j(AbstractC6488g gVar, HlsPlaylistTracker hlsPlaylistTracker, AbstractC6487f fVar, int i, AbstractC6568t.C6569a aVar, AbstractC6750b bVar, AbstractC6466g gVar2, boolean z) {
        this.f20489a = gVar;
        this.f20490b = hlsPlaylistTracker;
        this.f20491c = fVar;
        this.f20492d = i;
        this.f20493e = aVar;
        this.f20494f = bVar;
        this.f20497i = gVar2;
        this.f20498j = z;
        this.f20504p = gVar2.mo49048a(new AbstractC6589y[0]);
        aVar.m48876a();
    }

    /* renamed from: f */
    public void m49188f() {
        this.f20490b.mo49108b(this);
        for (C6496m mVar : this.f20502n) {
            mVar.m49147h();
        }
        this.f20499k = null;
        this.f20493e.m48859b();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48850a(AbstractC6539r.AbstractC6540a aVar, long j) {
        this.f20499k = aVar;
        this.f20490b.mo49122a(this);
        m49189d(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: w_ */
    public void mo48843w_() throws IOException {
        for (C6496m mVar : this.f20502n) {
            mVar.m49151c();
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public TrackGroupArray mo48847b() {
        return this.f20501m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ea, code lost:
        if (r11 != r8[0]) goto L60;
     */
    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo48848a(com.google.android.exoplayer2.trackselection.AbstractC6687f[] r21, boolean[] r22, com.google.android.exoplayer2.source.AbstractC6588x[] r23, boolean[] r24, long r25) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.C6491j.mo48848a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48851a(long j, boolean z) {
        for (C6496m mVar : this.f20503o) {
            mVar.m49171a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
        this.f20504p.mo48771a(j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        if (this.f20501m != null) {
            return this.f20504p.mo48770c(j);
        }
        for (C6496m mVar : this.f20502n) {
            mVar.m49157b();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        return this.f20504p.mo48768e();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: c */
    public long mo48844c() {
        if (this.f20505q) {
            return C6011c.f17743b;
        }
        this.f20493e.m48854c();
        this.f20505q = true;
        return C6011c.f17743b;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        return this.f20504p.mo48769d();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public long mo48846b(long j) {
        C6496m[] mVarArr = this.f20503o;
        if (mVarArr.length > 0) {
            boolean b = mVarArr[0].m49153b(j, false);
            int i = 1;
            while (true) {
                C6496m[] mVarArr2 = this.f20503o;
                if (i >= mVarArr2.length) {
                    break;
                }
                mVarArr2[i].m49153b(j, b);
                i++;
            }
            if (b) {
                this.f20496h.m49136a();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.hls.C6496m.AbstractC6499a
    /* renamed from: g */
    public void mo49137g() {
        int i = this.f20500l - 1;
        this.f20500l = i;
        if (i <= 0) {
            int i2 = 0;
            for (C6496m mVar : this.f20502n) {
                i2 += mVar.m49148f().f19904b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i2];
            C6496m[] mVarArr = this.f20502n;
            int length = mVarArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                C6496m mVar2 = mVarArr[i3];
                int i5 = mVar2.m49148f().f19904b;
                int i6 = i4;
                for (int i7 = 0; i7 < i5; i7++) {
                    i6++;
                    trackGroupArr[i6] = mVar2.m49148f().m49634a(i7);
                }
                i3++;
                i4 = i6;
            }
            this.f20501m = new TrackGroupArray(trackGroupArr);
            this.f20499k.mo48849a((AbstractC6539r) this);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.C6496m.AbstractC6499a
    /* renamed from: a */
    public void mo49138a(C6507b.C6508a aVar) {
        this.f20490b.mo49098d(aVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48767a(C6496m mVar) {
        this.f20499k.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC6503a
    /* renamed from: h */
    public void mo49126h() {
        this.f20499k.mo48767a((AbstractC6539r.AbstractC6540a) this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC6503a
    /* renamed from: a */
    public boolean mo49127a(C6507b.C6508a aVar, boolean z) {
        boolean z2 = true;
        for (C6496m mVar : this.f20502n) {
            z2 &= mVar.m49161a(aVar, z);
        }
        this.f20499k.mo48767a((AbstractC6539r.AbstractC6540a) this);
        return z2;
    }

    /* renamed from: d */
    private void m49189d(long j) {
        C6507b b = this.f20490b.mo49109b();
        List<C6507b.C6508a> list = b.f20613b;
        List<C6507b.C6508a> list2 = b.f20614c;
        int size = list.size() + 1 + list2.size();
        this.f20502n = new C6496m[size];
        this.f20500l = size;
        m49190a(b, j);
        char c = 0;
        int i = 0;
        int i2 = 1;
        while (i < list.size()) {
            C6507b.C6508a aVar = list.get(i);
            C6507b.C6508a[] aVarArr = new C6507b.C6508a[1];
            aVarArr[c] = aVar;
            C6496m a = m49194a(1, aVarArr, (Format) null, Collections.emptyList(), j);
            i2++;
            this.f20502n[i2] = a;
            Format format = aVar.f20618b;
            if (!this.f20498j || format.f17196e == null) {
                a.m49157b();
            } else {
                a.m49168a(new TrackGroupArray(new TrackGroup(aVar.f20618b)), 0, TrackGroupArray.f19903a);
            }
            i++;
            c = 0;
        }
        for (int i3 = 0; i3 < list2.size(); i3++) {
            C6507b.C6508a aVar2 = list2.get(i3);
            C6496m a2 = m49194a(3, new C6507b.C6508a[]{aVar2}, (Format) null, Collections.emptyList(), j);
            i2++;
            this.f20502n[i2] = a2;
            a2.m49168a(new TrackGroupArray(new TrackGroup(aVar2.f20618b)), 0, TrackGroupArray.f19903a);
        }
        this.f20503o = this.f20502n;
    }

    /* renamed from: a */
    private void m49190a(C6507b bVar, long j) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(bVar.f20612a);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < arrayList2.size(); i++) {
            C6507b.C6508a aVar = (C6507b.C6508a) arrayList2.get(i);
            Format format = aVar.f20618b;
            if (format.f17205n > 0 || C6812ad.m47776a(format.f17196e, 2) != null) {
                arrayList3.add(aVar);
            } else if (C6812ad.m47776a(format.f17196e, 1) != null) {
                arrayList4.add(aVar);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList = arrayList3;
        } else {
            if (arrayList4.size() < arrayList2.size()) {
                arrayList2.removeAll(arrayList4);
            }
            arrayList = arrayList2;
        }
        C6808a.m47824a(!arrayList.isEmpty());
        C6507b.C6508a[] aVarArr = (C6507b.C6508a[]) arrayList.toArray(new C6507b.C6508a[0]);
        String str = aVarArr[0].f20618b.f17196e;
        C6496m a = m49194a(0, aVarArr, bVar.f20615d, bVar.f20616e, j);
        this.f20502n[0] = a;
        if (!this.f20498j || str == null) {
            a.m49160a(true);
            a.m49157b();
            return;
        }
        boolean z = C6812ad.m47776a(str, 2) != null;
        boolean z2 = C6812ad.m47776a(str, 1) != null;
        ArrayList arrayList5 = new ArrayList();
        if (z) {
            Format[] formatArr = new Format[arrayList.size()];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                formatArr[i2] = m49193a(aVarArr[i2].f20618b);
            }
            arrayList5.add(new TrackGroup(formatArr));
            if (z2 && (bVar.f20615d != null || bVar.f20613b.isEmpty())) {
                arrayList5.add(new TrackGroup(m49192a(aVarArr[0].f20618b, bVar.f20615d, -1)));
            }
            List<Format> list = bVar.f20616e;
            if (list != null) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    arrayList5.add(new TrackGroup(list.get(i3)));
                }
            }
        } else if (z2) {
            Format[] formatArr2 = new Format[arrayList.size()];
            for (int i4 = 0; i4 < formatArr2.length; i4++) {
                Format format2 = aVarArr[i4].f20618b;
                formatArr2[i4] = m49192a(format2, bVar.f20615d, format2.f17195d);
            }
            arrayList5.add(new TrackGroup(formatArr2));
        } else {
            throw new IllegalArgumentException("Unexpected codecs attribute: " + str);
        }
        TrackGroup trackGroup = new TrackGroup(Format.m51125a("ID3", C6828n.f22555V, (String) null, -1, (DrmInitData) null));
        arrayList5.add(trackGroup);
        a.m49168a(new TrackGroupArray((TrackGroup[]) arrayList5.toArray(new TrackGroup[0])), 0, new TrackGroupArray(trackGroup));
    }

    /* renamed from: a */
    private C6496m m49194a(int i, C6507b.C6508a[] aVarArr, Format format, List<Format> list, long j) {
        return new C6496m(i, this, new C6483e(this.f20489a, this.f20490b, aVarArr, this.f20491c, this.f20496h, list), this.f20494f, j, format, this.f20492d, this.f20493e);
    }

    /* renamed from: a */
    private static Format m49193a(Format format) {
        String a = C6812ad.m47776a(format.f17196e, 2);
        return Format.m51134a(format.f17194c, C6828n.m47649g(a), a, format.f17195d, -1, format.f17204m, format.f17205n, format.f17206o, (List<byte[]>) null, (DrmInitData) null);
    }

    /* renamed from: a */
    private static Format m49192a(Format format, Format format2, int i) {
        String str;
        int i2;
        int i3;
        String str2;
        if (format2 != null) {
            String str3 = format2.f17196e;
            int i4 = format2.f17212u;
            int i5 = format2.f17217z;
            str = format2.f17191A;
            str2 = str3;
            i3 = i4;
            i2 = i5;
        } else {
            str2 = C6812ad.m47776a(format.f17196e, 1);
            str = null;
            i3 = -1;
            i2 = 0;
        }
        return Format.m51130a(format.f17194c, C6828n.m47649g(str2), str2, i, -1, i3, -1, null, null, i2, str);
    }
}
