package com.wasai.apk.gift;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.wasai.apk.R;
import com.wasai.apk.p428c.GlideCircleTransform;

/* renamed from: com.wasai.apk.gift.b */
/* loaded from: classes2.dex */
public class LPGiftView extends RelativeLayout {

    /* renamed from: a */
    private AnimMessage f22988a;

    public LPGiftView(Context context, AnimMessage animMessage) {
        super(context);
        this.f22988a = animMessage;
        m3981a();
    }

    /* renamed from: a */
    private void m3981a() {
        TranslateAnimation translateAnimation = (TranslateAnimation) AnimationUtils.loadAnimation(getContext(), R.anim.lp_gift_in);
        LayoutInflater.from(getContext()).inflate(R.layout.lp_item_gift_animal, this);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        final MagicTextView magicTextView = (MagicTextView) findViewById(R.id.giftNum);
        ImageView imageView = (ImageView) findViewById(R.id.gift_iv);
        ImageView imageView2 = (ImageView) findViewById(R.id.head_iv);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.parent_rl);
        ((TextView) findViewById(R.id.nick_tv)).setText(this.f22988a.userName);
        if (!this.f22988a.giftType.equals("1")) {
            imageView.setImageResource(R.drawable.ic_gold);
            imageView.setVisibility(0);
        } else if (!TextUtils.isEmpty(this.f22988a.giftImgUrl)) {
            Glide.m11470b(getContext()).m11132a(this.f22988a.giftImgUrl).m11167a(imageView);
            imageView.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.f22988a.headUrl)) {
            Glide.m11470b(getContext()).m11132a(this.f22988a.headUrl).m11396a((Transformation<Bitmap>) new GlideCircleTransform(getContext())).m11167a(imageView2);
        } else {
            imageView2.setImageResource(R.drawable.default_head_img);
        }
        magicTextView.setTag(Integer.valueOf(this.f22988a.giftNum));
        this.f22988a.updateTime = System.currentTimeMillis();
        setTag(this.f22988a);
        relativeLayout.startAnimation(translateAnimation);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.gift.b.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                magicTextView.setText(LPGiftView.this.getContext().getString(R.string.multi) + magicTextView.getTag());
                LPGiftView.this.m3980a(magicTextView);
            }
        });
    }

    /* renamed from: a */
    public void m3980a(final View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.8f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.wasai.apk.gift.b.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ((AnimMessage) LPGiftView.this.getTag()).updateTime = System.currentTimeMillis();
                View view2 = view;
                view2.setTag(Integer.valueOf(((Integer) view2.getTag()).intValue() + 1));
                if (((Integer) view.getTag()).intValue() <= ((AnimMessage) LPGiftView.this.getTag()).giftNum) {
                    ((MagicTextView) view).setText(LPGiftView.this.getContext().getString(R.string.multi) + view.getTag());
                    LPGiftView.this.m3980a(view);
                    return;
                }
                ((AnimMessage) LPGiftView.this.getTag()).isComboAnimationOver = true;
            }
        });
    }
}
