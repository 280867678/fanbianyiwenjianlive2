package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class a<T> implements View.OnClickListener {
    protected Context a;
    protected View b;
    protected d c;

    public a(Context context) {
        this.a = context;
        this.b = LayoutInflater.from(context).inflate(b(), (ViewGroup) null);
        c();
    }

    public View a() {
        return this.b;
    }

    public void a(d dVar) {
        this.c = dVar;
    }

    protected abstract int b();

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
    }
}
