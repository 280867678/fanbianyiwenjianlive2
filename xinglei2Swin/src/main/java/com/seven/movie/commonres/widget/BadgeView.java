package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.Html;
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

public class BadgeView extends LinearLayout {
    private boolean isShowLine;
    private ImageView ivIcon;
    private int promosion;
    private int resId;
    private String title;
    private TextView tvUserBadge;
    private TextView tvUserPromotion;
    private View vLine;
    private int viewingNum;

    public BadgeView(Context context) {
        this(context, null);
    }

    public BadgeView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BadgeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.BadgeView);
        this.title = attributeSet.getString(R$styleable.BadgeView_bv_title);
        this.resId = attributeSet.getResourceId(R$styleable.BadgeView_bv_icon, 0);
        this.isShowLine = attributeSet.getBoolean(R$styleable.BadgeView_bv_show_line, true);
        this.promosion = attributeSet.getInt(R$styleable.BadgeView_bv_promotion, 0);
        this.viewingNum = attributeSet.getInt(R$styleable.BadgeView_bv_view_num, 0);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.widget_badge, null, false);
        addView(attributeSet);
        this.ivIcon = (ImageView) attributeSet.findViewById(R$id.iv_user_promotion);
        this.tvUserBadge = (TextView) attributeSet.findViewById(R$id.tv_user_badge);
        this.tvUserPromotion = (TextView) attributeSet.findViewById(R$id.tv_user_promotion);
        this.vLine = attributeSet.findViewById(R$id.view_line);
        setImageResId(this.resId);
        setText(this.title);
        setPromosion(this.promosion);
        setViewingNum(this.viewingNum);
        setShowLine(this.isShowLine);
    }

    public void setText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.tvUserBadge.setText(str);
        }
    }

    public void setImageResId(int i) {
        if (i != 0) {
            this.ivIcon.setImageResource(i);
        }
    }

    public void setPromosion(int i) {
        this.promosion = i;
        setNum();
    }

    public void setShowLine(boolean z) {
        this.vLine.setVisibility(z ? false : true);
    }

    public void setViewingNum(int i) {
        this.viewingNum = i;
        setNum();
    }

    public void setDescText(String str) {
        this.tvUserPromotion.setText(Html.fromHtml(StringUtils.emptyString(str)));
    }

    public void setNum() {
        String stringBuilder;
        String str = "累积推广<font color='#FA1D67'>";
        StringBuilder stringBuilder2;
        if (this.viewingNum == -1) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(this.promosion);
            stringBuilder2.append("人</font>—每日观影次数<font color='#FA1D67'>无限</font>");
            stringBuilder = stringBuilder2.toString();
        } else {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(this.promosion);
            stringBuilder2.append("人</font>—每日观影次数<font color='#FA1D67'>+");
            stringBuilder2.append(this.viewingNum);
            stringBuilder2.append("</font>");
            stringBuilder = stringBuilder2.toString();
        }
        this.tvUserPromotion.setText(Html.fromHtml(stringBuilder));
    }
}
