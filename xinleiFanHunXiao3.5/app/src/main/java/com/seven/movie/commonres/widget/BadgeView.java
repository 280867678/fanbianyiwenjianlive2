package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Html;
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.BadgeView);
        this.title = obtainStyledAttributes.getString(C4053R.styleable.BadgeView_bv_title);
        this.resId = obtainStyledAttributes.getResourceId(C4053R.styleable.BadgeView_bv_icon, 0);
        this.isShowLine = obtainStyledAttributes.getBoolean(C4053R.styleable.BadgeView_bv_show_line, true);
        this.promosion = obtainStyledAttributes.getInt(C4053R.styleable.BadgeView_bv_promotion, 0);
        this.viewingNum = obtainStyledAttributes.getInt(C4053R.styleable.BadgeView_bv_view_num, 0);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_badge, (ViewGroup) null, false);
        addView(inflate);
        this.ivIcon = (ImageView) inflate.findViewById(C4053R.C4058id.iv_user_promotion);
        this.tvUserBadge = (TextView) inflate.findViewById(C4053R.C4058id.tv_user_badge);
        this.tvUserPromotion = (TextView) inflate.findViewById(C4053R.C4058id.tv_user_promotion);
        this.vLine = inflate.findViewById(C4053R.C4058id.view_line);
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
        this.vLine.setVisibility(z ? 0 : 8);
    }

    public void setViewingNum(int i) {
        this.viewingNum = i;
        setNum();
    }

    public void setDescText(String str) {
        this.tvUserPromotion.setText(Html.fromHtml(StringUtils.emptyString(str)));
    }

    public void setNum() {
        String str;
        if (this.viewingNum == -1) {
            str = "累积推广<font color='#FA1D67'>" + this.promosion + "人</font>—每日观影次数<font color='#FA1D67'>无限</font>";
        } else {
            str = "累积推广<font color='#FA1D67'>" + this.promosion + "人</font>—每日观影次数<font color='#FA1D67'>+" + this.viewingNum + "</font>";
        }
        this.tvUserPromotion.setText(Html.fromHtml(str));
    }
}
