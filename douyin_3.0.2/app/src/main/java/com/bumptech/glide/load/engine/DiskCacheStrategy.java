package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* renamed from: com.bumptech.glide.load.engine.j */
/* loaded from: classes.dex */
public abstract class DiskCacheStrategy {

    /* renamed from: a */
    public static final DiskCacheStrategy f11954a = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.engine.j.1
        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24879a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo24876b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24878a(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24877a(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    };

    /* renamed from: b */
    public static final DiskCacheStrategy f11955b = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.engine.j.2
        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24879a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24878a(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24877a(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo24876b() {
            return false;
        }
    };

    /* renamed from: c */
    public static final DiskCacheStrategy f11956c = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.engine.j.3
        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24879a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24877a(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo24876b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24878a(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    };

    /* renamed from: d */
    public static final DiskCacheStrategy f11957d = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.engine.j.4
        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24879a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24878a(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo24876b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24877a(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    };

    /* renamed from: e */
    public static final DiskCacheStrategy f11958e = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.engine.j.5
        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24879a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo24876b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24878a(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo24877a(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    };

    /* renamed from: a */
    public abstract boolean mo24879a();

    /* renamed from: a */
    public abstract boolean mo24878a(DataSource dataSource);

    /* renamed from: a */
    public abstract boolean mo24877a(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);

    /* renamed from: b */
    public abstract boolean mo24876b();
}
