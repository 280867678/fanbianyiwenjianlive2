package d.e.d.h1;

import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import com.duoduo.dj.App;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.shoujiduoduo.dj.R;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RvAppendableFragment.java */
/* loaded from: classes.dex */
public class r extends m {
    private static final String c1 = "AppendableFragment";
    protected RecyclerView S0;
    protected View T0;
    private Button U0;
    private ProgressBar V0;
    protected boolean Z0;
    protected SwipeRefreshLayout a1;
    protected boolean W0 = false;
    private JSONObject X0 = null;
    protected int Y0 = 1;
    private View.OnClickListener b1 = new f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RvAppendableFragment.java */
    /* loaded from: classes.dex */
    public class b implements SwipeRefreshLayout.j {
        b() {
        }

        public void a() {
            r.this.H0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RvAppendableFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8721a;

        c(com.duoduo.util.w0.f fVar) {
            this.f8721a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(r.c1, "缓存榜单获取成功：" + this.f8721a.g());
            r.this.X0 = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RvAppendableFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.c<JSONObject> {
        d() {
        }

        public void a(JSONObject jSONObject) {
            int i2;
            r.this.Y0++;
            try {
                i2 = jSONObject.getInt("RetCode");
            } catch (JSONException e2) {
                e2.printStackTrace();
                i2 = 0;
            }
            if (i2 != 304 || r.this.X0 == null) {
                r.this.c(jSONObject);
                return;
            }
            r rVar = r.this;
            rVar.c(rVar.X0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RvAppendableFragment.java */
    /* loaded from: classes.dex */
    public class e implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8724a;

        e(com.duoduo.util.w0.f fVar) {
            this.f8724a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(r.c1, "榜单获取失败：" + this.f8724a.g());
            r rVar = r.this;
            rVar.B0 = false;
            rVar.V0.setVisibility(8);
            r.this.U0.setVisibility(0);
            r.this.U0.setText(R.string.util_loading_fail);
        }
    }

    /* compiled from: RvAppendableFragment.java */
    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.footer_more_btn) {
                r.this.M0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0() {
        if (!this.B0 && !this.W0) {
            this.B0 = true;
            this.V0.setVisibility(0);
            this.U0.setVisibility(0);
            this.U0.setText(R.string.util_loading);
            com.duoduo.util.w0.f j2 = j(this.Y0);
            if (j2 != null) {
                k.c().a(j2, new c(j2), new d(), new e(j2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void H0() {
        this.Y0 = 0;
        super.H0();
        this.W0 = false;
        this.Y0 = 1;
    }

    public RecyclerView I0() {
        return this.S0;
    }

    protected void J0() {
        this.W0 = false;
        this.Y0 = 1;
        M0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void K0() {
        this.W0 = true;
        this.V0.setVisibility(8);
        this.U0.setVisibility(8);
    }

    protected void L0() {
        this.V0.setVisibility(4);
        this.U0.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(JSONObject jSONObject, int i2) {
    }

    protected com.duoduo.util.w0.f j(int i2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        this.V0.setVisibility(8);
        this.U0.setVisibility(8);
        this.B0 = false;
        if (jSONObject != null) {
            a(jSONObject, 0);
            a(jSONObject);
            return;
        }
        this.U0.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void d(View view) {
        RecyclerView recyclerView = this.S0;
        if (recyclerView != null) {
            recyclerView.removeAllViews();
        }
        this.S0 = this.v0;
        if (!this.W0) {
            this.T0 = b().getLayoutInflater().inflate(R.layout.footer_of_listview, (ViewGroup) null);
            this.U0 = (Button) this.T0.findViewById(R.id.footer_more_btn);
            this.V0 = (ProgressBar) this.T0.findViewById(R.id.footer_more_loading);
            this.U0.setOnClickListener(this.b1);
        }
        this.S0.a(new a());
        this.a1 = view.findViewById(R.id.swipe_refresh_layout);
        SwipeRefreshLayout swipeRefreshLayout = this.a1;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(this.Z0);
            this.a1.setOnRefreshListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int[] iArr) {
        int i2 = iArr[0];
        for (int i3 : iArr) {
            if (i3 > i2) {
                i2 = i3;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RvAppendableFragment.java */
    /* loaded from: classes.dex */
    public class a extends RecyclerView.s {
        a() {
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.duoduo.dj.App] */
        /* JADX WARN: Type inference failed for: r1v7, types: [android.content.Context, com.duoduo.dj.App] */
        public void a(RecyclerView recyclerView, int i2) {
            r.super.a(recyclerView, i2);
            if (i2 == 0 || i2 == 1) {
                try {
                    d.b.a.c.f(App.d()).n();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else if (i2 == 2) {
                try {
                    d.b.a.c.f(App.d()).l();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }

        public void a(RecyclerView recyclerView, int i2, int i3) {
            int i4;
            r.super.a(recyclerView, i2, i3);
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                i4 = layoutManager.P();
            } else if (layoutManager instanceof GridLayoutManager) {
                i4 = ((GridLayoutManager) layoutManager).P();
            } else {
                i4 = r.this.a(((StaggeredGridLayoutManager) layoutManager).d((int[]) null));
            }
            if (i4 > recyclerView.getAdapter().a() - 10) {
                r.this.M0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void a(int i2, JSONObject jSONObject) {
        SwipeRefreshLayout swipeRefreshLayout = this.a1;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        super.a(i2, jSONObject);
    }

    @Override // d.e.d.h1.m
    protected void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            K0();
        } else if (jSONObject.optInt("HasMore") != 1) {
            K0();
        }
    }
}
