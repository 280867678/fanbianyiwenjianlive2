package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.model.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Debug;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LockFreeTaskQueue.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0019\b\u0000\u0018\u0000 2*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u000223B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000e2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0013J-\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b\"\u0004\b\u0001\u0010\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\"\u0010#J&\u0010%\u001a\u0004\u0018\u00010\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0019H\u0086\b¢\u0006\u0004\b%\u0010&J3\u0010)\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000e2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b)\u0010*R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0013\u0010,\u001a\u00020\u00058F@\u0006¢\u0006\u0006\u001a\u0004\b,\u0010\u0013R\u0016\u0010-\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R\u0013\u00101\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00064"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "", ExifInterface.f4742eg, "", "capacity", "", "singleConsumer", "<init>", "(IZ)V", "element", "addLast", "(Ljava/lang/Object;)I", "", "state", "Lkotlinx/coroutines/internal/Core;", "allocateNextCopy", "(J)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "allocateOrGetNextCopy", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "()Z", FirebaseAnalytics.C4012b.f22911Y, "fillPlaceholder", "(ILjava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "isClosed", "R", "Lkotlin/Function1;", "transform", "", "map", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "markFrozen", "()J", "next", "()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "removeFirstOrNull", "()Ljava/lang/Object;", "predicate", "removeFirstOrNullIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "oldHead", "newHead", "removeSlowPath", "(II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "I", "isEmpty", "mask", "Z", "getSize", "()I", "size", "Companion", "Placeholder", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.n  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LockFreeTaskQueueCore<E> {

    /* renamed from: c */
    public static final int f32577c = 8;

    /* renamed from: d */
    public static final int f32578d = 30;

    /* renamed from: e */
    public static final int f32579e = 1073741823;

    /* renamed from: f */
    public static final int f32580f = 0;

    /* renamed from: g */
    public static final long f32581g = 1073741823;

    /* renamed from: h */
    public static final int f32582h = 30;

    /* renamed from: i */
    public static final long f32583i = 1152921503533105152L;

    /* renamed from: j */
    public static final int f32584j = 60;

    /* renamed from: k */
    public static final long f32585k = 1152921504606846976L;

    /* renamed from: l */
    public static final int f32586l = 61;

    /* renamed from: m */
    public static final long f32587m = 2305843009213693952L;

    /* renamed from: n */
    public static final int f32588n = 1024;

    /* renamed from: p */
    public static final int f32590p = 0;

    /* renamed from: q */
    public static final int f32591q = 1;

    /* renamed from: r */
    public static final int f32592r = 2;
    private volatile Object _next = null;
    public volatile /* synthetic */ long _state$internal = 0;

    /* renamed from: b */
    public /* synthetic */ AtomicReferenceArray f32595b;

    /* renamed from: t */
    private final int f32596t;

    /* renamed from: v */
    private final int f32597v;

    /* renamed from: w */
    private final boolean f32598w;

    /* renamed from: s */
    public static final C6349a f32593s = new C6349a(null);
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: o */
    public static final Symbol f32589o = new Symbol("REMOVE_FROZEN");

    /* renamed from: u */
    private static final AtomicReferenceFieldUpdater f32594u = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, Object.class, "_next");

    /* renamed from: a */
    public static final /* synthetic */ AtomicLongFieldUpdater f32576a = AtomicLongFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, "_state$internal");

    public LockFreeTaskQueueCore(int i, boolean z) {
        this.f32597v = i;
        this.f32598w = z;
        int i2 = this.f32597v;
        this.f32596t = i2 - 1;
        this.f32595b = new AtomicReferenceArray(i2);
        boolean z2 = false;
        if (this.f32596t <= 1073741823) {
            if (!((this.f32597v & this.f32596t) == 0 ? true : z2)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* renamed from: a */
    public final boolean m2293a() {
        C6349a aVar = f32593s;
        long j = this._state$internal;
        return ((int) ((f32581g & j) >> 0)) == ((int) ((j & f32583i) >> 30));
    }

    /* renamed from: b */
    public final int m2285b() {
        C6349a aVar = f32593s;
        long j = this._state$internal;
        return 1073741823 & (((int) ((j & f32583i) >> 30)) - ((int) ((f32581g & j) >> 0)));
    }

    /* renamed from: a */
    private final LockFreeTaskQueueCore<E> m2291a(int i, E e) {
        Object obj = this.f32595b.get(this.f32596t & i);
        if (!(obj instanceof C6350b) || ((C6350b) obj).f32599a != i) {
            return null;
        }
        this.f32595b.set(i & this.f32596t, e);
        return this;
    }

    @NotNull
    /* renamed from: e */
    public final LockFreeTaskQueueCore<E> m2279e() {
        return m2290a(m2277g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private final LockFreeTaskQueueCore<E> m2284b(long j) {
        LockFreeTaskQueueCore<E> nVar = new LockFreeTaskQueueCore<>(this.f32597v * 2, this.f32598w);
        C6349a aVar = f32593s;
        int i = (int) ((f32581g & j) >> 0);
        int i2 = (int) ((f32583i & j) >> 30);
        while (true) {
            int i3 = this.f32596t;
            if ((i & i3) != (i2 & i3)) {
                Object obj = this.f32595b.get(i3 & i);
                if (obj == null) {
                    obj = new C6350b(i);
                }
                nVar.f32595b.set(nVar.f32596t & i, obj);
                i++;
            } else {
                nVar._state$internal = f32593s.m2274a(j, f32585k);
                return nVar;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public final <R> List<R> m2283b(@NotNull Function1<? super E, ? extends R> transform) {
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        ArrayList arrayList = new ArrayList(this.f32597v);
        C6349a aVar = f32593s;
        long j = this._state$internal;
        int i = (int) ((f32581g & j) >> 0);
        int i2 = (int) ((j & f32583i) >> 30);
        while (true) {
            int i3 = this.f32596t;
            if ((i & i3) == (i2 & i3)) {
                return arrayList;
            }
            Object obj = (Object) this.f32595b.get(i3 & i);
            if (obj != 0 && !(obj instanceof C6350b)) {
                arrayList.add(transform.invoke(obj));
            }
            i++;
        }
    }

    /* renamed from: f */
    public final boolean m2278f() {
        return (this._state$internal & f32587m) != 0;
    }

    /* compiled from: LockFreeTaskQueue.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;", "", FirebaseAnalytics.C4012b.f22911Y, "", "(I)V", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.n$b */
    /* loaded from: classes2.dex */
    public static final class C6350b {
        @JvmPlatformAnnotations

        /* renamed from: a */
        public final int f32599a;

        public C6350b(int i) {
            this.f32599a = i;
        }
    }

    /* compiled from: LockFreeTaskQueue.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0016\u001a\u00020\u0004*\u00020\tJ\u0012\u0010\u0017\u001a\u00020\t*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0004J\u0012\u0010\u0019\u001a\u00020\t*\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0004JP\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0001\u0010\u001c*\u00020\t26\u0010\u001d\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0004\u0012\u0002H\u001c0\u001eH\u0086\b¢\u0006\u0002\u0010#J\u0015\u0010$\u001a\u00020\t*\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0086\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;", "", "()V", "ADD_CLOSED", "", "ADD_FROZEN", "ADD_SUCCESS", "CAPACITY_BITS", "CLOSED_MASK", "", "CLOSED_SHIFT", "FROZEN_MASK", "FROZEN_SHIFT", "HEAD_MASK", "HEAD_SHIFT", "INITIAL_CAPACITY", "MAX_CAPACITY_MASK", "MIN_ADD_SPIN_CAPACITY", "REMOVE_FROZEN", "Lkotlinx/coroutines/internal/Symbol;", "TAIL_MASK", "TAIL_SHIFT", "addFailReason", "updateHead", "newHead", "updateTail", "newTail", "withState", ExifInterface.f4753er, "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "head", "tail", "(JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "wo", "other", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.n$a */
    /* loaded from: classes2.dex */
    public static final class C6349a {
        /* renamed from: a */
        public final int m2276a(long j) {
            return (j & LockFreeTaskQueueCore.f32587m) != 0 ? 2 : 1;
        }

        /* renamed from: a */
        public final long m2274a(long j, long j2) {
            return j & (~j2);
        }

        private C6349a() {
        }

        public /* synthetic */ C6349a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m2275a(long j, int i) {
            return m2274a(j, LockFreeTaskQueueCore.f32581g) | (i << 0);
        }

        /* renamed from: b */
        public final long m2272b(long j, int i) {
            return m2274a(j, LockFreeTaskQueueCore.f32583i) | (i << 30);
        }

        /* renamed from: a */
        public final <T> T m2273a(long j, @NotNull Function2<? super Integer, ? super Integer, ? extends T> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            return (T) block.invoke(Integer.valueOf((int) ((LockFreeTaskQueueCore.f32581g & j) >> 0)), Integer.valueOf((int) ((j & LockFreeTaskQueueCore.f32583i) >> 30)));
        }
    }

    /* renamed from: c */
    public final boolean m2281c() {
        long j;
        do {
            j = this._state$internal;
            if ((j & f32587m) != 0) {
                return true;
            }
            if ((f32585k & j) != 0) {
                return false;
            }
        } while (!f32576a.compareAndSet(this, j, j | f32587m));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
        return 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m2289a(@org.jetbrains.annotations.NotNull E r13) {
        /*
            r12 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r13, r0)
        L_0x0005:
            long r3 = r12._state$internal
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r3
            r7 = 0
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 == 0) goto L_0x0017
            kotlinx.coroutines.internal.n$a r13 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32593s
            int r13 = r13.m2276a(r3)
            return r13
        L_0x0017:
            kotlinx.coroutines.internal.n$a r0 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32593s
            r0 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r0 = r0 & r3
            r9 = 0
            long r0 = r0 >> r9
            int r1 = (int) r0
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r5 = r5 & r3
            r0 = 30
            long r5 = r5 >> r0
            int r0 = (int) r5
            int r10 = r12.f32596t
            int r2 = r0 + 2
            r2 = r2 & r10
            r5 = r1 & r10
            r6 = 1
            if (r2 != r5) goto L_0x0035
            return r6
        L_0x0035:
            boolean r2 = r12.f32598w
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r2 != 0) goto L_0x0053
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r12.f32595b
            r11 = r0 & r10
            java.lang.Object r2 = r2.get(r11)
            if (r2 == 0) goto L_0x0053
            int r2 = r12.f32597v
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 < r3) goto L_0x0052
            int r0 = r0 - r1
            r0 = r0 & r5
            int r1 = r2 >> 1
            if (r0 <= r1) goto L_0x0005
        L_0x0052:
            return r6
        L_0x0053:
            int r1 = r0 + 1
            r1 = r1 & r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32576a
            kotlinx.coroutines.internal.n$a r5 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.f32593s
            long r5 = r5.m2272b(r3, r1)
            r1 = r2
            r2 = r12
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L_0x0005
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r12.f32595b
            r2 = r0 & r10
            r1.set(r2, r13)
            r1 = r12
            kotlinx.coroutines.internal.n r1 = (kotlinx.coroutines.internal.LockFreeTaskQueueCore) r1
        L_0x0070:
            long r2 = r1._state$internal
            r4 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r2 = r2 & r4
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 != 0) goto L_0x007a
            goto L_0x0085
        L_0x007a:
            kotlinx.coroutines.internal.n r1 = r1.m2279e()
            kotlinx.coroutines.internal.n r1 = r1.m2291a(r0, r13)
            if (r1 == 0) goto L_0x0085
            goto L_0x0070
        L_0x0085:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeTaskQueueCore.m2289a(java.lang.Object):int");
    }

    @Nullable
    /* renamed from: d */
    public final Object m2280d() {
        Object obj;
        while (true) {
            long j = this._state$internal;
            if ((f32585k & j) == 0) {
                C6349a aVar = f32593s;
                int i = (int) ((f32581g & j) >> 0);
                if ((this.f32596t & ((int) ((f32583i & j) >> 30))) != (this.f32596t & i)) {
                    obj = this.f32595b.get(this.f32596t & i);
                    if (obj != null) {
                        if (!(obj instanceof C6350b)) {
                            int i2 = (i + 1) & f32579e;
                            if (!f32576a.compareAndSet(this, j, f32593s.m2275a(j, i2))) {
                                if (this.f32598w) {
                                    LockFreeTaskQueueCore<E> nVar = this;
                                    do {
                                        nVar = nVar.m2292a(i, i2);
                                    } while (nVar != null);
                                    break;
                                }
                            } else {
                                this.f32595b.set(this.f32596t & i, null);
                                break;
                            }
                        } else {
                            return null;
                        }
                    } else if (this.f32598w) {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                return f32589o;
            }
        }
        return obj;
    }

    @Nullable
    /* renamed from: a */
    public final Object m2288a(@NotNull Function1<? super E, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        while (true) {
            long j = this._state$internal;
            if ((f32585k & j) != 0) {
                return f32589o;
            }
            C6349a aVar = f32593s;
            int i = (int) ((f32581g & j) >> 0);
            if ((this.f32596t & ((int) ((f32583i & j) >> 30))) == (this.f32596t & i)) {
                return null;
            }
            Object obj = (Object) this.f32595b.get(this.f32596t & i);
            if (obj == 0) {
                if (this.f32598w) {
                    return null;
                }
            } else if ((obj instanceof C6350b) || !predicate.invoke(obj).booleanValue()) {
                return null;
            } else {
                int i2 = (i + 1) & f32579e;
                if (f32576a.compareAndSet(this, j, f32593s.m2275a(j, i2))) {
                    this.f32595b.set(this.f32596t & i, null);
                    return obj;
                } else if (this.f32598w) {
                    LockFreeTaskQueueCore<E> nVar = this;
                    do {
                        nVar = nVar.m2292a(i, i2);
                    } while (nVar != null);
                    return obj;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final LockFreeTaskQueueCore<E> m2292a(int i, int i2) {
        long j;
        int i3;
        do {
            j = this._state$internal;
            C6349a aVar = f32593s;
            boolean z = false;
            i3 = (int) ((f32581g & j) >> 0);
            if (Debug.m3839a()) {
                if (i3 == i) {
                    z = true;
                }
                if (!z) {
                    throw new AssertionError();
                }
            }
            if ((f32585k & j) != 0) {
                return m2279e();
            }
        } while (!f32576a.compareAndSet(this, j, f32593s.m2275a(j, i2)));
        this.f32595b.set(this.f32596t & i3, null);
        return null;
    }

    /* renamed from: g */
    private final long m2277g() {
        long j;
        long j2;
        do {
            j = this._state$internal;
            if ((j & f32585k) != 0) {
                return j;
            }
            j2 = j | f32585k;
        } while (!f32576a.compareAndSet(this, j, j2));
        return j2;
    }

    /* renamed from: a */
    private final LockFreeTaskQueueCore<E> m2290a(long j) {
        while (true) {
            LockFreeTaskQueueCore<E> nVar = (LockFreeTaskQueueCore) this._next;
            if (nVar != null) {
                return nVar;
            }
            f32594u.compareAndSet(this, null, m2284b(j));
        }
    }
}
