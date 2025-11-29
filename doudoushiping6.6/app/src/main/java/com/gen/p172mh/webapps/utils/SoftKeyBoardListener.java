package com.gen.p172mh.webapps.utils;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapps.utils.SoftKeyBoardListener */
/* loaded from: classes4.dex */
public class SoftKeyBoardListener {
    private List<OnSoftKeyBoardChangeListener> listeners = new ArrayList();
    private View rootView;
    int rootViewVisibleHeight;
    int rootViewVisibleWidth;

    /* renamed from: com.gen.mh.webapps.utils.SoftKeyBoardListener$OnSoftKeyBoardChangeListener */
    /* loaded from: classes4.dex */
    public interface OnSoftKeyBoardChangeListener {
        void keyBoardHide(int i);

        void keyBoardShow(int i);
    }

    public SoftKeyBoardListener(Activity activity) {
        Logger.m51441i("SoftKeyBoardListener init");
        final float f = activity.getResources().getDisplayMetrics().density;
        if (activity != null) {
            this.rootView = activity.getWindow().getDecorView();
        }
        Rect rect = new Rect();
        this.rootView.getWindowVisibleDisplayFrame(rect);
        this.rootViewVisibleHeight = rect.height();
        this.rootViewVisibleWidth = rect.width();
        this.rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.gen.mh.webapps.utils.SoftKeyBoardListener.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Rect rect2 = new Rect();
                if (SoftKeyBoardListener.this.rootView != null) {
                    SoftKeyBoardListener.this.rootView.getWindowVisibleDisplayFrame(rect2);
                }
                int height = rect2.height();
                int width = rect2.width();
                if (width == SoftKeyBoardListener.this.rootViewVisibleWidth || Math.abs(width - SoftKeyBoardListener.this.rootViewVisibleWidth) <= 200) {
                    Logger.m51441i("SoftKeyBoardListener init：" + ((height - SoftKeyBoardListener.this.rootViewVisibleHeight) / f));
                    if (SoftKeyBoardListener.this.rootViewVisibleHeight == 0) {
                        SoftKeyBoardListener.this.rootViewVisibleHeight = height;
                    } else if (SoftKeyBoardListener.this.rootViewVisibleHeight != height) {
                        if (SoftKeyBoardListener.this.rootViewVisibleHeight - height > 200) {
                            SoftKeyBoardListener softKeyBoardListener = SoftKeyBoardListener.this;
                            softKeyBoardListener.keyBoardShow(softKeyBoardListener.rootViewVisibleHeight - height);
                            SoftKeyBoardListener.this.rootViewVisibleHeight = height;
                        } else if (height - SoftKeyBoardListener.this.rootViewVisibleHeight > 200) {
                            SoftKeyBoardListener softKeyBoardListener2 = SoftKeyBoardListener.this;
                            softKeyBoardListener2.keyBoardHide(height - softKeyBoardListener2.rootViewVisibleHeight);
                            SoftKeyBoardListener.this.rootViewVisibleHeight = height;
                        }
                    }
                } else {
                    SoftKeyBoardListener softKeyBoardListener3 = SoftKeyBoardListener.this;
                    softKeyBoardListener3.rootViewVisibleWidth = width;
                    softKeyBoardListener3.rootViewVisibleHeight = height;
                }
            }
        });
    }

    public void keyBoardShow(int i) {
        for (OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener : this.listeners) {
            onSoftKeyBoardChangeListener.keyBoardShow(i);
        }
    }

    public void keyBoardHide(int i) {
        for (OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener : this.listeners) {
            onSoftKeyBoardChangeListener.keyBoardHide(i);
        }
    }

    public void addListener(OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener) {
        this.listeners.add(onSoftKeyBoardChangeListener);
    }

    public void removeListener(OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener) {
        List<OnSoftKeyBoardChangeListener> list = this.listeners;
        if (list != null) {
            list.remove(onSoftKeyBoardChangeListener);
        }
    }

    public void release() {
        if (this.rootView != null) {
            this.rootView = null;
        }
    }
}
