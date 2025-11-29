package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: HlsMasterPlaylist.java */
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: c  reason: collision with root package name */
    public final List<a> f5252c;

    /* renamed from: d  reason: collision with root package name */
    public final List<a> f5253d;
    public final List<a> e;
    public final Format f;
    public final List<Format> g;

    /* compiled from: HlsMasterPlaylist.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f5254a;

        /* renamed from: b  reason: collision with root package name */
        public final Format f5255b;

        public a(String str, Format format) {
            this.f5254a = str;
            this.f5255b = format;
        }

        public static a a(String str) {
            return new a(str, Format.a("0", n.T, null, null, -1, 0, null));
        }
    }

    public b(String str, List<String> list, List<a> list2, List<a> list3, List<a> list4, Format format, List<Format> list5) {
        super(str, list);
        this.f5252c = Collections.unmodifiableList(list2);
        this.f5253d = Collections.unmodifiableList(list3);
        this.e = Collections.unmodifiableList(list4);
        this.f = format;
        this.g = list5 != null ? Collections.unmodifiableList(list5) : null;
    }

    @Override // com.google.android.exoplayer2.offline.f
    /* renamed from: a */
    public c a2(List<RenditionKey> list) {
        return new b(this.f5256a, this.f5257b, a(this.f5252c, 0, list), a(this.f5253d, 1, list), a(this.e, 2, list), this.f, this.g);
    }

    public static b a(String str) {
        List singletonList = Collections.singletonList(a.a(str));
        List emptyList = Collections.emptyList();
        return new b(null, Collections.emptyList(), singletonList, emptyList, emptyList, null, null);
    }

    private static List<a> a(List<a> list, int i, List<RenditionKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            a aVar = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    RenditionKey renditionKey = list2.get(i3);
                    if (renditionKey.o0 == i && renditionKey.p0 == i2) {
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
