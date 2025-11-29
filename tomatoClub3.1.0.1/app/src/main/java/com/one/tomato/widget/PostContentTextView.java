package com.one.tomato.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;

/* loaded from: classes2.dex */
public class PostContentTextView extends TextView {
    private Layout c;
    private c i;
    private b j;
    private d k;
    private e l;
    private String a = "...全文";
    private TextView.BufferType b = TextView.BufferType.NORMAL;
    private int d = 6;
    private int e = -1;
    private CharSequence f = "";
    private CharSequence g = "";
    private CharSequence h = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PostContentTextView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            PostContentTextView postContentTextView = PostContentTextView.this;
            postContentTextView.a(postContentTextView.getNewTextByConfig(), PostContentTextView.this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class b extends ClickableSpan {
        private b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (PostContentTextView.this.l != null) {
                PostContentTextView.this.l.b();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(Color.parseColor("#4A90E2"));
        }

        /* synthetic */ b(PostContentTextView postContentTextView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class c extends ClickableSpan {
        private c() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (PostContentTextView.this.l != null) {
                PostContentTextView.this.l.c();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(Color.parseColor("#121213"));
        }

        /* synthetic */ c(PostContentTextView postContentTextView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class d extends ClickableSpan {
        private d() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (PostContentTextView.this.l != null) {
                PostContentTextView.this.l.a();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(Color.parseColor("#738AFF"));
        }

        /* synthetic */ d(PostContentTextView postContentTextView, a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();

        void b();

        void c();
    }

    public PostContentTextView(Context context) {
        super(context);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CharSequence getNewTextByConfig() {
        if (TextUtils.isEmpty(this.f)) {
            return "";
        }
        this.c = getLayout();
        if (this.c == null) {
            return "";
        }
        this.e = -1;
        this.e = getLineCount();
        int i = this.e;
        if (i == 0) {
            return "";
        }
        if (i <= this.d) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            SpannableString spannableString = new SpannableString(this.f);
            spannableString.setSpan(this.i, 0, spannableString.length(), 33);
            SpannableString spannableString2 = new SpannableString("\t" + ((Object) this.g));
            spannableString2.setSpan(this.j, 0, spannableString2.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) spannableString2);
            return spannableStringBuilder;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        int i3 = 0;
        while (i2 < this.d) {
            int lineEnd = this.c.getLineEnd(i2);
            if (lineEnd == 0 || i3 > lineEnd) {
                return "";
            }
            String substring = this.h.toString().substring(i3, lineEnd);
            if (i2 == 0) {
                sb.append(substring.substring(this.g.length(), substring.length()));
            } else if (i2 == this.d - 1) {
                sb.append(substring.substring(0, substring.length() - this.a.length()));
            } else {
                sb.append(substring);
            }
            i2++;
            i3 = lineEnd;
        }
        this.f = sb.toString();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        SpannableString spannableString3 = new SpannableString(((Object) this.g) + "\t");
        spannableString3.setSpan(this.j, 0, spannableString3.length(), 33);
        spannableStringBuilder2.append((CharSequence) spannableString3);
        SpannableString spannableString4 = new SpannableString(this.f);
        spannableString4.setSpan(this.i, 0, spannableString4.length(), 33);
        spannableStringBuilder2.append((CharSequence) spannableString4);
        SpannableString spannableString5 = new SpannableString(this.a);
        spannableString5.setSpan(this.k, 0, spannableString5.length(), 33);
        spannableStringBuilder2.append((CharSequence) spannableString5);
        return spannableStringBuilder2;
    }

    private Layout getValidLayout() {
        Layout layout = this.c;
        return layout != null ? layout : getLayout();
    }

    public void setCircleName(String str) {
        this.g = str;
    }

    public void setOnPostContentClickListener(e eVar) {
        this.l = eVar;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f = charSequence;
        this.b = bufferType;
        if (TextUtils.isEmpty(this.g)) {
            this.g = "";
        }
        if (TextUtils.isEmpty(this.f)) {
            this.f = "";
        }
        this.h = this.g.toString() + this.f.toString();
        if (TextUtils.isEmpty(this.h)) {
            this.h = "";
        }
        a(getNewTextByConfig(), bufferType);
    }

    public void setmMaxLinesOnShrink(int i) {
        this.d = i;
    }

    private void a() {
        this.k = new d(this, null);
        this.i = new c(this, null);
        this.j = new b(this, null);
        setMovementMethod(LinkMovementMethod.getInstance());
        getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public PostContentTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public PostContentTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
