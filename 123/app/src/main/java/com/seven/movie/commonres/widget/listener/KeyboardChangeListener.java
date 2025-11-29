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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGlobalLayout() {
        /*
            r4 = this;
            android.view.View r0 = r4.mContentView
            int r0 = r0.getHeight()
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            int r1 = r4.mPreHeight
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x0015
            r4.mPreHeight = r0
            r4.mOriginHeight = r0
        L_0x0013:
            r1 = 0
            goto L_0x001a
        L_0x0015:
            if (r1 == r0) goto L_0x0013
            r4.mPreHeight = r0
            r1 = 1
        L_0x001a:
            if (r1 == 0) goto L_0x002b
            int r1 = r4.mOriginHeight
            if (r1 != r0) goto L_0x0022
            r2 = 0
            goto L_0x0024
        L_0x0022:
            int r3 = r1 - r0
        L_0x0024:
            com.seven.movie.commonres.widget.listener.KeyboardChangeListener$KeyBoardListener r0 = r4.mKeyBoardListen
            if (r0 == 0) goto L_0x002b
            r0.onKeyboardChange(r2, r3)
        L_0x002b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.widget.listener.KeyboardChangeListener.onGlobalLayout():void");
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
