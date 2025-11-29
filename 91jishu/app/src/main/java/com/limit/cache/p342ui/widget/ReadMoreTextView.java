package com.limit.cache.p342ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.C0464b;
import com.limit.cache.R$styleable;
import com.p481cw.p482x173d658.R;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.widget.ReadMoreTextView */
/* loaded from: classes.dex */
public class ReadMoreTextView extends AppCompatTextView {

    /* renamed from: e */
    private CharSequence f24571e;

    /* renamed from: f */
    private TextView.BufferType f24572f;

    /* renamed from: g */
    private boolean f24573g;

    /* renamed from: h */
    private int f24574h;

    /* renamed from: i */
    private CharSequence f24575i;

    /* renamed from: j */
    private CharSequence f24576j;

    /* renamed from: k */
    private C6133b f24577k;

    /* renamed from: l */
    private int f24578l;

    /* renamed from: m */
    private boolean f24579m;

    /* renamed from: n */
    private int f24580n;

    /* renamed from: o */
    private int f24581o;

    /* renamed from: p */
    private int f24582p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.widget.ReadMoreTextView$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC6132a implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC6132a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver = ReadMoreTextView.this.getViewTreeObserver();
            if (Build.VERSION.SDK_INT >= 16) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            } else {
                viewTreeObserver.removeGlobalOnLayoutListener(this);
            }
            ReadMoreTextView.this.m5231n();
            ReadMoreTextView.this.m5230o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.ReadMoreTextView$b */
    /* loaded from: classes.dex */
    public class C6133b extends ClickableSpan {
        private C6133b() {
        }

        /* synthetic */ C6133b(ReadMoreTextView readMoreTextView, ViewTreeObserver$OnGlobalLayoutListenerC6132a viewTreeObserver$OnGlobalLayoutListenerC6132a) {
            this();
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ReadMoreTextView readMoreTextView = ReadMoreTextView.this;
            readMoreTextView.f24573g = !readMoreTextView.f24573g;
            ReadMoreTextView.this.m5230o();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(ReadMoreTextView.this.f24578l);
        }
    }

    public ReadMoreTextView(Context context) {
        this(context, null);
    }

    public ReadMoreTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24573g = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f22679w1);
        this.f24574h = obtainStyledAttributes.getInt(4, IjkMediaCodecInfo.RANK_SECURE);
        int resourceId = obtainStyledAttributes.getResourceId(2, R.string.read_more);
        int resourceId2 = obtainStyledAttributes.getResourceId(3, R.string.read_less);
        this.f24575i = getResources().getString(resourceId);
        this.f24576j = getResources().getString(resourceId2);
        this.f24582p = obtainStyledAttributes.getInt(5, 3);
        this.f24578l = obtainStyledAttributes.getColor(0, C0464b.m24647b(context, R.color.colorAccent));
        this.f24579m = obtainStyledAttributes.getBoolean(1, true);
        this.f24580n = obtainStyledAttributes.getInt(6, 0);
        obtainStyledAttributes.recycle();
        this.f24577k = new C6133b(this, null);
        m5232m();
        m5230o();
    }

    private CharSequence getDisplayableText() {
        return m5233l(this.f24571e);
    }

    /* renamed from: k */
    private CharSequence m5234k(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        spannableStringBuilder.setSpan(this.f24577k, spannableStringBuilder.length() - charSequence.length(), spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* renamed from: l */
    private CharSequence m5233l(CharSequence charSequence) {
        if (this.f24580n == 1 && charSequence != null && charSequence.length() > this.f24574h) {
            return this.f24573g ? m5229p() : m5228q();
        }
        if (this.f24580n == 0 && charSequence != null && this.f24581o > 0) {
            try {
                if (this.f24573g && getLayout().getLineCount() > this.f24582p) {
                    return m5229p();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return charSequence;
    }

    /* renamed from: m */
    private void m5232m() {
        if (this.f24580n == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6132a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m5231n() {
        int lineEnd;
        try {
            int i = this.f24582p;
            if (i == 0) {
                lineEnd = getLayout().getLineEnd(0);
            } else if (i <= 0 || getLineCount() < this.f24582p) {
                this.f24581o = -1;
                return;
            } else {
                lineEnd = getLayout().getLineEnd(this.f24582p - 1);
            }
            this.f24581o = lineEnd;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m5230o() {
        super.setText(getDisplayableText(), this.f24572f);
        setMovementMethod(LinkMovementMethod.getInstance());
        setHighlightColor(0);
    }

    /* renamed from: p */
    private CharSequence m5229p() {
        int length = this.f24571e.length();
        int i = this.f24580n;
        if (i == 0 ? (length = this.f24581o - ((4 + this.f24575i.length()) + 1)) < 0 : i == 1) {
            length = this.f24574h + 1;
        }
        return m5234k(new SpannableStringBuilder(this.f24571e, 0, length).append((CharSequence) "... ").append(this.f24575i), this.f24575i);
    }

    /* renamed from: q */
    private CharSequence m5228q() {
        if (this.f24579m) {
            CharSequence charSequence = this.f24571e;
            return m5234k(new SpannableStringBuilder(charSequence, 0, charSequence.length()).append(this.f24576j), this.f24576j);
        }
        return this.f24571e;
    }

    public void setColorClickableText(int i) {
        this.f24578l = i;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f24571e = charSequence;
        this.f24572f = bufferType;
        m5230o();
    }

    public void setTrimCollapsedText(CharSequence charSequence) {
        this.f24575i = charSequence;
    }

    public void setTrimExpandedText(CharSequence charSequence) {
        this.f24576j = charSequence;
    }

    public void setTrimLength(int i) {
        this.f24574h = i;
        m5230o();
    }

    public void setTrimLines(int i) {
        this.f24582p = i;
    }

    public void setTrimMode(int i) {
        this.f24580n = i;
    }
}
