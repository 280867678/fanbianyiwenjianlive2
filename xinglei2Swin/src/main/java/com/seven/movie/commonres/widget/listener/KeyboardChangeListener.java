package com.seven.movie.commonres.widget.listener;

import android.app.Activity;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;

public class KeyboardChangeListener implements OnGlobalLayoutListener {
    private static final String TAG = "ListenerHandler";
    private View mContentView;
    private KeyBoardListener mKeyBoardListen;
    private int mOriginHeight;
    private int mPreHeight;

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

    public void onGlobalLayout() {
        int height = this.mContentView.getHeight();
        if (height != 0) {
            Object obj;
            KeyBoardListener keyBoardListener;
            int i = this.mPreHeight;
            boolean z = true;
            int i2 = 0;
            if (i == 0) {
                this.mPreHeight = height;
                this.mOriginHeight = height;
            } else if (i != height) {
                this.mPreHeight = height;
                obj = 1;
                if (obj != null) {
                    i = this.mOriginHeight;
                    if (i != height) {
                        z = false;
                    } else {
                        i2 = i - height;
                    }
                    keyBoardListener = this.mKeyBoardListen;
                    if (keyBoardListener != null) {
                        keyBoardListener.onKeyboardChange(z, i2);
                    }
                }
            }
            obj = null;
            if (obj != null) {
                i = this.mOriginHeight;
                if (i != height) {
                    i2 = i - height;
                } else {
                    z = false;
                }
                keyBoardListener = this.mKeyBoardListen;
                if (keyBoardListener != null) {
                    keyBoardListener.onKeyboardChange(z, i2);
                }
            }
        }
    }

    public void setKeyBoardListener(KeyBoardListener keyBoardListener) {
        this.mKeyBoardListen = keyBoardListener;
    }

    public void destroy() {
        View view = this.mContentView;
        if (view != null && VERSION.SDK_INT >= 16) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }
}
