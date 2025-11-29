package com.tomatolive.library.p400ui.view.custom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LeftAnimEntity;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.view.custom.GuardOpenDanmuView */
/* loaded from: classes5.dex */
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
        this.animDuration = 6000L;
    }

    @Override // com.tomatolive.library.p400ui.view.custom.LeftAnimView
    public void initView(Context context) {
        this.animType = ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE;
        this.rootView = inflate(context, C14375R.C14379layout.fq_layout_open_guard_anim_view, this);
        this.rlBg = findViewById(C14375R.C14378id.fq_rl_name_bg);
        this.ivAvatar = (ImageView) findViewById(C14375R.C14378id.iv_avatar);
        this.tvName = (TextView) findViewById(C14375R.C14378id.fq_name);
        this.tvTip = (TextView) findViewById(C14375R.C14378id.fq_tv_open_guard_tip);
        setRootViewVisibility(4);
        this.tvName.setSelected(true);
    }

    @Override // com.tomatolive.library.p400ui.view.custom.LeftAnimView
    public void addItemInfo(LeftAnimEntity leftAnimEntity) {
        String str;
        if (leftAnimEntity != null) {
            this.leftAnimEntity = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.animType;
            this.tvName.setText(leftAnimEntity.userName);
            int i = C14375R.color.fq_guard_mouth_text_bg;
            int i2 = C14375R.C14377drawable.fq_ic_guard_mouth_open_tip;
            String str2 = leftAnimEntity.guardType;
            char c = 65535;
            switch (str2.hashCode()) {
                case 49:
                    if (str2.equals("1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str2.equals("2")) {
                        c = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str2.equals("3")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                str = this.mContext.getString(C14375R.string.fq_guard_week);
            } else if (c == 1) {
                str = this.mContext.getString(C14375R.string.fq_guard_month);
            } else if (c == 2) {
                str = this.mContext.getString(C14375R.string.fq_guard_year);
                this.animDuration = 10000L;
                i = C14375R.color.fq_guard_year_text_bg;
                i2 = C14375R.C14377drawable.fq_ic_guard_year_open_tip;
            } else {
                return;
            }
            String string = this.mContext.getString(C14375R.string.fq_open_guard_tip);
            SpannableString spannableString = new SpannableString(string + str);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, i)), string.length(), spannableString.length(), 33);
            this.tvTip.setText(spannableString);
            this.rlBg.setBackgroundResource(i2);
            GlideUtils.loadAvatar(this.mContext, this.ivAvatar, leftAnimEntity.avatar, C14375R.C14377drawable.fq_ic_placeholder_avatar);
            AbstractC18590z.m15325b(500L, TimeUnit.MILLISECONDS, C17730a.m17310a()).subscribe(new AbstractC17742ag<Long>() { // from class: com.tomatolive.library.ui.view.custom.GuardOpenDanmuView.1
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
                    GuardOpenDanmuView guardOpenDanmuView = GuardOpenDanmuView.this;
                    guardOpenDanmuView.isShowing = false;
                    guardOpenDanmuView.startAnim(guardOpenDanmuView.rootView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAnim(View view) {
        int width = view.getWidth();
        long j = this.animDuration - C6676a.f21793f;
        float f = -width;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.animPropertyName, f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, this.animPropertyName, 0.0f, f);
        ofFloat2.setStartDelay(j);
        this.animatorSet.play(ofFloat).before(ofFloat2);
        this.animatorSet.setDuration(C6676a.f21793f);
        this.animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.tomatolive.library.ui.view.custom.GuardOpenDanmuView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                GuardOpenDanmuView.this.startAnim();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                GuardOpenDanmuView.this.endAnim();
            }
        });
        this.animatorSet.start();
    }
}
