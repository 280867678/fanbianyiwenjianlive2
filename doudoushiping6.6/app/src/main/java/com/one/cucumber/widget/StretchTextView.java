package com.one.cucumber.widget;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.AppCompatTextView;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes4.dex */
public class StretchTextView extends AppCompatTextView implements Runnable {

    /* renamed from: a */
    private boolean f37603a = false;

    /* renamed from: b */
    private boolean f37604b = true;

    /* renamed from: c */
    private String f37605c = null;

    /* renamed from: d */
    private SpannableString f37606d = null;

    /* renamed from: e */
    private SpannableString f37607e = null;

    /* renamed from: f */
    private int f37608f = -1;

    public StretchTextView(Context context) {
        super(context);
        m35154a();
    }

    public StretchTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m35154a();
    }

    public StretchTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m35154a();
    }

    /* renamed from: a */
    private void m35154a() {
        setMovementMethod(LinkMovementMethod.getInstance());
        setMaxLines(Integer.MAX_VALUE);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        requestLayout();
    }

    public void setStretchText(String str) {
        this.f37605c = str;
        m35151b();
    }

    public void setStretchMaxLines(int i) {
        this.f37608f = i;
        m35151b();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        m35151b();
    }

    @Override // java.lang.Runnable
    public void run() {
        m35150c();
    }

    /* renamed from: b */
    private void m35151b() {
        removeCallbacks(this);
        post(this);
    }

    public void setStretch(boolean z) {
        if (this.f37604b != z) {
            this.f37604b = z;
            if (!this.f37603a) {
                return;
            }
            if (this.f37604b) {
                setText(this.f37606d);
            } else {
                setText(this.f37607e);
            }
        }
    }

    /* renamed from: c */
    private void m35150c() {
        int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        if (width >= 0) {
            String str = this.f37605c;
            if (!TextUtils.isEmpty(str)) {
                int i = this.f37608f;
                if (i <= 0) {
                    setText(str);
                    return;
                }
                TextPaint paint = getPaint();
                StaticLayout staticLayout = new StaticLayout(str, paint, width, Layout.Alignment.ALIGN_NORMAL, 0.0f, 0.0f, false);
                this.f37603a = staticLayout.getLineCount() > i;
                if (!this.f37603a) {
                    setText(str);
                    return;
                }
                this.f37606d = m35152a(str, staticLayout, paint, i);
                this.f37607e = m35153a(str);
                if (this.f37604b) {
                    setText(this.f37606d);
                } else {
                    setText(this.f37607e);
                }
            }
        }
    }

    /* renamed from: a */
    private SpannableString m35153a(String str) {
        String str2 = str + "  …收起";
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new AbstractC10983a() { // from class: com.one.cucumber.widget.StretchTextView.1
            @Override // com.one.cucumber.widget.StretchTextView.AbstractC10983a
            /* renamed from: a */
            public void mo35149a(@AbstractC0208af View view) {
                StretchTextView.this.setStretch(true);
            }
        }, str2.length() - 5, str2.length(), 33);
        return spannableString;
    }

    /* renamed from: a */
    private SpannableString m35152a(String str, StaticLayout staticLayout, TextPaint textPaint, int i) {
        String str2;
        int lineStart = staticLayout.getLineStart(i) - 1;
        int i2 = lineStart - 2;
        while (textPaint.measureText(str.toString().substring(i2, lineStart)) < textPaint.measureText("  …展开")) {
            i2--;
        }
        String str3 = str2.substring(0, i2) + "  …展开";
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new AbstractC10983a() { // from class: com.one.cucumber.widget.StretchTextView.2
            @Override // com.one.cucumber.widget.StretchTextView.AbstractC10983a
            /* renamed from: a */
            public void mo35149a(@AbstractC0208af View view) {
                StretchTextView.this.setStretch(false);
            }
        }, str3.length() - 5, str3.length(), 33);
        return spannableString;
    }

    /* renamed from: com.one.cucumber.widget.StretchTextView$a */
    /* loaded from: classes4.dex */
    private abstract class AbstractC10983a extends ClickableSpan {

        /* renamed from: a */
        private long f37611a;

        /* renamed from: a */
        public abstract void mo35149a(@AbstractC0208af View view);

        private AbstractC10983a() {
            this.f37611a = 0L;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@AbstractC0208af TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.clearShadowLayer();
            textPaint.setUnderlineText(false);
            textPaint.bgColor = 0;
            textPaint.setColor(StretchTextView.this.getPaint().getColor());
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@AbstractC0208af View view) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f37611a > 500) {
                this.f37611a = currentTimeMillis;
                mo35149a(view);
            }
        }
    }
}
