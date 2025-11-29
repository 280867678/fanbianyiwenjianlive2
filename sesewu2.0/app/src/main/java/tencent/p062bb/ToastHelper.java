package tencent.p062bb;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.Toast;

/* renamed from: tencent.bb.d */
/* loaded from: classes.dex */
public final class ToastHelper extends Handler {

    /* renamed from: a */
    public final Toast f5991a;

    /* renamed from: b */
    public final WindowHelper f5992b;

    /* renamed from: c */
    public final String f5993c;

    /* renamed from: d */
    public boolean f5994d;

    public ToastHelper(Toast toast, Application application) {
        super(Looper.getMainLooper());
        this.f5991a = toast;
        this.f5993c = application.getPackageName();
        WindowHelper gVar = new WindowHelper(this);
        application.registerActivityLifecycleCallbacks(gVar);
        this.f5992b = gVar;
    }

    /* renamed from: a */
    public void m9704a() {
        removeMessages(0);
        if (this.f5994d) {
            try {
                this.f5992b.m9702b().removeViewImmediate(this.f5991a.getView());
            } catch (IllegalArgumentException | NullPointerException unused) {
            }
            this.f5994d = false;
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        m9704a();
    }
}
