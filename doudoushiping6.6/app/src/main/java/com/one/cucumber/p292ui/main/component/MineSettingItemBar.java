package com.one.cucumber.p292ui.main.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* renamed from: com.one.cucumber.ui.main.component.MineSettingItemBar */
/* loaded from: classes4.dex */
public class MineSettingItemBar extends RelativeLayout {

    /* renamed from: a */
    private final View f32830a;

    public MineSettingItemBar(Context context) {
        this(context, null);
    }

    public MineSettingItemBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MineSettingItemBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C8607R.C8611layout.layout_mine_setting_item_bar, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(C8607R.C8610id.iv_icon);
        TextView textView = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32830a = findViewById(C8607R.C8610id.v_bottom_line);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.MineSettingItemBar);
            m39130a(obtainStyledAttributes.getBoolean(C8607R.styleable.MineSettingItemBar_showBottomLine, true));
            String string = obtainStyledAttributes.getString(C8607R.styleable.MineSettingItemBar_icon_title);
            if (string != null) {
                textView.setText(string);
            }
            Drawable drawable = obtainStyledAttributes.getDrawable(C8607R.styleable.MineSettingItemBar_icon);
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public void m39130a(boolean z) {
        this.f32830a.setVisibility(z ? 0 : 8);
    }
}
