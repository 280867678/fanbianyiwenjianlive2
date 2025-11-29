package com.tomatolive.library.p400ui.view.headview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.text.Html;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3640as;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.utils.AppUtils;

/* renamed from: com.tomatolive.library.ui.view.headview.CarMallHeadView */
/* loaded from: classes5.dex */
public class CarMallHeadView extends LinearLayout {
    private AnimatorSet mCarNoticeAnimatorSet;
    private Context mContext;
    private TextView mTvTopNotice;

    private long formatAnimatorSetDuration(long j) {
        return j;
    }

    public CarMallHeadView(Context context) {
        super(context);
        initView(context);
    }

    public CarMallHeadView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        inflate(context, C14375R.C14379layout.fq_layout_head_view_car_mall, this);
        this.mContext = context;
        this.mTvTopNotice = (TextView) findViewById(C14375R.C14378id.tv_notice_tips);
        setVisibility(4);
    }

    public void setCarNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int a = C3640as.m59061a();
            this.mCarNoticeAnimatorSet = new AnimatorSet();
            this.mCarNoticeAnimatorSet.play(ObjectAnimator.ofFloat(this.mTvTopNotice, "translationX", a, -a));
            this.mCarNoticeAnimatorSet.addListener(animatorListener);
        }
    }

    public void setCarNoticeNoticeAnim(String str, String str2, String str3, long j) {
        this.mTvTopNotice.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_text_car_top_notice_tips, AppUtils.formatUserNickName(str), str2, str3)));
        AnimatorSet animatorSet = this.mCarNoticeAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(formatAnimatorSetDuration(j));
            this.mCarNoticeAnimatorSet.start();
        }
    }

    public void onDestroy() {
        AnimatorSet animatorSet = this.mCarNoticeAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.mCarNoticeAnimatorSet.removeAllListeners();
            this.mCarNoticeAnimatorSet = null;
        }
    }
}
