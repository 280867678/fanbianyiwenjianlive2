package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.p018ui.view.widget.LoadingView;

/* renamed from: com.slzhibo.library.ui.view.widget.LoadingView */
/* loaded from: classes2.dex */
public class LoadingView extends AppCompatImageView {

    /* renamed from: b */
    public AnimationDrawable f8110b;

    public LoadingView(Context context) {
        super(context);
        m14361a(context);
    }

    /* renamed from: a */
    public final void m14361a(Context context) {
        setImageDrawable(ContextCompat.getDrawable(context, R$drawable.fq_live_loading_animation));
        this.f8110b = (AnimationDrawable) getDrawable();
    }

    /* renamed from: b */
    public void m14360b() {
        post(new Runnable() { // from class: e.t.a.h.f.k.d
            @Override // java.lang.Runnable
            public final void run() {
                LoadingView.this.m14362a();
            }
        });
    }

    /* renamed from: c */
    public void m14359c() {
        AnimationDrawable animationDrawable = this.f8110b;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.f8110b.stop();
        }
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14361a(context);
    }

    /* renamed from: a */
    public /* synthetic */ void m14362a() {
        AnimationDrawable animationDrawable = this.f8110b;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }
}
