package com.kwad.components.ad.reward.widget.tailframe;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public class TailFrameBarH5View extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    protected TextView f2317a;

    /* renamed from: b  reason: collision with root package name */
    protected TextView f2318b;
    protected ValueAnimator c;

    public TailFrameBarH5View(Context context) {
        this(context, null, 0);
    }

    public TailFrameBarH5View(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TailFrameBarH5View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private void a(Context context, int i) {
        inflate(context, i, this);
        this.f2318b = (TextView) findViewById(R.id.ksad_tf_h5_ad_desc);
        this.f2317a = (TextView) findViewById(R.id.ksad_tf_h5_open_btn);
    }

    private void b() {
        if (this.c != null) {
            a();
            this.c.start();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.2f, 1.0f);
        this.c = ofFloat;
        ofFloat.setDuration(1200L);
        this.c.setRepeatCount(-1);
        this.c.setRepeatMode(1);
        this.c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.widget.tailframe.TailFrameBarH5View.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TailFrameBarH5View.this.f2317a.setScaleY(floatValue);
                TailFrameBarH5View.this.f2317a.setScaleX(floatValue);
            }
        });
        this.c.start();
    }

    public final void a() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.c.cancel();
        this.c.end();
    }

    public final void a(AdTemplate adTemplate) {
        AdInfo i = d.i(adTemplate);
        this.f2318b.setText(com.kwad.sdk.core.response.a.a.z(i));
        this.f2317a.setText(com.kwad.sdk.core.response.a.a.H(i));
        b();
    }

    public final void a(boolean z, boolean z2) {
        a(getContext(), z ? z2 ? R.layout.ksad_video_tf_bar_h5_portrait_vertical : R.layout.ksad_video_tf_bar_h5_portrait_horizontal : R.layout.ksad_video_tf_bar_h5_landscape);
    }

    public TextView getH5OpenBtn() {
        return this.f2317a;
    }
}
