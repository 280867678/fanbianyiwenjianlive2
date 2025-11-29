package kotlinx.coroutines.channels;

import org.jetbrains.annotations.NotNull;

/* compiled from: Channel.kt */
/* loaded from: classes2.dex */
public final class p {
    public static /* synthetic */ m a(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return a(i);
    }

    @NotNull
    public static final <E> m<E> a(int i) {
        if (i == -2) {
            return new h(m.z.a());
        }
        if (i == -1) {
            return new u();
        }
        if (i == 0) {
            return new e0();
        }
        if (i != Integer.MAX_VALUE) {
            return new h(i);
        }
        return new x();
    }
}
