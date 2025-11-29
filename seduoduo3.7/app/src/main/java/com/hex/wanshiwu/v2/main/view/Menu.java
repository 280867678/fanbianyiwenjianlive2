package com.hex.wanshiwu.v2.main.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import butterknife.ButterKnife;
import com.aiyouni.sdd67.R;
import us.ljj.vip01.C5413R;

/* renamed from: com.hex.wanshiwu.v2.main.view.Menu */
/* loaded from: classes2.dex */
public class Menu extends LinearLayout {

    /* renamed from: a */
    public String f29264a;

    /* renamed from: b */
    public Drawable f29265b;
    public ImageView menuIcon;
    public TextView menuTitle;

    public Menu(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14382a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.Menu);
        this.f29264a = obtainStyledAttributes.getString(1);
        this.f29265b = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setOrientation(1);
        setGravity(80);
        LinearLayout.inflate(context, R.layout.cell_menu_layout, this);
        ButterKnife.m36114a(this);
        this.menuTitle.setText(this.f29264a);
        this.menuIcon.setImageDrawable(this.f29265b);
    }

    public void setIcon(@DrawableRes int i) {
        this.menuIcon.setImageResource(i);
    }

    public void setTitle(String str) {
        this.menuTitle.setText(str);
    }

    public Menu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public Menu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29264a = "";
        m14382a(context, attributeSet, i);
    }
}
