package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView */
/* loaded from: classes3.dex */
public abstract class BasePlayerDialogView<T> implements View.OnClickListener {
    protected View contentView;
    protected T data;
    protected boolean isHorizontal;
    protected Context mContext;
    protected PlayerDialogCallback playerDialogCallback;

    /* JADX INFO: Access modifiers changed from: protected */
    public void destroyView() {
    }

    protected abstract int getViewForRes();

    /* JADX INFO: Access modifiers changed from: protected */
    public void initData() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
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

    public boolean isHorizontal() {
        return this.isHorizontal;
    }

    public void setHorizontal(boolean z) {
        this.isHorizontal = z;
    }

    protected int getHorizontalViewForRes() {
        return getViewForRes();
    }

    public void goInHorizontal() {
        this.contentView = LayoutInflater.from(this.mContext).inflate(getHorizontalViewForRes(), (ViewGroup) null);
        this.isHorizontal = true;
        initView();
        initData();
    }

    public void exitHorizontal() {
        this.contentView = LayoutInflater.from(this.mContext).inflate(getViewForRes(), (ViewGroup) null);
        this.isHorizontal = false;
        initView();
        initData();
    }

    public void setPlayerDialogCallback(PlayerDialogCallback playerDialogCallback) {
        this.playerDialogCallback = playerDialogCallback;
    }

    public void setData(T t) {
        this.data = t;
        initData();
    }

    protected void setViewNotCanceledOnTouchInside(int i) {
        this.contentView.findViewById(i).setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
    }
}
