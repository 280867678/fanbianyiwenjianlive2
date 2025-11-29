package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;

public class BindView extends LinearLayout {
    private TextView mTvName;
    private TextView mTvText;
    private String name;
    private String text;

    public BindView(Context context) {
        this(context, null);
    }

    public BindView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BindView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.BindBankView);
        this.name = attributeSet.getString(R$styleable.BindBankView_bind_name);
        this.text = attributeSet.getString(R$styleable.BindBankView_bind_text);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.view_bind_view, null, false);
        this.mTvName = (TextView) attributeSet.findViewById(R$id.tv_name);
        this.mTvText = (TextView) attributeSet.findViewById(R$id.tv_text);
        addView(attributeSet);
        setTextName(this.name);
        setText(this.text);
    }

    public void setTextName(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mTvName.setText("");
        } else {
            this.mTvName.setText(str);
        }
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mTvText.setText("");
        } else {
            this.mTvText.setText(str);
        }
    }
}
