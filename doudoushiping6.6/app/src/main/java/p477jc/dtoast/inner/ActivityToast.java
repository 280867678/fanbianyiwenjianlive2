package p477jc.dtoast.inner;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.view.WindowManager;

/* renamed from: jc.dtoast.inner.ActivityToast */
/* loaded from: classes3.dex */
public class ActivityToast extends DovaToast {
    public ActivityToast(@AbstractC0208af Context context) {
        super(context);
    }

    @Override // p477jc.dtoast.inner.DovaToast
    public WindowManager.LayoutParams getWMParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = 8;
        layoutParams.format = -3;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.windowAnimations = 16973828;
        layoutParams.gravity = getGravity();
        layoutParams.x = getXOffset();
        layoutParams.y = getYOffset();
        return layoutParams;
    }

    @Override // p477jc.dtoast.inner.DovaToast
    public WindowManager getWMManager() {
        if (this.mContext instanceof Activity) {
            return ((Activity) this.mContext).getWindowManager();
        }
        return null;
    }
}
