package com.niming.framework.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AbsListView;
import android.widget.RelativeLayout;
import com.niming.framework.p267a.ClickUtils;

/* loaded from: classes2.dex */
public abstract class BaseView<T> extends RelativeLayout implements View.OnClickListener {
    protected Context context;
    protected T data;

    protected abstract int getViewRes();

    protected abstract void initView();

    protected abstract void update();

    public BaseView(Context context) {
        this(context, null);
    }

    public BaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        LayoutInflater.from(context).inflate(getViewRes(), this);
        initView();
    }

    public void setData(T t) {
        this.data = t;
        update();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!ClickUtils.m9801b().m9800c()) {
        }
    }

    /* renamed from: $T */
    protected <V extends View> V m9738$T(int i) {
        return (V) findViewById(i);
    }

    /* renamed from: $ */
    protected <V extends View> V m9739$(int i) {
        V v = (V) m9738$T(i);
        if (!(v instanceof AbsListView)) {
            v.setOnClickListener(this);
        }
        return v;
    }

    public void setViewBg(int i) {
        setBackgroundResource(i);
    }
}
