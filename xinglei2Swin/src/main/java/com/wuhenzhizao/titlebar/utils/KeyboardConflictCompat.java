package com.wuhenzhizao.titlebar.utils;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import com.wuhenzhizao.titlebar.statusbar.StatusBarUtils;

public class KeyboardConflictCompat {
    private int contentHeight;
    private LayoutParams frameLayoutParams;
    private boolean isfirst = true;
    private View mChildOfContent;
    private int statusBarHeight;
    private int usableHeightPrevious;

    public static void assistWindow(Window window) {
        KeyboardConflictCompat keyboardConflictCompat = new KeyboardConflictCompat(window);
    }

    private KeyboardConflictCompat(Window window) {
        this.mChildOfContent = ((FrameLayout) window.findViewById(16908290)).getChildAt(0);
        this.mChildOfContent.getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                if (KeyboardConflictCompat.this.isfirst) {
                    KeyboardConflictCompat keyboardConflictCompat = KeyboardConflictCompat.this;
                    keyboardConflictCompat.contentHeight = keyboardConflictCompat.mChildOfContent.getHeight();
                    KeyboardConflictCompat.this.isfirst = false;
                }
                KeyboardConflictCompat.this.possiblyResizeChildOfContent();
            }
        });
        this.frameLayoutParams = (LayoutParams) this.mChildOfContent.getLayoutParams();
        this.statusBarHeight = StatusBarUtils.getStatusBarHeight(window.getContext());
    }

    private void possiblyResizeChildOfContent() {
        int computeUsableHeight = computeUsableHeight();
        if (computeUsableHeight != this.usableHeightPrevious) {
            int height = this.mChildOfContent.getRootView().getHeight();
            int i = height - computeUsableHeight;
            if (i <= height / 4) {
                this.frameLayoutParams.height = this.contentHeight;
            } else if (VERSION.SDK_INT >= 19) {
                this.frameLayoutParams.height = (height - i) + this.statusBarHeight;
            } else {
                this.frameLayoutParams.height = height - i;
            }
            this.mChildOfContent.requestLayout();
            this.usableHeightPrevious = computeUsableHeight;
        }
    }

    private int computeUsableHeight() {
        Rect rect = new Rect();
        this.mChildOfContent.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }
}
