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
import com.tomatolive.library.p400ui.view.widget.drawabletext.DrawableTextView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.view.custom.NobilityEnterDanmuView */
/* loaded from: classes5.dex */
public class NobilityEnterDanmuView extends LeftAnimView {
    private RelativeLayout alAvatarBg;
    private ImageView ivAvatar;
    private ImageView ivBadge;
    private View rootView;
    private TextView tvName;
    private DrawableTextView tvTips;

    private int getAnimDuration(int i) {
        if (i == 5 || i == 6 || i != 7) {
        }
        return 6000;
    }

    private int getAvatarBgTopPadding(int i) {
        if (i != 6) {
            return i != 7 ? 17 : 23;
        }
        return 20;
    }

    public NobilityEnterDanmuView(Context context) {
        super(context);
    }

    public NobilityEnterDanmuView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tomatolive.library.p400ui.view.custom.LeftAnimView
    public void initView(Context context) {
        this.animType = ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE;
        this.rootView = inflate(context, C14375R.C14379layout.fq_layout_nobility_enter_anim_view, this);
        this.alAvatarBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_nobility_avatar_bg);
        this.tvName = (TextView) findViewById(C14375R.C14378id.tv_name);
        this.tvTips = (DrawableTextView) findViewById(C14375R.C14378id.tv_tips);
        this.ivAvatar = (ImageView) findViewById(C14375R.C14378id.iv_avatar);
        this.ivBadge = (ImageView) findViewById(C14375R.C14378id.iv_badge);
        setRootViewVisibility(4);
        this.tvName.setSelected(true);
    }

    @Override // com.tomatolive.library.p400ui.view.custom.LeftAnimView
    public void addItemInfo(final LeftAnimEntity leftAnimEntity) {
        int i;
        if (leftAnimEntity != null) {
            this.leftAnimEntity = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.animType;
            this.tvName.setText(leftAnimEntity.userName);
            this.alAvatarBg.setBackgroundResource(getAvatarBgDrawableRes(leftAnimEntity.nobilityType));
            this.ivBadge.setImageResource(AppUtils.getNobilityEnterBadgeDrawableRes(leftAnimEntity.nobilityType));
            initViewTopPaddingLayoutParams(this.alAvatarBg, leftAnimEntity.nobilityType);
            this.tvName.setTextColor(ContextCompat.getColor(this.mContext, leftAnimEntity.nobilityType == 7 ? C14375R.color.fq_nobility_red : C14375R.color.fq_text_white_color));
            GlideUtils.loadAvatar(this.mContext, this.ivAvatar, leftAnimEntity.avatar);
            this.tvTips.setText(this.mContext.getString(C14375R.string.fq_nobility_open_left_anim_enter_tips, AppUtils.getNobilityBadgeName(this.mContext, leftAnimEntity.nobilityType)));
            int i2 = leftAnimEntity.nobilityType;
            if (i2 == 5) {
                i = C14375R.C14377drawable.fq_gradient_gj_shape;
            } else if (i2 != 6) {
                i = i2 != 7 ? -1 : C14375R.C14377drawable.fq_gradient_hd_shape;
            } else {
                i = C14375R.C14377drawable.fq_gradient_gw_shape;
            }
            if (i != -1) {
                this.tvTips.setTextDrawable(ContextCompat.getDrawable(this.mContext, i));
            }
            AbstractC18590z.m15325b(500L, TimeUnit.MILLISECONDS, C17730a.m17310a()).subscribe(new AbstractC17742ag<Long>() { // from class: com.tomatolive.library.ui.view.custom.NobilityEnterDanmuView.1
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
                    NobilityEnterDanmuView nobilityEnterDanmuView = NobilityEnterDanmuView.this;
                    nobilityEnterDanmuView.isShowing = true;
                    nobilityEnterDanmuView.startAnim(nobilityEnterDanmuView.rootView, leftAnimEntity.nobilityType);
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
        this.animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.tomatolive.library.ui.view.custom.NobilityEnterDanmuView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                NobilityEnterDanmuView.this.startAnim();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                NobilityEnterDanmuView.this.endAnim();
            }
        });
        this.animatorSet.start();
    }

    @AbstractC0242p
    private int getAvatarBgDrawableRes(int i) {
        if (i == 5) {
            return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_5;
        }
        if (i == 6) {
            return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_6;
        }
        if (i != 7) {
            return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_1;
        }
        return C14375R.C14377drawable.fq_ic_nobility_open_avatar_bg_7;
    }

    private void initViewTopPaddingLayoutParams(View view, int i) {
        view.setPadding(0, C3697q.m58303a(getAvatarBgTopPadding(i)), 0, 0);
    }
}
