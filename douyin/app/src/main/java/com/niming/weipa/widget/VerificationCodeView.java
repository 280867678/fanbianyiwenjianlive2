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
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class VerificationCodeView extends RelativeLayout {
    private static final int C0 = 0;
    private static final int D0 = 1;
    private int A0;
    private b B0;
    private LinearLayout o0;
    private EditText p0;
    private int q0;
    private int r0;
    private int s0;
    private Drawable t0;
    private int u0;
    private float v0;
    private Drawable w0;
    private Drawable x0;
    private TextView[] y0;
    private c z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnKeyListener {
        a() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 67 || keyEvent.getAction() != 0) {
                return false;
            }
            VerificationCodeView.this.c();
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class c implements TextWatcher {
        private c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String obj = editable.toString();
            if (obj != null && !obj.equals("")) {
                VerificationCodeView.this.setText(obj.substring(0, 1));
                VerificationCodeView.this.p0.setText("");
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        /* synthetic */ c(VerificationCodeView verificationCodeView, a aVar) {
            this();
        }
    }

    public VerificationCodeView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        for (int length = this.y0.length - 1; length >= 0; length--) {
            TextView textView = this.y0[length];
            if (!textView.getText().toString().trim().equals("")) {
                textView.setText("");
                b bVar = this.B0;
                if (bVar != null) {
                    bVar.a();
                }
                textView.setBackgroundDrawable(this.w0);
                if (length < this.q0 - 1) {
                    this.y0[length + 1].setBackgroundDrawable(this.x0);
                    return;
                }
                return;
            }
        }
    }

    private void d() {
        this.p0.addTextChangedListener(this.z0);
        this.p0.setOnKeyListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(String str) {
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.y0;
            if (i < textViewArr.length) {
                TextView textView = textViewArr[i];
                if (textView.getText().toString().trim().equals("")) {
                    textView.setText(str);
                    b bVar = this.B0;
                    if (bVar != null) {
                        bVar.b();
                    }
                    textView.setBackgroundDrawable(this.x0);
                    if (i < this.q0 - 1) {
                        this.y0[i + 1].setBackgroundDrawable(this.w0);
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

    public int getEtNumber() {
        return this.q0;
    }

    public String getInputContent() {
        StringBuffer stringBuffer = new StringBuffer();
        for (TextView textView : this.y0) {
            stringBuffer.append(textView.getText().toString().trim());
        }
        return stringBuffer.toString();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) a(50.0f, getContext()), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public void setEtNumber(int i) {
        this.q0 = i;
        this.p0.removeTextChangedListener(this.z0);
        this.o0.removeAllViews();
        b();
    }

    public void setInputCompleteListener(b bVar) {
        this.B0 = bVar;
    }

    public VerificationCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b() {
        a(getContext(), this.q0, this.r0, this.s0, this.t0, this.v0, this.u0);
        a(this.y0);
        d();
    }

    public VerificationCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z0 = new c(this, null);
        a(context, attributeSet, i);
    }

    private void a(Context context, AttributeSet attributeSet, int i) {
        LayoutInflater.from(context).inflate(R.layout.layout_identifying_code, this);
        this.o0 = (LinearLayout) findViewById(R.id.container_et);
        this.p0 = (EditText) findViewById(R.id.et);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.niming.weipa.R.styleable.VerificationCodeView, i, 0);
        this.q0 = obtainStyledAttributes.getInteger(4, 1);
        this.r0 = obtainStyledAttributes.getDimensionPixelSize(7, 42);
        this.s0 = obtainStyledAttributes.getDimensionPixelSize(3, 42);
        this.t0 = obtainStyledAttributes.getDrawable(2);
        this.v0 = obtainStyledAttributes.getDimensionPixelSize(6, (int) b(16.0f, context));
        this.u0 = obtainStyledAttributes.getColor(5, Color.parseColor("#E6ffffff"));
        this.w0 = obtainStyledAttributes.getDrawable(0);
        this.x0 = obtainStyledAttributes.getDrawable(1);
        this.A0 = obtainStyledAttributes.getInt(8, 0);
        obtainStyledAttributes.recycle();
        if (this.t0 == null) {
            this.t0 = context.getResources().getDrawable(R.drawable.shape_divider_identifying);
        }
        if (this.w0 == null) {
            this.w0 = context.getResources().getDrawable(R.drawable.shape_icv_et_bg_focus);
        }
        if (this.x0 == null) {
            this.x0 = context.getResources().getDrawable(R.drawable.shape_icv_et_bg_normal);
        }
        b();
    }

    public float b(float f, Context context) {
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    private void a(Context context, int i, int i2, int i3, Drawable drawable, float f, int i4) {
        this.p0.setCursorVisible(false);
        this.p0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            LogUtils.b("===当前divide " + drawable.getIntrinsicWidth() + "  " + drawable.getIntrinsicHeight());
            LogUtils.b("===当前divide getMinimum " + drawable.getMinimumWidth() + "  " + drawable.getMinimumHeight());
            this.o0.setDividerDrawable(drawable);
        }
        this.y0 = new TextView[i];
        for (int i5 = 0; i5 < this.y0.length; i5++) {
            TextView textView = new TextView(context);
            textView.setTextSize(0, f);
            textView.setTextColor(i4);
            textView.setWidth(i2);
            textView.setHint(getContext().getString(R.string.verification_hint));
            textView.setHintTextColor(Color.argb(255, 85, 86, 95));
            textView.setHeight(i3);
            if (i5 == 0) {
                textView.setBackgroundDrawable(this.w0);
            } else {
                textView.setBackgroundDrawable(this.x0);
            }
            textView.setGravity(17);
            textView.setFocusable(false);
            if (this.A0 == 1) {
                textView.setTransformationMethod(PasswordTransformationMethod.getInstance());
                textView.setTextSize(0, 2.0f * f);
            }
            this.y0[i5] = textView;
        }
    }

    private void a(TextView[] textViewArr) {
        for (TextView textView : textViewArr) {
            this.o0.addView(textView);
        }
    }

    public void a() {
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.y0;
            if (i < textViewArr.length) {
                if (i == 0) {
                    textViewArr[i].setBackgroundDrawable(this.w0);
                } else {
                    textViewArr[i].setBackgroundDrawable(this.x0);
                }
                this.y0[i].setText("");
                i++;
            } else {
                return;
            }
        }
    }

    public float a(float f, Context context) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
