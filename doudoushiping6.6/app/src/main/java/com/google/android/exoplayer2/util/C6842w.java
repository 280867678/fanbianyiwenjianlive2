package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: com.google.android.exoplayer2.util.w */
/* loaded from: classes4.dex */
public class C6842w {

    /* renamed from: a */
    private static final Comparator<C6845a> f22644a = new Comparator<C6845a>() { // from class: com.google.android.exoplayer2.util.w.1
        /* renamed from: a */
        public int compare(C6845a aVar, C6845a aVar2) {
            return aVar.f22657a - aVar2.f22657a;
        }
    };

    /* renamed from: b */
    private static final Comparator<C6845a> f22645b = new Comparator<C6845a>() { // from class: com.google.android.exoplayer2.util.w.2
        /* renamed from: a */
        public int compare(C6845a aVar, C6845a aVar2) {
            if (aVar.f22659c < aVar2.f22659c) {
                return -1;
            }
            return aVar2.f22659c < aVar.f22659c ? 1 : 0;
        }
    };

    /* renamed from: c */
    private static final int f22646c = -1;

    /* renamed from: d */
    private static final int f22647d = 0;

    /* renamed from: e */
    private static final int f22648e = 1;

    /* renamed from: f */
    private static final int f22649f = 5;

    /* renamed from: g */
    private final int f22650g;

    /* renamed from: k */
    private int f22654k;

    /* renamed from: l */
    private int f22655l;

    /* renamed from: m */
    private int f22656m;

    /* renamed from: i */
    private final C6845a[] f22652i = new C6845a[5];

    /* renamed from: h */
    private final ArrayList<C6845a> f22651h = new ArrayList<>();

    /* renamed from: j */
    private int f22653j = -1;

    public C6842w(int i) {
        this.f22650g = i;
    }

    /* renamed from: a */
    public void m47551a(int i, float f) {
        C6845a aVar;
        m47553a();
        int i2 = this.f22656m;
        if (i2 > 0) {
            C6845a[] aVarArr = this.f22652i;
            int i3 = i2 - 1;
            this.f22656m = i3;
            aVar = aVarArr[i3];
        } else {
            aVar = new C6845a();
        }
        int i4 = this.f22654k;
        this.f22654k = i4 + 1;
        aVar.f22657a = i4;
        aVar.f22658b = i;
        aVar.f22659c = f;
        this.f22651h.add(aVar);
        this.f22655l += i;
        while (true) {
            int i5 = this.f22655l;
            int i6 = this.f22650g;
            if (i5 > i6) {
                int i7 = i5 - i6;
                C6845a aVar2 = this.f22651h.get(0);
                if (aVar2.f22658b <= i7) {
                    this.f22655l -= aVar2.f22658b;
                    this.f22651h.remove(0);
                    int i8 = this.f22656m;
                    if (i8 < 5) {
                        C6845a[] aVarArr2 = this.f22652i;
                        this.f22656m = i8 + 1;
                        aVarArr2[i8] = aVar2;
                    }
                } else {
                    aVar2.f22658b -= i7;
                    this.f22655l -= i7;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public float m47552a(float f) {
        m47550b();
        float f2 = f * this.f22655l;
        int i = 0;
        for (int i2 = 0; i2 < this.f22651h.size(); i2++) {
            C6845a aVar = this.f22651h.get(i2);
            i += aVar.f22658b;
            if (i >= f2) {
                return aVar.f22659c;
            }
        }
        if (this.f22651h.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C6845a> arrayList = this.f22651h;
        return arrayList.get(arrayList.size() - 1).f22659c;
    }

    /* renamed from: a */
    private void m47553a() {
        if (this.f22653j != 1) {
            Collections.sort(this.f22651h, f22644a);
            this.f22653j = 1;
        }
    }

    /* renamed from: b */
    private void m47550b() {
        if (this.f22653j != 0) {
            Collections.sort(this.f22651h, f22645b);
            this.f22653j = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.util.w$a */
    /* loaded from: classes4.dex */
    public static class C6845a {

        /* renamed from: a */
        public int f22657a;

        /* renamed from: b */
        public int f22658b;

        /* renamed from: c */
        public float f22659c;

        private C6845a() {
        }
    }
}
