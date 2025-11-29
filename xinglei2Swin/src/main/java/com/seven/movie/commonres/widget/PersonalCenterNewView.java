package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;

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
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.PersonalCenterNewView);
        this.text = attributeSet.getString(R$styleable.PersonalCenterNewView_pcvn_text);
        this.resId = attributeSet.getResourceId(R$styleable.PersonalCenterNewView_pcvn_image_icon, 0);
        this.marginTop = attributeSet.getDimension(R$styleable.PersonalCenterNewView_pcvn_margin_top, 4.0f);
        this.size = attributeSet.getDimension(R$styleable.PersonalCenterNewView_pcvn_text_size, 13.0f);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.widget_personal_center_new_view, null, false);
        attributeSet.setLayoutParams(new LayoutParams(-1, -1));
        addView(attributeSet);
        this.ivIcon = (ImageView) attributeSet.findViewById(R$id.iv_icon);
        this.tvText = (TextView) attributeSet.findViewById(R$id.tv_text);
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
        ((LayoutParams) this.tvText.getLayoutParams()).setMargins(0, (int) f, 0, 0);
    }
}
