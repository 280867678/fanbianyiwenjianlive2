package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public class GuardOpenDanmuView extends LeftAnimView {
    private long animDuration;
    private ImageView ivAvatar;
    private View rlBg;
    private View rootView;
    private TextView tvName;
    private TextView tvTip;

    public GuardOpenDanmuView(Context context) {
        this(context, null);
    }

    public GuardOpenDanmuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GuardOpenDanmuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.animDuration = 6000;
    }

    public void initView(Context context) {
        this.animType = ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE;
        this.rootView = RelativeLayout.inflate(context, R.layout.fq_layout_open_guard_anim_view, this);
        this.rlBg = findViewById(R.id.fq_rl_name_bg);
        this.ivAvatar = (ImageView) findViewById(R.id.iv_avatar);
        this.tvName = (TextView) findViewById(R.id.fq_name);
        this.tvTip = (TextView) findViewById(R.id.fq_tv_open_guard_tip);
        setRootViewVisibility(4);
        this.tvName.setSelected(true);
    }

    public void addItemInfo(LeftAnimEntity leftAnimEntity) {
        if (leftAnimEntity != null) {
            this.leftAnimEntity = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.animType;
            this.tvName.setText(leftAnimEntity.userName);
            int i = R.color.fq_guard_mouth_text_bg;
            int i2 = R.drawable.fq_ic_guard_mouth_open_tip;
            String str = leftAnimEntity.guardType;
            int i3 = -1;
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        i3 = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        i3 = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        i3 = 2;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i3 == 0) {
                str = this.mContext.getString(R.string.fq_guard_week);
            } else if (i3 == 1) {
                str = this.mContext.getString(R.string.fq_guard_month);
            } else if (i3 == 2) {
                String string = this.mContext.getString(R.string.fq_guard_year);
                this.animDuration = 10000;
                i2 = R.color.fq_guard_year_text_bg;
                str = string;
                i = i2;
                i2 = R.drawable.fq_ic_guard_year_open_tip;
            } else {
                return;
            }
            String string2 = this.mContext.getString(R.string.fq_open_guard_tip);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(str);
            CharSequence spannableString = new SpannableString(stringBuilder.toString());
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, i)), string2.length(), spannableString.length(), 33);
            this.tvTip.setText(spannableString);
            this.rlBg.setBackgroundResource(i2);
            GlideUtils.loadAvatar(this.mContext, this.ivAvatar, leftAnimEntity.avatar, R.drawable.fq_ic_placeholder_avatar);
            Observable.timer(500, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() {
                public void onComplete() {
                }

                public void onError(Throwable th) {
                }

                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(Long l) {
                    l = GuardOpenDanmuView.this;
                    l.isShowing = false;
                    l.startAnim(l.rootView);
                }
            });
        }
    }

    private void startAnim(View view) {
        int width = view.getWidth();
        long j = this.animDuration - 2000;
        String str = this.animPropertyName;
        r7 = new float[2];
        r7[0] = (float) (-width);
        r7[1] = 0.0f;
        Animator ofFloat = ObjectAnimator.ofFloat(view, str, r7);
        view = ObjectAnimator.ofFloat(view, this.animPropertyName, new float[]{0.0f, r0});
        view.setStartDelay(j);
        this.animatorSet.play(ofFloat).before(view);
        this.animatorSet.setDuration(2000);
        this.animatorSet.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                GuardOpenDanmuView.this.startAnim();
            }

            public void onAnimationEnd(Animator animator) {
                GuardOpenDanmuView.this.endAnim();
            }
        });
        this.animatorSet.start();
    }
}
