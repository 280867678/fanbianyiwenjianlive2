package com.sunfusheng.marqueeview;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.AnimRes;
import androidx.core.content.res.ResourcesCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class MarqueeView<T> extends ViewFlipper {
    private static final int DIRECTION_BOTTOM_TO_TOP = 0;
    private static final int DIRECTION_LEFT_TO_RIGHT = 3;
    private static final int DIRECTION_RIGHT_TO_LEFT = 2;
    private static final int DIRECTION_TOP_TO_BOTTOM = 1;
    private static final int GRAVITY_CENTER = 1;
    private static final int GRAVITY_LEFT = 0;
    private static final int GRAVITY_RIGHT = 2;
    private int animDuration;
    private int direction;
    private int gravity;
    private boolean hasSetAnimDuration;
    @AnimRes
    private int inAnimResId;
    private int interval;
    private boolean isAnimStart;
    private OnAnimationEndListener mOnAnimationEndListener;
    private List<T> messages;
    private OnItemClickListener onItemClickListener;
    @AnimRes
    private int outAnimResId;
    private int position;
    private boolean singleLine;
    private int textColor;
    private int textSize;
    private Typeface typeface;

    public interface OnAnimationEndListener {
        void setEndClick();
    }

    public interface OnItemClickListener {
        void onItemClick(int i, TextView textView);
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.interval = 3000;
        this.hasSetAnimDuration = false;
        this.animDuration = 1000;
        this.textSize = 14;
        this.textColor = -16777216;
        this.singleLine = false;
        this.gravity = 19;
        this.direction = 0;
        this.inAnimResId = R.anim.anim_bottom_in;
        this.outAnimResId = R.anim.anim_top_out;
        this.messages = new ArrayList();
        this.isAnimStart = false;
        init(context, attributeSet, 0);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.MarqueeViewStyle, i, 0);
        this.interval = attributeSet.getInteger(R.styleable.MarqueeViewStyle_mvInterval, this.interval);
        this.hasSetAnimDuration = attributeSet.hasValue(R.styleable.MarqueeViewStyle_mvAnimDuration);
        this.animDuration = attributeSet.getInteger(R.styleable.MarqueeViewStyle_mvAnimDuration, this.animDuration);
        this.singleLine = attributeSet.getBoolean(R.styleable.MarqueeViewStyle_mvSingleLine, false);
        if (attributeSet.hasValue(R.styleable.MarqueeViewStyle_mvTextSize) != 0) {
            this.textSize = (int) attributeSet.getDimension(R.styleable.MarqueeViewStyle_mvTextSize, (float) this.textSize);
            this.textSize = Utils.px2sp(context, (float) this.textSize);
        }
        this.textColor = attributeSet.getColor(R.styleable.MarqueeViewStyle_mvTextColor, this.textColor);
        i = attributeSet.getResourceId(R.styleable.MarqueeViewStyle_mvFont, 0);
        if (i != 0) {
            this.typeface = ResourcesCompat.getFont(context, i);
        }
        context = attributeSet.getInt(R.styleable.MarqueeViewStyle_mvGravity, 0);
        if (context == null) {
            this.gravity = 19;
        } else if (context == 1) {
            this.gravity = 17;
        } else if (context == 2) {
            this.gravity = 21;
        }
        if (attributeSet.hasValue(R.styleable.MarqueeViewStyle_mvDirection) != null) {
            this.direction = attributeSet.getInt(R.styleable.MarqueeViewStyle_mvDirection, this.direction);
            context = this.direction;
            if (context == null) {
                this.inAnimResId = R.anim.anim_bottom_in;
                this.outAnimResId = R.anim.anim_top_out;
            } else if (context == 1) {
                this.inAnimResId = R.anim.anim_top_in;
                this.outAnimResId = R.anim.anim_bottom_out;
            } else if (context == 2) {
                this.inAnimResId = R.anim.anim_right_in;
                this.outAnimResId = R.anim.anim_left_out;
            } else if (context == 3) {
                this.inAnimResId = R.anim.anim_left_in;
                this.outAnimResId = R.anim.anim_right_out;
            }
        } else {
            this.inAnimResId = R.anim.anim_bottom_in;
            this.outAnimResId = R.anim.anim_top_out;
        }
        attributeSet.recycle();
        setFlipInterval(this.interval);
    }

    public void startWithText(String str) {
        startWithText(str, this.inAnimResId, this.outAnimResId);
    }

    public void startWithText(final String str, @AnimRes final int i, @AnimRes final int i2) {
        if (!TextUtils.isEmpty(str)) {
            getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    if (VERSION.SDK_INT >= 16) {
                        MarqueeView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    } else {
                        MarqueeView.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                    MarqueeView.this.startWithFixedWidth(str, i, i2);
                }
            });
        }
    }

    private void startWithFixedWidth(String str, @AnimRes int i, @AnimRes int i2) {
        int length = str.length();
        int px2dip = Utils.px2dip(getContext(), (float) getWidth());
        if (px2dip != 0) {
            px2dip /= this.textSize;
            Collection arrayList = new ArrayList();
            if (length <= px2dip) {
                arrayList.add(str);
            } else {
                int i3 = 0;
                int i4 = (length / px2dip) + (length % px2dip != 0 ? 1 : 0);
                while (i3 < i4) {
                    int i5 = i3 * px2dip;
                    i3++;
                    int i6 = i3 * px2dip;
                    if (i6 >= length) {
                        i6 = length;
                    }
                    arrayList.add(str.substring(i5, i6));
                }
            }
            if (this.messages == null) {
                this.messages = new ArrayList();
            }
            this.messages.clear();
            this.messages.addAll(arrayList);
            postStart(i, i2);
            return;
        }
        throw new RuntimeException("Please set the width of MarqueeView !");
    }

    public void startWithList(List<T> list) {
        startWithList(list, this.inAnimResId, this.outAnimResId);
    }

    public void startWithList(List<T> list, @AnimRes int i, @AnimRes int i2) {
        if (!Utils.isEmpty(list)) {
            setMessages(list);
            postStart(i, i2);
        }
    }

    private void postStart(@AnimRes final int i, @AnimRes final int i2) {
        post(new Runnable() {
            public void run() {
                MarqueeView.this.start(i, i2);
            }
        });
    }

    private void start(@AnimRes int i, @AnimRes int i2) {
        removeAllViews();
        clearAnimation();
        List list = this.messages;
        if (list == null || list.isEmpty()) {
            throw new RuntimeException("The messages cannot be empty!");
        }
        this.position = 0;
        addView(createTextView(this.messages.get(this.position)));
        if (this.messages.size() > 1) {
            setInAndOutAnimation(i, i2);
            startFlipping();
        }
        if (getInAnimation() != 0) {
            getInAnimation().setAnimationListener(new AnimationListener() {
                public void onAnimationRepeat(Animation animation) {
                }

                public void onAnimationStart(Animation animation) {
                    if (MarqueeView.this.isAnimStart) {
                        animation.cancel();
                    }
                    MarqueeView.this.isAnimStart = true;
                }

                public void onAnimationEnd(Animation animation) {
                    MarqueeView.this.position = MarqueeView.this.position + 1;
                    if (MarqueeView.this.position >= MarqueeView.this.messages.size()) {
                        MarqueeView.this.position = 0;
                    }
                    animation = MarqueeView.this;
                    animation = animation.createTextView(animation.messages.get(MarqueeView.this.position));
                    if (animation.getParent() == null) {
                        MarqueeView.this.addView(animation);
                    }
                    MarqueeView.this.isAnimStart = false;
                    if (MarqueeView.this.mOnAnimationEndListener != null) {
                        MarqueeView.this.mOnAnimationEndListener.setEndClick();
                    }
                }
            });
        }
    }

    private TextView createTextView(T t) {
        TextView textView = (TextView) getChildAt((getDisplayedChild() + 1) % 3);
        if (textView == null) {
            textView = new TextView(getContext());
            textView.setGravity(this.gravity | 16);
            textView.setTextColor(this.textColor);
            textView.setTextSize((float) this.textSize);
            textView.setIncludeFontPadding(true);
            textView.setSingleLine(this.singleLine);
            if (this.singleLine) {
                textView.setMaxLines(1);
                textView.setEllipsize(TruncateAt.END);
            }
            Typeface typeface = this.typeface;
            if (typeface != null) {
                textView.setTypeface(typeface);
            }
            textView.setOnClickListener(new OnClickListener() {
                public void onClick(View view) {
                    if (MarqueeView.this.onItemClickListener != null) {
                        MarqueeView.this.onItemClickListener.onItemClick(MarqueeView.this.getPosition(), (TextView) view);
                    }
                }
            });
        }
        t = t instanceof CharSequence ? (CharSequence) t : t instanceof IMarqueeItem ? ((IMarqueeItem) t).marqueeMessage() : "";
        textView.setText(t);
        textView.setTag(Integer.valueOf(this.position));
        return textView;
    }

    public int getPosition() {
        return ((Integer) getCurrentView().getTag()).intValue();
    }

    public List<T> getMessages() {
        return this.messages;
    }

    public void setMessages(List<T> list) {
        this.messages = list;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

    public void setOnAnimationEndClickListener(OnAnimationEndListener onAnimationEndListener) {
        this.mOnAnimationEndListener = onAnimationEndListener;
    }

    private void setInAndOutAnimation(@AnimRes int i, @AnimRes int i2) {
        i = AnimationUtils.loadAnimation(getContext(), i);
        if (this.hasSetAnimDuration) {
            i.setDuration((long) this.animDuration);
        }
        setInAnimation(i);
        i = AnimationUtils.loadAnimation(getContext(), i2);
        if (this.hasSetAnimDuration != 0) {
            i.setDuration((long) this.animDuration);
        }
        setOutAnimation(i);
    }

    public void setTypeface(Typeface typeface) {
        this.typeface = typeface;
    }
}
