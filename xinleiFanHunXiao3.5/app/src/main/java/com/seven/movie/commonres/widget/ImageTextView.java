package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.ImageTextView);
        this.text = obtainStyledAttributes.getString(C4053R.styleable.ImageTextView_itv_text);
        int i = 0;
        this.resId = obtainStyledAttributes.getResourceId(C4053R.styleable.ImageTextView_itv_image_icon, 0);
        this.isShowLine = obtainStyledAttributes.getBoolean(C4053R.styleable.ImageTextView_itv_show_line, true);
        this.isShowRed = obtainStyledAttributes.getBoolean(C4053R.styleable.ImageTextView_itv_show_red, false);
        this.rightText = obtainStyledAttributes.getString(C4053R.styleable.ImageTextView_itv_right_text);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_image_text_view, (ViewGroup) null, false);
        addView(inflate);
        this.ivIcon = (ImageView) inflate.findViewById(C4053R.C4058id.iv_icon);
        this.tvText = (TextView) inflate.findViewById(C4053R.C4058id.tv_text);
        this.viewLine = inflate.findViewById(C4053R.C4058id.view_line);
        this.viewRedPoint = inflate.findViewById(C4053R.C4058id.v_red_point);
        this.tvNotice = (TextView) inflate.findViewById(C4053R.C4058id.tv_notice);
        setText(this.text);
        setIvIcon(this.resId);
        View view = this.viewLine;
        if (!this.isShowLine) {
            i = 8;
        }
        view.setVisibility(i);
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
        this.viewRedPoint.setVisibility(z ? 0 : 8);
    }

    public void setRightText(String str) {
        this.tvNotice.setText(StringUtils.emptyString(str));
    }

    public void setRedNum(int i) {
        setRedPoint(i > 0);
        if (i > 0) {
            TextView textView = this.tvNotice;
            textView.setText("有" + i + "条未读消息");
            return;
        }
        this.tvNotice.setText("");
    }
}
