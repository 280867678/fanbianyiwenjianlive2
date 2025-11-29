package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.lzy.okgo.model.HttpHeaders;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LockFreeTaskQueue.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0010H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000eR\u0013\u0010\u001e\u001a\u00020\u001b8F@\u0006¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "", ExifInterface.f4742eg, "", "singleConsumer", "<init>", "(Z)V", "element", "addLast", "(Ljava/lang/Object;)Z", "", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "()V", "isClosed", "()Z", "R", "Lkotlin/Function1;", "transform", "", "map", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "removeFirstOrNull", "()Ljava/lang/Object;", "predicate", "removeFirstOrNullIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "isEmpty", "", "getSize", "()I", "size", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.m  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class LockFreeTaskQueue<E> {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f32575a = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue.class, Object.class, "_cur$internal");
    public volatile /* synthetic */ Object _cur$internal;

    public LockFreeTaskQueue(boolean z) {
        this._cur$internal = new LockFreeTaskQueueCore(8, z);
    }

    /* renamed from: a */
    public final boolean m2301a() {
        return ((LockFreeTaskQueueCore) this._cur$internal).m2293a();
    }

    /* renamed from: b */
    public final int m2298b() {
        return ((LockFreeTaskQueueCore) this._cur$internal).m2285b();
    }

    @NotNull
    /* renamed from: b */
    public final <R> List<R> m2297b(@NotNull Function1<? super E, ? extends R> transform) {
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return ((LockFreeTaskQueueCore) this._cur$internal).m2283b(transform);
    }

    /* renamed from: e */
    public final boolean m2294e() {
        return ((LockFreeTaskQueueCore) this._cur$internal).m2278f();
    }

    /* renamed from: c */
    public final void m2296c() {
        while (true) {
            LockFreeTaskQueueCore nVar = (LockFreeTaskQueueCore) this._cur$internal;
            if (!nVar.m2281c()) {
                f32575a.compareAndSet(this, nVar, nVar.m2279e());
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public final boolean m2300a(@NotNull E element) {
        Intrinsics.checkParameterIsNotNull(element, "element");
        while (true) {
            LockFreeTaskQueueCore nVar = (LockFreeTaskQueueCore) this._cur$internal;
            switch (nVar.m2289a((LockFreeTaskQueueCore) element)) {
                case 0:
                    return true;
                case 1:
                    f32575a.compareAndSet(this, nVar, nVar.m2279e());
                    break;
                case 2:
                    return false;
            }
        }
    }

    @Nullable
    /* renamed from: d */
    public final E m2295d() {
        E e;
        Object obj;
        while (true) {
            LockFreeTaskQueueCore nVar = (LockFreeTaskQueueCore) this._cur$internal;
            while (true) {
                long j = nVar._state$internal;
                e = null;
                if ((LockFreeTaskQueueCore.f32585k & j) == 0) {
                    LockFreeTaskQueueCore.C6349a aVar = LockFreeTaskQueueCore.f32593s;
                    int i = (int) ((LockFreeTaskQueueCore.f32581g & j) >> 0);
                    if ((nVar.f32596t & ((int) ((LockFreeTaskQueueCore.f32583i & j) >> 30))) == (nVar.f32596t & i)) {
                        break;
                    }
                    obj = nVar.f32595b.get(nVar.f32596t & i);
                    if (obj != null) {
                        if (!(obj instanceof LockFreeTaskQueueCore.C6350b)) {
                            int i2 = (i + 1) & LockFreeTaskQueueCore.f32579e;
                            if (!LockFreeTaskQueueCore.f32576a.compareAndSet(nVar, j, LockFreeTaskQueueCore.f32593s.m2275a(j, i2))) {
                                if (nVar.f32598w) {
                                    LockFreeTaskQueueCore nVar2 = nVar;
                                    do {
                                        nVar2 = nVar2.m2292a(i, i2);
                                    } while (nVar2 != null);
                                    break;
                                }
                            } else {
                                nVar.f32595b.set(nVar.f32596t & i, null);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else if (nVar.f32598w) {
                        break;
                    }
                } else {
                    e = (E) LockFreeTaskQueueCore.f32589o;
                    break;
                }
            }
            e = (E) obj;
            if (e != LockFreeTaskQueueCore.f32589o) {
                return e;
            }
            f32575a.compareAndSet(this, nVar, nVar.m2279e());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
        r7 = (E) r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final E m2299a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r12) {
        /*
            r11 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r12, r0)
        L_0x0005:
            java.lang.Object r0 = r11._cur$internal
            kotlinx.coroutines.internal.n r0 = (kotlinx.coroutines.internal.LockFreeTaskQueueCore) r0
        L_0x0009:
            long r3 = r0._state$internal
            r1 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            r5 = 0
            r7 = 0
            int r8 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r8 == 0) goto L_0x0019
            kotlinx.coroutines.internal.ab r7 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32589o
            goto L_0x0090
        L_0x0019:
            kotlinx.coroutines.internal.n$a r1 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32593s
            r1 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r1 = r1 & r3
            r5 = 0
            long r1 = r1 >> r5
            int r8 = (int) r1
            r1 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r1 = r1 & r3
            r5 = 30
            long r1 = r1 >> r5
            int r2 = (int) r1
            int r1 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.m2287a(r0)
            r1 = r1 & r2
            int r2 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.m2287a(r0)
            r2 = r2 & r8
            if (r1 != r2) goto L_0x0039
            goto L_0x0090
        L_0x0039:
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f32595b
            int r2 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.m2287a(r0)
            r2 = r2 & r8
            java.lang.Object r9 = r1.get(r2)
            if (r9 != 0) goto L_0x004d
            boolean r1 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.m2282b(r0)
            if (r1 == 0) goto L_0x0009
            goto L_0x0090
        L_0x004d:
            boolean r1 = r9 instanceof kotlinx.coroutines.internal.LockFreeTaskQueueCore.C6350b
            if (r1 == 0) goto L_0x0052
            goto L_0x0090
        L_0x0052:
            java.lang.Object r1 = r12.invoke(r9)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x005f
            goto L_0x0090
        L_0x005f:
            int r1 = r8 + 1
            r2 = 1073741823(0x3fffffff, float:1.9999999)
            r10 = r1 & r2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32576a
            kotlinx.coroutines.internal.n$a r2 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32593s
            long r5 = r2.m2275a(r3, r10)
            r2 = r0
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L_0x0080
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f32595b
            int r2 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.m2287a(r0)
            r2 = r2 & r8
            r1.set(r2, r7)
            goto L_0x008f
        L_0x0080:
            boolean r1 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.m2282b(r0)
            if (r1 != 0) goto L_0x0087
            goto L_0x0009
        L_0x0087:
            r1 = r0
        L_0x0088:
            kotlinx.coroutines.internal.n r1 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.m2286a(r1, r8, r10)
            if (r1 == 0) goto L_0x008f
            goto L_0x0088
        L_0x008f:
            r7 = r9
        L_0x0090:
            kotlinx.coroutines.internal.ab r1 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32589o
            if (r7 == r1) goto L_0x0095
            return r7
        L_0x0095:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.LockFreeTaskQueue.f32575a
            kotlinx.coroutines.internal.n r2 = r0.m2279e()
            r1.compareAndSet(r11, r0, r2)
            goto L_0x0005
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeTaskQueue.m2299a(kotlin.jvm.functions.Function1):java.lang.Object");
    }
}
