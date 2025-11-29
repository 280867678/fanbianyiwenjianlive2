package com.gen.mh.webapps.utils;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.List;

public class SoftKeyBoardListener {
    private List<OnSoftKeyBoardChangeListener> listeners = new ArrayList();
    private View rootView;
    int rootViewVisibleHeight;
    int rootViewVisibleWidth;

    public interface OnSoftKeyBoardChangeListener {
        void keyBoardHide(int i);

        void keyBoardShow(int i);
    }

    public SoftKeyBoardListener(Activity activity) {
        Logger.i("SoftKeyBoardListener init");
        final float f = activity.getResources().getDisplayMetrics().density;
        if (activity != null) {
            this.rootView = activity.getWindow().getDecorView();
        }
        Rect rect = new Rect();
        this.rootView.getWindowVisibleDisplayFrame(rect);
        this.rootViewVisibleHeight = rect.height();
        this.rootViewVisibleWidth = rect.width();
        this.rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            /* class com.gen.mh.webapps.utils.SoftKeyBoardListener.AnonymousClass1 */

            public void onGlobalLayout() {
                Rect rect = new Rect();
                if (SoftKeyBoardListener.this.rootView != null) {
                    SoftKeyBoardListener.this.rootView.getWindowVisibleDisplayFrame(rect);
                }
                int height = rect.height();
                int width = rect.width();
                if (width == SoftKeyBoardListener.this.rootViewVisibleWidth || Math.abs(width - SoftKeyBoardListener.this.rootViewVisibleWidth) <= 200) {
                    Logger.i("SoftKeyBoardListener init：" + (((float) (height - SoftKeyBoardListener.this.rootViewVisibleHeight)) / f));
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
