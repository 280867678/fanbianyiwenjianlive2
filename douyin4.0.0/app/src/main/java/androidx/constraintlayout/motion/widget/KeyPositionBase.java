package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* renamed from: androidx.constraintlayout.motion.widget.l */
/* loaded from: classes.dex */
abstract class KeyPositionBase extends Key {

    /* renamed from: N */
    protected static final float f2368N = 20.0f;

    /* renamed from: O */
    int f2369O = f2195a;

    /* renamed from: a */
    abstract float mo41760a();

    /* renamed from: a */
    abstract void mo41759a(int i, int i2, float f, float f2, float f3, float f4);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo41757a(View view, RectF rectF, RectF rectF2, float f, float f2, String[] strArr, float[] fArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41708a(HashSet<String> hashSet) {
    }

    /* renamed from: a */
    public abstract boolean mo41758a(int i, int i2, RectF rectF, RectF rectF2, float f, float f2);

    /* renamed from: b */
    abstract float mo41756b();
}
