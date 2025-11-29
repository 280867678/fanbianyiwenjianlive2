package com.faceunity.beautycontrolview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes4.dex */
public class BeautyBox extends LinearLayout implements Checkable {

    /* renamed from: a */
    private boolean f13645a;

    /* renamed from: b */
    private boolean f13646b;

    /* renamed from: c */
    private boolean f13647c;

    /* renamed from: d */
    private AbstractC4687a f13648d;

    /* renamed from: e */
    private int f13649e;

    /* renamed from: f */
    private Drawable f13650f;

    /* renamed from: g */
    private Drawable f13651g;

    /* renamed from: h */
    private String f13652h;

    /* renamed from: i */
    private String f13653i;

    /* renamed from: j */
    private int f13654j;

    /* renamed from: k */
    private int f13655k;

    /* renamed from: l */
    private ImageView f13656l;

    /* renamed from: m */
    private TextView f13657m;

    /* renamed from: com.faceunity.beautycontrolview.BeautyBox$a */
    /* loaded from: classes4.dex */
    public interface AbstractC4687a {
        /* renamed from: a */
        void mo55102a(BeautyBox beautyBox, boolean z);
    }

    public BeautyBox(Context context) {
        this(context, null);
    }

    public BeautyBox(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BeautyBox(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C4696R.C4700layout.layout_beauty_box, this);
        this.f13656l = (ImageView) findViewById(C4696R.C4699id.beauty_box_img);
        this.f13657m = (TextView) findViewById(C4696R.C4699id.beauty_box_text);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4696R.styleable.BeautyBox, i, 0);
        this.f13650f = obtainStyledAttributes.getDrawable(C4696R.styleable.BeautyBox_drawable_normal);
        this.f13651g = obtainStyledAttributes.getDrawable(C4696R.styleable.BeautyBox_drawable_checked);
        this.f13652h = obtainStyledAttributes.getString(C4696R.styleable.BeautyBox_text_normal);
        this.f13653i = obtainStyledAttributes.getString(C4696R.styleable.BeautyBox_text_checked);
        if (TextUtils.isEmpty(this.f13653i)) {
            this.f13653i = this.f13652h;
        }
        this.f13654j = obtainStyledAttributes.getColor(C4696R.styleable.BeautyBox_textColor_normal, getResources().getColor(C4696R.color.main_color_c5c5c5));
        this.f13655k = obtainStyledAttributes.getColor(C4696R.styleable.BeautyBox_textColor_checked, getResources().getColor(C4696R.color.main_color));
        boolean z = obtainStyledAttributes.getBoolean(C4696R.styleable.BeautyBox_checked, false);
        this.f13649e = obtainStyledAttributes.getInt(C4696R.styleable.BeautyBox_checked_model, 1);
        this.f13657m.setText(this.f13652h);
        this.f13657m.setTextColor(getResources().getColor(C4696R.color.main_color_c5c5c5));
        this.f13656l.setImageDrawable(this.f13650f);
        setChecked(z);
        obtainStyledAttributes.recycle();
        setOnClickListener(new View.OnClickListener() { // from class: com.faceunity.beautycontrolview.BeautyBox.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        boolean performClick = super.performClick();
        if (!performClick) {
            playSoundEffect(0);
        }
        return performClick;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f13646b = z;
        this.f13656l.setImageDrawable(this.f13646b ? this.f13651g : this.f13650f);
        this.f13657m.setText(this.f13646b ? this.f13653i : this.f13652h);
        this.f13657m.setTextColor(this.f13646b ? this.f13655k : this.f13654j);
        if (!this.f13647c) {
            this.f13647c = true;
            AbstractC4687a aVar = this.f13648d;
            if (aVar != null) {
                aVar.mo55102a(this, this.f13646b);
            }
            this.f13647c = false;
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f13646b;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        boolean z;
        int i = this.f13649e;
        boolean z2 = true;
        if (i == 1) {
            if (!this.f13645a && (z = this.f13646b)) {
                z2 = z;
            } else if (this.f13646b) {
                z2 = false;
            }
            setChecked(z2);
        } else if (i == 2) {
            setChecked(!this.f13646b);
        } else if (i == 3) {
            setChecked(this.f13646b);
        }
    }

    public void setSelect(boolean z) {
        this.f13645a = z;
    }

    public void setBackgroundImg(int i) {
        this.f13656l.setBackgroundResource(i);
    }

    /* renamed from: a */
    public void m55114a() {
        this.f13656l.setBackground(null);
    }

    public void setOnCheckedChangeListener(AbstractC4687a aVar) {
        this.f13648d = aVar;
    }
}
