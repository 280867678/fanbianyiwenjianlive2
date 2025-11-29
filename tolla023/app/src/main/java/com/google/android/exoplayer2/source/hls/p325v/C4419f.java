package com.google.android.exoplayer2.source.hls.p325v;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p152l2.C2221c;

/* renamed from: com.google.android.exoplayer2.source.hls.v.f */
/* loaded from: classes.dex */
public final class C4419f extends AbstractC4429h {

    /* renamed from: d */
    public static final C4419f f16554d = new C4419f("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* renamed from: e */
    public final List<Uri> f16555e;

    /* renamed from: f */
    public final List<C4421b> f16556f;

    /* renamed from: g */
    public final List<C4420a> f16557g;

    /* renamed from: h */
    public final List<C4420a> f16558h;

    /* renamed from: i */
    public final List<C4420a> f16559i;

    /* renamed from: j */
    public final List<C4420a> f16560j;

    /* renamed from: k */
    public final C2545v0 f16561k;

    /* renamed from: l */
    public final List<C2545v0> f16562l;

    /* renamed from: m */
    public final Map<String, String> f16563m;

    /* renamed from: n */
    public final List<C1860t> f16564n;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.f$a */
    /* loaded from: classes.dex */
    public static final class C4420a {

        /* renamed from: a */
        public final Uri f16565a;

        /* renamed from: b */
        public final C2545v0 f16566b;

        /* renamed from: c */
        public final String f16567c;

        /* renamed from: d */
        public final String f16568d;

        public C4420a(Uri uri, C2545v0 c2545v0, String str, String str2) {
            this.f16565a = uri;
            this.f16566b = c2545v0;
            this.f16567c = str;
            this.f16568d = str2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.f$b */
    /* loaded from: classes.dex */
    public static final class C4421b {

        /* renamed from: a */
        public final Uri f16569a;

        /* renamed from: b */
        public final C2545v0 f16570b;

        /* renamed from: c */
        public final String f16571c;

        /* renamed from: d */
        public final String f16572d;

        /* renamed from: e */
        public final String f16573e;

        /* renamed from: f */
        public final String f16574f;

        public C4421b(Uri uri, C2545v0 c2545v0, String str, String str2, String str3, String str4) {
            this.f16569a = uri;
            this.f16570b = c2545v0;
            this.f16571c = str;
            this.f16572d = str2;
            this.f16573e = str3;
            this.f16574f = str4;
        }

        /* renamed from: b */
        public static C4421b m12715b(Uri uri) {
            return new C4421b(uri, new C2545v0.C2547b().m18031S("0").m18039K("application/x-mpegURL").m18045E(), null, null, null, null);
        }

        /* renamed from: a */
        public C4421b m12716a(C2545v0 c2545v0) {
            return new C4421b(this.f16569a, c2545v0, this.f16571c, this.f16572d, this.f16573e, this.f16574f);
        }
    }

    public C4419f(String str, List<String> list, List<C4421b> list2, List<C4420a> list3, List<C4420a> list4, List<C4420a> list5, List<C4420a> list6, C2545v0 c2545v0, List<C2545v0> list7, boolean z, Map<String, String> map, List<C1860t> list8) {
        super(str, list, z);
        this.f16555e = Collections.unmodifiableList(m12717f(list2, list3, list4, list5, list6));
        this.f16556f = Collections.unmodifiableList(list2);
        this.f16557g = Collections.unmodifiableList(list3);
        this.f16558h = Collections.unmodifiableList(list4);
        this.f16559i = Collections.unmodifiableList(list5);
        this.f16560j = Collections.unmodifiableList(list6);
        this.f16561k = c2545v0;
        this.f16562l = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f16563m = Collections.unmodifiableMap(map);
        this.f16564n = Collections.unmodifiableList(list8);
    }

    /* renamed from: b */
    private static void m12721b(List<C4420a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f16565a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* renamed from: d */
    private static <T> List<T> m12719d(List<T> list, int i, List<C2221c> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    C2221c c2221c = list2.get(i3);
                    if (c2221c.f9413b == i && c2221c.f9414c == i2) {
                        arrayList.add(t);
                        break;
                    }
                    i3++;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static C4419f m12718e(String str) {
        return new C4419f("", Collections.emptyList(), Collections.singletonList(C4421b.m12715b(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    /* renamed from: f */
    private static List<Uri> m12717f(List<C4421b> list, List<C4420a> list2, List<C4420a> list3, List<C4420a> list4, List<C4420a> list5) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f16569a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m12721b(list2, arrayList);
        m12721b(list3, arrayList);
        m12721b(list4, arrayList);
        m12721b(list5, arrayList);
        return arrayList;
    }

    @Override // p063c.p120j.p121a.p122a.p152l2.AbstractC2219a
    /* renamed from: c */
    public C4419f mo12615a(List<C2221c> list) {
        return new C4419f(this.f16615a, this.f16616b, m12719d(this.f16556f, 0, list), Collections.emptyList(), m12719d(this.f16558h, 1, list), m12719d(this.f16559i, 2, list), Collections.emptyList(), this.f16561k, this.f16562l, this.f16617c, this.f16563m, this.f16564n);
    }
}
