package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.internal.C7400ad;
import org.jetbrains.annotations.NotNull;

/* compiled from: Channel.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u0004*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0004¨\u0006\u0005"}, m3940d2 = {"Lkotlinx/coroutines/channels/Channel;", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Factory", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.m  reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface Channel<E> extends ReceiveChannel<E>, SendChannel<E> {

    /* renamed from: a */
    public static final C7084b f35579a = C7084b.f35592g;

    /* renamed from: c */
    public static final int f35580c = 0;

    /* renamed from: d */
    public static final int f35581d = -1;

    /* renamed from: e */
    public static final int f35582e = -2;

    /* renamed from: f */
    public static final int f35583f = -3;

    /* renamed from: f_ */
    public static final int f35584f_ = Integer.MAX_VALUE;
    @NotNull

    /* renamed from: g */
    public static final String f35585g = "kotlinx.coroutines.channels.defaultBuffer";

    /* compiled from: Channel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.m$a */
    /* loaded from: classes2.dex */
    public static final class C7083a {
    }

    /* compiled from: Channel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m3940d2 = {"Lkotlinx/coroutines/channels/Channel$Factory;", "", "()V", "BUFFERED", "", "CHANNEL_DEFAULT_CAPACITY", "getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core", "()I", "CONFLATED", "DEFAULT_BUFFER_PROPERTY_NAME", "", "OPTIONAL_CHANNEL", "RENDEZVOUS", "UNLIMITED", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.m$b */
    /* loaded from: classes2.dex */
    public static final class C7084b {

        /* renamed from: a */
        public static final int f35586a = Integer.MAX_VALUE;

        /* renamed from: b */
        public static final int f35587b = 0;

        /* renamed from: c */
        public static final int f35588c = -1;

        /* renamed from: d */
        public static final int f35589d = -2;

        /* renamed from: e */
        public static final int f35590e = -3;
        @NotNull

        /* renamed from: f */
        public static final String f35591f = "kotlinx.coroutines.channels.defaultBuffer";

        /* renamed from: g */
        static final /* synthetic */ C7084b f35592g = new C7084b();

        /* renamed from: h */
        private static final int f35593h = C7400ad.m2432a("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        private C7084b() {
        }

        /* renamed from: a */
        public final int m3513a() {
            return f35593h;
        }
    }
}
