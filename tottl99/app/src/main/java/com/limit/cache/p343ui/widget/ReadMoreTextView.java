package com.limit.cache.p343ui.widget;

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
import androidx.core.content.C0453b;
import com.limit.cache.R$styleable;
import com.p486fq.p000x2d5a7ca1.R;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.widget.ReadMoreTextView */
/* loaded from: classes.dex */
public class ReadMoreTextView extends AppCompatTextView {

    /* renamed from: e */
    private CharSequence f22419e;

    /* renamed from: f */
    private TextView.BufferType f22420f;

    /* renamed from: g */
    private boolean f22421g;

    /* renamed from: h */
    private int f22422h;

    /* renamed from: i */
    private CharSequence f22423i;

    /* renamed from: j */
    private CharSequence f22424j;

    /* renamed from: k */
    private C6106b f22425k;

    /* renamed from: l */
    private int f22426l;

    /* renamed from: m */
    private boolean f22427m;

    /* renamed from: n */
    private int f22428n;

    /* renamed from: o */
    private int f22429o;

    /* renamed from: p */
    private int f22430p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.widget.ReadMoreTextView$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC6105a implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC6105a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver = ReadMoreTextView.this.getViewTreeObserver();
            if (Build.VERSION.SDK_INT >= 16) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            } else {
                viewTreeObserver.removeGlobalOnLayoutListener(this);
            }
            ReadMoreTextView.this.m26714n();
            ReadMoreTextView.this.m26715o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.ui.widget.ReadMoreTextView$b */
    /* loaded from: classes.dex */
    public class C6106b extends ClickableSpan {
        private C6106b() {
        }

        /* synthetic */ C6106b(ReadMoreTextView readMoreTextView, ViewTreeObserver$OnGlobalLayoutListenerC6105a viewTreeObserver$OnGlobalLayoutListenerC6105a) {
            this();
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ReadMoreTextView readMoreTextView = ReadMoreTextView.this;
            readMoreTextView.f22421g = !readMoreTextView.f22421g;
            ReadMoreTextView.this.m26715o();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(ReadMoreTextView.this.f22426l);
        }
    }

    public ReadMoreTextView(Context context) {
        this(context, null);
    }

    public ReadMoreTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22421g = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f20526w1);
        this.f22422h = obtainStyledAttributes.getInt(4, IjkMediaCodecInfo.RANK_SECURE);
        int resourceId = obtainStyledAttributes.getResourceId(2, R.string.read_more);
        int resourceId2 = obtainStyledAttributes.getResourceId(3, R.string.read_less);
        this.f22423i = getResources().getString(resourceId);
        this.f22424j = getResources().getString(resourceId2);
        this.f22430p = obtainStyledAttributes.getInt(5, 3);
        this.f22426l = obtainStyledAttributes.getColor(0, C0453b.m2466b(context, R.color.colorAccent));
        this.f22427m = obtainStyledAttributes.getBoolean(1, true);
        this.f22428n = obtainStyledAttributes.getInt(6, 0);
        obtainStyledAttributes.recycle();
        this.f22425k = new C6106b(this, null);
        m26713m();
        m26715o();
    }

    private CharSequence getDisplayableText() {
        return m26712l(this.f22419e);
    }

    /* renamed from: k */
    private CharSequence m26711k(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        spannableStringBuilder.setSpan(this.f22425k, spannableStringBuilder.length() - charSequence.length(), spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* renamed from: l */
    private CharSequence m26712l(CharSequence charSequence) {
        if (this.f22428n == 1 && charSequence != null && charSequence.length() > this.f22422h) {
            return this.f22421g ? m26716p() : m26717q();
        }
        if (this.f22428n == 0 && charSequence != null && this.f22429o > 0) {
            try {
                if (this.f22421g && getLayout().getLineCount() > this.f22430p) {
                    return m26716p();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return charSequence;
    }

    /* renamed from: m */
    private void m26713m() {
        if (this.f22428n == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6105a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m26714n() {
        int lineEnd;
        try {
            int i = this.f22430p;
            if (i == 0) {
                lineEnd = getLayout().getLineEnd(0);
            } else if (i <= 0 || getLineCount() < this.f22430p) {
                this.f22429o = -1;
                return;
            } else {
                lineEnd = getLayout().getLineEnd(this.f22430p - 1);
            }
            this.f22429o = lineEnd;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m26715o() {
        super.setText(getDisplayableText(), this.f22420f);
        setMovementMethod(LinkMovementMethod.getInstance());
        setHighlightColor(0);
    }

    /* renamed from: p */
    private CharSequence m26716p() {
        int length = this.f22419e.length();
        int i = this.f22428n;
        if (i == 0 ? (length = this.f22429o - ((4 + this.f22423i.length()) + 1)) < 0 : i == 1) {
            length = this.f22422h + 1;
        }
        return m26711k(new SpannableStringBuilder(this.f22419e, 0, length).append((CharSequence) "... ").append(this.f22423i), this.f22423i);
    }

    /* renamed from: q */
    private CharSequence m26717q() {
        if (this.f22427m) {
            CharSequence charSequence = this.f22419e;
            return m26711k(new SpannableStringBuilder(charSequence, 0, charSequence.length()).append(this.f22424j), this.f22424j);
        }
        return this.f22419e;
    }

    public void setColorClickableText(int i) {
        this.f22426l = i;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f22419e = charSequence;
        this.f22420f = bufferType;
        m26715o();
    }

    public void setTrimCollapsedText(CharSequence charSequence) {
        this.f22423i = charSequence;
    }

    public void setTrimExpandedText(CharSequence charSequence) {
        this.f22424j = charSequence;
    }

    public void setTrimLength(int i) {
        this.f22422h = i;
        m26715o();
    }

    public void setTrimLines(int i) {
        this.f22430p = i;
    }

    public void setTrimMode(int i) {
        this.f22428n = i;
    }
}
