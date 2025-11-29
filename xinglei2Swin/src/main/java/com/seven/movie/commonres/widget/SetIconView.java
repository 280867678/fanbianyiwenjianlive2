package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.R$styleable;
import io.reactivex.annotations.NonNull;

public class SetIconView extends FrameLayout {
    private boolean isCheck;
    private boolean isDufualt;
    private ImageView mIvCheck;
    private ImageView mIvIcon;
    private RelativeLayout mRlBg;
    private int resId;
    private String text;
    private TextView tvDefualt;
    private TextView tvName;

    public SetIconView(@NonNull Context context) {
        this(context, null);
    }

    public SetIconView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SetIconView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.SetIconView);
        this.isCheck = attributeSet.getBoolean(R$styleable.SetIconView_is_check, false);
        this.resId = attributeSet.getResourceId(R$styleable.SetIconView_icon, 0);
        this.isDufualt = attributeSet.getBoolean(R$styleable.SetIconView_is_show_dufualt, false);
        this.text = attributeSet.getString(R$styleable.SetIconView_name);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.view_set_icon, null, false);
        addView(attributeSet);
        this.mIvCheck = (ImageView) attributeSet.findViewById(R$id.iv_check);
        this.mIvIcon = (ImageView) attributeSet.findViewById(R$id.iv_icon);
        this.tvName = (TextView) attributeSet.findViewById(R$id.tv_name);
        this.tvDefualt = (TextView) attributeSet.findViewById(R$id.tv_default);
        this.mRlBg = (RelativeLayout) attributeSet.findViewById(R$id.rl_bg);
        setCheck(this.isCheck);
        setResId(this.resId);
        showDefualt(this.isDufualt);
        setTextName(this.text);
    }

    public void setCheck(boolean z) {
        this.mIvCheck.setImageResource(z ? R$mipmap.common_tick_sel : R$mipmap.common_tick_nor_gray);
        this.mRlBg.setBackgroundResource(z ? R$drawable.ll_seticon_select_bg : R$drawable.ll_seticon_bg);
    }

    public void setResId(int i) {
        if (i != 0) {
            this.mIvIcon.setImageResource(i);
        }
    }

    public void showDefualt(boolean z) {
        this.tvDefualt.setVisibility(z ? false : true);
    }

    public void setTextName(String str) {
        this.tvName.setText(StringUtils.emptyString(str));
    }
}
