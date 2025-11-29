package com.tomatolive.library.p400ui.view.custom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3697q;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LeftAnimEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.view.custom.NobilityOpenDanmuView */
/* loaded from: classes5.dex */
public class NobilityOpenDanmuView extends LeftAnimView {
    private RelativeLayout alAvatarBg;
    private ImageView ivAvatar;
    private ImageView ivBadge;
    private View rootView;
    private TextView tvName;
    private TextView tvTips;

    private long getAnimDuration(int i) {
        switch (i) {
            case 1:
                return 6000L;
            case 2:
                return 10000L;
            case 3:
                return 12000L;
            case 4:
                return 14000L;
            case 5:
                return 16000L;
            case 6:
                return 18000L;
            case 7:
                return 20000L;
            default:
                return 6000L;
        }
    }

    private int getAvatarBgTopPadding(int i) {
        if (i != 6) {
            return i != 7 ? 17 : 23;
        }
        return 20;
    }

    public NobilityOpenDanmuView(Context context) {
        super(context);
    }

    public NobilityOpenDanmuView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tomatolive.library.p400ui.view.custom.LeftAnimView
    public void initView(Context context) {
        this.animType = ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE;
        this.rootView = inflate(context, C14375R.C14379layout.fq_layout_open_nobility_anim_view, this);
        this.alAvatarBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_nobility_avatar_bg);
        this.tvName = (TextView) findViewById(C14375R.C14378id.tv_name);
        this.tvTips = (TextView) findViewById(C14375R.C14378id.tv_tips);
        this.ivAvatar = (ImageView) findViewById(C14375R.C14378id.iv_avatar);
        this.ivBadge = (ImageView) findViewById(C14375R.C14378id.iv_badge);
        setRootViewVisibility(4);
        this.tvName.setSelected(true);
    }

    @Override // com.tomatolive.library.p400ui.view.custom.LeftAnimView
    public void addItemInfo(final LeftAnimEntity leftAnimEntity) {
        if (leftAnimEntity != null) {
            this.leftAnimEntity = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.animType;
            this.tvName.setText(leftAnimEntity.userName);
            this.alAvatarBg.setBackgroundResource(getAvatarBgDrawableRes(leftAnimEntity.nobilityType));
            this.ivBadge.setImageResource(AppUtils.getNobilityBadgeDrawableRes(leftAnimEntity.nobilityType));
            initViewTopPaddingLayoutParams(this.alAvatarBg, leftAnimEntity.nobilityType);
            this.tvName.setTextColor(ContextCompat.getColor(this.mContext, leftAnimEntity.nobilityType == 7 ? C14375R.color.fq_nobility_red : C14375R.color.fq_text_white_color));
            this.tvTips.setTextColor(ContextCompat.getColor(this.mContext, leftAnimEntity.nobilityType == 7 ? C14375R.color.fq_nobility_red : C14375R.color.fq_text_white_color));
            GlideUtils.loadAvatar(this.mContext, this.ivAvatar, leftAnimEntity.avatar);
            this.tvTips.setText(this.mContext.getString(C14375R.string.fq_nobility_open_left_anim_tips, AppUtils.getNobilityBadgeName(this.mContext, leftAnimEntity.nobilityType)));
            AbstractC18590z.m15325b(500L, TimeUnit.MILLISECONDS, C17730a.m17310a()).subscribe(new AbstractC17742ag<Long>() { // from class: com.tomatolive.library.ui.view.custom.NobilityOpenDanmuView.1
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                }

                public void onNext(Long l) {
                    NobilityOpenDanmuView nobilityOpenDanmuView = NobilityOpenDanmuView.this;
                    nobilityOpenDanmuView.isShowing = true;
                    nobilityOpenDanmuView.startAnim(nobilityOpenDanmuView.rootView, leftAnimEntity.nobilityType);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAnim(View view, int i) {
        int width = view.getWidth();
        long animDuration = getAnimDuration(i) - C6676a.f21793f;
        float f = -width;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.animPropertyName, f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, this.animPropertyName, 0.0f, f);
        ofFloat2.setStartDelay(animDuration);
        this.animatorSet.play(ofFloat).before(ofFloat2);
        this.animatorSet.setDuration(C6676a.f21793f);
        this.animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.tomatolive.library.ui.view.custom.NobilityOpenDanmuView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                NobilityOpenDanmuView.this.startAnim();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                NobilityOpenDanmuView.this.endAnim();
            }
        });
        this.animatorSet.start();
    }

    @AbstractC0242p
    private int getAvatarBgDrawableRes(int i) {
        switch (i) {
            case 1:
                return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_1;
            case 2:
                return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_2;
            case 3:
                return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_3;
            case 4:
                return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_4;
            case 5:
                return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_5;
            case 6:
                return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_6;
            case 7:
                return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_7;
            default:
                return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_1;
        }
    }

    private void initViewTopPaddingLayoutParams(View view, int i) {
        view.setPadding(0, C3697q.m58303a(getAvatarBgTopPadding(i)), 0, 0);
    }
}
