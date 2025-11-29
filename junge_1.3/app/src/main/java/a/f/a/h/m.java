package a.f.a.h;

import a.f.a.h.c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public int f695a;

    /* renamed from: b  reason: collision with root package name */
    public int f696b;

    /* renamed from: c  reason: collision with root package name */
    public int f697c;

    /* renamed from: d  reason: collision with root package name */
    public int f698d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList<a> f699e = new ArrayList<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public c f700a;

        /* renamed from: b  reason: collision with root package name */
        public c f701b;

        /* renamed from: c  reason: collision with root package name */
        public int f702c;

        /* renamed from: d  reason: collision with root package name */
        public c.a f703d;

        /* renamed from: e  reason: collision with root package name */
        public int f704e;

        public a(c cVar) {
            this.f700a = cVar;
            this.f701b = cVar.f653d;
            this.f702c = cVar.b();
            this.f703d = cVar.f656g;
            this.f704e = cVar.h;
        }
    }

    public m(d dVar) {
        this.f695a = dVar.I;
        this.f696b = dVar.J;
        this.f697c = dVar.n();
        this.f698d = dVar.h();
        ArrayList<c> arrayList = dVar.B;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.f699e.add(new a(arrayList.get(i)));
        }
    }
}
