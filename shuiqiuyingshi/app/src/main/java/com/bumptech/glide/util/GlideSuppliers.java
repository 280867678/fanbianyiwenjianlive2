package com.bumptech.glide.util;

/* loaded from: classes7.dex */
public final class GlideSuppliers {

    /* loaded from: classes7.dex */
    public interface GlideSupplier<T> {
        /* renamed from: get */
        T mo240get();
    }

    private GlideSuppliers() {
    }

    public static <T> GlideSupplier<T> memorize(final GlideSupplier<T> glideSupplier) {
        return new GlideSupplier<T>() { // from class: com.bumptech.glide.util.GlideSuppliers.1
            private volatile T instance;

            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
            @Override // com.bumptech.glide.util.GlideSuppliers.GlideSupplier
            /* renamed from: get */
            public T mo240get() {
                if (this.instance == 0) {
                    synchronized (this) {
                        if (this.instance == 0) {
                            this.instance = Preconditions.checkNotNull(GlideSupplier.this.mo240get());
                        }
                    }
                }
                return this.instance;
            }
        };
    }
}
