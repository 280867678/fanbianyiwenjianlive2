package com.one.tomato.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.one.fq.ad.R;
import com.one.tomato.R$styleable;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public class ExpandableTextView extends TextView {
    private String a;
    private String b;
    private String c;
    private e o;

    /* renamed from: q  reason: collision with root package name */
    private TextPaint f190q;
    private Layout r;
    private CharSequence v;
    private b w;
    private d x;
    private String d = " ";
    private String e = " ";
    private boolean f = true;
    private boolean g = true;
    private boolean h = true;
    private int i = 2;
    private int j = -13330213;
    private int k = -1618884;
    private int l = 1436129689;
    private int m = 1436129689;
    private int n = 0;
    private TextView.BufferType p = TextView.BufferType.NORMAL;
    private int s = -1;
    private int t = 0;
    private int u = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver = ExpandableTextView.this.getViewTreeObserver();
            if (Build.VERSION.SDK_INT >= 16) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            } else {
                viewTreeObserver.removeGlobalOnLayoutListener(this);
            }
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.a(expandableTextView.getNewTextByConfig(), ExpandableTextView.this.p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ExpandableTextView.this.b();
        }

        /* synthetic */ b(ExpandableTextView expandableTextView, a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public class c extends LinkMovementMethod {
        private e a;

        public c(ExpandableTextView expandableTextView) {
        }

        private e a(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = x + textView.getScrollX();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y + textView.getScrollY()), scrollX);
            e[] eVarArr = (e[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, e.class);
            if (eVarArr.length > 0) {
                return eVarArr[0];
            }
            return null;
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                this.a = a(textView, spannable, motionEvent);
                e eVar = this.a;
                if (eVar != null) {
                    eVar.a(true);
                    Selection.setSelection(spannable, spannable.getSpanStart(this.a), spannable.getSpanEnd(this.a));
                }
            } else if (motionEvent.getAction() == 2) {
                e a = a(textView, spannable, motionEvent);
                e eVar2 = this.a;
                if (!(eVar2 == null || a == eVar2)) {
                    eVar2.a(false);
                    this.a = null;
                    Selection.removeSelection(spannable);
                }
            } else {
                e eVar3 = this.a;
                if (eVar3 != null) {
                    eVar3.a(false);
                    super.onTouchEvent(textView, spannable, motionEvent);
                }
                this.a = null;
                Selection.removeSelection(spannable);
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(ExpandableTextView expandableTextView);

        void b(ExpandableTextView expandableTextView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class e extends ClickableSpan {
        private boolean a;

        private e() {
        }

        public void a(boolean z) {
            this.a = z;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (ExpandableTextView.this.hasOnClickListeners()) {
                ExpandableTextView expandableTextView = ExpandableTextView.this;
                if (expandableTextView.a((View) expandableTextView) instanceof b) {
                    return;
                }
            }
            ExpandableTextView.this.b();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            int i = ExpandableTextView.this.n;
            if (i == 0) {
                textPaint.setColor(ExpandableTextView.this.j);
                textPaint.bgColor = this.a ? ExpandableTextView.this.l : 0;
            } else if (i == 1) {
                textPaint.setColor(ExpandableTextView.this.k);
                textPaint.bgColor = this.a ? ExpandableTextView.this.m : 0;
            }
            textPaint.setUnderlineText(false);
        }

        /* synthetic */ e(ExpandableTextView expandableTextView, a aVar) {
            this();
        }
    }

    public ExpandableTextView(Context context) {
        super(context);
        a();
    }

    private String a(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CharSequence getNewTextByConfig() {
        String str;
        int i;
        int i2;
        int i3;
        if (TextUtils.isEmpty(this.v)) {
            return this.v;
        }
        this.r = getLayout();
        Layout layout = this.r;
        if (layout != null) {
            this.t = layout.getWidth();
        }
        if (this.t <= 0) {
            if (getWidth() == 0) {
                int i4 = this.u;
                if (i4 == 0) {
                    return this.v;
                }
                this.t = (i4 - getPaddingLeft()) - getPaddingRight();
            } else {
                this.t = (getWidth() - getPaddingLeft()) - getPaddingRight();
            }
        }
        this.f190q = getPaint();
        this.s = -1;
        int i5 = this.n;
        if (i5 == 0) {
            this.r = new DynamicLayout(this.v, this.f190q, this.t, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = this.r.getLineCount();
            if (this.s <= this.i) {
                return this.v;
            }
            int lineEnd = getValidLayout().getLineEnd(this.i - 1);
            int lineStart = getValidLayout().getLineStart(this.i - 1);
            int b2 = (lineEnd - b(this.a)) - (this.g ? b(this.b) + b(this.d) : 0);
            if (b2 > lineStart) {
                lineEnd = b2;
            }
            int width = getValidLayout().getWidth() - ((int) (this.f190q.measureText(this.v.subSequence(lineStart, lineEnd).toString()) + 0.5d));
            TextPaint textPaint = this.f190q;
            StringBuilder sb = new StringBuilder();
            sb.append(a(this.a));
            if (this.g) {
                str = a(this.b) + a(this.d);
            } else {
                str = "";
            }
            sb.append(str);
            float measureText = textPaint.measureText(sb.toString());
            float f = width;
            if (f > measureText) {
                int i6 = 0;
                int i7 = 0;
                while (f > i6 + measureText && (i3 = lineEnd + (i7 = i7 + 1)) <= this.v.length()) {
                    i6 = (int) (this.f190q.measureText(this.v.subSequence(lineEnd, i3).toString()) + 0.5d);
                }
                i = lineEnd + (i7 - 1);
            } else {
                int i8 = 0;
                int i9 = 0;
                while (i8 + width < measureText && (i2 = lineEnd + (i9 - 1)) > lineStart) {
                    i8 = (int) (this.f190q.measureText(this.v.subSequence(i2, lineEnd).toString()) + 0.5d);
                }
                i = lineEnd + i9;
            }
            SpannableStringBuilder append = new SpannableStringBuilder(a(this.v.subSequence(0, i))).append((CharSequence) this.a);
            if (this.g) {
                append.append((CharSequence) (a(this.d) + a(this.b)));
                append.setSpan(this.o, append.length() - b(this.b), append.length(), 33);
            }
            return append;
        } else if (i5 != 1) {
            return this.v;
        } else {
            if (!this.h) {
                return this.v;
            }
            this.r = new DynamicLayout(this.v, this.f190q, this.t, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = this.r.getLineCount();
            if (this.s <= this.i) {
                return this.v;
            }
            SpannableStringBuilder append2 = new SpannableStringBuilder(this.v).append((CharSequence) this.e).append((CharSequence) this.c);
            append2.setSpan(this.o, append2.length() - b(this.c), append2.length(), 33);
            return append2;
        }
    }

    private Layout getValidLayout() {
        Layout layout = this.r;
        return layout != null ? layout : getLayout();
    }

    public int getExpandState() {
        return this.n;
    }

    public int getmMaxLinesOnShrink() {
        return this.i;
    }

    public int getmTextLineCount() {
        return this.s;
    }

    public void setExpandListener(d dVar) {
        this.x = dVar;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.v = charSequence;
        this.p = bufferType;
        a(getNewTextByConfig(), bufferType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int i = this.n;
        if (i == 0) {
            this.n = 1;
            d dVar = this.x;
            if (dVar != null) {
                dVar.b(this);
            }
        } else if (i == 1) {
            this.n = 0;
            d dVar2 = this.x;
            if (dVar2 != null) {
                dVar2.a(this);
            }
        }
        a(getNewTextByConfig(), this.p);
    }

    private View.OnClickListener c(View view) {
        Object obj;
        try {
            Field declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                obj = declaredField.get(view);
            } else {
                obj = null;
            }
            Field declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
            if (declaredField2 == null || obj == null) {
                return null;
            }
            declaredField2.setAccessible(true);
            return (View.OnClickListener) declaredField2.get(obj);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes;
        if (!(attributeSet == null || (obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExpandableTextView)) == null)) {
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 5) {
                    this.i = obtainStyledAttributes.getInteger(index, 2);
                } else if (index == 0) {
                    this.a = obtainStyledAttributes.getString(index);
                } else if (index == 6) {
                    this.b = obtainStyledAttributes.getString(index);
                } else if (index == 10) {
                    this.c = obtainStyledAttributes.getString(index);
                } else if (index == 1) {
                    this.f = obtainStyledAttributes.getBoolean(index, true);
                } else if (index == 9) {
                    this.g = obtainStyledAttributes.getBoolean(index, true);
                } else if (index == 13) {
                    this.h = obtainStyledAttributes.getBoolean(index, true);
                } else if (index == 7) {
                    this.j = obtainStyledAttributes.getInteger(index, -13330213);
                } else if (index == 11) {
                    this.k = obtainStyledAttributes.getInteger(index, -1618884);
                } else if (index == 8) {
                    this.l = obtainStyledAttributes.getInteger(index, 1436129689);
                } else if (index == 12) {
                    this.m = obtainStyledAttributes.getInteger(index, 1436129689);
                } else if (index == 4) {
                    this.n = obtainStyledAttributes.getInteger(index, 0);
                } else if (index == 2) {
                    this.d = obtainStyledAttributes.getString(index);
                } else if (index == 3) {
                    this.e = obtainStyledAttributes.getString(index);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    private int b(String str) {
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    private View.OnClickListener b(View view) {
        try {
            Field declaredField = Class.forName("android.view.View").getDeclaredField("mOnClickListener");
            declaredField.setAccessible(true);
            return (View.OnClickListener) declaredField.get(view);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
        a();
    }

    private void a() {
        this.o = new e(this, null);
        setMovementMethod(new c(this));
        if (TextUtils.isEmpty(this.a)) {
            this.a = "..";
        }
        if (TextUtils.isEmpty(this.b)) {
            this.b = getResources().getString(R.string.to_expand_hint);
        }
        if (TextUtils.isEmpty(this.c)) {
            this.c = getResources().getString(R.string.to_shrink_hint);
        }
        if (this.f) {
            this.w = new b(this, null);
            setOnClickListener(this.w);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    private String a(CharSequence charSequence) {
        String charSequence2 = charSequence.toString();
        while (charSequence2.endsWith("\n")) {
            charSequence2 = charSequence2.substring(0, charSequence2.length() - 1);
        }
        return charSequence2;
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }

    public View.OnClickListener a(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            return c(view);
        }
        return b(view);
    }
}
