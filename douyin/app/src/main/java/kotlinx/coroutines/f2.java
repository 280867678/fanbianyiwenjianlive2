package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public class f2 extends k2 implements a0 {
    private final boolean p0 = w();

    public f2(@Nullable d2 d2Var) {
        super(true);
        b(d2Var);
    }

    private final boolean w() {
        k2 k2Var;
        t tVar = this.parentHandle;
        if (!(tVar instanceof u)) {
            tVar = null;
        }
        u uVar = (u) tVar;
        if (!(uVar == null || (k2Var = (k2) uVar.r0) == null)) {
            while (!k2Var.o()) {
                t tVar2 = k2Var.parentHandle;
                if (!(tVar2 instanceof u)) {
                    tVar2 = null;
                }
                u uVar2 = (u) tVar2;
                if (uVar2 != null) {
                    k2Var = (k2) uVar2.r0;
                    if (k2Var == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.a0
    public boolean S() {
        return d(Unit.INSTANCE);
    }

    @Override // kotlinx.coroutines.a0
    public boolean c(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return d(new b0(exception, false, 2, null));
    }

    @Override // kotlinx.coroutines.k2
    public boolean o() {
        return this.p0;
    }

    @Override // kotlinx.coroutines.k2
    public boolean p() {
        return true;
    }
}
