package com.google.android.exoplayer2.source.hls.p321v;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p150l2.C2179c;

/* renamed from: com.google.android.exoplayer2.source.hls.v.f */
/* loaded from: classes.dex */
public final class C4324f extends AbstractC4334h {

    /* renamed from: d */
    public static final C4324f f16368d = new C4324f("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* renamed from: e */
    public final List<Uri> f16369e;

    /* renamed from: f */
    public final List<C4326b> f16370f;

    /* renamed from: g */
    public final List<C4325a> f16371g;

    /* renamed from: h */
    public final List<C4325a> f16372h;

    /* renamed from: i */
    public final List<C4325a> f16373i;

    /* renamed from: j */
    public final List<C4325a> f16374j;

    /* renamed from: k */
    public final C2503v0 f16375k;

    /* renamed from: l */
    public final List<C2503v0> f16376l;

    /* renamed from: m */
    public final Map<String, String> f16377m;

    /* renamed from: n */
    public final List<C1818t> f16378n;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.f$a */
    /* loaded from: classes.dex */
    public static final class C4325a {

        /* renamed from: a */
        public final Uri f16379a;

        /* renamed from: b */
        public final C2503v0 f16380b;

        /* renamed from: c */
        public final String f16381c;

        /* renamed from: d */
        public final String f16382d;

        public C4325a(Uri uri, C2503v0 c2503v0, String str, String str2) {
            this.f16379a = uri;
            this.f16380b = c2503v0;
            this.f16381c = str;
            this.f16382d = str2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.f$b */
    /* loaded from: classes.dex */
    public static final class C4326b {

        /* renamed from: a */
        public final Uri f16383a;

        /* renamed from: b */
        public final C2503v0 f16384b;

        /* renamed from: c */
        public final String f16385c;

        /* renamed from: d */
        public final String f16386d;

        /* renamed from: e */
        public final String f16387e;

        /* renamed from: f */
        public final String f16388f;

        public C4326b(Uri uri, C2503v0 c2503v0, String str, String str2, String str3, String str4) {
            this.f16383a = uri;
            this.f16384b = c2503v0;
            this.f16385c = str;
            this.f16386d = str2;
            this.f16387e = str3;
            this.f16388f = str4;
        }

        /* renamed from: b */
        public static C4326b m18820b(Uri uri) {
            return new C4326b(uri, new C2503v0.C2505b().mo9064S("0").mo9056K("application/x-mpegURL").mo9050E(), null, null, null, null);
        }

        /* renamed from: a */
        public C4326b mo15297a(C2503v0 c2503v0) {
            return new C4326b(this.f16383a, c2503v0, this.f16385c, this.f16386d, this.f16387e, this.f16388f);
        }
    }

    public C4324f(String str, List<String> list, List<C4326b> list2, List<C4325a> list3, List<C4325a> list4, List<C4325a> list5, List<C4325a> list6, C2503v0 c2503v0, List<C2503v0> list7, boolean z, Map<String, String> map, List<C1818t> list8) {
        super(str, list, z);
        this.f16369e = Collections.unmodifiableList(m18817f(list2, list3, list4, list5, list6));
        this.f16370f = Collections.unmodifiableList(list2);
        this.f16371g = Collections.unmodifiableList(list3);
        this.f16372h = Collections.unmodifiableList(list4);
        this.f16373i = Collections.unmodifiableList(list5);
        this.f16374j = Collections.unmodifiableList(list6);
        this.f16375k = c2503v0;
        this.f16376l = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f16377m = Collections.unmodifiableMap(map);
        this.f16378n = Collections.unmodifiableList(list8);
    }

    /* renamed from: b */
    private static void m18814b(List<C4325a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f16379a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* renamed from: d */
    private static <T> List<T> m18815d(List<T> list, int i, List<C2179c> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    C2179c c2179c = list2.get(i3);
                    if (c2179c.f9379b == i && c2179c.f9380c == i2) {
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
    public static C4324f m18816e(String str) {
        return new C4324f("", Collections.emptyList(), Collections.singletonList(C4326b.m18820b(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    /* renamed from: f */
    private static List<Uri> m18817f(List<C4326b> list, List<C4325a> list2, List<C4325a> list3, List<C4325a> list4, List<C4325a> list5) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f16383a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m18814b(list2, arrayList);
        m18814b(list3, arrayList);
        m18814b(list4, arrayList);
        m18814b(list5, arrayList);
        return arrayList;
    }

    @Override // p063c.p118i.p119a.p120a.p150l2.AbstractC2177a
    /* renamed from: c */
    public C4324f mo8203a(List<C2179c> list) {
        return new C4324f(this.f16429a, this.f16430b, m18815d(this.f16370f, 0, list), Collections.emptyList(), m18815d(this.f16372h, 1, list), m18815d(this.f16373i, 2, list), Collections.emptyList(), this.f16375k, this.f16376l, this.f16431c, this.f16377m, this.f16378n);
    }
}
