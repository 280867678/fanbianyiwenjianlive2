package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.n;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DataCacheGenerator.java */
/* loaded from: classes.dex */
public class c implements f, d.a<Object> {
    private final List<com.bumptech.glide.load.c> o0;
    private final g<?> p0;
    private final f.a q0;
    private int r0;
    private com.bumptech.glide.load.c s0;
    private List<n<File, ?>> t0;
    private int u0;
    private volatile n.a<?> v0;
    private File w0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean b() {
        return this.u0 < this.t0.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean a() {
        while (true) {
            boolean z = false;
            if (this.t0 == null || !b()) {
                this.r0++;
                if (this.r0 >= this.o0.size()) {
                    return false;
                }
                com.bumptech.glide.load.c cVar = this.o0.get(this.r0);
                this.w0 = this.p0.d().a(new d(cVar, this.p0.l()));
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
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        n.a<?> aVar = this.v0;
        if (aVar != null) {
            aVar.f3967c.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(List<com.bumptech.glide.load.c> list, g<?> gVar, f.a aVar) {
        this.r0 = -1;
        this.o0 = list;
        this.p0 = gVar;
        this.q0 = aVar;
    }

    @Override // com.bumptech.glide.load.j.d.a
    public void a(Object obj) {
        this.q0.a(this.s0, obj, this.v0.f3967c, DataSource.DATA_DISK_CACHE, this.s0);
    }

    @Override // com.bumptech.glide.load.j.d.a
    public void a(@NonNull Exception exc) {
        this.q0.a(this.s0, exc, this.v0.f3967c, DataSource.DATA_DISK_CACHE);
    }
}
