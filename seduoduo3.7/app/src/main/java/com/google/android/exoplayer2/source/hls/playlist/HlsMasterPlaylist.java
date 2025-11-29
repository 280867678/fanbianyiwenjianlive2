package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class HlsMasterPlaylist extends HlsPlaylist {

    /* renamed from: d */
    public static final HlsMasterPlaylist f17488d = new HlsMasterPlaylist("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* renamed from: e */
    public final List<Uri> f17489e;

    /* renamed from: f */
    public final List<Variant> f17490f;

    /* renamed from: g */
    public final List<Rendition> f17491g;

    /* renamed from: h */
    public final List<Rendition> f17492h;

    /* renamed from: i */
    public final List<Rendition> f17493i;

    /* renamed from: j */
    public final List<Rendition> f17494j;
    @Nullable

    /* renamed from: k */
    public final Format f17495k;
    @Nullable

    /* renamed from: l */
    public final List<Format> f17496l;

    /* renamed from: m */
    public final Map<String, String> f17497m;

    /* renamed from: n */
    public final List<DrmInitData> f17498n;

    /* loaded from: classes.dex */
    public static final class Rendition {
        @Nullable

        /* renamed from: a */
        public final Uri f17499a;

        /* renamed from: b */
        public final Format f17500b;

        /* renamed from: c */
        public final String f17501c;

        /* renamed from: d */
        public final String f17502d;

        public Rendition(@Nullable Uri uri, Format format, String str, String str2) {
            this.f17499a = uri;
            this.f17500b = format;
            this.f17501c = str;
            this.f17502d = str2;
        }
    }

    public HlsMasterPlaylist(String str, List<String> list, List<Variant> list2, List<Rendition> list3, List<Rendition> list4, List<Rendition> list5, List<Rendition> list6, @Nullable Format format, @Nullable List<Format> list7, boolean z, Map<String, String> map, List<DrmInitData> list8) {
        super(str, list, z);
        this.f17489e = Collections.unmodifiableList(m27414a(list2, list3, list4, list5, list6));
        this.f17490f = Collections.unmodifiableList(list2);
        this.f17491g = Collections.unmodifiableList(list3);
        this.f17492h = Collections.unmodifiableList(list4);
        this.f17493i = Collections.unmodifiableList(list5);
        this.f17494j = Collections.unmodifiableList(list6);
        this.f17495k = format;
        this.f17496l = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f17497m = Collections.unmodifiableMap(map);
        this.f17498n = Collections.unmodifiableList(list8);
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* renamed from: a */
    public HlsPlaylist mo27010a(List<StreamKey> list) {
        return new HlsMasterPlaylist(this.f17551a, this.f17552b, m27416a(this.f17490f, 0, list), Collections.emptyList(), m27416a(this.f17492h, 1, list), m27416a(this.f17493i, 2, list), Collections.emptyList(), this.f17495k, this.f17496l, this.f17553c, this.f17497m, this.f17498n);
    }

    /* loaded from: classes.dex */
    public static final class Variant {

        /* renamed from: a */
        public final Uri f17503a;

        /* renamed from: b */
        public final Format f17504b;
        @Nullable

        /* renamed from: c */
        public final String f17505c;
        @Nullable

        /* renamed from: d */
        public final String f17506d;
        @Nullable

        /* renamed from: e */
        public final String f17507e;
        @Nullable

        /* renamed from: f */
        public final String f17508f;

        public Variant(Uri uri, Format format, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.f17503a = uri;
            this.f17504b = format;
            this.f17505c = str;
            this.f17506d = str2;
            this.f17507e = str3;
            this.f17508f = str4;
        }

        /* renamed from: a */
        public static Variant m27413a(Uri uri) {
            return new Variant(uri, new Format.Builder().m30513c("0").m30516b("application/x-mpegURL").m30531a(), null, null, null, null);
        }

        /* renamed from: a */
        public Variant m27412a(Format format) {
            return new Variant(this.f17503a, format, this.f17505c, this.f17506d, this.f17507e, this.f17508f);
        }
    }

    /* renamed from: a */
    public static HlsMasterPlaylist m27417a(String str) {
        return new HlsMasterPlaylist("", Collections.emptyList(), Collections.singletonList(Variant.m27413a(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    /* renamed from: a */
    public static List<Uri> m27414a(List<Variant> list, List<Rendition> list2, List<Rendition> list3, List<Rendition> list4, List<Rendition> list5) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f17503a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m27415a(list2, arrayList);
        m27415a(list3, arrayList);
        m27415a(list4, arrayList);
        m27415a(list5, arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public static void m27415a(List<Rendition> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f17499a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* renamed from: a */
    public static <T> List<T> m27416a(List<T> list, int i, List<StreamKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    StreamKey streamKey = list2.get(i3);
                    if (streamKey.f16482b == i && streamKey.f16483c == i2) {
                        arrayList.add(t);
                        break;
                    }
                    i3++;
                }
            }
        }
        return arrayList;
    }
}
