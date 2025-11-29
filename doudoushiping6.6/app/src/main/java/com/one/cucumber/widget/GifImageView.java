package com.one.cucumber.widget;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.one.cucumber.utils.C10624ag;

/* loaded from: classes4.dex */
public class GifImageView extends AppCompatImageView {

    /* renamed from: a */
    private Animatable f37318a;

    /* renamed from: b */
    private boolean f37319b = false;

    public GifImageView(Context context) {
        super(context);
    }

    public GifImageView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GifImageView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(@AbstractC0209ag Drawable drawable) {
        m35342c();
        if (drawable instanceof Animatable) {
            C10624ag.m36657b("GifImageView", drawable.getClass().getName());
            this.f37318a = (Animatable) drawable;
            m35341d();
        }
        super.setImageDrawable(drawable);
    }

    /* renamed from: c */
    private void m35342c() {
        Animatable animatable = this.f37318a;
        if (animatable != null) {
            animatable.stop();
            this.f37318a = null;
        }
    }

    /* renamed from: a */
    public void m35344a() {
        C10624ag.m36657b("GifImageView", "stopAnim:" + this.f37319b);
        if (this.f37319b) {
            this.f37319b = false;
            m35341d();
        }
    }

    /* renamed from: b */
    public void m35343b() {
        C10624ag.m36657b("GifImageView", "startAnim:" + this.f37319b);
        if (!this.f37319b) {
            this.f37319b = true;
            m35341d();
        }
    }

    /* renamed from: d */
    private void m35341d() {
        if (this.f37318a != null) {
            C10624ag.m36657b("GifImageView", "[playOrStopAnim] isPlay: " + this.f37319b + "  isRunning: " + this.f37318a.isRunning());
            if (this.f37319b) {
                if (!this.f37318a.isRunning()) {
                    C10624ag.m36657b("GifImageView", "playOrStopAnim: play");
                    this.f37318a.start();
                }
            } else if (this.f37318a.isRunning()) {
                C10624ag.m36657b("GifImageView", "playOrStopAnim: stop");
                this.f37318a.stop();
            }
        }
    }
}
