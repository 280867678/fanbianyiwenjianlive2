package com.seven.movie.commonres.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class StatusBar extends LinearLayout {
    private boolean isImmersive;
    private boolean isRightShow;
    private boolean isShowLine;
    private ImageView ivBack;
    private LinearLayout llStatus;
    private View.OnClickListener onLeftClickListener;
    private View.OnClickListener onRightClickListener;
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.StatusBar);
        this.title = obtainStyledAttributes.getString(C4053R.styleable.StatusBar_sb_title);
        this.resId = obtainStyledAttributes.getResourceId(C4053R.styleable.StatusBar_sb_icon, 0);
        this.rightText = obtainStyledAttributes.getString(C4053R.styleable.StatusBar_sb_right);
        this.isRightShow = obtainStyledAttributes.getBoolean(C4053R.styleable.StatusBar_sb_right_show, false);
        this.isShowLine = obtainStyledAttributes.getBoolean(C4053R.styleable.StatusBar_sb_line, false);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.statusbar_view, (ViewGroup) null, false);
        this.tvTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_title);
        this.tvRight = (TextView) inflate.findViewById(C4053R.C4058id.tv_right);
        this.ivBack = (ImageView) inflate.findViewById(C4053R.C4058id.iv_back);
        this.vStatus = inflate.findViewById(C4053R.C4058id.v_status);
        this.llStatus = (LinearLayout) inflate.findViewById(C4053R.C4058id.ll_status);
        this.tvDiv = inflate.findViewById(C4053R.C4058id.tv_div);
        addView(inflate);
        this.tvRight.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$StatusBar$JkGxtGGmD7KnjxJZEZF_ymFxxNo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatusBar.this.lambda$initView$0$StatusBar(view);
            }
        });
        this.ivBack.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$StatusBar$cjT_8iOBBcPjlxeJzsejnQOsoqA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatusBar.this.lambda$initView$1$StatusBar(view);
            }
        });
        setTitle(this.title);
        setImageResId(this.resId);
        setRightText(this.rightText);
        showLine(this.isShowLine);
    }

    public /* synthetic */ void lambda$initView$0$StatusBar(View view) {
        View.OnClickListener onClickListener = this.onRightClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$StatusBar(View view) {
        View.OnClickListener onClickListener = this.onLeftClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setRightOnClickListener(View.OnClickListener onClickListener) {
        this.onRightClickListener = onClickListener;
    }

    public void setLeftOnClickListener(View.OnClickListener onClickListener) {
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
        this.ivBack.setVisibility(z ? 0 : 8);
    }

    public void showRight(boolean z) {
        this.tvRight.setVisibility(z ? 0 : 8);
    }

    public void setRightText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.tvRight.setText(str);
            this.tvRight.setVisibility(0);
            return;
        }
        this.tvRight.setVisibility(8);
    }

    public void showLine(boolean z) {
        this.tvDiv.setVisibility(z ? 0 : 8);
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
        this.tvRight.setVisibility(z ? 0 : 8);
    }

    public View getStatusView() {
        return this.vStatus;
    }

    public TextView getTvRight() {
        return this.tvRight;
    }

    public void setTvRightDrawable(int i, String str) {
        this.tvRight.setBackgroundResource(i);
        if (StringUtils.isNotEmpty(str)) {
            this.tvRight.setText(str);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.tvRight.getLayoutParams();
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
        setImageResId(C4053R.mipmap.common_nav_back_black);
        setTitleBackgroundColor(C4053R.C4056color.public_white);
        setRightTextColor(C4053R.C4056color.text_title);
        setTitleColor(C4053R.C4056color.text_title);
        setWhiteToBlackImmersive(activity);
    }

    public void setWhiteToBlackImmersive(Activity activity) {
        ImmersionBar.with(activity).statusBarView(this.vStatus).statusBarDarkFont(true, 0.2f).init();
    }
}
