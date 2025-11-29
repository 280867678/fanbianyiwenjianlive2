package com.kwad.components.ad.widget.tailframe.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.widget.AppScoreView;
import com.kwad.components.ad.widget.KsAppTagsView;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.a.c;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class a extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    protected View f2486a;

    /* renamed from: b  reason: collision with root package name */
    protected ImageView f2487b;
    protected TextView c;
    protected AppScoreView d;
    protected TextView e;
    protected TextView f;
    protected TextProgressBar g;
    protected KsAppTagsView h;
    protected View i;
    protected Button j;
    protected Button k;
    protected ValueAnimator l;
    protected com.kwad.components.ad.g.a m;

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }

    private void b() {
        this.f2486a = inflate(getContext(), getLayoutId(), this);
        this.f2487b = (ImageView) findViewById(R.id.ksad_app_icon);
        this.c = (TextView) findViewById(R.id.ksad_app_name);
        this.d = (AppScoreView) findViewById(R.id.ksad_app_score);
        this.e = (TextView) findViewById(R.id.ksad_app_download_count);
        this.f = (TextView) findViewById(R.id.ksad_app_introduce);
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(R.id.ksad_download_bar);
        this.g = textProgressBar;
        textProgressBar.setTextDimen(com.kwad.sdk.b.kwai.a.a(getContext(), 16.0f));
        this.g.setTextColor(-1);
        this.h = (KsAppTagsView) findViewById(R.id.ksad_reward_apk_info_tags);
        this.j = (Button) findViewById(R.id.ksad_reward_apk_info_install_action);
        this.k = (Button) findViewById(R.id.ksad_reward_apk_info_install_start);
        this.i = findViewById(R.id.ksad_reward_apk_info_install_container);
        this.m = new com.kwad.components.ad.g.a(this.f2486a);
    }

    private void c() {
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.2f, 1.0f);
            this.l = ofFloat;
            ofFloat.setDuration(1200L);
            this.l.setRepeatCount(-1);
            this.l.setRepeatMode(1);
            this.l.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.widget.tailframe.appbar.a.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    a.this.g.setScaleY(floatValue);
                    a.this.g.setScaleX(floatValue);
                }
            });
            this.l.start();
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.l.cancel();
            this.l.end();
        }
        this.m.b();
    }

    public final void a(AdInfo adInfo) {
        int i = adInfo.status;
        if (i == 1 || i == 2 || i == 3) {
            a();
        } else {
            c();
        }
    }

    public void a(AdTemplate adTemplate) {
        ImageView imageView;
        String aE;
        AdInfo i = d.i(adTemplate);
        if (d.q(adTemplate)) {
            imageView = this.f2487b;
            aE = com.kwad.sdk.core.response.a.a.aZ(i);
        } else {
            imageView = this.f2487b;
            aE = com.kwad.sdk.core.response.a.a.aE(i);
        }
        KSImageLoader.loadAppIcon(imageView, aE, adTemplate, 12);
        this.c.setText(com.kwad.sdk.core.response.a.a.aC(i));
        if (!d.q(adTemplate)) {
            float E = com.kwad.sdk.core.response.a.a.E(i);
            if (E >= 3.0f) {
                this.d.setScore(E);
                this.d.setVisibility(0);
            } else {
                this.d.setVisibility(8);
            }
            String D = com.kwad.sdk.core.response.a.a.D(i);
            if (!TextUtils.isEmpty(D)) {
                this.e.setText(D);
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
        }
        this.f.setText(com.kwad.sdk.core.response.a.a.z(i));
        if (d.q(adTemplate)) {
            this.g.setVisibility(8);
            this.i.setVisibility(0);
            this.k.setText("查看详情");
            Button button = this.j;
            StringBuilder sb = new StringBuilder();
            sb.append(com.kwad.sdk.core.config.d.R());
            button.setText(String.format("浏览详情页%s秒，领取奖励", sb.toString()));
            if (!adTemplate.mRewardVerifyCalled) {
                this.i.postDelayed(new Runnable() { // from class: com.kwad.components.ad.widget.tailframe.appbar.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.m.a();
                    }
                }, 1600L);
            }
        } else {
            this.g.setVisibility(0);
            this.i.setVisibility(8);
            a(d.i(adTemplate));
        }
        if (d.q(adTemplate)) {
            List<String> f = c.f(adTemplate);
            if (f.size() > 0) {
                this.h.setVisibility(0);
            } else {
                this.h.setVisibility(8);
            }
            this.h.setAppTags(f);
        }
    }

    public View getBtnInstallContainer() {
        return this.i;
    }

    public abstract int getLayoutId();

    public TextProgressBar getTextProgressBar() {
        return this.g;
    }
}
