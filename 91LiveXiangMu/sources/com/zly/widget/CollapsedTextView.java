package com.zly.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.annotation.ColorInt;
import android.support.annotation.DrawableRes;
import android.support.annotation.IntRange;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.AppCompatTextView;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.slzhibo.library.utils.ConstantUtils;
import com.zly.utils.CharUtil;

/* loaded from: classes3.dex */
public class CollapsedTextView extends AppCompatTextView implements View.OnClickListener {
    private ExpandedClickableSpan mClickableSpan;
    private Drawable mCollapsedDrawable;
    private int mCollapsedLines;
    private String mCollapsedText;
    private Drawable mExpandedDrawable;
    private String mExpandedText;
    private boolean mIsExpanded;
    private boolean mIsResponseListener;
    private View.OnClickListener mListener;
    private CharSequence mOriginalText;
    private int mShowWidth;
    private boolean mTipsClickable;
    private int mTipsColor;
    private int mTipsGravity;
    private boolean mTipsUnderline;

    public CollapsedTextView(Context context) {
        this(context, null);
    }

    public CollapsedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CollapsedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mClickableSpan = new ExpandedClickableSpan();
        this.mIsResponseListener = true;
        init(context, attributeSet);
        setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsedTextView);
            this.mCollapsedLines = obtainStyledAttributes.getInt(R$styleable.CollapsedTextView_collapsedLines, 4);
            setExpandedText(obtainStyledAttributes.getString(R$styleable.CollapsedTextView_expandedText));
            setCollapsedText(obtainStyledAttributes.getString(R$styleable.CollapsedTextView_collapsedText));
            setExpandedDrawable(obtainStyledAttributes.getDrawable(R$styleable.CollapsedTextView_expandedDrawable));
            setCollapsedDrawable(obtainStyledAttributes.getDrawable(R$styleable.CollapsedTextView_collapsedDrawable));
            this.mTipsGravity = obtainStyledAttributes.getInt(R$styleable.CollapsedTextView_tipsGravity, 0);
            this.mTipsColor = obtainStyledAttributes.getColor(R$styleable.CollapsedTextView_tipsColor, 0);
            this.mTipsUnderline = obtainStyledAttributes.getBoolean(R$styleable.CollapsedTextView_tipsUnderline, false);
            this.mTipsClickable = obtainStyledAttributes.getBoolean(R$styleable.CollapsedTextView_tipsClickable, true);
            obtainStyledAttributes.recycle();
        }
    }

    public void setCollapsedLines(@IntRange(from = 0) int i) {
        this.mCollapsedLines = i;
    }

    public void setExpandedText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "展开全文";
        }
        this.mExpandedText = str;
    }

    public void setCollapsedText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "收起全文";
        }
        this.mCollapsedText = str;
    }

    public void setExpandedDrawableRes(@DrawableRes int i) {
        setExpandedDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public void setExpandedDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mExpandedDrawable = drawable;
            Drawable drawable2 = this.mExpandedDrawable;
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.mExpandedDrawable.getIntrinsicHeight());
        }
    }

    public void setCollapsedDrawableRes(@DrawableRes int i) {
        setCollapsedDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public void setCollapsedDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mCollapsedDrawable = drawable;
            Drawable drawable2 = this.mCollapsedDrawable;
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.mCollapsedDrawable.getIntrinsicHeight());
        }
    }

    public void setTipsGravity(int i) {
        this.mTipsGravity = i;
    }

    public void setTipsColor(@ColorInt int i) {
        this.mTipsColor = i;
    }

    public void setTipsUnderline(boolean z) {
        this.mTipsUnderline = z;
    }

    public void setTipsClickable(boolean z) {
        this.mTipsClickable = z;
    }

    @Override // android.widget.TextView
    public void setText(final CharSequence charSequence, final TextView.BufferType bufferType) {
        if (TextUtils.isEmpty(charSequence) || this.mCollapsedLines == 0) {
            super.setText(charSequence, bufferType);
        } else if (this.mIsExpanded) {
            this.mOriginalText = CharUtil.trimFrom(charSequence);
            formatExpandedText(bufferType);
        } else if (this.mShowWidth == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zly.widget.CollapsedTextView.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    CollapsedTextView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    CollapsedTextView collapsedTextView = CollapsedTextView.this;
                    collapsedTextView.mShowWidth = (collapsedTextView.getWidth() - CollapsedTextView.this.getPaddingLeft()) - CollapsedTextView.this.getPaddingRight();
                    CollapsedTextView.this.formatCollapsedText(bufferType, charSequence);
                }
            });
        } else {
            formatCollapsedText(bufferType, charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void formatCollapsedText(TextView.BufferType bufferType, CharSequence charSequence) {
        float f;
        this.mOriginalText = CharUtil.trimFrom(charSequence);
        Layout layout = getLayout();
        if (layout == null || !layout.getText().equals(this.mOriginalText)) {
            super.setText(this.mOriginalText, bufferType);
            layout = getLayout();
        }
        TextPaint paint = getPaint();
        int lineCount = layout.getLineCount();
        int i = this.mCollapsedLines;
        if (lineCount <= i) {
            super.setText(this.mOriginalText, bufferType);
            return;
        }
        int lineStart = layout.getLineStart(i - 1);
        int lineVisibleEnd = layout.getLineVisibleEnd(this.mCollapsedLines - 1);
        if (this.mTipsGravity == 0) {
            f = paint.measureText("... " + this.mExpandedText);
        } else {
            f = paint.measureText("... ");
        }
        float f2 = (int) f;
        if (layout.getLineWidth(this.mCollapsedLines - 1) + f2 > this.mShowWidth) {
            lineVisibleEnd -= paint.breakText(this.mOriginalText, lineStart, lineVisibleEnd, false, f2, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(this.mOriginalText.subSequence(0, lineVisibleEnd));
        spannableStringBuilder.append("...");
        setSpan(spannableStringBuilder);
        super.setText(spannableStringBuilder, bufferType);
    }

    private void formatExpandedText(TextView.BufferType bufferType) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.mOriginalText);
        setSpan(spannableStringBuilder);
        super.setText(spannableStringBuilder, bufferType);
    }

    private void setSpan(SpannableStringBuilder spannableStringBuilder) {
        int i;
        Drawable drawable;
        if (this.mTipsGravity == 0) {
            spannableStringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        } else {
            spannableStringBuilder.append("\n");
        }
        if (this.mIsExpanded) {
            spannableStringBuilder.append((CharSequence) this.mCollapsedText);
            drawable = this.mCollapsedDrawable;
            i = this.mCollapsedText.length();
        } else {
            spannableStringBuilder.append((CharSequence) this.mExpandedText);
            drawable = this.mExpandedDrawable;
            i = this.mExpandedText.length();
        }
        spannableStringBuilder.setSpan(this.mClickableSpan, spannableStringBuilder.length() - i, spannableStringBuilder.length(), 17);
        if (drawable != null) {
            spannableStringBuilder.setSpan(new ImageSpan(drawable, 1), spannableStringBuilder.length() - i, spannableStringBuilder.length(), 17);
            spannableStringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.mListener = onClickListener;
        super.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!this.mIsResponseListener) {
            this.mIsResponseListener = true;
            return;
        }
        View.OnClickListener onClickListener = this.mListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class ExpandedClickableSpan extends ClickableSpan {
        private ExpandedClickableSpan() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (CollapsedTextView.this.mTipsClickable) {
                CollapsedTextView.this.mIsResponseListener = false;
                CollapsedTextView collapsedTextView = CollapsedTextView.this;
                collapsedTextView.mIsExpanded = !collapsedTextView.mIsExpanded;
                CollapsedTextView collapsedTextView2 = CollapsedTextView.this;
                collapsedTextView2.setText(collapsedTextView2.mOriginalText);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(CollapsedTextView.this.mTipsColor == 0 ? textPaint.linkColor : CollapsedTextView.this.mTipsColor);
            textPaint.setUnderlineText(CollapsedTextView.this.mTipsUnderline);
        }
    }
}
