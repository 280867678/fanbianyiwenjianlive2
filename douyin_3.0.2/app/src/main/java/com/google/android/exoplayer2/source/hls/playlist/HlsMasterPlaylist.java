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
    public final List<C2351a> f16495a;

    /* renamed from: b */
    public final List<C2351a> f16496b;

    /* renamed from: c */
    public final List<C2351a> f16497c;

    /* renamed from: d */
    public final Format f16498d;

    /* renamed from: e */
    public final List<Format> f16499e;

    /* compiled from: HlsMasterPlaylist.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.b$a */
    /* loaded from: classes.dex */
    public static final class C2351a {

        /* renamed from: a */
        public final String f16500a;

        /* renamed from: b */
        public final Format f16501b;

        /* renamed from: a */
        public static C2351a m21641a(String str) {
            return new C2351a(str, Format.m23768b("0", MimeTypes.f18408T, null, null, -1, 0, null));
        }

        public C2351a(String str, Format format) {
            this.f16500a = str;
            this.f16501b = format;
        }
    }

    public HlsMasterPlaylist(String str, List<String> list, List<C2351a> list2, List<C2351a> list3, List<C2351a> list4, Format format, List<Format> list5) {
        super(str, list);
        this.f16495a = Collections.unmodifiableList(list2);
        this.f16496b = Collections.unmodifiableList(list3);
        this.f16497c = Collections.unmodifiableList(list4);
        this.f16498d = format;
        this.f16499e = list5 != null ? Collections.unmodifiableList(list5) : null;
    }

    /* renamed from: b */
    public HlsMasterPlaylist mo21460a(List<RenditionKey> list) {
        return new HlsMasterPlaylist(this.f16502r, this.f16503s, m21643a(this.f16495a, 0, list), m21643a(this.f16496b, 1, list), m21643a(this.f16497c, 2, list), this.f16498d, this.f16499e);
    }

    /* renamed from: a */
    public static HlsMasterPlaylist m21644a(String str) {
        List singletonList = Collections.singletonList(C2351a.m21641a(str));
        List emptyList = Collections.emptyList();
        return new HlsMasterPlaylist(null, Collections.emptyList(), singletonList, emptyList, emptyList, null, null);
    }

    /* renamed from: a */
    private static List<C2351a> m21643a(List<C2351a> list, int i, List<RenditionKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            C2351a aVar = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    RenditionKey renditionKey = list2.get(i3);
                    if (renditionKey.f16467d == i && renditionKey.f16468e == i2) {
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
