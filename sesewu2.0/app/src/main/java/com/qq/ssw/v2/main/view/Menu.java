package com.qq.ssw.v2.main.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.qq.ssw6.R;
import tencent.p314jb.C2640a;

/* renamed from: com.qq.ssw.v2.main.view.Menu */
/* loaded from: classes.dex */
public class Menu extends LinearLayout {

    /* renamed from: a */
    public TextView f2691a;

    /* renamed from: b */
    public ImageView f2692b;

    /* renamed from: c */
    public String f2693c;

    /* renamed from: d */
    public Drawable f2694d;

    public Menu(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m11616a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2640a.f11761b);
        this.f2693c = obtainStyledAttributes.getString(1);
        this.f2694d = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setOrientation(1);
        setGravity(80);
        View inflate = LinearLayout.inflate(context, R.layout.cell_menu_layout, this);
        this.f2691a = (TextView) inflate.findViewById(R.id.menu_title);
        this.f2692b = (ImageView) inflate.findViewById(R.id.menu_icon);
        this.f2691a.setText(this.f2693c);
        this.f2692b.setImageDrawable(this.f2694d);
    }

    public void setIcon(int i) {
        this.f2692b.setImageResource(i);
    }

    public void setTitle(String str) {
        this.f2691a.setText(str);
    }

    public Menu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public Menu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2693c = "";
        m11616a(context, attributeSet);
    }
}
