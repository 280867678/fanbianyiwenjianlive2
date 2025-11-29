package com.seven.movie.commonres.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.R$styleable;

public class StatusBar extends LinearLayout {
    private boolean isImmersive;
    private boolean isRightShow;
    private boolean isShowLine;
    private ImageView ivBack;
    private LinearLayout llStatus;
    private OnClickListener onLeftClickListener;
    private OnClickListener onRightClickListener;
    private int resId;
    private String rightText;
    private String title;
    private View tvDiv;
    private TextView tvRight;
    private TextView tvTitle;
    private View vStatus;

    public StatusBar(Context context) {
        this(context, null);
    }

    public StatusBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StatusBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isRightShow = false;
        this.isImmersive = false;
        this.isShowLine = false;
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.StatusBar);
        this.title = attributeSet.getString(R$styleable.StatusBar_sb_title);
        this.resId = attributeSet.getResourceId(R$styleable.StatusBar_sb_icon, 0);
        this.rightText = attributeSet.getString(R$styleable.StatusBar_sb_right);
        this.isRightShow = attributeSet.getBoolean(R$styleable.StatusBar_sb_right_show, false);
        this.isShowLine = attributeSet.getBoolean(R$styleable.StatusBar_sb_line, false);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.statusbar_view, null, false);
        this.tvTitle = (TextView) attributeSet.findViewById(R$id.tv_title);
        this.tvRight = (TextView) attributeSet.findViewById(R$id.tv_right);
        this.ivBack = (ImageView) attributeSet.findViewById(R$id.iv_back);
        this.vStatus = attributeSet.findViewById(R$id.v_status);
        this.llStatus = (LinearLayout) attributeSet.findViewById(R$id.ll_status);
        this.tvDiv = attributeSet.findViewById(R$id.tv_div);
        addView(attributeSet);
        this.tvRight.setOnClickListener(new -$$Lambda$StatusBar$JkGxtGGmD7KnjxJZEZF_ymFxxNo());
        this.ivBack.setOnClickListener(new -$$Lambda$StatusBar$cjT_8iOBBcPjlxeJzsejnQOsoqA());
        setTitle(this.title);
        setImageResId(this.resId);
        setRightText(this.rightText);
        showLine(this.isShowLine);
    }

    public /* synthetic */ void lambda$initView$0$StatusBar(View view) {
        OnClickListener onClickListener = this.onRightClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$StatusBar(View view) {
        OnClickListener onClickListener = this.onLeftClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setRightOnClickListener(OnClickListener onClickListener) {
        this.onRightClickListener = onClickListener;
    }

    public void setLeftOnClickListener(OnClickListener onClickListener) {
        this.onLeftClickListener = onClickListener;
    }

    public void setTitle(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.tvTitle.setText(str);
        }
    }

    public void setImageResId(int i) {
        if (i != 0) {
            this.ivBack.setImageResource(i);
        }
    }

    public void showBack(boolean z) {
        this.ivBack.setVisibility(z ? false : true);
    }

    public void showRight(boolean z) {
        this.tvRight.setVisibility(z ? false : true);
    }

    public void setRightText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.tvRight.setVisibility(8);
            return;
        }
        this.tvRight.setText(str);
        this.tvRight.setVisibility(0);
    }

    public void showLine(boolean z) {
        this.tvDiv.setVisibility(z ? false : true);
    }

    public void setTitleBackground(int i) {
        this.llStatus.setBackgroundResource(i);
    }

    public void setTitleBackgroundColor(int i) {
        this.llStatus.setBackgroundColor(ContextCompat.getColor(getContext(), i));
    }

    public void setRightTextColor(int i) {
        this.tvRight.setTextColor(ContextCompat.getColor(getContext(), i));
    }

    public void isShowRight(boolean z) {
        this.tvRight.setVisibility(z ? false : true);
    }

    public View getStatusView() {
        return this.vStatus;
    }

    public TextView getTvRight() {
        return this.tvRight;
    }

    public void setTvRightDrawable(int i, String str) {
        this.tvRight.setBackgroundResource(i);
        if (StringUtils.isNotEmpty(str) != 0) {
            this.tvRight.setText(str);
        }
        LayoutParams layoutParams = (LayoutParams) this.tvRight.getLayoutParams();
        layoutParams.height = (int) DeviceUtils.dpToPixel(getContext(), 24.0f);
        this.tvRight.setPadding(20, 2, 20, 2);
        this.tvRight.setLayoutParams(layoutParams);
        layoutParams.setMargins(0, 0, 40, 0);
        this.tvRight.setLayoutParams(layoutParams);
    }

    public void setTitleColor(int i) {
        this.tvTitle.setTextColor(ContextCompat.getColor(getContext(), i));
    }

    public void setImmersive(Activity activity) {
        ImmersionBar.with(activity).statusBarView(this.vStatus).init();
    }

    public void chooseWhiteTheme(Activity activity) {
        setImmersive(activity);
        setImageResId(R$mipmap.common_nav_back_black);
        setTitleBackgroundColor(R$color.public_white);
        setRightTextColor(R$color.text_title);
        setTitleColor(R$color.text_title);
        setWhiteToBlackImmersive(activity);
    }

    public void setWhiteToBlackImmersive(Activity activity) {
        ImmersionBar.with(activity).statusBarView(this.vStatus).statusBarDarkFont(true, 0.2f).init();
    }
}
