package e.j.a.a.r0.k0.q;

import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: HlsMasterPlaylist.java */
/* loaded from: classes.dex */
public final class d extends f {
    public static final d j = new d("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap());

    /* renamed from: d  reason: collision with root package name */
    public final List<a> f10210d;

    /* renamed from: e  reason: collision with root package name */
    public final List<a> f10211e;

    /* renamed from: f  reason: collision with root package name */
    public final List<a> f10212f;

    /* renamed from: g  reason: collision with root package name */
    public final Format f10213g;

    /* renamed from: h  reason: collision with root package name */
    public final List<Format> f10214h;

    /* renamed from: i  reason: collision with root package name */
    public final Map<String, String> f10215i;

    /* compiled from: HlsMasterPlaylist.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f10216a;

        /* renamed from: b  reason: collision with root package name */
        public final Format f10217b;

        public a(String str, Format format) {
            this.f10216a = str;
            this.f10217b = format;
        }

        public static a a(String str) {
            return new a(str, Format.a("0", (String) null, "application/x-mpegURL", (String) null, (String) null, -1, 0, (String) null));
        }
    }

    public d(String str, List<String> list, List<a> list2, List<a> list3, List<a> list4, Format format, List<Format> list5, boolean z, Map<String, String> map) {
        super(str, list, z);
        this.f10210d = Collections.unmodifiableList(list2);
        this.f10211e = Collections.unmodifiableList(list3);
        this.f10212f = Collections.unmodifiableList(list4);
        this.f10213g = format;
        this.f10214h = list5 != null ? Collections.unmodifiableList(list5) : null;
        this.f10215i = Collections.unmodifiableMap(map);
    }

    @Override // e.j.a.a.p0.b
    public f a(List<e.j.a.a.p0.d> list) {
        return new d(this.f10232a, this.f10233b, a(this.f10210d, 0, list), a(this.f10211e, 1, list), a(this.f10212f, 2, list), this.f10213g, this.f10214h, this.f10234c, this.f10215i);
    }

    public static d a(String str) {
        List singletonList = Collections.singletonList(a.a(str));
        List emptyList = Collections.emptyList();
        return new d(null, Collections.emptyList(), singletonList, emptyList, emptyList, null, null, false, Collections.emptyMap());
    }

    public static List<a> a(List<a> list, int i2, List<e.j.a.a.p0.d> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            a aVar = list.get(i3);
            int i4 = 0;
            while (true) {
                if (i4 < list2.size()) {
                    e.j.a.a.p0.d dVar = list2.get(i4);
                    if (dVar.f9814c == i2 && dVar.f9815d == i3) {
                        arrayList.add(aVar);
                        break;
                    }
                    i4++;
                }
            }
        }
        return arrayList;
    }
}
