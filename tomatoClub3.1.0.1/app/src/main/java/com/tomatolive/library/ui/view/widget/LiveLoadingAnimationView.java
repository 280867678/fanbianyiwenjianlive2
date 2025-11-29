package com.tomatolive.library.ui.view.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.tomatolive.library.R$drawable;

/* loaded from: classes2.dex */
public class LiveLoadingAnimationView extends AppCompatImageView {
    private AnimationDrawable frameAnimation;

    public LiveLoadingAnimationView(Context context) {
        super(context);
        initView(context);
    }

    private void initView(Context context) {
        setImageDrawable(ContextCompat.getDrawable(context, R$drawable.fq_live_loading_animation_circle));
        this.frameAnimation = (AnimationDrawable) getDrawable();
    }

    public /* synthetic */ void a() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public void release() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.frameAnimation.stop();
        }
        this.frameAnimation = null;
        setImageDrawable(null);
    }

    public void showLoading() {
        post(new Runnable() { // from class: com.tomatolive.library.ui.view.widget.a
            @Override // java.lang.Runnable
            public final void run() {
                LiveLoadingAnimationView.this.a();
            }
        });
    }

    public void stopLoading() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.frameAnimation.stop();
        }
    }

    public LiveLoadingAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }
}
