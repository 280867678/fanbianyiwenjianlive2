package com.fanchen.imovie.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ViewFlipper;
import com.fanchen.imovie.util.DisplayUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.List;
import us.ljj.vip01.C5413R;

/* loaded from: classes.dex */
public class MarqueeView extends ViewFlipper {

    /* renamed from: a */
    public boolean f12903a = true;

    /* renamed from: b */
    public int f12904b = TbsReaderView.ReaderCallback.GET_BAR_ANIMATING;

    /* renamed from: c */
    public int f12905c = GSYVideoView.CHANGE_DELAY_TIME;

    /* renamed from: d */
    public OnItemClickListener f12906d;

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        /* renamed from: a */
        void m31494a(int i, View view);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31496a(context, attributeSet, 0);
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.f12906d = onItemClickListener;
    }

    public void setViews(final List<View> list) {
        if (!(list == null || list.size() == 0)) {
            removeAllViews();
            for (final int i = 0; i < list.size(); i++) {
                list.get(i).setOnClickListener(new View.OnClickListener() { // from class: com.fanchen.imovie.view.MarqueeView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (MarqueeView.this.f12906d != null) {
                            OnItemClickListener onItemClickListener = MarqueeView.this.f12906d;
                            int i2 = i;
                            onItemClickListener.m31494a(i2, (View) list.get(i2));
                        }
                    }
                });
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
                marginLayoutParams.leftMargin = DisplayUtil.m31516a(getContext(), 10.0f);
                marginLayoutParams.rightMargin = DisplayUtil.m31516a(getContext(), 10.0f);
                addView(list.get(i), marginLayoutParams);
            }
            startFlipping();
        }
    }

    /* renamed from: a */
    public final void m31496a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.MarqueeViewUp, i, 0);
        this.f12903a = obtainStyledAttributes.getBoolean(2, this.f12903a);
        this.f12904b = obtainStyledAttributes.getInteger(1, this.f12904b);
        this.f12905c = obtainStyledAttributes.getInteger(0, this.f12905c);
        setFlipInterval(this.f12904b);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(this.f12905c);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(this.f12905c);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
        translateAnimation.setDuration(this.f12905c);
        translateAnimation2.setDuration(this.f12905c);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(translateAnimation);
        AnimationSet animationSet2 = new AnimationSet(false);
        animationSet2.addAnimation(translateAnimation2);
        if (this.f12903a) {
            animationSet.addAnimation(alphaAnimation);
            animationSet2.addAnimation(alphaAnimation2);
        }
        setInAnimation(animationSet);
        setOutAnimation(animationSet2);
    }
}
