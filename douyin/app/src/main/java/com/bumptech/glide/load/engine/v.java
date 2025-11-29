package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.n;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ResourceCacheGenerator.java */
/* loaded from: classes.dex */
public class v implements f, d.a<Object> {
    private final f.a o0;
    private final g<?> p0;
    private int q0;
    private int r0 = -1;
    private c s0;
    private List<n<File, ?>> t0;
    private int u0;
    private volatile n.a<?> v0;
    private File w0;
    private w x0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(g<?> gVar, f.a aVar) {
        this.p0 = gVar;
        this.o0 = aVar;
    }

    private boolean b() {
        return this.u0 < this.t0.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean a() {
        List<c> c2 = this.p0.c();
        boolean z = false;
        if (c2.isEmpty()) {
            return false;
        }
        List<Class<?>> k = this.p0.k();
        if (!k.isEmpty()) {
            while (true) {
                if (this.t0 == null || !b()) {
                    this.r0++;
                    if (this.r0 >= k.size()) {
                        this.q0++;
                        if (this.q0 >= c2.size()) {
                            return false;
                        }
                        this.r0 = 0;
                    }
                    c cVar = c2.get(this.q0);
                    Class<?> cls = k.get(this.r0);
                    this.x0 = new w(this.p0.b(), cVar, this.p0.l(), this.p0.n(), this.p0.f(), this.p0.b(cls), cls, this.p0.i());
                    this.w0 = this.p0.d().a(this.x0);
                    File file = this.w0;
                    if (file != null) {
                        this.s0 = cVar;
                        this.t0 = this.p0.a(file);
                        this.u0 = 0;
                    }
                } else {
                    this.v0 = null;
                    while (!z && b()) {
                        List<n<File, ?>> list = this.t0;
                        int i = this.u0;
                        this.u0 = i + 1;
                        this.v0 = list.get(i).a(this.w0, this.p0.n(), this.p0.f(), this.p0.i());
                        if (this.v0 != null && this.p0.c(this.v0.f3967c.a())) {
                            this.v0.f3967c.a(this.p0.j(), this);
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } else if (File.class.equals(this.p0.m())) {
            return false;
        } else {
            throw new IllegalStateException("Failed to find any load path from " + this.p0.h() + " to " + this.p0.m());
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        n.a<?> aVar = this.v0;
        if (aVar != null) {
            aVar.f3967c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.j.d.a
    public void a(Object obj) {
        this.o0.a(this.s0, obj, this.v0.f3967c, DataSource.RESOURCE_DISK_CACHE, this.x0);
    }

    @Override // com.bumptech.glide.load.j.d.a
    public void a(@NonNull Exception exc) {
        this.o0.a(this.x0, exc, this.v0.f3967c, DataSource.RESOURCE_DISK_CACHE);
    }
}
