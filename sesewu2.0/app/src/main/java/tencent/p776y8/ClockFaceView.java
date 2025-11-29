package tencent.p776y8;

import android.view.ViewTreeObserver;
import com.google.android.material.timepicker.ClockHandView;

/* renamed from: tencent.y8.a */
/* loaded from: classes.dex */
public class ClockFaceView implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ com.google.android.material.timepicker.ClockFaceView this$0;

    public ClockFaceView(com.google.android.material.timepicker.ClockFaceView clockFaceView) {
        this.this$0 = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (!this.this$0.isShown()) {
            return true;
        }
        this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
        com.google.android.material.timepicker.ClockFaceView clockFaceView = this.this$0;
        int height = ((this.this$0.getHeight() / 2) - clockFaceView.f2570u.f2583g) - clockFaceView.f2563B;
        if (height != clockFaceView.f26423s) {
            clockFaceView.f26423s = height;
            clockFaceView.m556s();
            ClockHandView clockHandView = clockFaceView.f2570u;
            clockHandView.f2591o = clockFaceView.f26423s;
            clockHandView.invalidate();
        }
        return true;
    }
}
