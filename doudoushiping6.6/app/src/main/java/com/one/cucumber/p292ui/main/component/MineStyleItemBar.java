package com.one.cucumber.p292ui.main.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* renamed from: com.one.cucumber.ui.main.component.MineStyleItemBar */
/* loaded from: classes4.dex */
public class MineStyleItemBar extends LinearLayout {

    /* renamed from: a */
    private final TextView f32831a;

    /* renamed from: b */
    private final TextView f32832b;

    /* renamed from: c */
    private final ImageView f32833c;

    public MineStyleItemBar(Context context) {
        this(context, null);
    }

    public MineStyleItemBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MineStyleItemBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C8607R.C8611layout.layout_mine_style_item_bar, (ViewGroup) this, true);
        ViewGroup viewGroup = (ViewGroup) findViewById(C8607R.C8610id.ll_root_zone);
        ImageView imageView = (ImageView) findViewById(C8607R.C8610id.iv_logo);
        this.f32831a = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32832b = (TextView) findViewById(C8607R.C8610id.tv_desc);
        this.f32833c = (ImageView) findViewById(C8607R.C8610id.iv_arrow);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.MineStyleItemBar);
            setBlackMode(obtainStyledAttributes.getBoolean(C8607R.styleable.MineStyleItemBar_blackMode, false));
            String string = obtainStyledAttributes.getString(C8607R.styleable.MineStyleItemBar_title);
            if (string != null) {
                this.f32831a.setText(string);
            }
            String string2 = obtainStyledAttributes.getString(C8607R.styleable.MineStyleItemBar_desc);
            if (string2 != null) {
                this.f32832b.setText(string2);
            }
            Drawable drawable = obtainStyledAttributes.getDrawable(C8607R.styleable.MineStyleItemBar_logo);
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            }
            Drawable drawable2 = obtainStyledAttributes.getDrawable(C8607R.styleable.MineStyleItemBar_background);
            if (drawable2 != null) {
                viewGroup.setBackground(drawable2);
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setBlackMode(boolean z) {
        if (z) {
            this.f32831a.setTextColor(ContextCompat.getColor(getContext(), C8607R.color.dd_title));
            this.f32832b.setTextColor(ContextCompat.getColor(getContext(), C8607R.color.dd_title));
            this.f32833c.setImageResource(C8607R.C8609drawable.icon_arrow_right_white);
            return;
        }
        this.f32831a.setTextColor(ContextCompat.getColor(getContext(), C8607R.color.dd_black_title));
        this.f32832b.setTextColor(ContextCompat.getColor(getContext(), C8607R.color.dd_black_title));
        this.f32833c.setImageResource(C8607R.C8609drawable.icon_arrow_right_black);
    }

    public void setItemDesc(String str) {
        this.f32832b.setText(str);
    }
}
