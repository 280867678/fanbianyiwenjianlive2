package p067e.p170j.p171a.p172a.p196r0.p201k0.p202q;

import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p194p0.StreamKey;

/* renamed from: e.j.a.a.r0.k0.q.d */
/* loaded from: classes.dex */
public final class HlsMasterPlaylist extends HlsPlaylist {

    /* renamed from: j */
    public static final HlsMasterPlaylist f15451j = new HlsMasterPlaylist("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap());

    /* renamed from: d */
    public final List<C4549a> f15452d;

    /* renamed from: e */
    public final List<C4549a> f15453e;

    /* renamed from: f */
    public final List<C4549a> f15454f;

    /* renamed from: g */
    public final Format f15455g;

    /* renamed from: h */
    public final List<Format> f15456h;

    /* renamed from: i */
    public final Map<String, String> f15457i;

    /* compiled from: HlsMasterPlaylist.java */
    /* renamed from: e.j.a.a.r0.k0.q.d$a */
    /* loaded from: classes.dex */
    public static final class C4549a {

        /* renamed from: a */
        public final String f15458a;

        /* renamed from: b */
        public final Format f15459b;

        public C4549a(String str, Format format) {
            this.f15458a = str;
            this.f15459b = format;
        }

        /* renamed from: a */
        public static C4549a m7181a(String str) {
            return new C4549a(str, Format.m19253a("0", (String) null, "application/x-mpegURL", (String) null, (String) null, -1, 0, (String) null));
        }
    }

    public HlsMasterPlaylist(String str, List<String> list, List<C4549a> list2, List<C4549a> list3, List<C4549a> list4, Format format, List<Format> list5, boolean z, Map<String, String> map) {
        super(str, list, z);
        this.f15452d = Collections.unmodifiableList(list2);
        this.f15453e = Collections.unmodifiableList(list3);
        this.f15454f = Collections.unmodifiableList(list4);
        this.f15455g = format;
        this.f15456h = list5 != null ? Collections.unmodifiableList(list5) : null;
        this.f15457i = Collections.unmodifiableMap(map);
    }

    @Override // p067e.p170j.p171a.p172a.p194p0.FilterableManifest
    /* renamed from: a */
    public HlsPlaylist mo7130a(List<StreamKey> list) {
        return new HlsMasterPlaylist(this.f15484a, this.f15485b, m7182a(this.f15452d, 0, list), m7182a(this.f15453e, 1, list), m7182a(this.f15454f, 2, list), this.f15455g, this.f15456h, this.f15486c, this.f15457i);
    }

    /* renamed from: a */
    public static HlsMasterPlaylist m7183a(String str) {
        List singletonList = Collections.singletonList(C4549a.m7181a(str));
        List emptyList = Collections.emptyList();
        return new HlsMasterPlaylist(null, Collections.emptyList(), singletonList, emptyList, emptyList, null, null, false, Collections.emptyMap());
    }

    /* renamed from: a */
    public static List<C4549a> m7182a(List<C4549a> list, int i, List<StreamKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4549a aVar = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    StreamKey dVar = list2.get(i3);
                    if (dVar.f14845c == i && dVar.f14846d == i2) {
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
