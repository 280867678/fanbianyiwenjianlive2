package com.bumptech.glide.load.engine.a0;

import com.bumptech.glide.load.engine.a0.a;
import java.io.File;

/* compiled from: DiskLruCacheFactory.java */
/* loaded from: classes.dex */
public class d implements a.AbstractC0141a {

    /* renamed from: c  reason: collision with root package name */
    private final long f3748c;

    /* renamed from: d  reason: collision with root package name */
    private final c f3749d;

    /* compiled from: DiskLruCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f3750a;

        a(String str) {
            this.f3750a = str;
        }

        @Override // com.bumptech.glide.load.engine.a0.d.c
        public File a() {
            return new File(this.f3750a);
        }
    }

    /* compiled from: DiskLruCacheFactory.java */
    /* loaded from: classes.dex */
    class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f3751a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f3752b;

        b(String str, String str2) {
            this.f3751a = str;
            this.f3752b = str2;
        }

        @Override // com.bumptech.glide.load.engine.a0.d.c
        public File a() {
            return new File(this.f3751a, this.f3752b);
        }
    }

    /* compiled from: DiskLruCacheFactory.java */
    /* loaded from: classes.dex */
    public interface c {
        File a();
    }

    public d(String str, long j) {
        this(new a(str), j);
    }

    @Override // com.bumptech.glide.load.engine.a0.a.AbstractC0141a
    public com.bumptech.glide.load.engine.a0.a a() {
        File a2 = this.f3749d.a();
        if (a2 == null) {
            return null;
        }
        if (a2.mkdirs() || (a2.exists() && a2.isDirectory())) {
            return e.a(a2, this.f3748c);
        }
        return null;
    }

    public d(String str, String str2, long j) {
        this(new b(str, str2), j);
    }

    public d(c cVar, long j) {
        this.f3748c = j;
        this.f3749d = cVar;
    }
}
