package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class PersonalCenterNewView extends LinearLayout {
    private ImageView ivIcon;
    private float marginTop;
    private int resId;
    private float size;
    private String text;
    private TextView tvText;

    public PersonalCenterNewView(Context context) {
        this(context, null);
    }

    public PersonalCenterNewView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PersonalCenterNewView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.PersonalCenterNewView);
        this.text = obtainStyledAttributes.getString(C4053R.styleable.PersonalCenterNewView_pcvn_text);
        this.resId = obtainStyledAttributes.getResourceId(C4053R.styleable.PersonalCenterNewView_pcvn_image_icon, 0);
        this.marginTop = obtainStyledAttributes.getDimension(C4053R.styleable.PersonalCenterNewView_pcvn_margin_top, 4.0f);
        this.size = obtainStyledAttributes.getDimension(C4053R.styleable.PersonalCenterNewView_pcvn_text_size, 13.0f);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_personal_center_new_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.ivIcon = (ImageView) inflate.findViewById(C4053R.C4058id.iv_icon);
        this.tvText = (TextView) inflate.findViewById(C4053R.C4058id.tv_text);
        setText(this.text);
        setImageResId(this.resId);
        setTextSize(this.size);
        setMarginTop(this.marginTop);
    }

    public void setText(String str) {
        this.tvText.setText(StringUtils.emptyString(str));
    }

    public void setImageResId(int i) {
        if (i != 0) {
            this.ivIcon.setImageResource(i);
        }
    }

    public void setTextSize(float f) {
        this.tvText.setTextSize(2, f);
    }

    public void setTextColor(int i) {
        this.tvText.setTextColor(ContextCompat.getColor(getContext(), i));
    }

    public void setMarginTop(float f) {
        ((LinearLayout.LayoutParams) this.tvText.getLayoutParams()).setMargins(0, (int) f, 0, 0);
    }
}
