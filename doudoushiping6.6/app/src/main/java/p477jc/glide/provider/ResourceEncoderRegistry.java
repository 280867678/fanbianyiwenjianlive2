package p477jc.glide.provider;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.util.ArrayList;
import java.util.List;
import p477jc.glide.load.ResourceEncoder;

/* renamed from: jc.glide.provider.ResourceEncoderRegistry */
/* loaded from: classes.dex */
public class ResourceEncoderRegistry {
    private final List<Entry<?>> encoders = new ArrayList();

    public synchronized <Z> void append(@AbstractC0208af Class<Z> cls, @AbstractC0208af ResourceEncoder<Z> resourceEncoder) {
        this.encoders.add(new Entry<>(cls, resourceEncoder));
    }

    public synchronized <Z> void prepend(@AbstractC0208af Class<Z> cls, @AbstractC0208af ResourceEncoder<Z> resourceEncoder) {
        this.encoders.add(0, new Entry<>(cls, resourceEncoder));
    }

    @AbstractC0209ag
    public synchronized <Z> ResourceEncoder<Z> get(@AbstractC0208af Class<Z> cls) {
        int size = this.encoders.size();
        for (int i = 0; i < size; i++) {
            Entry<?> entry = this.encoders.get(i);
            if (entry.handles(cls)) {
                return (ResourceEncoder<Z>) entry.encoder;
            }
        }
        return null;
    }

    /* renamed from: jc.glide.provider.ResourceEncoderRegistry$Entry */
    /* loaded from: classes.dex */
    private static final class Entry<T> {
        final ResourceEncoder<T> encoder;
        private final Class<T> resourceClass;

        Entry(@AbstractC0208af Class<T> cls, @AbstractC0208af ResourceEncoder<T> resourceEncoder) {
            this.resourceClass = cls;
            this.encoder = resourceEncoder;
        }

        boolean handles(@AbstractC0208af Class<?> cls) {
            return this.resourceClass.isAssignableFrom(cls);
        }
    }
}
