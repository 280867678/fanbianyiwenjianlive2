package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class HlsMediaPlaylist extends HlsPlaylist {

    /* renamed from: d */
    public final int f17509d;

    /* renamed from: e */
    public final long f17510e;

    /* renamed from: f */
    public final boolean f17511f;

    /* renamed from: g */
    public final boolean f17512g;

    /* renamed from: h */
    public final long f17513h;

    /* renamed from: i */
    public final boolean f17514i;

    /* renamed from: j */
    public final int f17515j;

    /* renamed from: k */
    public final long f17516k;

    /* renamed from: l */
    public final int f17517l;

    /* renamed from: m */
    public final long f17518m;

    /* renamed from: n */
    public final long f17519n;

    /* renamed from: o */
    public final boolean f17520o;

    /* renamed from: p */
    public final boolean f17521p;
    @Nullable

    /* renamed from: q */
    public final DrmInitData f17522q;

    /* renamed from: r */
    public final List<Segment> f17523r;

    /* renamed from: s */
    public final List<Part> f17524s;

    /* renamed from: t */
    public final Map<Uri, RenditionReport> f17525t;

    /* renamed from: u */
    public final long f17526u;

    /* renamed from: v */
    public final ServerControl f17527v;

    /* loaded from: classes.dex */
    public static final class Part extends SegmentBase {

        /* renamed from: l */
        public final boolean f17528l;

        /* renamed from: m */
        public final boolean f17529m;

        public Part(String str, @Nullable Segment segment, long j, int i, long j2, @Nullable DrmInitData drmInitData, @Nullable String str2, @Nullable String str3, long j3, long j4, boolean z, boolean z2, boolean z3) {
            super(str, segment, j, i, j2, drmInitData, str2, str3, j3, j4, z);
            this.f17528l = z2;
            this.f17529m = z3;
        }

        /* renamed from: a */
        public Part m27407a(long j, int i) {
            return new Part(this.f17535a, this.f17536b, this.f17537c, i, j, this.f17540f, this.f17541g, this.f17542h, this.f17543i, this.f17544j, this.f17545k, this.f17528l, this.f17529m);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PlaylistType {
    }

    /* loaded from: classes.dex */
    public static final class RenditionReport {

        /* renamed from: a */
        public final Uri f17530a;

        /* renamed from: b */
        public final long f17531b;

        /* renamed from: c */
        public final int f17532c;

        public RenditionReport(Uri uri, long j, int i) {
            this.f17530a = uri;
            this.f17531b = j;
            this.f17532c = i;
        }
    }

    /* loaded from: classes.dex */
    public static class SegmentBase implements Comparable<Long> {

        /* renamed from: a */
        public final String f17535a;
        @Nullable

        /* renamed from: b */
        public final Segment f17536b;

        /* renamed from: c */
        public final long f17537c;

        /* renamed from: d */
        public final int f17538d;

        /* renamed from: e */
        public final long f17539e;
        @Nullable

        /* renamed from: f */
        public final DrmInitData f17540f;
        @Nullable

        /* renamed from: g */
        public final String f17541g;
        @Nullable

        /* renamed from: h */
        public final String f17542h;

        /* renamed from: i */
        public final long f17543i;

        /* renamed from: j */
        public final long f17544j;

        /* renamed from: k */
        public final boolean f17545k;

        /* renamed from: a */
        public int compareTo(Long l) {
            if (this.f17539e > l.longValue()) {
                return 1;
            }
            return this.f17539e < l.longValue() ? -1 : 0;
        }

        public SegmentBase(String str, @Nullable Segment segment, long j, int i, long j2, @Nullable DrmInitData drmInitData, @Nullable String str2, @Nullable String str3, long j3, long j4, boolean z) {
            this.f17535a = str;
            this.f17536b = segment;
            this.f17537c = j;
            this.f17538d = i;
            this.f17539e = j2;
            this.f17540f = drmInitData;
            this.f17541g = str2;
            this.f17542h = str3;
            this.f17543i = j3;
            this.f17544j = j4;
            this.f17545k = z;
        }
    }

    /* loaded from: classes.dex */
    public static final class ServerControl {

        /* renamed from: a */
        public final long f17546a;

        /* renamed from: b */
        public final boolean f17547b;

        /* renamed from: c */
        public final long f17548c;

        /* renamed from: d */
        public final long f17549d;

        /* renamed from: e */
        public final boolean f17550e;

        public ServerControl(long j, boolean z, long j2, long j3, boolean z2) {
            this.f17546a = j;
            this.f17547b = z;
            this.f17548c = j2;
            this.f17549d = j3;
            this.f17550e = z2;
        }
    }

    public HlsMediaPlaylist(int i, String str, List<String> list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, @Nullable DrmInitData drmInitData, List<Segment> list2, List<Part> list3, ServerControl serverControl, Map<Uri, RenditionReport> map) {
        super(str, list, z3);
        this.f17509d = i;
        this.f17513h = j2;
        this.f17512g = z;
        this.f17514i = z2;
        this.f17515j = i2;
        this.f17516k = j3;
        this.f17517l = i3;
        this.f17518m = j4;
        this.f17519n = j5;
        this.f17520o = z4;
        this.f17521p = z5;
        this.f17522q = drmInitData;
        this.f17523r = ImmutableList.m18421a((Collection) list2);
        this.f17524s = ImmutableList.m18421a((Collection) list3);
        this.f17525t = ImmutableMap.m18400a(map);
        if (!list3.isEmpty()) {
            Part part = (Part) Iterables.m18298b(list3);
            this.f17526u = part.f17539e + part.f17537c;
        } else if (!list2.isEmpty()) {
            Segment segment = (Segment) Iterables.m18298b(list2);
            this.f17526u = segment.f17539e + segment.f17537c;
        } else {
            this.f17526u = 0L;
        }
        long j6 = -9223372036854775807L;
        if (j != -9223372036854775807L) {
            if (j >= 0) {
                j6 = Math.min(this.f17526u, j);
            } else {
                j6 = Math.max(0L, this.f17526u + j);
            }
        }
        this.f17510e = j6;
        this.f17511f = j >= 0;
        this.f17527v = serverControl;
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* renamed from: a */
    public HlsPlaylist mo27010a(List<StreamKey> list) {
        return this;
    }

    /* renamed from: b */
    public long m27408b() {
        return this.f17513h + this.f17526u;
    }

    /* loaded from: classes.dex */
    public static final class Segment extends SegmentBase {

        /* renamed from: l */
        public final String f17533l;

        /* renamed from: m */
        public final List<Part> f17534m;

        public Segment(String str, long j, long j2, @Nullable String str2, @Nullable String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, ImmutableList.m18412o());
        }

        /* renamed from: a */
        public Segment m27406a(long j, int i) {
            ArrayList arrayList = new ArrayList();
            long j2 = j;
            for (int i2 = 0; i2 < this.f17534m.size(); i2++) {
                Part part = this.f17534m.get(i2);
                arrayList.add(part.m27407a(j2, i));
                j2 += part.f17537c;
            }
            return new Segment(this.f17535a, this.f17536b, this.f17533l, this.f17537c, i, j, this.f17540f, this.f17541g, this.f17542h, this.f17543i, this.f17544j, this.f17545k, arrayList);
        }

        public Segment(String str, @Nullable Segment segment, String str2, long j, int i, long j2, @Nullable DrmInitData drmInitData, @Nullable String str3, @Nullable String str4, long j3, long j4, boolean z, List<Part> list) {
            super(str, segment, j, i, j2, drmInitData, str3, str4, j3, j4, z);
            this.f17533l = str2;
            this.f17534m = ImmutableList.m18421a((Collection) list);
        }
    }

    /* renamed from: a */
    public boolean m27409a(@Nullable HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist == null) {
            return true;
        }
        long j = this.f17516k;
        long j2 = hlsMediaPlaylist.f17516k;
        if (j > j2) {
            return true;
        }
        if (j < j2) {
            return false;
        }
        int size = this.f17523r.size() - hlsMediaPlaylist.f17523r.size();
        if (size != 0) {
            return size > 0;
        }
        int size2 = this.f17524s.size();
        int size3 = hlsMediaPlaylist.f17524s.size();
        if (size2 <= size3) {
            return size2 == size3 && this.f17520o && !hlsMediaPlaylist.f17520o;
        }
        return true;
    }

    /* renamed from: a */
    public HlsMediaPlaylist m27410a(long j, int i) {
        return new HlsMediaPlaylist(this.f17509d, this.f17551a, this.f17552b, this.f17510e, this.f17512g, j, true, i, this.f17516k, this.f17517l, this.f17518m, this.f17519n, this.f17553c, this.f17520o, this.f17521p, this.f17522q, this.f17523r, this.f17524s, this.f17527v, this.f17525t);
    }

    /* renamed from: a */
    public HlsMediaPlaylist m27411a() {
        if (this.f17520o) {
            return this;
        }
        return new HlsMediaPlaylist(this.f17509d, this.f17551a, this.f17552b, this.f17510e, this.f17512g, this.f17513h, this.f17514i, this.f17515j, this.f17516k, this.f17517l, this.f17518m, this.f17519n, this.f17553c, true, this.f17521p, this.f17522q, this.f17523r, this.f17524s, this.f17527v, this.f17525t);
    }
}
