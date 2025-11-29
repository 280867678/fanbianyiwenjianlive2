package com.app.hubert.guide.model;

import android.graphics.RectF;
import android.support.annotation.AbstractC0203aa;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.app.hubert.guide.core.C3215b;
import com.app.hubert.guide.p094b.C3206a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.app.hubert.guide.model.e */
/* loaded from: classes2.dex */
public class C3228e {

    /* renamed from: a */
    public HighLight f9673a;
    @AbstractC0203aa

    /* renamed from: b */
    public int f9674b;

    /* renamed from: c */
    public int f9675c;

    /* renamed from: d */
    public int f9676d;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.app.hubert.guide.model.e$a */
    /* loaded from: classes3.dex */
    @interface AbstractC3229a {
    }

    @Deprecated
    /* renamed from: a */
    protected void m61298a(View view) {
    }

    /* renamed from: a */
    protected void mo36685a(View view, C3215b bVar) {
    }

    /* renamed from: a */
    protected void m61296a(C3230b bVar, ViewGroup viewGroup, View view) {
    }

    /* renamed from: com.app.hubert.guide.model.e$b */
    /* loaded from: classes2.dex */
    public static class C3230b {

        /* renamed from: a */
        public int f9677a;

        /* renamed from: b */
        public int f9678b;

        /* renamed from: c */
        public int f9679c;

        /* renamed from: d */
        public int f9680d;

        /* renamed from: e */
        public int f9681e;

        public String toString() {
            return "MarginInfo{leftMargin=" + this.f9677a + ", topMargin=" + this.f9678b + ", rightMargin=" + this.f9679c + ", bottomMargin=" + this.f9680d + ", gravity=" + this.f9681e + '}';
        }
    }

    public C3228e(@AbstractC0203aa int i, int i2) {
        this.f9674b = i;
        this.f9676d = i2;
    }

    public C3228e(@AbstractC0203aa int i, int i2, int i3) {
        this.f9674b = i;
        this.f9676d = i2;
        this.f9675c = i3;
    }

    /* renamed from: a */
    public final View m61297a(ViewGroup viewGroup, C3215b bVar) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.f9674b, viewGroup, false);
        m61298a(inflate);
        mo36685a(inflate, bVar);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) inflate.getLayoutParams();
        C3230b a = m61299a(this.f9676d, viewGroup, inflate);
        C3206a.m61403e(a.toString());
        m61296a(a, viewGroup, inflate);
        layoutParams.gravity = a.f9681e;
        layoutParams.leftMargin += a.f9677a;
        layoutParams.topMargin += a.f9678b;
        layoutParams.rightMargin += a.f9679c;
        layoutParams.bottomMargin += a.f9680d;
        inflate.setLayoutParams(layoutParams);
        return inflate;
    }

    /* renamed from: a */
    private C3230b m61299a(int i, ViewGroup viewGroup, View view) {
        C3230b bVar = new C3230b();
        RectF a = this.f9673a.mo61305a(viewGroup);
        if (i == 3) {
            bVar.f9681e = 5;
            bVar.f9679c = (int) ((viewGroup.getWidth() - a.left) + this.f9675c);
            bVar.f9678b = (int) a.top;
        } else if (i == 5) {
            bVar.f9677a = (int) (a.right + this.f9675c);
            bVar.f9678b = (int) a.top;
        } else if (i == 48) {
            bVar.f9681e = 80;
            bVar.f9680d = (int) ((viewGroup.getHeight() - a.top) + this.f9675c);
            bVar.f9677a = (int) a.left;
        } else if (i == 80) {
            bVar.f9678b = (int) (a.bottom + this.f9675c);
            bVar.f9677a = (int) a.left;
        }
        return bVar;
    }
}
