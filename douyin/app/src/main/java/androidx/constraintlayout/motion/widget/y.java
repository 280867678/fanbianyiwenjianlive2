package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.c;

/* compiled from: TransitionBuilder.java */
/* loaded from: classes.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    private static final String f423a = "TransitionBuilder";

    public static void a(MotionLayout motionLayout) {
        s sVar = motionLayout.U0;
        if (sVar == null) {
            throw new RuntimeException("Invalid motion layout. Layout missing Motion Scene.");
        } else if (!sVar.b(motionLayout)) {
            throw new RuntimeException("MotionLayout doesn't have the right motion scene.");
        } else if (sVar.f402c == null || sVar.c().isEmpty()) {
            throw new RuntimeException("Invalid motion layout. Motion Scene doesn't have any transition.");
        }
    }

    public static s.b a(s sVar, int i, int i2, c cVar, int i3, c cVar2) {
        s.b bVar = new s.b(i, sVar, i2, i3);
        a(sVar, bVar, cVar, cVar2);
        return bVar;
    }

    private static void a(s sVar, s.b bVar, c cVar, c cVar2) {
        int j = bVar.j();
        int c2 = bVar.c();
        sVar.a(j, cVar);
        sVar.a(c2, cVar2);
    }
}
