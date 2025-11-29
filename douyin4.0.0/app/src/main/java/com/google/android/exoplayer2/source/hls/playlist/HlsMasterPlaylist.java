package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.b */
/* loaded from: classes.dex */
public final class HlsMasterPlaylist extends HlsPlaylist {

    /* renamed from: a */
    public final List<C2713a> f18521a;

    /* renamed from: b */
    public final List<C2713a> f18522b;

    /* renamed from: c */
    public final List<C2713a> f18523c;

    /* renamed from: d */
    public final Format f18524d;

    /* renamed from: e */
    public final List<Format> f18525e;

    /* compiled from: HlsMasterPlaylist.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.b$a */
    /* loaded from: classes.dex */
    public static final class C2713a {

        /* renamed from: a */
        public final String f18526a;

        /* renamed from: b */
        public final Format f18527b;

        /* renamed from: a */
        public static C2713a m24226a(String str) {
            return new C2713a(str, Format.m26353b("0", MimeTypes.f20434T, null, null, -1, 0, null));
        }

        public C2713a(String str, Format format) {
            this.f18526a = str;
            this.f18527b = format;
        }
    }

    public HlsMasterPlaylist(String str, List<String> list, List<C2713a> list2, List<C2713a> list3, List<C2713a> list4, Format format, List<Format> list5) {
        super(str, list);
        this.f18521a = Collections.unmodifiableList(list2);
        this.f18522b = Collections.unmodifiableList(list3);
        this.f18523c = Collections.unmodifiableList(list4);
        this.f18524d = format;
        this.f18525e = list5 != null ? Collections.unmodifiableList(list5) : null;
    }

    /* renamed from: b */
    public HlsMasterPlaylist mo24045a(List<RenditionKey> list) {
        return new HlsMasterPlaylist(this.f18528r, this.f18529s, m24228a(this.f18521a, 0, list), m24228a(this.f18522b, 1, list), m24228a(this.f18523c, 2, list), this.f18524d, this.f18525e);
    }

    /* renamed from: a */
    public static HlsMasterPlaylist m24229a(String str) {
        List singletonList = Collections.singletonList(C2713a.m24226a(str));
        List emptyList = Collections.emptyList();
        return new HlsMasterPlaylist(null, Collections.emptyList(), singletonList, emptyList, emptyList, null, null);
    }

    /* renamed from: a */
    private static List<C2713a> m24228a(List<C2713a> list, int i, List<RenditionKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            C2713a aVar = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    RenditionKey renditionKey = list2.get(i3);
                    if (renditionKey.f18493d == i && renditionKey.f18494e == i2) {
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
