package com.gen.p172mh.webapp_extensions.views.player;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.gen.mh.webapp_extensions.views.player.a */
/* loaded from: classes4.dex */
public abstract class AbstractView$OnClickListenerC5614a<T> implements View.OnClickListener {

    /* renamed from: a */
    protected T f16281a;

    /* renamed from: b */
    protected Context f16282b;

    /* renamed from: c */
    protected View f16283c;

    /* renamed from: d */
    protected AbstractC5667d f16284d;

    /* renamed from: e */
    protected boolean f16285e;

    /* renamed from: b */
    protected abstract int mo51671b();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo51668c() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo51667d() {
    }

    /* renamed from: e */
    public void m51838e() {
    }

    public AbstractView$OnClickListenerC5614a() {
    }

    public AbstractView$OnClickListenerC5614a(Context context) {
        this.f16282b = context;
        this.f16283c = LayoutInflater.from(context).inflate(mo51671b(), (ViewGroup) null);
        this.f16285e = false;
        mo51668c();
    }

    /* renamed from: a */
    public View m51842a() {
        return this.f16283c;
    }

    /* renamed from: a */
    public void m51839a(boolean z) {
        this.f16285e = z;
    }

    /* renamed from: a */
    public void m51841a(AbstractC5667d dVar) {
        this.f16284d = dVar;
    }

    /* renamed from: a */
    public void m51840a(T t) {
        this.f16281a = t;
        mo51667d();
    }
}
