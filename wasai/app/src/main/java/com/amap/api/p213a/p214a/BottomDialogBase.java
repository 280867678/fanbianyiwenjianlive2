package com.amap.api.p213a.p214a;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;

/* renamed from: com.amap.api.a.a.fk */
/* loaded from: classes.dex */
abstract class BottomDialogBase extends Dialog {
    /* renamed from: a */
    protected abstract void mo15158a();

    public BottomDialogBase(Context context) {
        super(context);
        m15157b();
    }

    /* renamed from: b */
    protected void m15157b() {
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            mo15158a();
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -2;
                attributes.gravity = 80;
            }
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(17170445);
        }
    }
}
