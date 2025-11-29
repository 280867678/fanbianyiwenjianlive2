package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class EmptyViewLayout extends LinearLayout {

    /* renamed from: a */
    public static final int f37187a = 0;

    /* renamed from: b */
    public static final int f37188b = 1;

    /* renamed from: c */
    public static final int f37189c = 2;

    /* renamed from: e */
    private View f37191e;

    /* renamed from: f */
    private Context f37192f;

    /* renamed from: g */
    private LinearLayout f37193g;

    /* renamed from: h */
    private LinearLayout f37194h;

    /* renamed from: i */
    private ImageView f37195i;

    /* renamed from: j */
    private TextView f37196j;

    /* renamed from: k */
    private TextView f37197k;

    /* renamed from: l */
    private FrameLayout f37198l;

    /* renamed from: m */
    private View f37199m;

    /* renamed from: n */
    private Drawable f37200n;

    /* renamed from: o */
    private Drawable f37201o;

    /* renamed from: p */
    private String f37202p;

    /* renamed from: q */
    private String f37203q;

    /* renamed from: r */
    private int f37204r = 0;

    /* renamed from: d */
    AbstractC10916a f37190d = null;

    /* renamed from: com.one.cucumber.widget.EmptyViewLayout$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10916a {
        /* renamed from: a */
        void mo35450a(View view, int i);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public EmptyViewLayout(Context context) {
        super(context);
        if (!isInEditMode()) {
            m35453a(context);
        }
    }

    public EmptyViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (!isInEditMode()) {
            m35453a(context);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.EmptyViewLayout);
            this.f37196j.setText(obtainStyledAttributes.getString(C8607R.styleable.EmptyViewLayout_emptytitle));
            Drawable drawable = obtainStyledAttributes.getDrawable(C8607R.styleable.EmptyViewLayout_logoNetError);
            this.f37200n = drawable == null ? this.f37200n : drawable;
            Drawable drawable2 = obtainStyledAttributes.getDrawable(C8607R.styleable.EmptyViewLayout_logoNoData);
            this.f37201o = drawable2 == null ? this.f37201o : drawable2;
            int color = context.getResources().getColor(C8607R.color.text_middle);
            ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C8607R.styleable.EmptyViewLayout_titleColor);
            this.f37196j.setTextColor(colorStateList == null ? ColorStateList.valueOf(color) : colorStateList);
            this.f37196j.setTextSize(0, obtainStyledAttributes.getDimension(C8607R.styleable.EmptyViewLayout_titleSize, 16.0f));
            ColorStateList colorStateList2 = obtainStyledAttributes.getColorStateList(C8607R.styleable.EmptyViewLayout_buttonColor);
            this.f37197k.setTextColor(colorStateList2 == null ? ColorStateList.valueOf(color) : colorStateList2);
            this.f37197k.setTextSize(0, obtainStyledAttributes.getDimension(C8607R.styleable.EmptyViewLayout_buttonTextSize, 16.0f));
            m35451a("");
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    private void m35453a(Context context) {
        this.f37192f = context;
        this.f37191e = LayoutInflater.from(context).inflate(C8607R.C8611layout.layout_empty_view, (ViewGroup) this, true);
        this.f37193g = (LinearLayout) this.f37191e.findViewById(C8607R.C8610id.ll_main);
        this.f37194h = (LinearLayout) this.f37191e.findViewById(C8607R.C8610id.ll_wait);
        this.f37195i = (ImageView) this.f37191e.findViewById(C8607R.C8610id.iv_status_icon);
        this.f37196j = (TextView) this.f37191e.findViewById(C8607R.C8610id.tv_content);
        this.f37197k = (TextView) this.f37191e.findViewById(C8607R.C8610id.tv_button);
        this.f37198l = (FrameLayout) this.f37191e.findViewById(C8607R.C8610id.fl_no_data);
        this.f37197k.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.EmptyViewLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EmptyViewLayout.this.f37190d != null) {
                    EmptyViewLayout.this.f37190d.mo35450a(view, EmptyViewLayout.this.f37204r);
                }
            }
        });
    }

    public void setNoDataView(View view) {
        this.f37199m = view;
        this.f37198l.removeAllViews();
        this.f37198l.addView(view);
    }

    public void setNetErrorLogo(Drawable drawable) {
        this.f37200n = drawable;
    }

    public void setNoDataLogo(Drawable drawable) {
        this.f37201o = drawable;
    }

    public void setContent(String str) {
        this.f37202p = str;
    }

    public void setBtnTitle(String str) {
        this.f37203q = str;
    }

    private void setDrawable(Drawable drawable) {
        if (drawable != null) {
            this.f37195i.setVisibility(0);
            this.f37195i.setImageDrawable(drawable);
            return;
        }
        this.f37195i.setVisibility(8);
    }

    public void setState(int i) {
        this.f37204r = i;
        m35451a("");
    }

    public void setState(int i, String str) {
        this.f37204r = i;
        m35451a(str);
    }

    /* renamed from: a */
    private void m35451a(String str) {
        int i = this.f37204r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (this.f37199m != null) {
                        this.f37198l.setVisibility(0);
                        this.f37193g.setVisibility(8);
                        return;
                    }
                    if (TextUtils.isEmpty(str)) {
                        this.f37192f.getResources().getString(C8607R.string.no_data_str);
                    }
                    this.f37194h.setVisibility(8);
                    this.f37196j.setVisibility(8);
                    this.f37197k.setVisibility(8);
                    setDrawable(this.f37201o);
                }
            } else if (this.f37199m != null) {
                this.f37198l.setVisibility(8);
                this.f37193g.setVisibility(0);
            } else {
                if (TextUtils.isEmpty(str)) {
                    str = this.f37192f.getResources().getString(C8607R.string.transient_no_data);
                }
                this.f37194h.setVisibility(8);
                this.f37197k.setVisibility(0);
                if (!TextUtils.isEmpty(this.f37203q)) {
                    this.f37197k.setText(this.f37203q);
                } else {
                    this.f37197k.setText(C8607R.string.net_retry);
                }
                setDrawable(this.f37200n);
                this.f37196j.setText(str);
            }
        } else if (this.f37199m != null) {
            this.f37198l.setVisibility(8);
            this.f37193g.setVisibility(0);
        } else {
            if (TextUtils.isEmpty(str)) {
                str = this.f37192f.getResources().getString(C8607R.string.loading_data_str);
            }
            this.f37194h.setVisibility(0);
            this.f37197k.setVisibility(8);
            setDrawable(null);
            this.f37196j.setText(str);
        }
    }

    public void setButtonClickListener(AbstractC10916a aVar) {
        this.f37190d = aVar;
    }
}
