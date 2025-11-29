package com.leochuan;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* renamed from: com.leochuan.d */
/* loaded from: classes.dex */
public abstract class AbstractC4358d {

    /* renamed from: b */
    public static final int f24841b = 0;

    /* renamed from: c */
    public static final int f24842c = 1;

    /* renamed from: e */
    private static final int f24843e = Integer.MIN_VALUE;

    /* renamed from: a */
    protected final RecyclerView.AbstractC0811g f24844a;

    /* renamed from: d */
    final Rect f24845d;

    /* renamed from: f */
    private int f24846f;

    /* renamed from: a */
    public abstract int mo11819a(View view);

    /* renamed from: b */
    public abstract int mo11818b(View view);

    /* renamed from: c */
    public abstract int mo11817c();

    /* renamed from: c */
    public abstract int mo11816c(View view);

    /* renamed from: d */
    public abstract int mo11815d();

    /* renamed from: d */
    public abstract int mo11814d(View view);

    /* renamed from: e */
    public abstract int mo11813e();

    /* renamed from: e */
    public abstract int mo11812e(View view);

    /* renamed from: f */
    public abstract int mo11811f();

    /* renamed from: f */
    public abstract int mo11810f(View view);

    /* renamed from: g */
    public abstract int mo11809g();

    /* renamed from: h */
    public abstract int mo11808h();

    /* renamed from: i */
    public abstract int mo11807i();

    /* renamed from: j */
    public abstract int mo11806j();

    private AbstractC4358d(RecyclerView.AbstractC0811g gVar) {
        this.f24846f = Integer.MIN_VALUE;
        this.f24845d = new Rect();
        this.f24844a = gVar;
    }

    /* renamed from: a */
    public void m11824a() {
        this.f24846f = mo11811f();
    }

    /* renamed from: b */
    public int m11821b() {
        if (Integer.MIN_VALUE == this.f24846f) {
            return 0;
        }
        return mo11811f() - this.f24846f;
    }

    /* renamed from: a */
    public static AbstractC4358d m11822a(RecyclerView.AbstractC0811g gVar, int i) {
        switch (i) {
            case 0:
                return m11823a(gVar);
            case 1:
                return m11820b(gVar);
            default:
                throw new IllegalArgumentException("invalid orientation");
        }
    }

    /* renamed from: a */
    public static AbstractC4358d m11823a(RecyclerView.AbstractC0811g gVar) {
        return new AbstractC4358d(gVar) { // from class: com.leochuan.d.1
            @Override // com.leochuan.AbstractC4358d
            /* renamed from: d */
            public int mo11815d() {
                return this.f24844a.m32822J() - this.f24844a.m32818N();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: e */
            public int mo11813e() {
                return this.f24844a.m32822J();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: c */
            public int mo11817c() {
                return this.f24844a.m32820L();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: e */
            public int mo11812e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f24844a.m32728m(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: f */
            public int mo11810f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f24844a.m32727n(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: b */
            public int mo11818b(View view) {
                return this.f24844a.m32724q(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: a */
            public int mo11819a(View view) {
                return this.f24844a.m32726o(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: c */
            public int mo11816c(View view) {
                this.f24844a.m32787a(view, true, this.f24845d);
                return this.f24845d.right;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: d */
            public int mo11814d(View view) {
                this.f24844a.m32787a(view, true, this.f24845d);
                return this.f24845d.left;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: f */
            public int mo11811f() {
                return (this.f24844a.m32822J() - this.f24844a.m32820L()) - this.f24844a.m32818N();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: g */
            public int mo11809g() {
                return (this.f24844a.m32821K() - this.f24844a.m32819M()) - this.f24844a.m32817O();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: h */
            public int mo11808h() {
                return this.f24844a.m32818N();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: i */
            public int mo11807i() {
                return this.f24844a.m32824H();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: j */
            public int mo11806j() {
                return this.f24844a.m32823I();
            }
        };
    }

    /* renamed from: b */
    public static AbstractC4358d m11820b(RecyclerView.AbstractC0811g gVar) {
        return new AbstractC4358d(gVar) { // from class: com.leochuan.d.2
            @Override // com.leochuan.AbstractC4358d
            /* renamed from: d */
            public int mo11815d() {
                return this.f24844a.m32821K() - this.f24844a.m32817O();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: e */
            public int mo11813e() {
                return this.f24844a.m32821K();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: c */
            public int mo11817c() {
                return this.f24844a.m32819M();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: e */
            public int mo11812e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f24844a.m32727n(view) + layoutParams.topMargin + layoutParams.bottomMargin;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: f */
            public int mo11810f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f24844a.m32728m(view) + layoutParams.leftMargin + layoutParams.rightMargin;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: b */
            public int mo11818b(View view) {
                return this.f24844a.m32723r(view) + ((RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: a */
            public int mo11819a(View view) {
                return this.f24844a.m32725p(view) - ((RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: c */
            public int mo11816c(View view) {
                this.f24844a.m32787a(view, true, this.f24845d);
                return this.f24845d.bottom;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: d */
            public int mo11814d(View view) {
                this.f24844a.m32787a(view, true, this.f24845d);
                return this.f24845d.top;
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: f */
            public int mo11811f() {
                return (this.f24844a.m32821K() - this.f24844a.m32819M()) - this.f24844a.m32817O();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: g */
            public int mo11809g() {
                return (this.f24844a.m32822J() - this.f24844a.m32820L()) - this.f24844a.m32818N();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: h */
            public int mo11808h() {
                return this.f24844a.m32817O();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: i */
            public int mo11807i() {
                return this.f24844a.m32823I();
            }

            @Override // com.leochuan.AbstractC4358d
            /* renamed from: j */
            public int mo11806j() {
                return this.f24844a.m32824H();
            }
        };
    }
}
