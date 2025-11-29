package com.tencent.qcloud.tim.uikit.component.face;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.qcloud.tim.uikit.C4267R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class EmojiIndicatorView extends LinearLayout {
    private Bitmap bmpNomal;
    private Bitmap bmpSelect;
    private Context mContext;
    private int mHeight;
    private ArrayList<ImageView> mImageViews;
    private int mMaxHeight;
    private AnimatorSet mPlayByInAnimatorSet;
    private AnimatorSet mPlayByOutAnimatorSet;
    private AnimatorSet mPlayToAnimatorSet;

    public EmojiIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHeight = 16;
        this.mContext = context;
        setOrientation(0);
        this.mMaxHeight = FaceManager.dip2px(this.mContext, this.mHeight);
        this.bmpSelect = BitmapFactory.decodeResource(getResources(), C4267R.C4268drawable.indicator_point_select);
        this.bmpNomal = BitmapFactory.decodeResource(getResources(), C4267R.C4268drawable.indicator_point_nomal);
    }

    public EmojiIndicatorView(Context context) {
        this(context, null);
    }

    public void init(int i) {
        this.mImageViews = new ArrayList<>();
        removeAllViews();
        for (int i2 = 0; i2 < i; i2++) {
            RelativeLayout relativeLayout = new RelativeLayout(this.mContext);
            int i3 = this.mMaxHeight;
            ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(13);
            ImageView imageView = new ImageView(this.mContext);
            if (i2 == 0) {
                imageView.setImageBitmap(this.bmpSelect);
                relativeLayout.addView(imageView, layoutParams2);
            } else {
                imageView.setImageBitmap(this.bmpNomal);
                relativeLayout.addView(imageView, layoutParams2);
            }
            addView(relativeLayout, layoutParams);
            this.mImageViews.add(imageView);
        }
    }

    public void setIndicatorCount(int i) {
        ArrayList<ImageView> arrayList = this.mImageViews;
        if (arrayList != null && i <= arrayList.size()) {
            for (int i2 = 0; i2 < this.mImageViews.size(); i2++) {
                if (i2 >= i) {
                    this.mImageViews.get(i2).setVisibility(8);
                    ((View) this.mImageViews.get(i2).getParent()).setVisibility(8);
                } else {
                    this.mImageViews.get(i2).setVisibility(0);
                    ((View) this.mImageViews.get(i2).getParent()).setVisibility(0);
                }
            }
        }
    }

    public void playTo(int i) {
        Iterator<ImageView> it2 = this.mImageViews.iterator();
        while (it2.hasNext()) {
            it2.next().setImageBitmap(this.bmpNomal);
        }
        this.mImageViews.get(i).setImageBitmap(this.bmpSelect);
        ImageView imageView = this.mImageViews.get(i);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "scaleX", 0.25f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "scaleY", 0.25f, 1.0f);
        AnimatorSet animatorSet = this.mPlayToAnimatorSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mPlayToAnimatorSet.cancel();
            this.mPlayToAnimatorSet = null;
        }
        this.mPlayToAnimatorSet = new AnimatorSet();
        this.mPlayToAnimatorSet.play(ofFloat).with(ofFloat2);
        this.mPlayToAnimatorSet.setDuration(100L);
        this.mPlayToAnimatorSet.start();
    }

    public void playBy(int i, int i2) {
        boolean z = false;
        if (i < 0 || i2 < 0 || i2 == i) {
            i = 0;
            i2 = 0;
        }
        if (i < 0) {
            i = 0;
            i2 = 0;
            z = true;
        }
        final ImageView imageView = this.mImageViews.get(i);
        final ImageView imageView2 = this.mImageViews.get(i2);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 0.25f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 0.25f);
        AnimatorSet animatorSet = this.mPlayByOutAnimatorSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mPlayByOutAnimatorSet.cancel();
            this.mPlayByOutAnimatorSet = null;
        }
        this.mPlayByOutAnimatorSet = new AnimatorSet();
        this.mPlayByOutAnimatorSet.play(ofFloat).with(ofFloat2);
        this.mPlayByOutAnimatorSet.setDuration(100L);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView2, "scaleX", 0.25f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView2, "scaleY", 0.25f, 1.0f);
        AnimatorSet animatorSet2 = this.mPlayByInAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.mPlayByInAnimatorSet.cancel();
            this.mPlayByInAnimatorSet = null;
        }
        this.mPlayByInAnimatorSet = new AnimatorSet();
        this.mPlayByInAnimatorSet.play(ofFloat3).with(ofFloat4);
        this.mPlayByInAnimatorSet.setDuration(100L);
        if (z) {
            this.mPlayByInAnimatorSet.start();
            return;
        }
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.tencent.qcloud.tim.uikit.component.face.EmojiIndicatorView.1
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
                imageView.setImageBitmap(EmojiIndicatorView.this.bmpNomal);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f);
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f);
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.play(ofFloat5).with(ofFloat6);
                animatorSet3.start();
                imageView2.setImageBitmap(EmojiIndicatorView.this.bmpSelect);
                EmojiIndicatorView.this.mPlayByInAnimatorSet.start();
            }
        });
        this.mPlayByOutAnimatorSet.start();
    }
}
