package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.flexbox.g */
/* loaded from: classes4.dex */
public class C6901g {

    /* renamed from: e */
    int f22966e;

    /* renamed from: f */
    int f22967f;

    /* renamed from: g */
    int f22968g;

    /* renamed from: h */
    int f22969h;

    /* renamed from: i */
    int f22970i;

    /* renamed from: j */
    float f22971j;

    /* renamed from: k */
    float f22972k;

    /* renamed from: l */
    int f22973l;

    /* renamed from: m */
    int f22974m;

    /* renamed from: o */
    int f22976o;

    /* renamed from: p */
    int f22977p;

    /* renamed from: a */
    int f22962a = Integer.MAX_VALUE;

    /* renamed from: b */
    int f22963b = Integer.MAX_VALUE;

    /* renamed from: c */
    int f22964c = Integer.MIN_VALUE;

    /* renamed from: d */
    int f22965d = Integer.MIN_VALUE;

    /* renamed from: n */
    List<Integer> f22975n = new ArrayList();

    /* renamed from: a */
    public int m47161a() {
        return this.f22966e;
    }

    /* renamed from: b */
    public int m47159b() {
        return this.f22968g;
    }

    /* renamed from: c */
    public int m47158c() {
        return this.f22969h;
    }

    /* renamed from: d */
    public int m47157d() {
        return this.f22969h - this.f22970i;
    }

    /* renamed from: e */
    public float m47156e() {
        return this.f22971j;
    }

    /* renamed from: f */
    public float m47155f() {
        return this.f22972k;
    }

    /* renamed from: g */
    public int m47154g() {
        return this.f22976o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m47160a(View view, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f22962a = Math.min(this.f22962a, (view.getLeft() - flexItem.mo47229m()) - i);
        this.f22963b = Math.min(this.f22963b, (view.getTop() - flexItem.mo47228n()) - i2);
        this.f22964c = Math.max(this.f22964c, view.getRight() + flexItem.mo47227o() + i3);
        this.f22965d = Math.max(this.f22965d, view.getBottom() + flexItem.mo47226p() + i4);
    }
}
