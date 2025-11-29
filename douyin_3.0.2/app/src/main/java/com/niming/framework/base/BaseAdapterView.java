package com.niming.framework.base;

import android.content.Context;
import android.util.AttributeSet;
import com.niming.baseadapter.BaseAdapter;

/* loaded from: classes2.dex */
public abstract class BaseAdapterView<T> extends BaseView<T> {
    protected BaseAdapter<T> adapter;
    protected int index = -1;

    public BaseAdapterView(Context context) {
        super(context);
    }

    public BaseAdapterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseAdapterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setData(T t, int i) {
        super.setData(t);
        this.index = i;
    }

    public void addAdapterReference(BaseAdapter<T> aVar) {
        this.adapter = aVar;
    }
}
