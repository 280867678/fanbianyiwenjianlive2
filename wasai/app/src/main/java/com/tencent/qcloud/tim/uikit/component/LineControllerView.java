package com.tencent.qcloud.tim.uikit.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.utils.ScreenUtil;

/* loaded from: classes.dex */
public class LineControllerView extends LinearLayout {
    private String mContent;
    private TextView mContentText;
    private boolean mIsBottom;
    private boolean mIsJump;
    private boolean mIsSwitch;
    private String mName;
    private TextView mNameText;
    private ImageView mNavArrowView;
    private Switch mSwitchView;

    public LineControllerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(C4267R.C4270layout.line_controller_view, this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4267R.styleable.LineControllerView, 0, 0);
        try {
            this.mName = obtainStyledAttributes.getString(C4267R.styleable.LineControllerView_name);
            this.mContent = obtainStyledAttributes.getString(C4267R.styleable.LineControllerView_subject);
            this.mIsBottom = obtainStyledAttributes.getBoolean(C4267R.styleable.LineControllerView_isBottom, false);
            this.mIsJump = obtainStyledAttributes.getBoolean(C4267R.styleable.LineControllerView_canNav, false);
            this.mIsSwitch = obtainStyledAttributes.getBoolean(C4267R.styleable.LineControllerView_isSwitch, false);
            setUpView();
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void setUpView() {
        this.mNameText = (TextView) findViewById(C4267R.C4269id.name);
        this.mNameText.setText(this.mName);
        this.mContentText = (TextView) findViewById(C4267R.C4269id.content);
        this.mContentText.setText(this.mContent);
        int i = 0;
        findViewById(C4267R.C4269id.bottomLine).setVisibility(this.mIsBottom ? 0 : 8);
        this.mNavArrowView = (ImageView) findViewById(C4267R.C4269id.rightArrow);
        this.mNavArrowView.setVisibility(this.mIsJump ? 0 : 8);
        ((RelativeLayout) findViewById(C4267R.C4269id.contentText)).setVisibility(this.mIsSwitch ? 8 : 0);
        this.mSwitchView = (Switch) findViewById(C4267R.C4269id.btnSwitch);
        Switch r0 = this.mSwitchView;
        if (!this.mIsSwitch) {
            i = 8;
        }
        r0.setVisibility(i);
    }

    public String getContent() {
        return this.mContentText.getText().toString();
    }

    public void setContent(String str) {
        this.mContent = str;
        this.mContentText.setText(str);
    }

    public void setSingleLine(boolean z) {
        this.mContentText.setSingleLine(z);
    }

    public void setCanNav(boolean z) {
        this.mIsJump = z;
        this.mNavArrowView.setVisibility(z ? 0 : 8);
        if (z) {
            ViewGroup.LayoutParams layoutParams = this.mContentText.getLayoutParams();
            layoutParams.width = ScreenUtil.getPxByDp(120.0f);
            layoutParams.height = -2;
            this.mContentText.setLayoutParams(layoutParams);
            this.mContentText.setTextIsSelectable(false);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.mContentText.getLayoutParams();
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        this.mContentText.setLayoutParams(layoutParams2);
        this.mContentText.setTextIsSelectable(true);
    }

    public boolean isChecked() {
        return this.mSwitchView.isChecked();
    }

    public void setChecked(boolean z) {
        this.mSwitchView.setChecked(z);
    }

    public void setCheckListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.mSwitchView.setOnCheckedChangeListener(onCheckedChangeListener);
    }
}
