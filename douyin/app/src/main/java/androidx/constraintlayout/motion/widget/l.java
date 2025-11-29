package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: KeyPositionBase.java */
/* loaded from: classes.dex */
abstract class l extends e {
    protected static final float z = 20.0f;
    int y = e.f;

    abstract float a();

    abstract void a(int i, int i2, float f, float f2, float f3, float f4);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(View view, RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.motion.widget.e
    public void a(HashSet<String> hashSet) {
    }

    public abstract boolean a(int i, int i2, RectF rectF, RectF rectF2, float f, float f2);

    abstract float b();
}
