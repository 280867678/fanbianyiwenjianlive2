package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: JobSupport.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0003R\u0014\u0010\u0006\u001a\u00020\u0007X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0010"}, m3940d2 = {"Lkotlinx/coroutines/JobImpl;", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableJob;", "parent", "Lkotlinx/coroutines/Job;", "(Lkotlinx/coroutines/Job;)V", "handlesException", "", "getHandlesException$kotlinx_coroutines_core", "()Z", "onCancelComplete", "getOnCancelComplete$kotlinx_coroutines_core", "complete", "completeExceptionally", "exception", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.cf  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class JobImpl extends JobSupport implements CompletableJob {

    /* renamed from: a */
    private final boolean f35513a = m3679e();

    @Override // kotlinx.coroutines.JobSupport
    public boolean aa_() {
        return true;
    }

    public JobImpl(@Nullable Job cdVar) {
        super(true);
        m3052b(cdVar);
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: d */
    public boolean mo3040d() {
        return this.f35513a;
    }

    @Override // kotlinx.coroutines.CompletableJob
    /* renamed from: b */
    public boolean mo3680b() {
        return m3039d(Unit.INSTANCE);
    }

    @Override // kotlinx.coroutines.CompletableJob
    /* renamed from: a */
    public boolean mo3681a(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return m3039d(new CompletedExceptionally(exception, false, 2, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean m3679e() {
        /*
            r4 = this;
            kotlinx.coroutines.t r0 = r4.parentHandle
            boolean r1 = r0 instanceof kotlinx.coroutines.ChildHandleNode
            r2 = 0
            if (r1 != 0) goto L_0x0008
            r0 = r2
        L_0x0008:
            kotlinx.coroutines.u r0 = (kotlinx.coroutines.ChildHandleNode) r0
            r1 = 0
            if (r0 == 0) goto L_0x002e
            J extends kotlinx.coroutines.cd r0 = r0.f35629c
            kotlinx.coroutines.ck r0 = (kotlinx.coroutines.JobSupport) r0
            if (r0 == 0) goto L_0x002e
        L_0x0013:
            boolean r3 = r0.mo3040d()
            if (r3 == 0) goto L_0x001b
            r0 = 1
            return r0
        L_0x001b:
            kotlinx.coroutines.t r0 = r0.parentHandle
            boolean r3 = r0 instanceof kotlinx.coroutines.ChildHandleNode
            if (r3 != 0) goto L_0x0022
            r0 = r2
        L_0x0022:
            kotlinx.coroutines.u r0 = (kotlinx.coroutines.ChildHandleNode) r0
            if (r0 == 0) goto L_0x002d
            J extends kotlinx.coroutines.cd r0 = r0.f35629c
            kotlinx.coroutines.ck r0 = (kotlinx.coroutines.JobSupport) r0
            if (r0 == 0) goto L_0x002d
            goto L_0x0013
        L_0x002d:
            return r1
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobImpl.m3679e():boolean");
    }
}
