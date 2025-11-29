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
import com.lili.dwalulu.R;
import com.niming.weipa.C4800R;

/* loaded from: classes2.dex */
public class VerificationCodeView extends RelativeLayout {

    /* renamed from: a */
    private static final int f29333a = 0;

    /* renamed from: b */
    private static final int f29334b = 1;

    /* renamed from: c */
    private LinearLayout f29335c;

    /* renamed from: d */
    private EditText f29336d;

    /* renamed from: e */
    private int f29337e;

    /* renamed from: f */
    private int f29338f;

    /* renamed from: g */
    private int f29339g;

    /* renamed from: h */
    private Drawable f29340h;

    /* renamed from: i */
    private int f29341i;

    /* renamed from: j */
    private float f29342j;

    /* renamed from: k */
    private Drawable f29343k;

    /* renamed from: l */
    private Drawable f29344l;

    /* renamed from: m */
    private TextView[] f29345m;

    /* renamed from: n */
    private C5545b f29346n;

    /* renamed from: o */
    private int f29347o;

    /* renamed from: p */
    private AbstractC5544a f29348p;

    /* renamed from: com.niming.weipa.widget.VerificationCodeView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5544a {
        /* renamed from: a */
        void m6250a();

        /* renamed from: b */
        void m6249b();
    }

    public VerificationCodeView(Context context) {
        this(context, null);
    }

    public VerificationCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VerificationCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29346n = new C5545b();
        m6259a(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m6259a(Context context, AttributeSet attributeSet, int i) {
        LayoutInflater.from(context).inflate(R.layout.layout_identifying_code, this);
        this.f29335c = (LinearLayout) findViewById(R.id.container_et);
        this.f29336d = (EditText) findViewById(R.id.et);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.VerificationCodeView, i, 0);
        this.f29337e = obtainStyledAttributes.getInteger(4, 1);
        this.f29338f = obtainStyledAttributes.getDimensionPixelSize(7, 42);
        this.f29339g = obtainStyledAttributes.getDimensionPixelSize(3, 42);
        this.f29340h = obtainStyledAttributes.getDrawable(2);
        this.f29342j = obtainStyledAttributes.getDimensionPixelSize(6, (int) m6254b(16.0f, context));
        this.f29341i = obtainStyledAttributes.getColor(5, Color.parseColor("#E6ffffff"));
        this.f29343k = obtainStyledAttributes.getDrawable(0);
        this.f29344l = obtainStyledAttributes.getDrawable(1);
        this.f29347o = obtainStyledAttributes.getInt(8, 0);
        obtainStyledAttributes.recycle();
        if (this.f29340h == null) {
            this.f29340h = context.getResources().getDrawable(R.drawable.shape_divider_identifying);
        }
        if (this.f29343k == null) {
            this.f29343k = context.getResources().getDrawable(R.drawable.shape_icv_et_bg_focus);
        }
        if (this.f29344l == null) {
            this.f29344l = context.getResources().getDrawable(R.drawable.shape_icv_et_bg_normal);
        }
        m6255b();
    }

    /* renamed from: b */
    private void m6255b() {
        m6260a(getContext(), this.f29337e, this.f29338f, this.f29339g, this.f29340h, this.f29342j, this.f29341i);
        m6256a(this.f29345m);
        m6252c();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) m6261a(50.0f, getContext()), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* renamed from: a */
    private void m6260a(Context context, int i, int i2, int i3, Drawable drawable, float f, int i4) {
        this.f29336d.setCursorVisible(false);
        this.f29336d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            LogUtils.m27671b("===当前divide " + drawable.getIntrinsicWidth() + "  " + drawable.getIntrinsicHeight());
            LogUtils.m27671b("===当前divide getMinimum " + drawable.getMinimumWidth() + "  " + drawable.getMinimumHeight());
            this.f29335c.setDividerDrawable(drawable);
        }
        this.f29345m = new TextView[i];
        for (int i5 = 0; i5 < this.f29345m.length; i5++) {
            TextView textView = new TextView(context);
            textView.setTextSize(0, f);
            textView.setTextColor(i4);
            textView.setWidth(i2);
            textView.setHint(getContext().getString(R.string.verification_hint));
            textView.setHintTextColor(Color.argb(255, 85, 86, 95));
            textView.setHeight(i3);
            if (i5 == 0) {
                textView.setBackgroundDrawable(this.f29343k);
            } else {
                textView.setBackgroundDrawable(this.f29344l);
            }
            textView.setGravity(17);
            textView.setFocusable(false);
            if (this.f29347o == 1) {
                textView.setTransformationMethod(PasswordTransformationMethod.getInstance());
                textView.setTextSize(0, 2.0f * f);
            }
            this.f29345m[i5] = textView;
        }
    }

    /* renamed from: a */
    private void m6256a(TextView[] textViewArr) {
        for (TextView textView : textViewArr) {
            this.f29335c.addView(textView);
        }
    }

    /* renamed from: c */
    private void m6252c() {
        this.f29336d.addTextChangedListener(this.f29346n);
        this.f29336d.setOnKeyListener(new View.OnKeyListener() { // from class: com.niming.weipa.widget.VerificationCodeView.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 67 || keyEvent.getAction() != 0) {
                    return false;
                }
                VerificationCodeView.this.m6251d();
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(String str) {
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.f29345m;
            if (i < textViewArr.length) {
                TextView textView = textViewArr[i];
                if (textView.getText().toString().trim().equals("")) {
                    textView.setText(str);
                    AbstractC5544a aVar = this.f29348p;
                    if (aVar != null) {
                        aVar.m6250a();
                    }
                    textView.setBackgroundDrawable(this.f29344l);
                    if (i < this.f29337e - 1) {
                        this.f29345m[i + 1].setBackgroundDrawable(this.f29343k);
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
    public void m6251d() {
        for (int length = this.f29345m.length - 1; length >= 0; length--) {
            TextView textView = this.f29345m[length];
            if (!textView.getText().toString().trim().equals("")) {
                textView.setText("");
                AbstractC5544a aVar = this.f29348p;
                if (aVar != null) {
                    aVar.m6249b();
                }
                textView.setBackgroundDrawable(this.f29343k);
                if (length < this.f29337e - 1) {
                    this.f29345m[length + 1].setBackgroundDrawable(this.f29344l);
                    return;
                }
                return;
            }
        }
    }

    public String getInputContent() {
        StringBuffer stringBuffer = new StringBuffer();
        for (TextView textView : this.f29345m) {
            stringBuffer.append(textView.getText().toString().trim());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m6262a() {
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.f29345m;
            if (i < textViewArr.length) {
                if (i == 0) {
                    textViewArr[i].setBackgroundDrawable(this.f29343k);
                } else {
                    textViewArr[i].setBackgroundDrawable(this.f29344l);
                }
                this.f29345m[i].setText("");
                i++;
            } else {
                return;
            }
        }
    }

    public void setEtNumber(int i) {
        this.f29337e = i;
        this.f29336d.removeTextChangedListener(this.f29346n);
        this.f29335c.removeAllViews();
        m6255b();
    }

    public int getEtNumber() {
        return this.f29337e;
    }

    public void setInputCompleteListener(AbstractC5544a aVar) {
        this.f29348p = aVar;
    }

    /* renamed from: a */
    public float m6261a(float f, Context context) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public float m6254b(float f, Context context) {
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.niming.weipa.widget.VerificationCodeView$b */
    /* loaded from: classes2.dex */
    public class C5545b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        private C5545b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String obj = editable.toString();
            if (obj != null && !obj.equals("")) {
                VerificationCodeView.this.setText(obj.substring(0, 1));
                VerificationCodeView.this.f29336d.setText("");
            }
        }
    }
}
