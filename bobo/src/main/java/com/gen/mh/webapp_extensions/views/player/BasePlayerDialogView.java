package com.gen.mh.webapp_extensions.views.player;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class BasePlayerDialogView<T> implements View.OnClickListener {
    protected View contentView;
    protected T data;
    protected boolean isHorizontal;
    protected Context mContext;
    protected PlayerDialogCallback playerDialogCallback;

    public void destroyView() {
    }

    /* access modifiers changed from: protected */
    public abstract int getViewForRes();

    /* access modifiers changed from: protected */
    public void initData() {
    }

    /* access modifiers changed from: protected */
    public void initView() {
    }

    public BasePlayerDialogView() {
    }

    public BasePlayerDialogView(Context context) {
        this.mContext = context;
        this.contentView = LayoutInflater.from(context).inflate(getViewForRes(), (ViewGroup) null);
        this.isHorizontal = false;
        initView();
    }

    public View provideView() {
        return this.contentView;
    }

    public void setHorizontal(boolean z) {
        this.isHorizontal = z;
    }

    public void setPlayerDialogCallback(PlayerDialogCallback playerDialogCallback2) {
        this.playerDialogCallback = playerDialogCallback2;
    }

    public void setData(T t) {
        this.data = t;
        initData();
    }
}
