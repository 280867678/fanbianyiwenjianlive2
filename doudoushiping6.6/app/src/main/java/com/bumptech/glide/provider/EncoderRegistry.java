package com.bumptech.glide.provider;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class EncoderRegistry {
    private final List<Entry<?>> encoders = new ArrayList();

    @AbstractC0209ag
    public synchronized <T> Encoder<T> getEncoder(@AbstractC0208af Class<T> cls) {
        for (Entry<?> entry : this.encoders) {
            if (entry.handles(cls)) {
                return (Encoder<T>) entry.encoder;
            }
        }
        return null;
    }

    public synchronized <T> void append(@AbstractC0208af Class<T> cls, @AbstractC0208af Encoder<T> encoder) {
        this.encoders.add(new Entry<>(cls, encoder));
    }

    public synchronized <T> void prepend(@AbstractC0208af Class<T> cls, @AbstractC0208af Encoder<T> encoder) {
        this.encoders.add(0, new Entry<>(cls, encoder));
    }

    /* loaded from: classes3.dex */
    private static final class Entry<T> {
        private final Class<T> dataClass;
        final Encoder<T> encoder;

        Entry(@AbstractC0208af Class<T> cls, @AbstractC0208af Encoder<T> encoder) {
            this.dataClass = cls;
            this.encoder = encoder;
        }

        boolean handles(@AbstractC0208af Class<?> cls) {
            return this.dataClass.isAssignableFrom(cls);
        }
    }
}
