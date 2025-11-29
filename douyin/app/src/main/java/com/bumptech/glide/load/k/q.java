package com.bumptech.glide.load.k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.i.h;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.util.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: MultiModelLoader.java */
/* loaded from: classes.dex */
class q<Model, Data> implements n<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final List<n<Model, Data>> f3972a;

    /* renamed from: b  reason: collision with root package name */
    private final h.a<List<Throwable>> f3973b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(@NonNull List<n<Model, Data>> list, @NonNull h.a<List<Throwable>> aVar) {
        this.f3972a = list;
        this.f3973b = aVar;
    }

    @Override // com.bumptech.glide.load.k.n
    public n.a<Data> a(@NonNull Model model, int i, int i2, @NonNull f fVar) {
        n.a<Data> a2;
        int size = this.f3972a.size();
        ArrayList arrayList = new ArrayList(size);
        c cVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            n<Model, Data> nVar = this.f3972a.get(i3);
            if (nVar.a(model) && (a2 = nVar.a(model, i, i2, fVar)) != null) {
                cVar = a2.f3965a;
                arrayList.add(a2.f3967c);
            }
        }
        if (arrayList.isEmpty() || cVar == null) {
            return null;
        }
        return new n.a<>(cVar, new a(arrayList, this.f3973b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f3972a.toArray()) + '}';
    }

    /* compiled from: MultiModelLoader.java */
    /* loaded from: classes.dex */
    static class a<Data> implements d<Data>, d.a<Data> {
        private final List<d<Data>> o0;
        private final h.a<List<Throwable>> p0;
        private int q0 = 0;
        private Priority r0;
        private d.a<? super Data> s0;
        @Nullable
        private List<Throwable> t0;
        private boolean u0;

        a(@NonNull List<d<Data>> list, @NonNull h.a<List<Throwable>> aVar) {
            this.p0 = aVar;
            k.a(list);
            this.o0 = list;
        }

        private void d() {
            if (!this.u0) {
                if (this.q0 < this.o0.size() - 1) {
                    this.q0++;
                    a(this.r0, this.s0);
                    return;
                }
                k.a(this.t0);
                this.s0.a((Exception) new GlideException("Fetch failed", new ArrayList(this.t0)));
            }
        }

        @Override // com.bumptech.glide.load.j.d
        public void a(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            this.r0 = priority;
            this.s0 = aVar;
            this.t0 = this.p0.a();
            this.o0.get(this.q0).a(priority, this);
            if (this.u0) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.j.d
        public void b() {
            List<Throwable> list = this.t0;
            if (list != null) {
                this.p0.a(list);
            }
            this.t0 = null;
            for (d<Data> dVar : this.o0) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public DataSource c() {
            return this.o0.get(0).c();
        }

        @Override // com.bumptech.glide.load.j.d
        public void cancel() {
            this.u0 = true;
            for (d<Data> dVar : this.o0) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public Class<Data> a() {
            return this.o0.get(0).a();
        }

        @Override // com.bumptech.glide.load.j.d.a
        public void a(@Nullable Data data) {
            if (data != null) {
                this.s0.a((d.a<? super Data>) data);
            } else {
                d();
            }
        }

        @Override // com.bumptech.glide.load.j.d.a
        public void a(@NonNull Exception exc) {
            ((List) k.a(this.t0)).add(exc);
            d();
        }
    }

    @Override // com.bumptech.glide.load.k.n
    public boolean a(@NonNull Model model) {
        for (n<Model, Data> nVar : this.f3972a) {
            if (nVar.a(model)) {
                return true;
            }
        }
        return false;
    }
}
