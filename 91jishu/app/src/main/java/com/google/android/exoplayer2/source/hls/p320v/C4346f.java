package com.google.android.exoplayer2.source.hls.p320v;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p150l2.C2197c;

/* renamed from: com.google.android.exoplayer2.source.hls.v.f */
/* loaded from: classes.dex */
public final class C4346f extends AbstractC4356h {

    /* renamed from: d */
    public static final C4346f f16381d = new C4346f("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* renamed from: e */
    public final List<Uri> f16382e;

    /* renamed from: f */
    public final List<C4348b> f16383f;

    /* renamed from: g */
    public final List<C4347a> f16384g;

    /* renamed from: h */
    public final List<C4347a> f16385h;

    /* renamed from: i */
    public final List<C4347a> f16386i;

    /* renamed from: j */
    public final List<C4347a> f16387j;

    /* renamed from: k */
    public final C2521v0 f16388k;

    /* renamed from: l */
    public final List<C2521v0> f16389l;

    /* renamed from: m */
    public final Map<String, String> f16390m;

    /* renamed from: n */
    public final List<C1836t> f16391n;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.f$a */
    /* loaded from: classes.dex */
    public static final class C4347a {

        /* renamed from: a */
        public final Uri f16392a;

        /* renamed from: b */
        public final C2521v0 f16393b;

        /* renamed from: c */
        public final String f16394c;

        /* renamed from: d */
        public final String f16395d;

        public C4347a(Uri uri, C2521v0 c2521v0, String str, String str2) {
            this.f16392a = uri;
            this.f16393b = c2521v0;
            this.f16394c = str;
            this.f16395d = str2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.f$b */
    /* loaded from: classes.dex */
    public static final class C4348b {

        /* renamed from: a */
        public final Uri f16396a;

        /* renamed from: b */
        public final C2521v0 f16397b;

        /* renamed from: c */
        public final String f16398c;

        /* renamed from: d */
        public final String f16399d;

        /* renamed from: e */
        public final String f16400e;

        /* renamed from: f */
        public final String f16401f;

        public C4348b(Uri uri, C2521v0 c2521v0, String str, String str2, String str3, String str4) {
            this.f16396a = uri;
            this.f16397b = c2521v0;
            this.f16398c = str;
            this.f16399d = str2;
            this.f16400e = str3;
            this.f16401f = str4;
        }

        /* renamed from: b */
        public static C4348b m11805b(Uri uri) {
            return new C4348b(uri, new C2521v0.C2523b().m17024S("0").m17032K("application/x-mpegURL").m17038E(), null, null, null, null);
        }

        /* renamed from: a */
        public C4348b m11806a(C2521v0 c2521v0) {
            return new C4348b(this.f16396a, c2521v0, this.f16398c, this.f16399d, this.f16400e, this.f16401f);
        }
    }

    public C4346f(String str, List<String> list, List<C4348b> list2, List<C4347a> list3, List<C4347a> list4, List<C4347a> list5, List<C4347a> list6, C2521v0 c2521v0, List<C2521v0> list7, boolean z, Map<String, String> map, List<C1836t> list8) {
        super(str, list, z);
        this.f16382e = Collections.unmodifiableList(m11807f(list2, list3, list4, list5, list6));
        this.f16383f = Collections.unmodifiableList(list2);
        this.f16384g = Collections.unmodifiableList(list3);
        this.f16385h = Collections.unmodifiableList(list4);
        this.f16386i = Collections.unmodifiableList(list5);
        this.f16387j = Collections.unmodifiableList(list6);
        this.f16388k = c2521v0;
        this.f16389l = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f16390m = Collections.unmodifiableMap(map);
        this.f16391n = Collections.unmodifiableList(list8);
    }

    /* renamed from: b */
    private static void m11811b(List<C4347a> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f16392a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* renamed from: d */
    private static <T> List<T> m11809d(List<T> list, int i, List<C2197c> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    C2197c c2197c = list2.get(i3);
                    if (c2197c.f9385b == i && c2197c.f9386c == i2) {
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
    public static C4346f m11808e(String str) {
        return new C4346f("", Collections.emptyList(), Collections.singletonList(C4348b.m11805b(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    /* renamed from: f */
    private static List<Uri> m11807f(List<C4348b> list, List<C4347a> list2, List<C4347a> list3, List<C4347a> list4, List<C4347a> list5) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).f16396a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m11811b(list2, arrayList);
        m11811b(list3, arrayList);
        m11811b(list4, arrayList);
        m11811b(list5, arrayList);
        return arrayList;
    }

    @Override // p063c.p118i.p119a.p120a.p150l2.AbstractC2195a
    /* renamed from: c */
    public C4346f mo11705a(List<C2197c> list) {
        return new C4346f(this.f16442a, this.f16443b, m11809d(this.f16383f, 0, list), Collections.emptyList(), m11809d(this.f16385h, 1, list), m11809d(this.f16386i, 2, list), Collections.emptyList(), this.f16388k, this.f16389l, this.f16444c, this.f16390m, this.f16391n);
    }
}
