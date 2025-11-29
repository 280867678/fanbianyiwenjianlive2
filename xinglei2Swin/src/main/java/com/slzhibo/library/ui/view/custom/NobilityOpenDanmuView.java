package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public class NobilityOpenDanmuView extends LeftAnimView {
    private RelativeLayout alAvatarBg;
    private ImageView ivAvatar;
    private ImageView ivBadge;
    private View rootView;
    private TextView tvName;
    private TextView tvTips;

    private long getAnimDuration(int i) {
        long j = 6000;
        switch (i) {
            case 1:
                break;
            case 2:
                j = 10000;
                break;
            case 3:
                return 12000;
            case 4:
                return 14000;
            case 5:
                return 16000;
            case 6:
                return 18000;
            case 7:
                return 20000;
            default:
                return 6000;
        }
        return j;
    }

    private int getAvatarBgTopPadding(int i) {
        return i != 6 ? i != 7 ? 17 : 23 : 20;
    }

    public NobilityOpenDanmuView(Context context) {
        super(context);
    }

    public NobilityOpenDanmuView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void initView(Context context) {
        this.animType = ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE;
        this.rootView = RelativeLayout.inflate(context, R.layout.fq_layout_open_nobility_anim_view, this);
        this.alAvatarBg = (RelativeLayout) findViewById(R.id.rl_nobility_avatar_bg);
        this.tvName = (TextView) findViewById(R.id.tv_name);
        this.tvTips = (TextView) findViewById(R.id.tv_tips);
        this.ivAvatar = (ImageView) findViewById(R.id.iv_avatar);
        this.ivBadge = (ImageView) findViewById(R.id.iv_badge);
        setRootViewVisibility(4);
        this.tvName.setSelected(true);
    }

    public void addItemInfo(final LeftAnimEntity leftAnimEntity) {
        if (leftAnimEntity != null) {
            this.leftAnimEntity = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.animType;
            this.tvName.setText(leftAnimEntity.userName);
            this.alAvatarBg.setBackgroundResource(getAvatarBgDrawableRes(leftAnimEntity.nobilityType));
            this.ivBadge.setImageResource(AppUtils.getNobilityBadgeDrawableRes(leftAnimEntity.nobilityType));
            initViewTopPaddingLayoutParams(this.alAvatarBg, leftAnimEntity.nobilityType);
            this.tvName.setTextColor(ContextCompat.getColor(this.mContext, leftAnimEntity.nobilityType == 7 ? R.color.fq_nobility_red : R.color.fq_text_white_color));
            this.tvTips.setTextColor(ContextCompat.getColor(this.mContext, leftAnimEntity.nobilityType == 7 ? R.color.fq_nobility_red : R.color.fq_text_white_color));
            GlideUtils.loadAvatar(this.mContext, this.ivAvatar, leftAnimEntity.avatar);
            this.tvTips.setText(this.mContext.getString(R.string.fq_nobility_open_left_anim_tips, new Object[]{AppUtils.getNobilityBadgeName(r1, leftAnimEntity.nobilityType)}));
            Observable.timer(500, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(Long l) {
                    l = NobilityOpenDanmuView.this;
                    l.isShowing = true;
                    l.startAnim(l.rootView, leftAnimEntity.nobilityType);
                }
            });
        }
    }

    private void startAnim(View view, int i) {
        int width = view.getWidth();
        long animDuration = getAnimDuration(i) - 2000;
        i = this.animPropertyName;
        r6 = new float[2];
        r6[0] = (float) (-width);
        r6[1] = 0.0f;
        i = ObjectAnimator.ofFloat(view, i, r6);
        view = ObjectAnimator.ofFloat(view, this.animPropertyName, new float[]{0.0f, r0});
        view.setStartDelay(animDuration);
        this.animatorSet.play(i).before(view);
        this.animatorSet.setDuration(2000);
        this.animatorSet.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                NobilityOpenDanmuView.this.startAnim();
            }

            public void onAnimationEnd(Animator animator) {
                NobilityOpenDanmuView.this.endAnim();
            }
        });
        this.animatorSet.start();
    }

    @DrawableRes
    private int getAvatarBgDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_open_avatar_bg_1;
            case 2:
                return R.drawable.fq_ic_nobility_open_avatar_bg_2;
            case 3:
                return R.drawable.fq_ic_nobility_open_avatar_bg_3;
            case 4:
                return R.drawable.fq_ic_nobility_open_avatar_bg_4;
            case 5:
                return R.drawable.fq_ic_nobility_open_avatar_bg_5;
            case 6:
                return R.drawable.fq_ic_nobility_open_avatar_bg_6;
            case 7:
                return R.drawable.fq_ic_nobility_open_avatar_bg_7;
            default:
                return R.drawable.fq_ic_nobility_open_avatar_bg_1;
        }
    }

    private void initViewTopPaddingLayoutParams(View view, int i) {
        view.setPadding(0, ConvertUtils.dp2px((float) getAvatarBgTopPadding(i)), 0, 0);
    }
}
