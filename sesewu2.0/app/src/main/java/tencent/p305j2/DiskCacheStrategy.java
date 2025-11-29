package tencent.p305j2;

import tencent.p212g2.DataSource;
import tencent.p212g2.EncodeStrategy;

/* renamed from: tencent.j2.k */
/* loaded from: classes.dex */
public abstract class DiskCacheStrategy {

    /* renamed from: a */
    public static final DiskCacheStrategy f11255a = new C2547a();

    /* renamed from: b */
    public static final DiskCacheStrategy f11256b = new C2548b();

    /* renamed from: c */
    public static final DiskCacheStrategy f11257c = new C2549c();

    /* renamed from: d */
    public static final DiskCacheStrategy f11258d = new C2550d();

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: tencent.j2.k$a */
    /* loaded from: classes.dex */
    public class C2547a extends DiskCacheStrategy {
        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo7925a() {
            return true;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo7924b() {
            return true;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: c */
        public boolean mo7923c(DataSource aVar) {
            return aVar == DataSource.REMOTE;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: d */
        public boolean mo7922d(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return (aVar == DataSource.RESOURCE_DISK_CACHE || aVar == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: tencent.j2.k$b */
    /* loaded from: classes.dex */
    public class C2548b extends DiskCacheStrategy {
        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo7925a() {
            return false;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo7924b() {
            return false;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: c */
        public boolean mo7923c(DataSource aVar) {
            return false;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: d */
        public boolean mo7922d(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: tencent.j2.k$c */
    /* loaded from: classes.dex */
    public class C2549c extends DiskCacheStrategy {
        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo7925a() {
            return true;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo7924b() {
            return false;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: c */
        public boolean mo7923c(DataSource aVar) {
            return (aVar == DataSource.DATA_DISK_CACHE || aVar == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: d */
        public boolean mo7922d(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* renamed from: tencent.j2.k$d */
    /* loaded from: classes.dex */
    public class C2550d extends DiskCacheStrategy {
        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: a */
        public boolean mo7925a() {
            return true;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: b */
        public boolean mo7924b() {
            return true;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: c */
        public boolean mo7923c(DataSource aVar) {
            return aVar == DataSource.REMOTE;
        }

        @Override // tencent.p305j2.DiskCacheStrategy
        /* renamed from: d */
        public boolean mo7922d(boolean z, DataSource aVar, EncodeStrategy cVar) {
            return ((z && aVar == DataSource.DATA_DISK_CACHE) || aVar == DataSource.LOCAL) && cVar == EncodeStrategy.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo7925a();

    /* renamed from: b */
    public abstract boolean mo7924b();

    /* renamed from: c */
    public abstract boolean mo7923c(DataSource aVar);

    /* renamed from: d */
    public abstract boolean mo7922d(boolean z, DataSource aVar, EncodeStrategy cVar);
}
