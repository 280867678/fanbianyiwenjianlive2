package com.hjq.toast;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.WindowManager;
import android.widget.Toast;

/* loaded from: classes2.dex */
public final class ToastHelper extends Handler {

    /* renamed from: a */
    public final Toast f32464a;

    /* renamed from: b */
    public final WindowHelper f32465b;

    /* renamed from: c */
    public final String f32466c;

    /* renamed from: d */
    public boolean f32467d;

    public ToastHelper(Toast toast, Application application) {
        super(Looper.getMainLooper());
        this.f32464a = toast;
        this.f32466c = application.getPackageName();
        this.f32465b = WindowHelper.m8713a(this, application);
    }

    /* renamed from: a */
    public void m8734a() {
        removeMessages(0);
        if (this.f32467d) {
            try {
                this.f32465b.m8715a().removeViewImmediate(this.f32464a.getView());
            } catch (IllegalArgumentException | NullPointerException unused) {
            }
            this.f32467d = false;
        }
    }

    /* renamed from: b */
    public void m8733b() {
        if (!this.f32467d) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = 16973828;
            layoutParams.flags = 152;
            layoutParams.packageName = this.f32466c;
            layoutParams.gravity = this.f32464a.getGravity();
            layoutParams.x = this.f32464a.getXOffset();
            layoutParams.y = this.f32464a.getYOffset();
            try {
                this.f32465b.m8715a().addView(this.f32464a.getView(), layoutParams);
                this.f32467d = true;
                sendEmptyMessageDelayed(0, this.f32464a.getDuration() == 1 ? 3500L : 2000L);
            } catch (WindowManager.BadTokenException | IllegalStateException | NullPointerException unused) {
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        m8734a();
    }
}
