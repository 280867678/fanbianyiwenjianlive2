package com.jess.arms.base;

import android.view.View;
import android.view.View.OnClickListener;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.jess.arms.utils.ThirdViewUtil;
import com.zhy.autolayout.utils.AutoUtils;

public abstract class BaseHolder<T> extends ViewHolder implements OnClickListener {
    protected final String TAG = BaseHolder.class.getSimpleName();
    protected BaseHolder$OnViewClickListener mOnViewClickListener = null;

    protected void onRelease() {
    }

    public abstract void setData(@NonNull T t, int i);

    public BaseHolder(View view) {
        super(view);
        view.setOnClickListener(this);
        if (ThirdViewUtil.isUseAutolayout()) {
            AutoUtils.autoSize(view);
        }
        ThirdViewUtil.bindTarget(this, view);
    }

    public void onClick(View view) {
        BaseHolder$OnViewClickListener baseHolder$OnViewClickListener = this.mOnViewClickListener;
        if (baseHolder$OnViewClickListener != null) {
            baseHolder$OnViewClickListener.onViewClick(view, getPosition());
        }
    }

    public void setOnItemClickListener(BaseHolder$OnViewClickListener baseHolder$OnViewClickListener) {
        this.mOnViewClickListener = baseHolder$OnViewClickListener;
    }
}
