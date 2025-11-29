package com.niming.framework.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.niming.framework.base.c */
/* loaded from: classes2.dex */
public abstract class BaseView2<T> {

    /* renamed from: a */
    protected Context f28730a;

    /* renamed from: b */
    protected T f28731b;

    /* renamed from: c */
    public View f28732c;

    /* renamed from: a */
    protected abstract void m12114a();

    /* renamed from: b */
    protected abstract void m12112b();

    /* renamed from: c */
    protected abstract int m12111c();

    public BaseView2(Context context, ViewGroup viewGroup) {
        this.f28730a = context;
        this.f28732c = LayoutInflater.from(context).inflate(m12111c(), viewGroup, false);
        m12114a();
    }

    /* renamed from: a */
    public void m12113a(T t) {
        this.f28731b = t;
        m12112b();
    }
}
