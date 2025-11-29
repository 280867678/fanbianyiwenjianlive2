package com.gg.ssp.a;

import android.support.annotation.NonNull;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* compiled from: SspToastUtils */
final class k implements WindowManager {
    private final WindowManager a;

    /* synthetic */ k(WindowManager windowManager, i iVar) {
        this(windowManager);
    }

    private k(@NonNull WindowManager windowManager) {
        this.a = windowManager;
    }

    public Display getDefaultDisplay() {
        return this.a.getDefaultDisplay();
    }

    public void removeViewImmediate(View view) {
        this.a.removeViewImmediate(view);
    }

    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        try {
            this.a.addView(view, layoutParams);
        } catch (WindowManager.BadTokenException e) {
            Log.e("WindowManagerWrapper", e.getMessage());
        } catch (Throwable th) {
            Log.e("WindowManagerWrapper", "[addView]", th);
        }
    }

    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        this.a.updateViewLayout(view, layoutParams);
    }

    public void removeView(View view) {
        this.a.removeView(view);
    }
}
