package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;

public abstract class BasePlayerDialogView<T> implements OnClickListener {
    protected View contentView;
    protected T data;
    protected boolean isHorizontal;
    protected Context mContext;
    protected PlayerDialogCallback playerDialogCallback;

    protected void destroyView() {
    }

    protected abstract int getViewForRes();

    protected void initData() {
    }

    protected void initView() {
    }

    public BasePlayerDialogView(Context context) {
        this.mContext = context;
        this.contentView = LayoutInflater.from(context).inflate(getViewForRes(), null);
        this.isHorizontal = null;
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
        this.contentView = LayoutInflater.from(this.mContext).inflate(getHorizontalViewForRes(), null);
        this.isHorizontal = true;
        initView();
        initData();
    }

    public void exitHorizontal() {
        this.contentView = LayoutInflater.from(this.mContext).inflate(getViewForRes(), null);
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
        this.contentView.findViewById(i).setOnTouchListener(new OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
    }
}
