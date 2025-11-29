package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.h0;
import d.b.a.q.h;
import d.b.a.q.k;
import d.b.a.q.o.d;
import d.b.a.w.j;
import java.util.Collections;
import java.util.List;

/* compiled from: ModelLoader.java */
/* loaded from: classes.dex */
public interface n<Model, Data> {

    /* compiled from: ModelLoader.java */
    /* loaded from: classes.dex */
    public static class a<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final h f6870a;

        /* renamed from: b  reason: collision with root package name */
        public final List<h> f6871b;

        /* renamed from: c  reason: collision with root package name */
        public final d<Data> f6872c;

        public a(@g0 h hVar, @g0 d<Data> dVar) {
            this(hVar, Collections.emptyList(), dVar);
        }

        public a(@g0 h hVar, @g0 List<h> list, @g0 d<Data> dVar) {
            this.f6870a = (h) j.a(hVar);
            this.f6871b = (List) j.a(list);
            this.f6872c = (d) j.a(dVar);
        }
    }

    @h0
    a<Data> a(@g0 Model model, int i2, int i3, @g0 k kVar);

    boolean a(@g0 Model model);
}
