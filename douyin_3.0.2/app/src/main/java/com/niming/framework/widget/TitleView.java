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
import com.niming.framework.C4728R;

/* loaded from: classes2.dex */
public class TitleView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    private Context f26643a;

    /* renamed from: b */
    private XTextView f26644b;

    /* renamed from: c */
    private ImageView f26645c;

    /* renamed from: d */
    private ImageView f26646d;

    /* renamed from: e */
    private XTextView f26647e;

    /* renamed from: f */
    private XTextView f26648f;

    /* renamed from: g */
    private FrameLayout f26649g;

    /* renamed from: h */
    private FrameLayout f26650h;

    /* renamed from: i */
    private LinearLayout f26651i;

    /* renamed from: j */
    private View f26652j;

    /* renamed from: k */
    private boolean f26653k;

    public View getBottomLine() {
        return this.f26652j;
    }

    public XTextView getTitleView() {
        return this.f26644b;
    }

    public TitleView(Context context) {
        this(context, null);
    }

    public TitleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TitleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26643a = context;
        m9356a(context, attributeSet);
        m9347e();
    }

    /* renamed from: a */
    private void m9356a(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4728R.styleable.TitleView);
        this.f26653k = obtainStyledAttributes.getBoolean(C4728R.styleable.TitleView_title_bottom, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: e */
    private void m9347e() {
        LayoutInflater.from(this.f26643a).inflate(C4728R.C4731layout.view_title, this);
        this.f26649g = (FrameLayout) findViewById(C4728R.C4730id.back_button);
        this.f26650h = (FrameLayout) findViewById(C4728R.C4730id.right_button);
        this.f26649g.setOnClickListener(this);
        this.f26650h.setOnClickListener(this);
        this.f26651i = (LinearLayout) findViewById(C4728R.C4730id.ll_root);
        this.f26644b = (XTextView) findViewById(C4728R.C4730id.tv_title);
        this.f26645c = (ImageView) findViewById(C4728R.C4730id.back_button_img);
        this.f26646d = (ImageView) findViewById(C4728R.C4730id.right_button_img);
        this.f26647e = (XTextView) findViewById(C4728R.C4730id.right_button_text);
        this.f26648f = (XTextView) findViewById(C4728R.C4730id.back_button_text);
        this.f26652j = findViewById(C4728R.C4730id.v_line);
        this.f26650h.setVisibility(4);
        this.f26648f.setVisibility(4);
        this.f26645c.setVisibility(0);
        if (!this.f26653k) {
            m9349c();
        }
    }

    public ImageView getLeftButton() {
        return this.f26645c;
    }

    public XTextView getLeftText() {
        return this.f26648f;
    }

    public ImageView getRightButton() {
        return this.f26646d;
    }

    public XTextView getRightText() {
        return this.f26647e;
    }

    public FrameLayout getBackLayout() {
        return this.f26649g;
    }

    public FrameLayout getRightlayout() {
        return this.f26650h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C4728R.C4730id.back_button) {
            m9346f();
        } else {
            int i = C4728R.C4730id.right_button;
        }
    }

    public void setRightButtonView(int i) {
        m9358a(i, (View.OnClickListener) null);
    }

    /* renamed from: a */
    public void m9358a(int i, View.OnClickListener onClickListener) {
        m9357a(i, onClickListener, null);
    }

    /* renamed from: a */
    public void m9357a(int i, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        this.f26646d.setImageResource(i);
        this.f26650h.setOnClickListener(onClickListener);
        this.f26650h.setOnLongClickListener(onLongClickListener);
        this.f26650h.setVisibility(0);
        this.f26646d.setVisibility(0);
        this.f26647e.setVisibility(4);
    }

    /* renamed from: a */
    public void m9353a(String str, View.OnClickListener onClickListener) {
        this.f26647e.setText(str);
        this.f26650h.setOnClickListener(onClickListener);
        this.f26650h.setVisibility(0);
        this.f26646d.setVisibility(4);
        this.f26647e.setVisibility(0);
    }

    public void setLeftButtonView(int i) {
        m9358a(i, (View.OnClickListener) null);
    }

    /* renamed from: b */
    public void m9351b(int i, View.OnClickListener onClickListener) {
        this.f26645c.setImageResource(i);
        FrameLayout frameLayout = this.f26649g;
        if (onClickListener == null) {
            onClickListener = new View.OnClickListener() { // from class: com.niming.framework.widget.TitleView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TitleView.this.m9346f();
                }
            };
        }
        frameLayout.setOnClickListener(onClickListener);
        this.f26649g.setVisibility(0);
        this.f26645c.setVisibility(0);
        this.f26648f.setVisibility(4);
    }

    /* renamed from: b */
    public void m9350b(String str, View.OnClickListener onClickListener) {
        this.f26648f.setText(str);
        ImageView imageView = this.f26645c;
        if (onClickListener == null) {
            onClickListener = new View.OnClickListener() { // from class: com.niming.framework.widget.TitleView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TitleView.this.m9346f();
                }
            };
        }
        imageView.setOnClickListener(onClickListener);
        this.f26649g.setVisibility(0);
        this.f26645c.setVisibility(4);
        this.f26648f.setVisibility(0);
    }

    /* renamed from: a */
    public void m9359a() {
        this.f26645c.setVisibility(4);
        this.f26648f.setVisibility(4);
        this.f26649g.setVisibility(4);
    }

    /* renamed from: b */
    public void m9352b() {
        this.f26646d.setVisibility(4);
        this.f26647e.setVisibility(4);
        this.f26650h.setVisibility(4);
    }

    /* renamed from: c */
    public void m9349c() {
        this.f26652j.setVisibility(4);
    }

    /* renamed from: d */
    public void m9348d() {
        this.f26652j.setVisibility(0);
    }

    public void setLeftButtonTextView(String str) {
        m9350b(str, (View.OnClickListener) null);
    }

    public void setTitle(CharSequence charSequence) {
        this.f26644b.setText(charSequence);
    }

    /* renamed from: a */
    public void m9354a(CharSequence charSequence, int i) {
        this.f26644b.setText(charSequence);
        this.f26644b.setTextColor(i);
    }

    public String getTitle() {
        return this.f26644b.getText().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m9346f() {
        ((Activity) this.f26643a).finish();
    }
}
