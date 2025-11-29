package d.b.a.q.p;

/* compiled from: DiskCacheStrategy.java */
/* loaded from: classes.dex */
public abstract class i {
    public static final i ALL = new a();
    public static final i NONE = new b();
    public static final i DATA = new c();
    public static final i RESOURCE = new d();
    public static final i AUTOMATIC = new e();

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class a extends i {
        a() {
        }

        @Override // d.b.a.q.p.i
        public boolean a() {
            return true;
        }

        @Override // d.b.a.q.p.i
        public boolean a(d.b.a.q.a aVar) {
            return aVar == d.b.a.q.a.REMOTE;
        }

        @Override // d.b.a.q.p.i
        public boolean b() {
            return true;
        }

        @Override // d.b.a.q.p.i
        public boolean a(boolean z, d.b.a.q.a aVar, d.b.a.q.c cVar) {
            return (aVar == d.b.a.q.a.RESOURCE_DISK_CACHE || aVar == d.b.a.q.a.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class b extends i {
        b() {
        }

        @Override // d.b.a.q.p.i
        public boolean a() {
            return false;
        }

        @Override // d.b.a.q.p.i
        public boolean a(d.b.a.q.a aVar) {
            return false;
        }

        @Override // d.b.a.q.p.i
        public boolean a(boolean z, d.b.a.q.a aVar, d.b.a.q.c cVar) {
            return false;
        }

        @Override // d.b.a.q.p.i
        public boolean b() {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class c extends i {
        c() {
        }

        @Override // d.b.a.q.p.i
        public boolean a() {
            return true;
        }

        @Override // d.b.a.q.p.i
        public boolean a(d.b.a.q.a aVar) {
            return (aVar == d.b.a.q.a.DATA_DISK_CACHE || aVar == d.b.a.q.a.MEMORY_CACHE) ? false : true;
        }

        @Override // d.b.a.q.p.i
        public boolean a(boolean z, d.b.a.q.a aVar, d.b.a.q.c cVar) {
            return false;
        }

        @Override // d.b.a.q.p.i
        public boolean b() {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class d extends i {
        d() {
        }

        @Override // d.b.a.q.p.i
        public boolean a() {
            return false;
        }

        @Override // d.b.a.q.p.i
        public boolean a(d.b.a.q.a aVar) {
            return false;
        }

        @Override // d.b.a.q.p.i
        public boolean a(boolean z, d.b.a.q.a aVar, d.b.a.q.c cVar) {
            return (aVar == d.b.a.q.a.RESOURCE_DISK_CACHE || aVar == d.b.a.q.a.MEMORY_CACHE) ? false : true;
        }

        @Override // d.b.a.q.p.i
        public boolean b() {
            return true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes.dex */
    class e extends i {
        e() {
        }

        @Override // d.b.a.q.p.i
        public boolean a() {
            return true;
        }

        @Override // d.b.a.q.p.i
        public boolean a(d.b.a.q.a aVar) {
            return aVar == d.b.a.q.a.REMOTE;
        }

        @Override // d.b.a.q.p.i
        public boolean b() {
            return true;
        }

        @Override // d.b.a.q.p.i
        public boolean a(boolean z, d.b.a.q.a aVar, d.b.a.q.c cVar) {
            return ((z && aVar == d.b.a.q.a.DATA_DISK_CACHE) || aVar == d.b.a.q.a.LOCAL) && cVar == d.b.a.q.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean a(d.b.a.q.a aVar);

    public abstract boolean a(boolean z, d.b.a.q.a aVar, d.b.a.q.c cVar);

    public abstract boolean b();
}
