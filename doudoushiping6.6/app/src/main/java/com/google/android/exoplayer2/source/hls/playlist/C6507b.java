package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.C6828n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.b */
/* loaded from: classes4.dex */
public final class C6507b extends AbstractC6512d {

    /* renamed from: a */
    public final List<C6508a> f20612a;

    /* renamed from: b */
    public final List<C6508a> f20613b;

    /* renamed from: c */
    public final List<C6508a> f20614c;

    /* renamed from: d */
    public final Format f20615d;

    /* renamed from: e */
    public final List<Format> f20616e;

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.b$a */
    /* loaded from: classes4.dex */
    public static final class C6508a {

        /* renamed from: a */
        public final String f20617a;

        /* renamed from: b */
        public final Format f20618b;

        /* renamed from: a */
        public static C6508a m49072a(String str) {
            return new C6508a(str, Format.m51118b("0", C6828n.f22553T, null, null, -1, 0, null));
        }

        public C6508a(String str, Format format) {
            this.f20617a = str;
            this.f20618b = format;
        }
    }

    public C6507b(String str, List<String> list, List<C6508a> list2, List<C6508a> list3, List<C6508a> list4, Format format, List<Format> list5) {
        super(str, list);
        this.f20612a = Collections.unmodifiableList(list2);
        this.f20613b = Collections.unmodifiableList(list3);
        this.f20614c = Collections.unmodifiableList(list4);
        this.f20615d = format;
        this.f20616e = list5 != null ? Collections.unmodifiableList(list5) : null;
    }

    /* renamed from: b */
    public C6507b mo48885a(List<C6515f> list) {
        return new C6507b(this.f20646r, this.f20647s, m49074a(this.f20612a, 0, list), m49074a(this.f20613b, 1, list), m49074a(this.f20614c, 2, list), this.f20615d, this.f20616e);
    }

    /* renamed from: a */
    public static C6507b m49075a(String str) {
        List singletonList = Collections.singletonList(C6508a.m49072a(str));
        List emptyList = Collections.emptyList();
        return new C6507b(null, Collections.emptyList(), singletonList, emptyList, emptyList, null, null);
    }

    /* renamed from: a */
    private static List<C6508a> m49074a(List<C6508a> list, int i, List<C6515f> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            C6508a aVar = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    C6515f fVar = list2.get(i3);
                    if (fVar.f20714d == i && fVar.f20715e == i2) {
                        arrayList.add(aVar);
                        break;
                    }
                    i3++;
                }
            }
        }
        return arrayList;
    }
}
