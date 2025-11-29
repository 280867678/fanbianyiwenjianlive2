package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintSet;

/* renamed from: androidx.constraintlayout.motion.widget.y */
/* loaded from: classes.dex */
public class TransitionBuilder {

    /* renamed from: a */
    private static final String f2692a = "TransitionBuilder";

    /* renamed from: a */
    public static void m41462a(MotionLayout motionLayout) {
        if (motionLayout.f2119i != null) {
            MotionScene sVar = motionLayout.f2119i;
            if (!sVar.m41616a(motionLayout)) {
                throw new RuntimeException("MotionLayout doesn't have the right motion scene.");
            } else if (sVar.f2575f == null || sVar.m41630a().isEmpty()) {
                throw new RuntimeException("Invalid motion layout. Motion Scene doesn't have any transition.");
            }
        } else {
            throw new RuntimeException("Invalid motion layout. Layout missing Motion Scene.");
        }
    }

    /* renamed from: a */
    public static MotionScene.C0344a m41461a(MotionScene sVar, int i, int i2, ConstraintSet cVar, int i3, ConstraintSet cVar2) {
        MotionScene.C0344a aVar = new MotionScene.C0344a(i, sVar, i2, i3);
        m41460a(sVar, aVar, cVar, cVar2);
        return aVar;
    }

    /* renamed from: a */
    private static void m41460a(MotionScene sVar, MotionScene.C0344a aVar, ConstraintSet cVar, ConstraintSet cVar2) {
        int e = aVar.m41551e();
        int d = aVar.m41554d();
        sVar.m41624a(e, cVar);
        sVar.m41624a(d, cVar2);
    }
}
