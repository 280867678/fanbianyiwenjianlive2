package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.lzy.okgo.model.Progress;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Debug;
import kotlinx.coroutines.channels.AbstractSendChannel;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.selects.Select;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ArrayChannel.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010!J!\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00028\u00002\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$H\u0014¢\u0006\u0002\u0010%J\n\u0010&\u001a\u0004\u0018\u00010\bH\u0014J\u0016\u0010'\u001a\u0004\u0018\u00010\b2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$H\u0014R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013R\u0012\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m3936d2 = {"Lkotlinx/coroutines/channels/ArrayChannel;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/AbstractChannel;", "capacity", "", "(I)V", "buffer", "", "", "[Ljava/lang/Object;", "bufferDebugString", "", "getBufferDebugString", "()Ljava/lang/String;", "getCapacity", "()I", "head", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "size", "cleanupSendQueueOnCancel", "", "ensureCapacity", Progress.CURRENT_SIZE, "offerInternal", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "pollInternal", "pollSelectInternal", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.h  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class ArrayChannel<E> extends AbstractChannel<E> {

    /* renamed from: h */
    private final ReentrantLock f32055h;

    /* renamed from: i */
    private Object[] f32056i;

    /* renamed from: j */
    private int f32057j;

    /* renamed from: k */
    private final int f32058k;
    private volatile int size;

    @Override // kotlinx.coroutines.channels.AbstractChannel
    /* renamed from: a */
    protected final boolean mo3119a() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: s */
    protected final boolean mo3115s() {
        return false;
    }

    /* renamed from: B */
    public final int m3533B() {
        return this.f32058k;
    }

    public ArrayChannel(int i) {
        this.f32058k = i;
        if (this.f32058k < 1 ? false : true) {
            this.f32055h = new ReentrantLock();
            this.f32056i = new Object[Math.min(this.f32058k, 8)];
            return;
        }
        throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + this.f32058k + " was specified").toString());
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    /* renamed from: b */
    protected final boolean mo3116b() {
        return this.size == 0;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: t */
    protected final boolean mo3114t() {
        return this.size == this.f32058k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3118a(E e) {
        ReceiveOrClosed<E> n;
        Object a;
        ReentrantLock reentrantLock = this.f32055h;
        reentrantLock.lock();
        try {
            int i = this.size;
            Closed<?> u = m3556u();
            if (u != null) {
                return u;
            }
            if (i >= this.f32058k) {
                return C6002b.f32029e;
            }
            this.size = i + 1;
            if (i == 0) {
                do {
                    n = mo3558n();
                    if (n != null) {
                        if (n instanceof Closed) {
                            this.size = i;
                            if (n == null) {
                                Intrinsics.throwNpe();
                            }
                            return n;
                        }
                        if (n == null) {
                            Intrinsics.throwNpe();
                        }
                        a = n.mo3153a(e, null);
                    }
                } while (a == null);
                this.size = i;
                Unit unit = Unit.INSTANCE;
                if (n == null) {
                    Intrinsics.throwNpe();
                }
                n.mo3149b(a);
                if (n == null) {
                    Intrinsics.throwNpe();
                }
                return n.mo3146e();
            }
            m3532a(i);
            this.f32056i[(this.f32057j + i) % this.f32056i.length] = e;
            return C6002b.f32028d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3117a(E e, @NotNull SelectInstance<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        ReentrantLock reentrantLock = this.f32055h;
        reentrantLock.lock();
        try {
            int i = this.size;
            Closed<?> u = m3556u();
            if (u != null) {
                return u;
            }
            if (i >= this.f32058k) {
                return C6002b.f32029e;
            }
            this.size = i + 1;
            if (i == 0) {
                AbstractSendChannel.C6007e<E> f = m3559f(e);
                Object a = select.mo2077a((AtomicDesc) f);
                if (a == null) {
                    this.size = i;
                    ReceiveOrClosed<? super E> d = f.m2303d();
                    Object obj = f.f32044a;
                    if (Debug.m3839a()) {
                        if (!(obj != null)) {
                            throw new AssertionError();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    if (d == null) {
                        Intrinsics.throwNpe();
                    }
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    d.mo3149b(obj);
                    if (d == null) {
                        Intrinsics.throwNpe();
                    }
                    return d.mo3146e();
                } else if (a != C6002b.f32029e) {
                    if (a != Select.m2073b() && !(a instanceof Closed)) {
                        throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + a).toString());
                    }
                    this.size = i;
                    return a;
                }
            }
            if (!select.mo2080a((Object) null)) {
                this.size = i;
                return Select.m2073b();
            }
            m3532a(i);
            this.f32056i[(this.f32057j + i) % this.f32056i.length] = e;
            return C6002b.f32028d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: a */
    private final void m3532a(int i) {
        Object[] objArr = this.f32056i;
        if (i >= objArr.length) {
            Object[] objArr2 = new Object[Math.min(objArr.length * 2, this.f32058k)];
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr3 = this.f32056i;
                objArr2[i2] = objArr3[(this.f32057j + i2) % objArr3.length];
            }
            this.f32056i = objArr2;
            this.f32057j = 0;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    @Nullable
    /* renamed from: c */
    protected Object mo3530c() {
        Object obj;
        Send agVar = null;
        ReentrantLock reentrantLock = this.f32055h;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object u = m3556u();
                if (u == null) {
                    u = C6002b.f32030f;
                }
                return u;
            }
            Object obj2 = this.f32056i[this.f32057j];
            this.f32056i[this.f32057j] = null;
            this.size = i - 1;
            Object obj3 = C6002b.f32030f;
            if (i == this.f32058k) {
                obj = null;
                while (true) {
                    Send w = m3554w();
                    if (w == null) {
                        break;
                    }
                    if (w == null) {
                        Intrinsics.throwNpe();
                    }
                    obj = w.mo3154a((Object) null);
                    if (obj != null) {
                        if (w == null) {
                            Intrinsics.throwNpe();
                        }
                        obj3 = w.ae_();
                        agVar = w;
                    } else {
                        agVar = w;
                    }
                }
            } else {
                obj = null;
            }
            if (obj3 != C6002b.f32030f && !(obj3 instanceof Closed)) {
                this.size = i;
                this.f32056i[(this.f32057j + i) % this.f32056i.length] = obj3;
            }
            this.f32057j = (this.f32057j + 1) % this.f32056i.length;
            Unit unit = Unit.INSTANCE;
            if (obj != null) {
                if (agVar == null) {
                    Intrinsics.throwNpe();
                }
                agVar.mo3151a_(obj);
            }
            return obj2;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5 A[Catch: all -> 0x00fe, TRY_LEAVE, TryCatch #0 {all -> 0x00fe, blocks: (B:3:0x0010, B:5:0x0014, B:8:0x001b, B:11:0x0021, B:13:0x0038, B:15:0x0045, B:22:0x005b, B:23:0x0062, B:25:0x0065, B:26:0x0068, B:27:0x0071, B:30:0x0076, B:32:0x007c, B:35:0x0088, B:37:0x008c, B:38:0x009a, B:39:0x00b6, B:41:0x00b9, B:43:0x00bd, B:45:0x00c1, B:46:0x00cf, B:48:0x00d5, B:51:0x00e5), top: B:61:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f5  */
    @Override // kotlinx.coroutines.channels.AbstractChannel
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.Object mo3531a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.SelectInstance<?> r11) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayChannel.mo3531a(kotlinx.coroutines.selects.f):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Finally extract failed */
    @Override // kotlinx.coroutines.channels.AbstractChannel
    /* renamed from: h */
    public void mo3529h() {
        ReentrantLock reentrantLock = this.f32055h;
        reentrantLock.lock();
        try {
            int i = this.size;
            for (int i2 = 0; i2 < i; i2++) {
                this.f32056i[this.f32057j] = 0;
                this.f32057j = (this.f32057j + 1) % this.f32056i.length;
            }
            this.size = 0;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            super.mo3529h();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: A */
    protected String mo3534A() {
        return "(buffer:capacity=" + this.f32058k + ",size=" + this.size + ')';
    }
}
