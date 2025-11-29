package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlinx.coroutines.channels.ValueOrClosed;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractChannel.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00008\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\u001a#\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001a\"\u0004\b\u0000\u0010\u001b*\u0004\u0018\u00010\u0001H\u0082\bø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a%\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001a\"\u0004\b\u0000\u0010\u001b*\u0006\u0012\u0002\b\u00030\u001dH\u0082\bø\u0001\u0000¢\u0006\u0002\u0010\u001e\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003\"\u0016\u0010\r\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003\"\u0016\u0010\u000f\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0015\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0003\"\u0016\u0010\u0017\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0018\u0010\u0003*(\b\u0000\u0010\u001f\"\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\"0 2\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\"0 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, m3936d2 = {"CLOSE_RESUMED", "", "CLOSE_RESUMED$annotations", "()V", "ENQUEUE_FAILED", "ENQUEUE_FAILED$annotations", "HANDLER_INVOKED", "HANDLER_INVOKED$annotations", "NULL_VALUE", "Lkotlinx/coroutines/internal/Symbol;", "NULL_VALUE$annotations", "OFFER_FAILED", "OFFER_FAILED$annotations", "OFFER_SUCCESS", "OFFER_SUCCESS$annotations", "POLL_FAILED", "POLL_FAILED$annotations", "RECEIVE_NULL_ON_CLOSE", "", "RECEIVE_RESULT", "RECEIVE_THROWS_ON_CLOSE", "SELECT_STARTED", "SELECT_STARTED$annotations", "SEND_RESUMED", "SEND_RESUMED$annotations", "toResult", "Lkotlinx/coroutines/channels/ValueOrClosed;", ExifInterface.f4742eg, "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Closed;", "(Lkotlinx/coroutines/channels/Closed;)Ljava/lang/Object;", "Handler", "Lkotlin/Function1;", "", "", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.b */
/* loaded from: classes2.dex */
public final class C6002b {

    /* renamed from: a */
    public static final int f32025a = 0;

    /* renamed from: b */
    public static final int f32026b = 1;

    /* renamed from: c */
    public static final int f32027c = 2;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: d */
    public static final Object f32028d = new Symbol("OFFER_SUCCESS");
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: e */
    public static final Object f32029e = new Symbol("OFFER_FAILED");
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: f */
    public static final Object f32030f = new Symbol("POLL_FAILED");
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: g */
    public static final Object f32031g = new Symbol("ENQUEUE_FAILED");
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: h */
    public static final Object f32032h = new Symbol("SELECT_STARTED");
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: i */
    public static final Symbol f32033i = new Symbol("NULL_VALUE");
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: j */
    public static final Object f32034j = new Symbol("CLOSE_RESUMED");
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: k */
    public static final Object f32035k = new Symbol("SEND_RESUMED");
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: l */
    public static final Object f32036l = new Symbol("ON_CLOSE_HANDLER_INVOKED");

    /* renamed from: a */
    public static /* synthetic */ void m3588a() {
    }

    /* renamed from: b */
    public static /* synthetic */ void m3585b() {
    }

    /* renamed from: c */
    public static /* synthetic */ void m3582c() {
    }

    /* renamed from: d */
    public static /* synthetic */ void m3581d() {
    }

    /* renamed from: e */
    public static /* synthetic */ void m3580e() {
    }

    /* renamed from: f */
    public static /* synthetic */ void m3579f() {
    }

    /* renamed from: g */
    public static /* synthetic */ void m3578g() {
    }

    /* renamed from: h */
    public static /* synthetic */ void m3577h() {
    }

    /* renamed from: i */
    public static /* synthetic */ void m3576i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final <E> Object m3584b(@Nullable Object obj) {
        if (obj instanceof Closed) {
            ValueOrClosed.C6001b bVar = ValueOrClosed.f32022a;
            return ValueOrClosed.m3593f(new ValueOrClosed.C6000a(((Closed) obj).f32094a));
        }
        ValueOrClosed.C6001b bVar2 = ValueOrClosed.f32022a;
        return ValueOrClosed.m3593f(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final <E> Object m3583b(@NotNull Closed<?> tVar) {
        ValueOrClosed.C6001b bVar = ValueOrClosed.f32022a;
        return ValueOrClosed.m3593f(new ValueOrClosed.C6000a(tVar.f32094a));
    }
}
