package tencent.p062bb;

import android.app.Application;
import android.view.WindowManager;

/* renamed from: tencent.bb.c */
/* loaded from: classes.dex */
public final class SupportToast extends BaseToast {

    /* renamed from: b */
    public final ToastHelper f5990b;

    public SupportToast(Application application) {
        super(application);
        this.f5990b = new ToastHelper(this, application);
    }

    @Override // android.widget.Toast
    public void cancel() {
        this.f5990b.m9704a();
    }

    @Override // android.widget.Toast
    public void show() {
        ToastHelper dVar = this.f5990b;
        if (!dVar.f5994d) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = 16973828;
            layoutParams.flags = 152;
            layoutParams.packageName = dVar.f5993c;
            layoutParams.gravity = dVar.f5991a.getGravity();
            layoutParams.x = dVar.f5991a.getXOffset();
            layoutParams.y = dVar.f5991a.getYOffset();
            try {
                dVar.f5992b.m9702b().addView(dVar.f5991a.getView(), layoutParams);
                dVar.f5994d = true;
                dVar.sendEmptyMessageDelayed(0, dVar.f5991a.getDuration() == 1 ? 3500L : 2000L);
            } catch (WindowManager.BadTokenException | IllegalStateException | NullPointerException unused) {
            }
        }
    }
}
