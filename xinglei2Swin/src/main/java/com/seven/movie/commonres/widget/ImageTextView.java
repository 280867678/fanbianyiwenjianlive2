package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;

public class ImageTextView extends LinearLayout {
    private boolean isShowLine;
    private boolean isShowRed;
    private ImageView ivIcon;
    private int resId;
    private String rightText;
    private String text;
    private TextView tvNotice;
    private TextView tvText;
    private View viewLine;
    private View viewRedPoint;

    public ImageTextView(Context context) {
        this(context, null);
    }

    public ImageTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageTextView);
        this.text = attributeSet.getString(R$styleable.ImageTextView_itv_text);
        int i = 0;
        this.resId = attributeSet.getResourceId(R$styleable.ImageTextView_itv_image_icon, 0);
        this.isShowLine = attributeSet.getBoolean(R$styleable.ImageTextView_itv_show_line, true);
        this.isShowRed = attributeSet.getBoolean(R$styleable.ImageTextView_itv_show_red, false);
        this.rightText = attributeSet.getString(R$styleable.ImageTextView_itv_right_text);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.widget_image_text_view, null, false);
        addView(attributeSet);
        this.ivIcon = (ImageView) attributeSet.findViewById(R$id.iv_icon);
        this.tvText = (TextView) attributeSet.findViewById(R$id.tv_text);
        this.viewLine = attributeSet.findViewById(R$id.view_line);
        this.viewRedPoint = attributeSet.findViewById(R$id.v_red_point);
        this.tvNotice = (TextView) attributeSet.findViewById(R$id.tv_notice);
        setText(this.text);
        setIvIcon(this.resId);
        attributeSet = this.viewLine;
        if (!this.isShowLine) {
            i = 8;
        }
        attributeSet.setVisibility(i);
        setRedPoint(this.isShowRed);
        setRightText(this.rightText);
    }

    public void setIvIcon(int i) {
        if (i != 0) {
            this.ivIcon.setImageResource(i);
        }
    }

    public void setText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.tvText.setText(str);
        }
    }

    public void setRedPoint(boolean z) {
        this.viewRedPoint.setVisibility(z ? false : true);
    }

    public void setRightText(String str) {
        this.tvNotice.setText(StringUtils.emptyString(str));
    }

    public void setRedNum(int i) {
        setRedPoint(i > 0);
        if (i > 0) {
            TextView textView = this.tvNotice;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("有");
            stringBuilder.append(i);
            stringBuilder.append("条未读消息");
            textView.setText(stringBuilder.toString());
            return;
        }
        this.tvNotice.setText("");
    }
}
