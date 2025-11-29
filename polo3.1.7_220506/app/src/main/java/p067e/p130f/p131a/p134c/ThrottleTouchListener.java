package p067e.p130f.p131a.p134c;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: e.f.a.c.c */
/* loaded from: classes.dex */
public abstract class ThrottleTouchListener implements View.OnTouchListener {

    /* renamed from: b */
    public long f13164b = 0;

    /* renamed from: a */
    public abstract void mo9176a();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.f13164b;
        if (motionEvent.getAction() != 1 || j <= 300) {
            return false;
        }
        mo9176a();
        this.f13164b = currentTimeMillis;
        return false;
    }
}
