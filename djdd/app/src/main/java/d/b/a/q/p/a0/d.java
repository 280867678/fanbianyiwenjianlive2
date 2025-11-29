package d.b.a.q.p.a0;

import d.b.a.q.p.a0.a;
import java.io.File;

/* compiled from: DiskLruCacheFactory.java */
/* loaded from: classes.dex */
public class d implements a.AbstractC0166a {

    /* renamed from: a  reason: collision with root package name */
    private final long f6498a;

    /* renamed from: b  reason: collision with root package name */
    private final c f6499b;

    /* compiled from: DiskLruCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f6500a;

        a(String str) {
            this.f6500a = str;
        }

        @Override // d.b.a.q.p.a0.d.c
        public File a() {
            return new File(this.f6500a);
        }
    }

    /* compiled from: DiskLruCacheFactory.java */
    /* loaded from: classes.dex */
    class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f6501a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6502b;

        b(String str, String str2) {
            this.f6501a = str;
            this.f6502b = str2;
        }

        @Override // d.b.a.q.p.a0.d.c
        public File a() {
            return new File(this.f6501a, this.f6502b);
        }
    }

    /* compiled from: DiskLruCacheFactory.java */
    /* loaded from: classes.dex */
    public interface c {
        File a();
    }

    public d(String str, long j2) {
        this(new a(str), j2);
    }

    @Override // d.b.a.q.p.a0.a.AbstractC0166a
    public d.b.a.q.p.a0.a a() {
        File a2 = this.f6499b.a();
        if (a2 == null) {
            return null;
        }
        if (a2.mkdirs() || (a2.exists() && a2.isDirectory())) {
            return e.a(a2, this.f6498a);
        }
        return null;
    }

    public d(String str, String str2, long j2) {
        this(new b(str, str2), j2);
    }

    public d(c cVar, long j2) {
        this.f6498a = j2;
        this.f6499b = cVar;
    }
}
