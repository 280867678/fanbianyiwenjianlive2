package com.hjq.toast;

import android.app.Application;
import android.os.Handler;
import android.os.Message;
import android.view.WindowManager;
import android.widget.Toast;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public final class SafeToast extends BaseToast {

    /* loaded from: classes2.dex */
    private static final class SafeHandler extends Handler {

        /* renamed from: a */
        public Handler f32462a;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                this.f32462a.handleMessage(message);
            } catch (WindowManager.BadTokenException unused) {
            }
        }

        public SafeHandler(Handler handler) {
            this.f32462a = handler;
        }
    }

    public SafeToast(Application application) {
        super(application);
        try {
            Field declaredField = Toast.class.getDeclaredField("mTN");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
            declaredField2.setAccessible(true);
            declaredField2.set(obj, new SafeHandler((Handler) declaredField2.get(obj)));
        } catch (Exception unused) {
        }
    }
}
