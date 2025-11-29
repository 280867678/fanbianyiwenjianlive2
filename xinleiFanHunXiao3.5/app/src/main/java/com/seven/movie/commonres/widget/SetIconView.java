package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.C4053R;
import io.reactivex.annotations.NonNull;

/* loaded from: classes10.dex */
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.SetIconView);
        this.isCheck = obtainStyledAttributes.getBoolean(C4053R.styleable.SetIconView_is_check, false);
        this.resId = obtainStyledAttributes.getResourceId(C4053R.styleable.SetIconView_icon, 0);
        this.isDufualt = obtainStyledAttributes.getBoolean(C4053R.styleable.SetIconView_is_show_dufualt, false);
        this.text = obtainStyledAttributes.getString(C4053R.styleable.SetIconView_name);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.view_set_icon, (ViewGroup) null, false);
        addView(inflate);
        this.mIvCheck = (ImageView) inflate.findViewById(C4053R.C4058id.iv_check);
        this.mIvIcon = (ImageView) inflate.findViewById(C4053R.C4058id.iv_icon);
        this.tvName = (TextView) inflate.findViewById(C4053R.C4058id.tv_name);
        this.tvDefualt = (TextView) inflate.findViewById(C4053R.C4058id.tv_default);
        this.mRlBg = (RelativeLayout) inflate.findViewById(C4053R.C4058id.rl_bg);
        setCheck(this.isCheck);
        setResId(this.resId);
        showDefualt(this.isDufualt);
        setTextName(this.text);
    }

    public void setCheck(boolean z) {
        this.mIvCheck.setImageResource(z ? C4053R.mipmap.common_tick_sel : C4053R.mipmap.common_tick_nor_gray);
        this.mRlBg.setBackgroundResource(z ? C4053R.C4057drawable.ll_seticon_select_bg : C4053R.C4057drawable.ll_seticon_bg);
    }

    public void setResId(int i) {
        if (i != 0) {
            this.mIvIcon.setImageResource(i);
        }
    }

    public void showDefualt(boolean z) {
        this.tvDefualt.setVisibility(z ? 0 : 8);
    }

    public void setTextName(String str) {
        this.tvName.setText(StringUtils.emptyString(str));
    }
}
