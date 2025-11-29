package defpackage;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.WeakHashMap;

/* compiled from: ViewPropertyAnimator.java */
/* renamed from: fi  reason: default package */
/* loaded from: classes.dex */
public abstract class fi {
    private static final WeakHashMap<View, fi> a = new WeakHashMap<>(0);

    public static fi a(View view) {
        fi fiVar = a.get(view);
        if (fiVar == null) {
            int intValue = Integer.valueOf(Build.VERSION.SDK).intValue();
            if (intValue >= 14) {
                fiVar = new hi(view);
            } else if (intValue >= 11) {
                fiVar = new gi(view);
            } else {
                fiVar = new ii(view);
            }
            a.put(view, fiVar);
        }
        return fiVar;
    }

    public abstract fi a(float f);

    public abstract fi a(long j);

    public abstract fi a(Interpolator interpolator);
}
