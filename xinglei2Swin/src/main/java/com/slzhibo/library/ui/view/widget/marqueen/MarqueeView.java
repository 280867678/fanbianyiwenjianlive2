package com.slzhibo.library.ui.view.widget.marqueen;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.widget.ViewFlipper;
import androidx.annotation.AnimRes;
import androidx.annotation.Nullable;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.marqueen.utli.AnimationListenerAdapter;
import com.slzhibo.library.ui.view.widget.marqueen.utli.OnItemClickListener;
import com.slzhibo.library.ui.view.widget.marqueen.utli.Util;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

public class MarqueeView<T extends View, E> extends ViewFlipper implements Observer {
    private final int DEFAULT_ANIM_RES_IN;
    private final int DEFAULT_ANIM_RES_OUT;
    protected MarqueeFactory<T, E> factory;
    private boolean isJustOnceFlag;
    private final OnClickListener onClickListener;
    private OnItemClickListener<T, E> onItemClickListener;

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.DEFAULT_ANIM_RES_IN = R.anim.fq_anim_marqueen_in_bottom;
        this.DEFAULT_ANIM_RES_OUT = R.anim.fq_anim_marqueen_out_top;
        this.isJustOnceFlag = true;
        this.onClickListener = new OnClickListener() {
            public void onClick(View view) {
                if (MarqueeView.this.onItemClickListener != null) {
                    view = MarqueeView.this.factory;
                    if (view != null && Util.isEmpty(view.getData()) == null) {
                        if (MarqueeView.this.getChildCount() != null) {
                            view = MarqueeView.this.getDisplayedChild();
                            MarqueeView.this.onItemClickListener.onItemClickListener(MarqueeView.this.getCurrentView(), MarqueeView.this.factory.getData().get(view), view);
                            return;
                        }
                    }
                    MarqueeView.this.onItemClickListener.onItemClickListener(null, null, -1);
                }
            }
        };
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        if (getInAnimation() == null || getOutAnimation() == null) {
            setInAnimation(getContext(), this.DEFAULT_ANIM_RES_IN);
            setOutAnimation(getContext(), this.DEFAULT_ANIM_RES_OUT);
        }
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R.styleable.MarqueeView);
        if (attributeSet.hasValue(R.styleable.MarqueeView_marqueeAnimDuration)) {
            long j = (long) attributeSet.getInt(R.styleable.MarqueeView_marqueeAnimDuration, -1);
            getInAnimation().setDuration(j);
            getOutAnimation().setDuration(j);
        }
        attributeSet.recycle();
        setOnClickListener(this.onClickListener);
    }

    public void setAnimDuration(long j) {
        if (getInAnimation() != null) {
            getInAnimation().setDuration(j);
        }
        if (getOutAnimation() != null) {
            getOutAnimation().setDuration(j);
        }
    }

    public void setInAndOutAnim(Animation animation, Animation animation2) {
        setInAnimation(animation);
        setOutAnimation(animation2);
    }

    public void setInAndOutAnim(@AnimRes int i, @AnimRes int i2) {
        setInAnimation(getContext(), i);
        setOutAnimation(getContext(), i2);
    }

    public void setMarqueeFactory(MarqueeFactory<T, E> marqueeFactory) {
        this.factory = marqueeFactory;
        marqueeFactory.attachedToMarqueeView(this);
        refreshChildViews();
    }

    protected void refreshChildViews() {
        try {
            if (getChildCount() > 0) {
                removeAllViews();
            }
            List marqueeViews = this.factory.getMarqueeViews();
            for (int i = 0; i < marqueeViews.size(); i++) {
                addView((View) marqueeViews.get(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Observable observable, Object obj) {
        if (obj != null) {
            if (MarqueeFactory.COMMAND_UPDATE_DATA.equals(obj.toString()) != null) {
                observable = getInAnimation();
                if (observable == null || observable.hasStarted() == null) {
                    refreshChildViews();
                } else {
                    observable.setAnimationListener(new AnimationListenerAdapter() {
                        public void onAnimationEnd(final Animation animation) {
                            MarqueeView.this.post(new Runnable() {
                                public void run() {
                                    MarqueeView.this.refreshChildViews();
                                    Animation animation = animation;
                                    if (animation != null) {
                                        animation.setAnimationListener(null);
                                    }
                                }
                            });
                        }
                    });
                }
            }
        }
    }

    public void setOnClickListener(@Nullable OnClickListener onClickListener) {
        if (this.isJustOnceFlag) {
            super.setOnClickListener(onClickListener);
            this.isJustOnceFlag = null;
            return;
        }
        throw new UnsupportedOperationException("The setOnClickListener method is not supported,please use setOnItemClickListener method.");
    }

    public void setOnItemClickListener(OnItemClickListener<T, E> onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }
}
