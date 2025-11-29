package d.e.d.v0.a;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MultiItemTypeAdapter.java */
/* loaded from: classes.dex */
public class b<T> extends RecyclerView.g<d.e.d.v0.a.c.c> {

    /* renamed from: c  reason: collision with root package name */
    protected FragmentActivity f9174c;

    /* renamed from: d  reason: collision with root package name */
    protected List<T> f9175d;

    /* renamed from: e  reason: collision with root package name */
    protected d.e.d.v0.a.c.b f9176e = new d.e.d.v0.a.c.b();

    /* renamed from: f  reason: collision with root package name */
    protected c f9177f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiItemTypeAdapter.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.e.d.v0.a.c.c f9178a;

        a(d.e.d.v0.a.c.c cVar) {
            this.f9178a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.f9177f != null) {
                b.this.f9177f.a(view, this.f9178a, this.f9178a.f());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiItemTypeAdapter.java */
    /* renamed from: d.e.d.v0.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnLongClickListenerC0259b implements View.OnLongClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.e.d.v0.a.c.c f9180a;

        View$OnLongClickListenerC0259b(d.e.d.v0.a.c.c cVar) {
            this.f9180a = cVar;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (b.this.f9177f == null) {
                return false;
            }
            return b.this.f9177f.b(view, this.f9180a, this.f9180a.f());
        }
    }

    /* compiled from: MultiItemTypeAdapter.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(View view, RecyclerView.d0 d0Var, int i2);

        boolean b(View view, RecyclerView.d0 d0Var, int i2);
    }

    public b(FragmentActivity fragmentActivity, List<T> list) {
        this.f9174c = fragmentActivity;
        this.f9175d = list;
    }

    public void a(d.e.d.v0.a.c.c cVar, View view) {
    }

    public void a(d.e.d.v0.a.c.c cVar, T t) {
        this.f9176e.a(cVar, t, cVar.f());
    }

    public void e() {
        List<T> list = this.f9175d;
        if (list != null) {
            list.clear();
            d();
        }
    }

    public T f(int i2) {
        List<T> list = this.f9175d;
        if (list == null || list.size() <= i2 || i2 <= -1) {
            return null;
        }
        return this.f9175d.get(i2);
    }

    protected boolean g() {
        return this.f9176e.a() > 0;
    }

    protected boolean g(int i2) {
        return true;
    }

    protected void a(ViewGroup viewGroup, d.e.d.v0.a.c.c cVar, int i2) {
        if (g(i2)) {
            cVar.C().setOnClickListener(new a(cVar));
            cVar.C().setOnLongClickListener(new View$OnLongClickListenerC0259b(cVar));
        }
    }

    public int b(int i2) {
        return !g() ? b.super.b(i2) : this.f9176e.a((d.e.d.v0.a.c.b) this.f9175d.get(i2), i2);
    }

    public List<T> f() {
        return this.f9175d;
    }

    /* renamed from: a */
    public void b(d.e.d.v0.a.c.c cVar, int i2) {
        a(cVar, (d.e.d.v0.a.c.c) this.f9175d.get(i2));
    }

    public d.e.d.v0.a.c.c b(ViewGroup viewGroup, int i2) {
        d.e.d.v0.a.c.c a2 = d.e.d.v0.a.c.c.a((Context) this.f9174c, viewGroup, this.f9176e.a(i2).a());
        a(a2, a2.C());
        a(viewGroup, a2, i2);
        return a2;
    }

    public int a() {
        return this.f9175d.size();
    }

    public void a(List<T> list) {
        a((List) list, true);
    }

    public void a(List<T> list, boolean z) {
        if (this.f9175d == null) {
            this.f9175d = new ArrayList();
        }
        int a2 = a();
        this.f9175d.addAll(list);
        c(a2, list.size());
    }

    public void b(List<T> list) {
        if (this.f9175d == null) {
            this.f9175d = new ArrayList();
        }
        this.f9175d.clear();
        this.f9175d.addAll(list);
        d();
    }

    public b a(d.e.d.v0.a.c.a<T> aVar) {
        this.f9176e.a(aVar);
        return this;
    }

    public b a(int i2, d.e.d.v0.a.c.a<T> aVar) {
        this.f9176e.a(i2, aVar);
        return this;
    }

    public void a(c cVar) {
        this.f9177f = cVar;
    }
}
