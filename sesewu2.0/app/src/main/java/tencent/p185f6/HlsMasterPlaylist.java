package tencent.p185f6;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import tencent.p056b5.DrmInitData;
import tencent.p679v4.Format;
import tencent.p773y5.StreamKey;

/* renamed from: tencent.f6.f */
/* loaded from: classes.dex */
public final class HlsMasterPlaylist extends HlsPlaylist {

    /* renamed from: n */
    public static final HlsMasterPlaylist f8822n = new HlsMasterPlaylist("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* renamed from: d */
    public final List<Uri> f8823d;

    /* renamed from: e */
    public final List<C1848b> f8824e;

    /* renamed from: f */
    public final List<C1847a> f8825f;

    /* renamed from: g */
    public final List<C1847a> f8826g;

    /* renamed from: h */
    public final List<C1847a> f8827h;

    /* renamed from: i */
    public final List<C1847a> f8828i;

    /* renamed from: j */
    public final Format f8829j;

    /* renamed from: k */
    public final List<Format> f8830k;

    /* renamed from: l */
    public final Map<String, String> f8831l;

    /* renamed from: m */
    public final List<DrmInitData> f8832m;

    /* compiled from: HlsMasterPlaylist.java */
    /* renamed from: tencent.f6.f$a */
    /* loaded from: classes.dex */
    public static final class C1847a {

        /* renamed from: a */
        public final Uri f8833a;

        /* renamed from: b */
        public final Format f8834b;

        /* renamed from: c */
        public final String f8835c;

        public C1847a(Uri uri, Format y0Var, String str, String str2) {
            this.f8833a = uri;
            this.f8834b = y0Var;
            this.f8835c = str2;
        }
    }

    /* compiled from: HlsMasterPlaylist.java */
    /* renamed from: tencent.f6.f$b */
    /* loaded from: classes.dex */
    public static final class C1848b {

        /* renamed from: a */
        public final Uri f8836a;

        /* renamed from: b */
        public final Format f8837b;

        /* renamed from: c */
        public final String f8838c;

        /* renamed from: d */
        public final String f8839d;

        /* renamed from: e */
        public final String f8840e;

        /* renamed from: f */
        public final String f8841f;

        public C1848b(Uri uri, Format y0Var, String str, String str2, String str3, String str4) {
            this.f8836a = uri;
            this.f8837b = y0Var;
            this.f8838c = str;
            this.f8839d = str2;
            this.f8840e = str3;
            this.f8841f = str4;
        }

        /* renamed from: a */
        public C1848b m8708a(Format y0Var) {
            return new C1848b(this.f8836a, y0Var, this.f8838c, this.f8839d, this.f8840e, this.f8841f);
        }
    }

    public HlsMasterPlaylist(String str, List<String> list, List<C1848b> list2, List<C1847a> list3, List<C1847a> list4, List<C1847a> list5, List<C1847a> list6, Format y0Var, List<Format> list7, boolean z, Map<String, String> map, List<DrmInitData> list8) {
        super(str, list, z);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list2.size(); i++) {
            Uri uri = list2.get(i).f8836a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m8710b(list3, arrayList);
        m8710b(list4, arrayList);
        m8710b(list5, arrayList);
        m8710b(list6, arrayList);
        this.f8823d = Collections.unmodifiableList(arrayList);
        this.f8824e = Collections.unmodifiableList(list2);
        this.f8825f = Collections.unmodifiableList(list3);
        this.f8826g = Collections.unmodifiableList(list4);
        this.f8827h = Collections.unmodifiableList(list5);
        this.f8828i = Collections.unmodifiableList(list6);
        this.f8829j = y0Var;
        this.f8830k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f8831l = Collections.unmodifiableMap(map);
        this.f8832m = Collections.unmodifiableList(list8);
    }

    /* renamed from: b */
    public static void m8710b(List<C1847a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f8833a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* renamed from: c */
    public static <T> List<T> m8709c(List<T> list, int i, List<StreamKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    StreamKey cVar = list2.get(i3);
                    if (cVar.f26273b == i && cVar.f26274c == i2) {
                        arrayList.add(t);
                        break;
                    }
                    i3++;
                }
            }
        }
        return arrayList;
    }

    @Override // tencent.p773y5.FilterableManifest
    /* renamed from: a */
    public HlsPlaylist mo753a(List list) {
        return new HlsMasterPlaylist(this.f8883a, this.f8884b, m8709c(this.f8824e, 0, list), Collections.emptyList(), m8709c(this.f8826g, 1, list), m8709c(this.f8827h, 2, list), Collections.emptyList(), this.f8829j, this.f8830k, this.f8885c, this.f8831l, this.f8832m);
    }
}
