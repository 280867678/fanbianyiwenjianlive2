package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Channel.kt */
@InternalCoroutinesApi
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u001f*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u001e\u001fB\u0016\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u000f\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u0005R\u0019\u0010\u0013\u001a\u0004\u0018\u00018\u00008F¢\u0006\f\u0012\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u0005ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m3936d2 = {"Lkotlinx/coroutines/channels/ValueOrClosed;", ExifInterface.f4753er, "", "holder", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "closeCause", "", "closeCause$annotations", "()V", "getCloseCause-impl", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "isClosed", "", "isClosed-impl", "(Ljava/lang/Object;)Z", "value", "value$annotations", "getValue-impl", "valueOrNull", "valueOrNull$annotations", "getValueOrNull-impl", "equals", "other", "hashCode", "", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "Closed", "Companion", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.al  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ValueOrClosed<T> {

    /* renamed from: a */
    public static final C6001b f32022a = new C6001b(null);

    /* renamed from: b */
    private final Object f32023b;

    /* renamed from: a */
    public static /* synthetic */ void m3604a() {
    }

    /* renamed from: a */
    public static boolean m3602a(Object obj, @Nullable Object obj2) {
        return (obj2 instanceof ValueOrClosed) && Intrinsics.areEqual(obj, ((ValueOrClosed) obj2).m3596d());
    }

    /* renamed from: b */
    public static /* synthetic */ void m3601b() {
    }

    /* renamed from: b */
    public static final boolean m3599b(@Nullable Object obj, @Nullable Object obj2) {
        throw null;
    }

    /* renamed from: c */
    public static /* synthetic */ void m3598c() {
    }

    @NotNull
    /* renamed from: f */
    public static Object m3593f(@Nullable Object obj) {
        return obj;
    }

    @NotNull
    /* renamed from: g */
    public static final /* synthetic */ ValueOrClosed m3592g(@Nullable Object obj) {
        return new ValueOrClosed(obj);
    }

    /* renamed from: h */
    public static int m3591h(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @Nullable
    /* renamed from: d */
    public final /* synthetic */ Object m3596d() {
        return this.f32023b;
    }

    public boolean equals(Object obj) {
        return m3602a(this.f32023b, obj);
    }

    public int hashCode() {
        return m3591h(this.f32023b);
    }

    @NotNull
    public String toString() {
        return m3594e(this.f32023b);
    }

    private /* synthetic */ ValueOrClosed(@Nullable Object obj) {
        this.f32023b = obj;
    }

    /* renamed from: a */
    public static final boolean m3603a(Object obj) {
        return obj instanceof C6000a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static final T m3600b(Object obj) {
        if (!(obj instanceof C6000a)) {
            return obj;
        }
        throw new IllegalStateException(C6020q.f32077a.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: c */
    public static final T m3597c(Object obj) {
        if (obj instanceof C6000a) {
            return null;
        }
        return obj;
    }

    @Nullable
    /* renamed from: d */
    public static final Throwable m3595d(Object obj) {
        if (obj instanceof C6000a) {
            return ((C6000a) obj).f32024a;
        }
        throw new IllegalStateException("Channel was not closed".toString());
    }

    @NotNull
    /* renamed from: e */
    public static String m3594e(Object obj) {
        if (obj instanceof C6000a) {
            return obj.toString();
        }
        return "Value(" + obj + ')';
    }

    /* compiled from: Channel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m3936d2 = {"Lkotlinx/coroutines/channels/ValueOrClosed$Closed;", "", "cause", "", "(Ljava/lang/Throwable;)V", "equals", "", "other", "hashCode", "", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.al$a */
    /* loaded from: classes2.dex */
    public static final class C6000a {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: a */
        public final Throwable f32024a;

        public C6000a(@Nullable Throwable th) {
            this.f32024a = th;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof C6000a) && Intrinsics.areEqual(this.f32024a, ((C6000a) obj).f32024a);
        }

        public int hashCode() {
            Throwable th = this.f32024a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "Closed(" + this.f32024a + ')';
        }
    }

    /* compiled from: Channel.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0080\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\n\u001a\u0002H\u0005H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m3936d2 = {"Lkotlinx/coroutines/channels/ValueOrClosed$Companion;", "", "()V", "closed", "Lkotlinx/coroutines/channels/ValueOrClosed;", ExifInterface.f4742eg, "cause", "", "closed$kotlinx_coroutines_core", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "value", "value$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.al$b */
    /* loaded from: classes2.dex */
    public static final class C6001b {
        private C6001b() {
        }

        public /* synthetic */ C6001b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final <E> Object m3590a(E e) {
            return ValueOrClosed.m3593f(e);
        }

        @NotNull
        /* renamed from: a */
        public final <E> Object m3589a(@Nullable Throwable th) {
            return ValueOrClosed.m3593f(new C6000a(th));
        }
    }
}
