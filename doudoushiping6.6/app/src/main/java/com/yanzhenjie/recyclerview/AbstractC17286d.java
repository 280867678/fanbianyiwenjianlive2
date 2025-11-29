package com.yanzhenjie.recyclerview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;

/* renamed from: com.yanzhenjie.recyclerview.d */
/* loaded from: classes5.dex */
abstract class AbstractC17286d {

    /* renamed from: a */
    protected C17287a f54952a = new C17287a();

    /* renamed from: b */
    private int f54953b;

    /* renamed from: c */
    private View f54954c;

    /* renamed from: com.yanzhenjie.recyclerview.d$a */
    /* loaded from: classes5.dex */
    public static final class C17287a {

        /* renamed from: a */
        public int f54955a;

        /* renamed from: b */
        public int f54956b;

        /* renamed from: c */
        public boolean f54957c;
    }

    /* renamed from: a */
    public abstract C17287a mo18926a(int i, int i2);

    /* renamed from: a */
    public abstract void mo18925a(OverScroller overScroller, int i, int i2);

    /* renamed from: a */
    public abstract boolean mo18927a(int i, float f);

    /* renamed from: b */
    public abstract void mo18923b(OverScroller overScroller, int i, int i2);

    /* renamed from: b */
    public abstract boolean mo18924b(int i);

    /* renamed from: c */
    public abstract boolean mo18922c(int i);

    public AbstractC17286d(int i, View view) {
        this.f54953b = i;
        this.f54954c = view;
    }

    /* renamed from: a */
    public boolean m18934a() {
        View view = this.f54954c;
        return (view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0;
    }

    /* renamed from: a */
    public boolean m18933a(int i) {
        return i == 0 && (-m18931c().getWidth()) * m18932b() != 0;
    }

    /* renamed from: b */
    public int m18932b() {
        return this.f54953b;
    }

    /* renamed from: c */
    public View m18931c() {
        return this.f54954c;
    }

    /* renamed from: d */
    public int m18930d() {
        return this.f54954c.getWidth();
    }
}
