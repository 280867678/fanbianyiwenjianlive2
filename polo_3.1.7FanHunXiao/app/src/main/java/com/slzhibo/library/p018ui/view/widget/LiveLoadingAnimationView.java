package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.p018ui.view.widget.LiveLoadingAnimationView;

/* renamed from: com.slzhibo.library.ui.view.widget.LiveLoadingAnimationView */
/* loaded from: classes2.dex */
public class LiveLoadingAnimationView extends AppCompatImageView {

    /* renamed from: b */
    public AnimationDrawable f8109b;

    public LiveLoadingAnimationView(Context context) {
        super(context);
        m14366a(context);
    }

    /* renamed from: a */
    public final void m14366a(Context context) {
        setImageDrawable(ContextCompat.getDrawable(context, R$drawable.fq_live_loading_animation_circle));
        this.f8109b = (AnimationDrawable) getDrawable();
    }

    /* renamed from: b */
    public void m14365b() {
        AnimationDrawable animationDrawable = this.f8109b;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.f8109b.stop();
        }
        this.f8109b = null;
        setImageDrawable(null);
    }

    /* renamed from: c */
    public void m14364c() {
        post(new Runnable() { // from class: e.t.a.h.f.k.c
            @Override // java.lang.Runnable
            public final void run() {
                LiveLoadingAnimationView.this.m14367a();
            }
        });
    }

    /* renamed from: d */
    public void m14363d() {
        AnimationDrawable animationDrawable = this.f8109b;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.f8109b.stop();
        }
    }

    public LiveLoadingAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14366a(context);
    }

    /* renamed from: a */
    public /* synthetic */ void m14367a() {
        AnimationDrawable animationDrawable = this.f8109b;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }
}
