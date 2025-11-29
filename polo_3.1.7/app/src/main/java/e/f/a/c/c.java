package e.f.a.c;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: ThrottleTouchListener.java */
/* loaded from: classes.dex */
public abstract class c implements View.OnTouchListener {

    /* renamed from: b  reason: collision with root package name */
    public long f8691b = 0;

    public abstract void a();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.f8691b;
        if (motionEvent.getAction() != 1 || j <= 300) {
            return false;
        }
        a();
        this.f8691b = currentTimeMillis;
        return false;
    }
}
