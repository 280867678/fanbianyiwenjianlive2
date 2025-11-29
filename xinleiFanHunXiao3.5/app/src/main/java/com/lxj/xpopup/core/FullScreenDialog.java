package com.lxj.xpopup.core;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C3278R;

/* loaded from: classes7.dex */
public class FullScreenDialog extends Dialog {
    BasePopupView contentView;

    public FullScreenDialog(@NonNull Context context) {
        super(context, C3278R.C3286style._XPopup_TransparentDialog);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getWindow() != null) {
            BasePopupView basePopupView = this.contentView;
            if (basePopupView != null && basePopupView.popupInfo.enableShowWhenAppBackground) {
                if (Build.VERSION.SDK_INT >= 26) {
                    getWindow().setType(2038);
                } else {
                    getWindow().setType(2003);
                }
            }
            getWindow().setFlags(16777216, 16777216);
            getWindow().setLayout(-1, -1);
            getWindow().setSoftInputMode(16);
            int i = Build.VERSION.SDK_INT;
            if (i >= 19 && i < 21) {
                setWindowFlag(201326592, true);
            }
            if (Build.VERSION.SDK_INT >= 19) {
                getWindow().getDecorView().setSystemUiVisibility(1280);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                setWindowFlag(201326592, false);
                getWindow().setStatusBarColor(0);
                getWindow().setNavigationBarColor(0);
            }
            if (!this.contentView.popupInfo.hasNavigationBar.booleanValue()) {
                hideNavigationBar();
            }
            autoSetStatusBarMode();
            setContentView(this.contentView);
        }
    }

    public boolean isActivityStatusBarLightMode() {
        return Build.VERSION.SDK_INT >= 23 && (((Activity) this.contentView.getContext()).getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    public void setWindowFlag(int i, boolean z) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (z) {
            attributes.flags = i | attributes.flags;
        } else {
            attributes.flags = (i ^ (-1)) & attributes.flags;
        }
        getWindow().setAttributes(attributes);
    }

    public void autoSetStatusBarMode() {
        if (!this.contentView.popupInfo.hasStatusBar.booleanValue()) {
            getWindow().setFlags(1024, 1024);
        } else if (Build.VERSION.SDK_INT >= 23) {
            View decorView = getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(isActivityStatusBarLightMode() ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        }
    }

    public void hideNavigationBar() {
        if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                int id = childAt.getId();
                if (id != -1 && "navigationBarBackground".equals(getResNameById(id))) {
                    childAt.setVisibility(4);
                }
            }
            getWindow().setFlags(8, 131072);
            viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() | 1798);
        }
    }

    private String getResNameById(int i) {
        try {
            return getContext().getResources().getResourceEntryName(i);
        } catch (Exception unused) {
            return "";
        }
    }

    public FullScreenDialog setContent(BasePopupView basePopupView) {
        this.contentView = basePopupView;
        return this;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void passClick(MotionEvent motionEvent) {
        BasePopupView basePopupView = this.contentView;
        if (basePopupView != null && (basePopupView.getContext() instanceof Activity)) {
            ((Activity) this.contentView.getContext()).dispatchTouchEvent(motionEvent);
        }
    }
}
