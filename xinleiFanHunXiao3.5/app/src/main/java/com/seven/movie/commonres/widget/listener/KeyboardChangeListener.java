package com.seven.movie.commonres.widget.listener;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes10.dex */
public class KeyboardChangeListener implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final String TAG = "ListenerHandler";
    private View mContentView;
    private KeyBoardListener mKeyBoardListen;
    private int mOriginHeight;
    private int mPreHeight;

    /* loaded from: classes10.dex */
    public interface KeyBoardListener {
        void onKeyboardChange(boolean z, int i);
    }

    public KeyboardChangeListener(Activity activity) {
        if (activity == null) {
            Log.i(TAG, "contextObj is null");
            return;
        }
        this.mContentView = findContentView(activity);
        if (this.mContentView != null) {
            addContentTreeObserver();
        }
    }

    private View findContentView(Activity activity) {
        return activity.findViewById(16908290);
    }

    private void addContentTreeObserver() {
        this.mContentView.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onGlobalLayout() {
        boolean z;
        int height = this.mContentView.getHeight();
        if (height != 0) {
            int i = this.mPreHeight;
            boolean z2 = true;
            int i2 = 0;
            if (i == 0) {
                this.mPreHeight = height;
                this.mOriginHeight = height;
            } else if (i != height) {
                this.mPreHeight = height;
                z = true;
                if (!z) {
                    int i3 = this.mOriginHeight;
                    if (i3 == height) {
                        z2 = false;
                    } else {
                        i2 = i3 - height;
                    }
                    KeyBoardListener keyBoardListener = this.mKeyBoardListen;
                    if (keyBoardListener != null) {
                        keyBoardListener.onKeyboardChange(z2, i2);
                        return;
                    }
                    return;
                }
                return;
            }
            z = false;
            if (!z) {
            }
        }
    }

    public void setKeyBoardListener(KeyBoardListener keyBoardListener) {
        this.mKeyBoardListen = keyBoardListener;
    }

    public void destroy() {
        View view = this.mContentView;
        if (view != null && Build.VERSION.SDK_INT >= 16) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }
}
