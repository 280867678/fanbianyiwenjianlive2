package e.t.a.d;

import android.content.Context;
import android.view.OrientationEventListener;

/* compiled from: SensorsDataScreenOrientationDetector.java */
/* loaded from: classes2.dex */
public class s extends OrientationEventListener {
    public s(Context context, int i2) {
        super(context, i2);
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i2) {
        if (i2 == -1 || i2 < 45 || i2 > 315) {
            return;
        }
        if (i2 > 45 && i2 < 135) {
        }
    }
}
