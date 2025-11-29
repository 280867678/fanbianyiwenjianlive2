package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* renamed from: com.bumptech.glide.load.b.j */
/* loaded from: classes.dex */
public abstract class DiskCacheStrategy {

    /* renamed from: a */
    public static final DiskCacheStrategy f13960a = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.b.j.1
        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10882a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo10879b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10881a(DataSource aVar) {
            return aVar == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10880a(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return (aVar == DataSource.RESOURCE_DISK_CACHE || aVar == DataSource.MEMORY_CACHE) ? false : true;
        }
    };

    /* renamed from: b */
    public static final DiskCacheStrategy f13961b = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.b.j.2
        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10882a() {
            return false;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10881a(DataSource aVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10880a(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo10879b() {
            return false;
        }
    };

    /* renamed from: c */
    public static final DiskCacheStrategy f13962c = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.b.j.3
        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10882a() {
            return false;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10880a(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo10879b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10881a(DataSource aVar) {
            return (aVar == DataSource.DATA_DISK_CACHE || aVar == DataSource.MEMORY_CACHE) ? false : true;
        }
    };

    /* renamed from: d */
    public static final DiskCacheStrategy f13963d = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.b.j.4
        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10882a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10881a(DataSource aVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo10879b() {
            return false;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10880a(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return (aVar == DataSource.RESOURCE_DISK_CACHE || aVar == DataSource.MEMORY_CACHE) ? false : true;
        }
    };

    /* renamed from: e */
    public static final DiskCacheStrategy f13964e = new DiskCacheStrategy() { // from class: com.bumptech.glide.load.b.j.5
        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10882a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo10879b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10881a(DataSource aVar) {
            return aVar == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.p245b.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo10880a(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return ((z && aVar == DataSource.DATA_DISK_CACHE) || aVar == DataSource.LOCAL) && cVar == EncodeStrategy.TRANSFORMED;
        }
    };

    /* renamed from: a */
    public abstract boolean mo10882a();

    /* renamed from: a */
    public abstract boolean mo10881a(DataSource aVar);

    /* renamed from: a */
    public abstract boolean mo10880a(boolean z, DataSource aVar, EncodeStrategy cVar);

    /* renamed from: b */
    public abstract boolean mo10879b();
}
