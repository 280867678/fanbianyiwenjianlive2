package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.channels.k0;
import kotlinx.coroutines.internal.a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9847a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f9848b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f9849c = 2;
    @JvmField
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final Object f9850d = new a0("OFFER_SUCCESS");
    @JvmField
    @NotNull
    public static final Object e = new a0("OFFER_FAILED");
    @JvmField
    @NotNull
    public static final Object f = new a0("POLL_FAILED");
    @JvmField
    @NotNull
    public static final Object g = new a0("ENQUEUE_FAILED");
    @JvmField
    @NotNull
    public static final Object h = new a0("SELECT_STARTED");
    @JvmField
    @NotNull
    public static final a0 i = new a0("NULL_VALUE");
    @JvmField
    @NotNull
    public static final Object j = new a0("CLOSE_RESUMED");
    @JvmField
    @NotNull
    public static final Object k = new a0("SEND_RESUMED");
    @JvmField
    @NotNull
    public static final Object l = new a0("ON_CLOSE_HANDLER_INVOKED");

    public static /* synthetic */ void a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> Object b(@Nullable Object obj) {
        if (obj instanceof s) {
            k0.b bVar = k0.f9854b;
            return k0.b(new k0.a(((s) obj).r0));
        }
        k0.b bVar2 = k0.f9854b;
        return k0.b(obj);
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void f() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void h() {
    }

    public static /* synthetic */ void i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> Object b(@NotNull s<?> sVar) {
        k0.b bVar = k0.f9854b;
        return k0.b(new k0.a(sVar.r0));
    }
}
