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
import com.niming.framework.C5124R;

/* loaded from: classes2.dex */
public class TitleView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    private Context f28853a;

    /* renamed from: b */
    private XTextView f28854b;

    /* renamed from: c */
    private ImageView f28855c;

    /* renamed from: d */
    private ImageView f28856d;

    /* renamed from: e */
    private XTextView f28857e;

    /* renamed from: f */
    private XTextView f28858f;

    /* renamed from: g */
    private FrameLayout f28859g;

    /* renamed from: h */
    private FrameLayout f28860h;

    /* renamed from: i */
    private LinearLayout f28861i;

    /* renamed from: j */
    private View f28862j;

    /* renamed from: k */
    private boolean f28863k;

    public View getBottomLine() {
        return this.f28862j;
    }

    public XTextView getTitleView() {
        return this.f28854b;
    }

    public TitleView(Context context) {
        this(context, null);
    }

    public TitleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TitleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28853a = context;
        m11736a(context, attributeSet);
        m11727e();
    }

    /* renamed from: a */
    private void m11736a(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5124R.styleable.TitleView);
        this.f28863k = obtainStyledAttributes.getBoolean(C5124R.styleable.TitleView_title_bottom, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: e */
    private void m11727e() {
        LayoutInflater.from(this.f28853a).inflate(C5124R.C5127layout.view_title, this);
        this.f28859g = (FrameLayout) findViewById(C5124R.C5126id.back_button);
        this.f28860h = (FrameLayout) findViewById(C5124R.C5126id.right_button);
        this.f28859g.setOnClickListener(this);
        this.f28860h.setOnClickListener(this);
        this.f28861i = (LinearLayout) findViewById(C5124R.C5126id.ll_root);
        this.f28854b = (XTextView) findViewById(C5124R.C5126id.tv_title);
        this.f28855c = (ImageView) findViewById(C5124R.C5126id.back_button_img);
        this.f28856d = (ImageView) findViewById(C5124R.C5126id.right_button_img);
        this.f28857e = (XTextView) findViewById(C5124R.C5126id.right_button_text);
        this.f28858f = (XTextView) findViewById(C5124R.C5126id.back_button_text);
        this.f28862j = findViewById(C5124R.C5126id.v_line);
        this.f28860h.setVisibility(4);
        this.f28858f.setVisibility(4);
        this.f28855c.setVisibility(0);
        if (!this.f28863k) {
            m11729c();
        }
    }

    public ImageView getLeftButton() {
        return this.f28855c;
    }

    public XTextView getLeftText() {
        return this.f28858f;
    }

    public ImageView getRightButton() {
        return this.f28856d;
    }

    public XTextView getRightText() {
        return this.f28857e;
    }

    public FrameLayout getBackLayout() {
        return this.f28859g;
    }

    public FrameLayout getRightlayout() {
        return this.f28860h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C5124R.C5126id.back_button) {
            m11726f();
        } else {
            int i = C5124R.C5126id.right_button;
        }
    }

    public void setRightButtonView(int i) {
        m11738a(i, (View.OnClickListener) null);
    }

    /* renamed from: a */
    public void m11738a(int i, View.OnClickListener onClickListener) {
        m11737a(i, onClickListener, null);
    }

    /* renamed from: a */
    public void m11737a(int i, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        this.f28856d.setImageResource(i);
        this.f28860h.setOnClickListener(onClickListener);
        this.f28860h.setOnLongClickListener(onLongClickListener);
        this.f28860h.setVisibility(0);
        this.f28856d.setVisibility(0);
        this.f28857e.setVisibility(4);
    }

    /* renamed from: a */
    public void m11733a(String str, View.OnClickListener onClickListener) {
        this.f28857e.setText(str);
        this.f28860h.setOnClickListener(onClickListener);
        this.f28860h.setVisibility(0);
        this.f28856d.setVisibility(4);
        this.f28857e.setVisibility(0);
    }

    public void setLeftButtonView(int i) {
        m11738a(i, (View.OnClickListener) null);
    }

    /* renamed from: b */
    public void m11731b(int i, View.OnClickListener onClickListener) {
        this.f28855c.setImageResource(i);
        FrameLayout frameLayout = this.f28859g;
        if (onClickListener == null) {
            onClickListener = new View.OnClickListener() { // from class: com.niming.framework.widget.TitleView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TitleView.this.m11726f();
                }
            };
        }
        frameLayout.setOnClickListener(onClickListener);
        this.f28859g.setVisibility(0);
        this.f28855c.setVisibility(0);
        this.f28858f.setVisibility(4);
    }

    /* renamed from: b */
    public void m11730b(String str, View.OnClickListener onClickListener) {
        this.f28858f.setText(str);
        ImageView imageView = this.f28855c;
        if (onClickListener == null) {
            onClickListener = new View.OnClickListener() { // from class: com.niming.framework.widget.TitleView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TitleView.this.m11726f();
                }
            };
        }
        imageView.setOnClickListener(onClickListener);
        this.f28859g.setVisibility(0);
        this.f28855c.setVisibility(4);
        this.f28858f.setVisibility(0);
    }

    /* renamed from: a */
    public void m11739a() {
        this.f28855c.setVisibility(4);
        this.f28858f.setVisibility(4);
        this.f28859g.setVisibility(4);
    }

    /* renamed from: b */
    public void m11732b() {
        this.f28856d.setVisibility(4);
        this.f28857e.setVisibility(4);
        this.f28860h.setVisibility(4);
    }

    /* renamed from: c */
    public void m11729c() {
        this.f28862j.setVisibility(4);
    }

    /* renamed from: d */
    public void m11728d() {
        this.f28862j.setVisibility(0);
    }

    public void setLeftButtonTextView(String str) {
        m11730b(str, (View.OnClickListener) null);
    }

    public void setTitle(CharSequence charSequence) {
        this.f28854b.setText(charSequence);
    }

    /* renamed from: a */
    public void m11734a(CharSequence charSequence, int i) {
        this.f28854b.setText(charSequence);
        this.f28854b.setTextColor(i);
    }

    public String getTitle() {
        return this.f28854b.getText().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m11726f() {
        ((Activity) this.f28853a).finish();
    }
}
