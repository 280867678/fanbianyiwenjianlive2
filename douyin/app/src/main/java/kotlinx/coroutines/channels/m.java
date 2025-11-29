package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.internal.c0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Channel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u0004*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/channels/Channel;", ExifInterface.S4, "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Factory", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public interface m<E> extends g0<E>, c0<E> {
    public static final int A = Integer.MAX_VALUE;
    public static final int B = 0;
    public static final int C = -1;
    public static final int D = -2;
    public static final int E = -3;
    @NotNull
    public static final String F = "kotlinx.coroutines.channels.defaultBuffer";
    public static final b z = b.h;

    /* compiled from: Channel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: Channel.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f9857a = Integer.MAX_VALUE;

        /* renamed from: b  reason: collision with root package name */
        public static final int f9858b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f9859c = -1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f9860d = -2;
        public static final int e = -3;
        @NotNull
        public static final String f = "kotlinx.coroutines.channels.defaultBuffer";
        static final /* synthetic */ b h = new b();
        private static final int g = c0.a("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        private b() {
        }

        public final int a() {
            return g;
        }
    }
}
