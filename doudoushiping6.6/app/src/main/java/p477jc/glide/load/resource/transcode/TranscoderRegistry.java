package p477jc.glide.load.resource.transcode;

import android.support.annotation.AbstractC0208af;
import java.util.ArrayList;
import java.util.List;

/* renamed from: jc.glide.load.resource.transcode.TranscoderRegistry */
/* loaded from: classes.dex */
public class TranscoderRegistry {
    private final List<Entry<?, ?>> transcoders = new ArrayList();

    public synchronized <Z, R> void register(@AbstractC0208af Class<Z> cls, @AbstractC0208af Class<R> cls2, @AbstractC0208af ResourceTranscoder<Z, R> resourceTranscoder) {
        this.transcoders.add(new Entry<>(cls, cls2, resourceTranscoder));
    }

    @AbstractC0208af
    public synchronized <Z, R> ResourceTranscoder<Z, R> get(@AbstractC0208af Class<Z> cls, @AbstractC0208af Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return UnitTranscoder.get();
        }
        for (Entry<?, ?> entry : this.transcoders) {
            if (entry.handles(cls, cls2)) {
                return (ResourceTranscoder<Z, R>) entry.transcoder;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @AbstractC0208af
    public synchronized <Z, R> List<Class<R>> getTranscodeClasses(@AbstractC0208af Class<Z> cls, @AbstractC0208af Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (Entry<?, ?> entry : this.transcoders) {
            if (entry.handles(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    /* renamed from: jc.glide.load.resource.transcode.TranscoderRegistry$Entry */
    /* loaded from: classes.dex */
    private static final class Entry<Z, R> {
        private final Class<Z> fromClass;
        private final Class<R> toClass;
        final ResourceTranscoder<Z, R> transcoder;

        Entry(@AbstractC0208af Class<Z> cls, @AbstractC0208af Class<R> cls2, @AbstractC0208af ResourceTranscoder<Z, R> resourceTranscoder) {
            this.fromClass = cls;
            this.toClass = cls2;
            this.transcoder = resourceTranscoder;
        }

        public boolean handles(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2) {
            return this.fromClass.isAssignableFrom(cls) && cls2.isAssignableFrom(this.toClass);
        }
    }
}
