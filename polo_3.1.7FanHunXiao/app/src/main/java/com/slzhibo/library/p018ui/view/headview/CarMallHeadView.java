package com.slzhibo.library.p018ui.view.headview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.annotation.Nullable;
import android.text.Html;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;
import p067e.p099b.p100a.p102b.ScreenUtils;

/* renamed from: com.slzhibo.library.ui.view.headview.CarMallHeadView */
/* loaded from: classes2.dex */
public class CarMallHeadView extends LinearLayout {

    /* renamed from: b */
    public Context f7803b;

    /* renamed from: c */
    public TextView f7804c;

    /* renamed from: d */
    public AnimatorSet f7805d;

    public CarMallHeadView(Context context) {
        super(context);
        m14556a(context);
    }

    /* renamed from: a */
    public final long m14557a(long j) {
        return j;
    }

    /* renamed from: a */
    public final void m14556a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_car_mall, this);
        this.f7803b = context;
        this.f7804c = (TextView) findViewById(R$id.tv_notice_tips);
        setVisibility(4);
    }

    public void setCarNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c = ScreenUtils.m10230c();
            this.f7805d = new AnimatorSet();
            this.f7805d.play(ObjectAnimator.ofFloat(this.f7804c, "translationX", c, -c));
            this.f7805d.addListener(animatorListener);
        }
    }

    public void setCarNoticeNoticeAnim(String str, String str2, String str3, long j) {
        this.f7804c.setText(Html.fromHtml(this.f7803b.getString(R$string.fq_text_car_top_notice_tips, AppUtils.formatUserNickName(str), str2, str3)));
        AnimatorSet animatorSet = this.f7805d;
        if (animatorSet != null) {
            m14557a(j);
            animatorSet.setDuration(j);
            this.f7805d.start();
        }
    }

    public CarMallHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14556a(context);
    }

    /* renamed from: a */
    public void m14558a() {
        AnimatorSet animatorSet = this.f7805d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f7805d.removeAllListeners();
            this.f7805d = null;
        }
    }
}
