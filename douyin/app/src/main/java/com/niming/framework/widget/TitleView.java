package com.niming.framework.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.niming.framework.R;

/* loaded from: classes2.dex */
public class TitleView extends LinearLayout implements View.OnClickListener {
    private Context o0;
    private XTextView p0;
    private ImageView q0;
    private ImageView r0;
    private XTextView s0;
    private XTextView t0;
    private FrameLayout u0;
    private FrameLayout v0;
    private LinearLayout w0;
    private View x0;
    private boolean y0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TitleView.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TitleView.this.e();
        }
    }

    public TitleView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        ((Activity) this.o0).finish();
    }

    private void f() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_title, this);
        this.u0 = (FrameLayout) findViewById(R.id.back_button);
        this.v0 = (FrameLayout) findViewById(R.id.right_button);
        this.u0.setOnClickListener(this);
        this.v0.setOnClickListener(this);
        this.w0 = (LinearLayout) findViewById(R.id.ll_root);
        this.p0 = (XTextView) findViewById(R.id.tv_title);
        this.q0 = (ImageView) findViewById(R.id.back_button_img);
        this.r0 = (ImageView) findViewById(R.id.right_button_img);
        this.s0 = (XTextView) findViewById(R.id.right_button_text);
        this.t0 = (XTextView) findViewById(R.id.back_button_text);
        this.x0 = findViewById(R.id.v_line);
        this.v0.setVisibility(4);
        this.t0.setVisibility(4);
        this.q0.setVisibility(0);
        if (!this.y0) {
            a();
        }
    }

    public void b(int i, View.OnClickListener onClickListener) {
        a(i, onClickListener, null);
    }

    public void c() {
        this.r0.setVisibility(4);
        this.s0.setVisibility(4);
        this.v0.setVisibility(4);
    }

    public void d() {
        this.x0.setVisibility(0);
    }

    public FrameLayout getBackLayout() {
        return this.u0;
    }

    public View getBottomLine() {
        return this.x0;
    }

    public ImageView getLeftButton() {
        return this.q0;
    }

    public XTextView getLeftText() {
        return this.t0;
    }

    public ImageView getRightButton() {
        return this.r0;
    }

    public XTextView getRightText() {
        return this.s0;
    }

    public FrameLayout getRightlayout() {
        return this.v0;
    }

    public String getTitle() {
        return this.p0.getText().toString();
    }

    public XTextView getTitleView() {
        return this.p0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.back_button) {
            e();
        }
    }

    public void setLeftButtonTextView(String str) {
        a(str, (View.OnClickListener) null);
    }

    public void setLeftButtonView(int i) {
        b(i, (View.OnClickListener) null);
    }

    public void setRightButtonView(int i) {
        b(i, (View.OnClickListener) null);
    }

    public void setTitle(CharSequence charSequence) {
        this.p0.setText(charSequence);
    }

    public TitleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TitleView);
        this.y0 = obtainStyledAttributes.getBoolean(R.styleable.TitleView_title_bottom, true);
        obtainStyledAttributes.recycle();
    }

    public void b(String str, View.OnClickListener onClickListener) {
        this.s0.setText(str);
        this.v0.setOnClickListener(onClickListener);
        this.v0.setVisibility(0);
        this.r0.setVisibility(4);
        this.s0.setVisibility(0);
    }

    public TitleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a(context, attributeSet);
        f();
    }

    public void a(int i, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        this.r0.setImageResource(i);
        this.v0.setOnClickListener(onClickListener);
        this.v0.setOnLongClickListener(onLongClickListener);
        this.v0.setVisibility(0);
        this.r0.setVisibility(0);
        this.s0.setVisibility(4);
    }

    public void b() {
        this.q0.setVisibility(4);
        this.t0.setVisibility(4);
        this.u0.setVisibility(4);
    }

    public void a(int i, View.OnClickListener onClickListener) {
        this.q0.setImageResource(i);
        FrameLayout frameLayout = this.u0;
        if (onClickListener == null) {
            onClickListener = new a();
        }
        frameLayout.setOnClickListener(onClickListener);
        this.u0.setVisibility(0);
        this.q0.setVisibility(0);
        this.t0.setVisibility(4);
    }

    public void a(String str, View.OnClickListener onClickListener) {
        this.t0.setText(str);
        ImageView imageView = this.q0;
        if (onClickListener == null) {
            onClickListener = new b();
        }
        imageView.setOnClickListener(onClickListener);
        this.u0.setVisibility(0);
        this.q0.setVisibility(4);
        this.t0.setVisibility(0);
    }

    public void a() {
        this.x0.setVisibility(4);
    }

    public void a(CharSequence charSequence, int i) {
        this.p0.setText(charSequence);
        this.p0.setTextColor(i);
    }
}
