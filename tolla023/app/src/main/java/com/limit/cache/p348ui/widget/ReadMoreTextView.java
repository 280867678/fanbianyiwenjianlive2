package com.limit.cache.p348ui.widget;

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
import com.p490wr.p491xf0493707.R;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.widget.ReadMoreTextView */
/* loaded from: classes.dex */
public class ReadMoreTextView extends AppCompatTextView {

    /* renamed from: e */
    private CharSequence f25317e;

    /* renamed from: f */
    private TextView.BufferType f25318f;

    /* renamed from: g */
    private boolean f25319g;

    /* renamed from: h */
    private int f25320h;

    /* renamed from: i */
    private CharSequence f25321i;

    /* renamed from: j */
    private CharSequence f25322j;

    /* renamed from: k */
    private C6474b f25323k;

    /* renamed from: l */
    private int f25324l;

    /* renamed from: m */
    private boolean f25325m;

    /* renamed from: n */
    private int f25326n;

    /* renamed from: o */
    private int f25327o;

    /* renamed from: p */
    private int f25328p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.widget.ReadMoreTextView$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC6473a implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC6473a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver = ReadMoreTextView.this.getViewTreeObserver();
            if (Build.VERSION.SDK_INT >= 16) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            } else {
                viewTreeObserver.removeGlobalOnLayoutListener(this);
            }
            ReadMoreTextView.this.m5361n();
            ReadMoreTextView.this.m5360o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.ReadMoreTextView$b */
    /* loaded from: classes.dex */
    public class C6474b extends ClickableSpan {
        private C6474b() {
        }

        /* synthetic */ C6474b(ReadMoreTextView readMoreTextView, ViewTreeObserver$OnGlobalLayoutListenerC6473a viewTreeObserver$OnGlobalLayoutListenerC6473a) {
            this();
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ReadMoreTextView readMoreTextView = ReadMoreTextView.this;
            readMoreTextView.f25319g = !readMoreTextView.f25319g;
            ReadMoreTextView.this.m5360o();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(ReadMoreTextView.this.f25324l);
        }
    }

    public ReadMoreTextView(Context context) {
        this(context, null);
    }

    public ReadMoreTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25319g = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f22873x1);
        this.f25320h = obtainStyledAttributes.getInt(4, IjkMediaCodecInfo.RANK_SECURE);
        int resourceId = obtainStyledAttributes.getResourceId(2, R.string.read_more);
        int resourceId2 = obtainStyledAttributes.getResourceId(3, R.string.read_less);
        this.f25321i = getResources().getString(resourceId);
        this.f25322j = getResources().getString(resourceId2);
        this.f25328p = obtainStyledAttributes.getInt(5, 3);
        this.f25324l = obtainStyledAttributes.getColor(0, C0464b.m25682b(context, R.color.colorAccent));
        this.f25325m = obtainStyledAttributes.getBoolean(1, true);
        this.f25326n = obtainStyledAttributes.getInt(6, 0);
        obtainStyledAttributes.recycle();
        this.f25323k = new C6474b(this, null);
        m5362m();
        m5360o();
    }

    private CharSequence getDisplayableText() {
        return m5363l(this.f25317e);
    }

    /* renamed from: k */
    private CharSequence m5364k(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        spannableStringBuilder.setSpan(this.f25323k, spannableStringBuilder.length() - charSequence.length(), spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* renamed from: l */
    private CharSequence m5363l(CharSequence charSequence) {
        if (this.f25326n == 1 && charSequence != null && charSequence.length() > this.f25320h) {
            return this.f25319g ? m5359p() : m5358q();
        }
        if (this.f25326n == 0 && charSequence != null && this.f25327o > 0) {
            try {
                if (this.f25319g && getLayout().getLineCount() > this.f25328p) {
                    return m5359p();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return charSequence;
    }

    /* renamed from: m */
    private void m5362m() {
        if (this.f25326n == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6473a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m5361n() {
        int lineEnd;
        try {
            int i = this.f25328p;
            if (i == 0) {
                lineEnd = getLayout().getLineEnd(0);
            } else if (i <= 0 || getLineCount() < this.f25328p) {
                this.f25327o = -1;
                return;
            } else {
                lineEnd = getLayout().getLineEnd(this.f25328p - 1);
            }
            this.f25327o = lineEnd;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m5360o() {
        super.setText(getDisplayableText(), this.f25318f);
        setMovementMethod(LinkMovementMethod.getInstance());
        setHighlightColor(0);
    }

    /* renamed from: p */
    private CharSequence m5359p() {
        int length = this.f25317e.length();
        int i = this.f25326n;
        if (i == 0 ? (length = this.f25327o - ((4 + this.f25321i.length()) + 1)) < 0 : i == 1) {
            length = this.f25320h + 1;
        }
        return m5364k(new SpannableStringBuilder(this.f25317e, 0, length).append((CharSequence) "... ").append(this.f25321i), this.f25321i);
    }

    /* renamed from: q */
    private CharSequence m5358q() {
        if (this.f25325m) {
            CharSequence charSequence = this.f25317e;
            return m5364k(new SpannableStringBuilder(charSequence, 0, charSequence.length()).append(this.f25322j), this.f25322j);
        }
        return this.f25317e;
    }

    public void setColorClickableText(int i) {
        this.f25324l = i;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f25317e = charSequence;
        this.f25318f = bufferType;
        m5360o();
    }

    public void setTrimCollapsedText(CharSequence charSequence) {
        this.f25321i = charSequence;
    }

    public void setTrimExpandedText(CharSequence charSequence) {
        this.f25322j = charSequence;
    }

    public void setTrimLength(int i) {
        this.f25320h = i;
        m5360o();
    }

    public void setTrimLines(int i) {
        this.f25328p = i;
    }

    public void setTrimMode(int i) {
        this.f25326n = i;
    }
}
