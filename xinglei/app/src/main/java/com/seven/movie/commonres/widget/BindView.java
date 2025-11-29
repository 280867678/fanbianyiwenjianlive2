package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.R;

/* loaded from: classes10.dex */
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.BindBankView);
        this.name = obtainStyledAttributes.getString(R.styleable.BindBankView_bind_name);
        this.text = obtainStyledAttributes.getString(R.styleable.BindBankView_bind_text);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.view_bind_view, (ViewGroup) null, false);
        this.mTvName = (TextView) inflate.findViewById(R.id.tv_name);
        this.mTvText = (TextView) inflate.findViewById(R.id.tv_text);
        addView(inflate);
        setTextName(this.name);
        setText(this.text);
    }

    public void setTextName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mTvName.setText(str);
        } else {
            this.mTvName.setText("");
        }
    }

    public void setText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mTvText.setText(str);
        } else {
            this.mTvText.setText("");
        }
    }
}
