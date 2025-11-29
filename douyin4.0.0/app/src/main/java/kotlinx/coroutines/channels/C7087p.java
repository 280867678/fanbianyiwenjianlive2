package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Channel.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Channel", "Lkotlinx/coroutines/channels/Channel;", ExifInterface.f6153em, "capacity", "", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.p */
/* loaded from: classes2.dex */
public final class C7087p {
    /* renamed from: a */
    public static /* synthetic */ Channel m3495a(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return m3496a(i);
    }

    @NotNull
    /* renamed from: a */
    public static final <E> Channel<E> m3496a(int i) {
        if (i == Integer.MAX_VALUE) {
            return new LinkedListChannel();
        }
        switch (i) {
            case -2:
                return new ArrayChannel(Channel.f35579a.m3513a());
            case -1:
                return new ConflatedChannel();
            case 0:
                return new RendezvousChannel();
            default:
                return new ArrayChannel(i);
        }
    }
}
