package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;

/* compiled from: BroadcastChannel.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, m3940d2 = {"BroadcastChannel", "Lkotlinx/coroutines/channels/BroadcastChannel;", ExifInterface.f6153em, "capacity", "", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.j */
/* loaded from: classes2.dex */
public final class C7081j {
    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <E> BroadcastChannel<E> m3525a(int i) {
        if (i != Integer.MAX_VALUE) {
            switch (i) {
                case -2:
                    return new ArrayBroadcastChannel(Channel.f35579a.m3513a());
                case -1:
                    return new ConflatedBroadcastChannel();
                case 0:
                    throw new IllegalArgumentException("Unsupported 0 capacity for BroadcastChannel");
                default:
                    return new ArrayBroadcastChannel(i);
            }
        } else {
            throw new IllegalArgumentException("Unsupported UNLIMITED capacity for BroadcastChannel");
        }
    }
}
