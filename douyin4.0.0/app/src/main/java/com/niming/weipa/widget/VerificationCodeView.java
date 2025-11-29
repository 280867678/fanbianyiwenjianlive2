package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class VerificationCodeView extends RelativeLayout {

    /* renamed from: a */
    private static final int f32920a = 0;

    /* renamed from: b */
    private static final int f32921b = 1;

    /* renamed from: c */
    private LinearLayout f32922c;

    /* renamed from: d */
    private EditText f32923d;

    /* renamed from: e */
    private int f32924e;

    /* renamed from: f */
    private int f32925f;

    /* renamed from: g */
    private int f32926g;

    /* renamed from: h */
    private Drawable f32927h;

    /* renamed from: i */
    private int f32928i;

    /* renamed from: j */
    private float f32929j;

    /* renamed from: k */
    private Drawable f32930k;

    /* renamed from: l */
    private Drawable f32931l;

    /* renamed from: m */
    private TextView[] f32932m;

    /* renamed from: n */
    private C6601b f32933n;

    /* renamed from: o */
    private int f32934o;

    /* renamed from: p */
    private AbstractC6600a f32935p;

    /* renamed from: com.niming.weipa.widget.VerificationCodeView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6600a {
        /* renamed from: a */
        void m6223a();

        /* renamed from: b */
        void m6222b();
    }

    public VerificationCodeView(Context context) {
        this(context, null);
    }

    public VerificationCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VerificationCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32933n = new C6601b();
        m6232a(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m6232a(Context context, AttributeSet attributeSet, int i) {
        LayoutInflater.from(context).inflate(R.layout.layout_identifying_code, this);
        this.f32922c = (LinearLayout) findViewById(R.id.container_et);
        this.f32923d = (EditText) findViewById(R.id.et);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.VerificationCodeView, i, 0);
        this.f32924e = obtainStyledAttributes.getInteger(4, 1);
        this.f32925f = obtainStyledAttributes.getDimensionPixelSize(7, 42);
        this.f32926g = obtainStyledAttributes.getDimensionPixelSize(3, 42);
        this.f32927h = obtainStyledAttributes.getDrawable(2);
        this.f32929j = obtainStyledAttributes.getDimensionPixelSize(6, (int) m6227b(16.0f, context));
        this.f32928i = obtainStyledAttributes.getColor(5, Color.parseColor("#E6ffffff"));
        this.f32930k = obtainStyledAttributes.getDrawable(0);
        this.f32931l = obtainStyledAttributes.getDrawable(1);
        this.f32934o = obtainStyledAttributes.getInt(8, 0);
        obtainStyledAttributes.recycle();
        if (this.f32927h == null) {
            this.f32927h = context.getResources().getDrawable(R.drawable.shape_divider_identifying);
        }
        if (this.f32930k == null) {
            this.f32930k = context.getResources().getDrawable(R.drawable.shape_icv_et_bg_focus);
        }
        if (this.f32931l == null) {
            this.f32931l = context.getResources().getDrawable(R.drawable.shape_icv_et_bg_normal);
        }
        m6228b();
    }

    /* renamed from: b */
    private void m6228b() {
        m6233a(getContext(), this.f32924e, this.f32925f, this.f32926g, this.f32927h, this.f32929j, this.f32928i);
        m6229a(this.f32932m);
        m6225c();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) m6234a(50.0f, getContext()), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* renamed from: a */
    private void m6233a(Context context, int i, int i2, int i3, Drawable drawable, float f, int i4) {
        this.f32923d.setCursorVisible(false);
        this.f32923d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            LogUtils.m31413b("===当前divide " + drawable.getIntrinsicWidth() + "  " + drawable.getIntrinsicHeight());
            LogUtils.m31413b("===当前divide getMinimum " + drawable.getMinimumWidth() + "  " + drawable.getMinimumHeight());
            this.f32922c.setDividerDrawable(drawable);
        }
        this.f32932m = new TextView[i];
        for (int i5 = 0; i5 < this.f32932m.length; i5++) {
            TextView textView = new TextView(context);
            textView.setTextSize(0, f);
            textView.setTextColor(i4);
            textView.setWidth(i2);
            textView.setHint(getContext().getString(R.string.verification_hint));
            textView.setHintTextColor(Color.argb(255, 85, 86, 95));
            textView.setHeight(i3);
            if (i5 == 0) {
                textView.setBackgroundDrawable(this.f32930k);
            } else {
                textView.setBackgroundDrawable(this.f32931l);
            }
            textView.setGravity(17);
            textView.setFocusable(false);
            if (this.f32934o == 1) {
                textView.setTransformationMethod(PasswordTransformationMethod.getInstance());
                textView.setTextSize(0, 2.0f * f);
            }
            this.f32932m[i5] = textView;
        }
    }

    /* renamed from: a */
    private void m6229a(TextView[] textViewArr) {
        for (TextView textView : textViewArr) {
            this.f32922c.addView(textView);
        }
    }

    /* renamed from: c */
    private void m6225c() {
        this.f32923d.addTextChangedListener(this.f32933n);
        this.f32923d.setOnKeyListener(new View.OnKeyListener() { // from class: com.niming.weipa.widget.VerificationCodeView.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 67 || keyEvent.getAction() != 0) {
                    return false;
                }
                VerificationCodeView.this.m6224d();
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(String str) {
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.f32932m;
            if (i < textViewArr.length) {
                TextView textView = textViewArr[i];
                if (textView.getText().toString().trim().equals("")) {
                    textView.setText(str);
                    AbstractC6600a aVar = this.f32935p;
                    if (aVar != null) {
                        aVar.m6223a();
                    }
                    textView.setBackgroundDrawable(this.f32931l);
                    if (i < this.f32924e - 1) {
                        this.f32932m[i + 1].setBackgroundDrawable(this.f32930k);
                        return;
                    }
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m6224d() {
        for (int length = this.f32932m.length - 1; length >= 0; length--) {
            TextView textView = this.f32932m[length];
            if (!textView.getText().toString().trim().equals("")) {
                textView.setText("");
                AbstractC6600a aVar = this.f32935p;
                if (aVar != null) {
                    aVar.m6222b();
                }
                textView.setBackgroundDrawable(this.f32930k);
                if (length < this.f32924e - 1) {
                    this.f32932m[length + 1].setBackgroundDrawable(this.f32931l);
                    return;
                }
                return;
            }
        }
    }

    public String getInputContent() {
        StringBuffer stringBuffer = new StringBuffer();
        for (TextView textView : this.f32932m) {
            stringBuffer.append(textView.getText().toString().trim());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m6235a() {
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.f32932m;
            if (i < textViewArr.length) {
                if (i == 0) {
                    textViewArr[i].setBackgroundDrawable(this.f32930k);
                } else {
                    textViewArr[i].setBackgroundDrawable(this.f32931l);
                }
                this.f32932m[i].setText("");
                i++;
            } else {
                return;
            }
        }
    }

    public void setEtNumber(int i) {
        this.f32924e = i;
        this.f32923d.removeTextChangedListener(this.f32933n);
        this.f32922c.removeAllViews();
        m6228b();
    }

    public int getEtNumber() {
        return this.f32924e;
    }

    public void setInputCompleteListener(AbstractC6600a aVar) {
        this.f32935p = aVar;
    }

    /* renamed from: a */
    public float m6234a(float f, Context context) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public float m6227b(float f, Context context) {
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.weipa.widget.VerificationCodeView$b */
    /* loaded from: classes2.dex */
    public class C6601b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        private C6601b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String obj = editable.toString();
            if (obj != null && !obj.equals("")) {
                VerificationCodeView.this.setText(obj.substring(0, 1));
                VerificationCodeView.this.f32923d.setText("");
            }
        }
    }
}
