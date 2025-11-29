package e.c.a.k;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.list.BaseListViewAdapter.c;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.MultipleStatusLayout;
import com.cooltechworks.views.shimmer.ShimmerRecyclerView;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.PostRequest;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.f.a.d.g0;
import e.f.a.d.m;
import e.f.a.d.m0;
import e.r.a.a.a.f;
import e.r.a.a.a.g;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import e.r.a.a.e.e;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: RecyclerViewHelper.java */
/* loaded from: classes.dex */
public abstract class z<T extends BaseListViewAdapter.c> implements d, e {

    /* renamed from: e  reason: collision with root package name */
    public ShimmerRecyclerView shimmerRecyclerView;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout smartRefreshLayout;

    /* renamed from: g  reason: collision with root package name */
    public MultipleStatusLayout multipleStatusLayout;

    /* renamed from: h  reason: collision with root package name */
    public BaseListViewAdapter<T> f8605h;

    /* renamed from: i  reason: collision with root package name */
    public RecyclerView.LayoutManager f8606i;
    public Context j;
    public Dialog k;

    /* renamed from: b  reason: collision with root package name */
    public boolean f8599b = false;

    /* renamed from: c  reason: collision with root package name */
    public int f8600c = 1;

    /* renamed from: d  reason: collision with root package name */
    public boolean f8601d = true;
    public final e.c.a.i.a l = new c();

    /* compiled from: RecyclerViewHelper.java */
    /* loaded from: classes.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
            super.onScrollStateChanged(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            try {
                if (z.this.v() && z.this.x()) {
                    int i4 = 0;
                    if ((z.this.f8606i instanceof GridLayoutManager) || (z.this.f8606i instanceof LinearLayoutManager)) {
                        if (z.this.f8606i instanceof GridLayoutManager) {
                            i4 = ((GridLayoutManager) z.this.i()).findLastVisibleItemPosition();
                        } else {
                            i4 = ((LinearLayoutManager) z.this.i()).findLastVisibleItemPosition();
                        }
                    }
                    if (z.this.f8605h.getItemCount() - i4 < z.this.k()) {
                        z.this.B();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: RecyclerViewHelper.java */
    /* loaded from: classes.dex */
    public class b extends BaseListViewAdapter<T> {
        public b() {
        }

        @Override // com.comod.baselib.list.BaseListViewAdapter
        public e.f.a.b.d<T> createVHDelegate(int i2) {
            return z.this.b(i2);
        }
    }

    /* compiled from: RecyclerViewHelper.java */
    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            try {
                z.this.G();
                z.this.I();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            try {
                if (z.this.y() && !TextUtils.isEmpty(str)) {
                    m0.a(str);
                }
                z.this.G();
                z.this.I();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            try {
                z.this.G();
                z.this.J();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            z.this.G();
            try {
                List<T> a2 = z.this.a(str);
                if (z.this.f8600c == 1) {
                    z.this.f8605h.clear();
                }
                if (a2 != null && !a2.isEmpty()) {
                    if (z.this.u()) {
                        z.this.f8605h.addItemsNotifyAll(a2);
                    } else {
                        z.this.f8605h.addItems(a2);
                    }
                    if (z.this.v()) {
                        z.e(z.this);
                    }
                } else if (z.this.v()) {
                    z.this.a(false);
                }
                z.this.H();
            } catch (Exception e2) {
                e2.printStackTrace();
                z.this.I();
            }
        }
    }

    public z(Context context, Activity activity) {
        try {
            this.j = context;
            this.shimmerRecyclerView = (ShimmerRecyclerView) activity.findViewById(R.id.recyclerView);
            this.smartRefreshLayout = (SmartRefreshLayout) activity.findViewById(R.id.smartRefreshLayout);
            this.multipleStatusLayout = (MultipleStatusLayout) activity.findViewById(R.id.multipleStatusLayout);
            q();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static /* synthetic */ int e(z zVar) {
        int i2 = zVar.f8600c;
        zVar.f8600c = i2 + 1;
        return i2;
    }

    public void A() {
        try {
            if (this.f8600c == 1 && this.f8605h.getItemCount() == 0) {
                if (z()) {
                    m.a(this.j, this.k);
                } else if (this.shimmerRecyclerView.getLayoutReference() > 0) {
                    this.shimmerRecyclerView.c();
                } else if (this.multipleStatusLayout != null) {
                    this.multipleStatusLayout.e();
                }
            }
            if (!t()) {
                G();
                try {
                    List<T> a2 = a("");
                    if (a2 != null && !a2.isEmpty()) {
                        this.f8605h.refreshAddItems(a2);
                    }
                    H();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    I();
                }
            } else if (w()) {
                ((PostRequest) e.c.a.i.b.b().b(b(), p()).params(a(this.f8600c))).execute(this.l);
            } else {
                ((GetRequest) e.c.a.i.b.b().a(b(), p()).params(a(this.f8600c))).execute(this.l);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final void B() {
        try {
            if (!this.f8599b && this.f8601d) {
                this.f8599b = true;
                A();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void C() {
        e.c.a.i.d.b(p());
    }

    public void D() {
    }

    public void E() {
        try {
            F();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void F() {
        try {
            if (!this.f8599b) {
                this.f8599b = true;
                this.f8600c = 1;
                D();
                if (v()) {
                    a(true);
                }
                A();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void G() {
        try {
            this.f8599b = false;
            this.multipleStatusLayout.a();
            this.smartRefreshLayout.d();
            if (v()) {
                this.smartRefreshLayout.b();
            }
            if (this.f8600c != 1 || this.f8605h.getItemCount() != 0) {
                return;
            }
            if (z()) {
                m.a(this.k);
            } else if (this.shimmerRecyclerView.getLayoutReference() > 0) {
                this.shimmerRecyclerView.a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void H() {
        try {
            if (this.f8605h != null && this.f8605h.getItemCount() == 0) {
                this.multipleStatusLayout.c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void I() {
        try {
            if (this.f8605h != null && this.f8605h.getItemCount() == 0) {
                this.multipleStatusLayout.d();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void J() {
        try {
            if (this.f8605h != null && this.f8605h.getItemCount() == 0) {
                this.multipleStatusLayout.f();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public abstract List<T> a(String str);

    public void a(HttpParams httpParams) {
    }

    public abstract e.f.a.b.d<T> b(int i2);

    public abstract String b();

    public int c() {
        return 0;
    }

    public int d() {
        return 20;
    }

    public RecyclerView.LayoutManager f() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.j);
        linearLayoutManager.setOrientation(1);
        return linearLayoutManager;
    }

    public String g() {
        return "";
    }

    public BaseListViewAdapter<T> h() {
        return this.f8605h;
    }

    public RecyclerView.LayoutManager i() {
        return this.f8606i;
    }

    public int j() {
        return this.f8600c;
    }

    public int k() {
        return 6;
    }

    public BaseListViewAdapter<T> l() {
        return new b();
    }

    public RecyclerView m() {
        return this.shimmerRecyclerView;
    }

    public f n() {
        return g0.a(this.j);
    }

    public g o() {
        return g0.b(this.j);
    }

    public abstract String p();

    public final void q() {
        try {
            if (z()) {
                this.k = m.a(this.j, g());
            }
            this.smartRefreshLayout.a(o());
            this.smartRefreshLayout.a((d) this);
            if (v()) {
                this.smartRefreshLayout.a(n());
                this.smartRefreshLayout.a((e.r.a.a.e.b) this);
            }
            this.shimmerRecyclerView.setDemoLayoutReference(c());
            this.shimmerRecyclerView.setDemoChildCount(d());
            this.f8606i = f();
            this.shimmerRecyclerView.setLayoutManager(this.f8606i);
            this.shimmerRecyclerView.addItemDecoration(e());
            this.f8605h = l();
            this.shimmerRecyclerView.setAdapter(this.f8605h);
            this.shimmerRecyclerView.addOnScrollListener(new a());
            this.multipleStatusLayout.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.k.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z.this.a(view);
                }
            });
            if (s()) {
                return;
            }
            if (r()) {
                a();
            } else {
                E();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public boolean r() {
        return false;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return true;
    }

    public boolean u() {
        return false;
    }

    public boolean v() {
        return true;
    }

    public boolean w() {
        return true;
    }

    public boolean x() {
        return true;
    }

    public boolean y() {
        return false;
    }

    public boolean z() {
        return false;
    }

    public /* synthetic */ void a(View view) {
        a();
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        F();
    }

    public void c(int i2) {
        this.f8600c = i2;
    }

    public RecyclerView.ItemDecoration e() {
        return new SpacesItemDecoration(0, 0);
    }

    public void a() {
        try {
            if (this.smartRefreshLayout != null) {
                this.smartRefreshLayout.a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        B();
    }

    public void a(boolean z) {
        try {
            this.smartRefreshLayout.d(z);
            this.smartRefreshLayout.g();
            this.f8601d = z;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public HttpParams a(int i2) {
        HttpParams a2 = e.c.a.i.d.a();
        if (v()) {
            a2.put("page", i2, new boolean[0]);
        }
        a(a2);
        e.c.a.i.d.a(a2);
        return a2;
    }

    public z(Context context, View view) {
        try {
            this.j = context;
            this.shimmerRecyclerView = (ShimmerRecyclerView) view.findViewById(R.id.recyclerView);
            this.smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.multipleStatusLayout = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
            q();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
