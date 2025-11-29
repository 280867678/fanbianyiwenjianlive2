package d.e.d.h1;

import android.support.v4.widget.SwipeRefreshLayout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import com.duoduo.dj.App;
import com.duoduo.util.w0.d;
import com.shoujiduoduo.dj.R;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AppendableFragment.java */
/* loaded from: classes.dex */
public abstract class a extends d.e.d.h1.m {
    private static final String b1 = "AppendableFragment";
    protected AbsListView S0;
    private Button T0;
    private ProgressBar U0;
    protected boolean Y0;
    protected SwipeRefreshLayout Z0;
    protected boolean V0 = false;
    private JSONObject W0 = null;
    protected int X0 = 1;
    private View.OnClickListener a1 = new f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* renamed from: d.e.d.h1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0235a implements d.c<JSONObject> {
        C0235a() {
        }

        public void a(JSONObject jSONObject) {
            int i2;
            a.this.X0++;
            try {
                i2 = jSONObject.getInt("RetCode");
            } catch (JSONException e2) {
                e2.printStackTrace();
                i2 = 0;
            }
            if (i2 != 304 || a.this.W0 == null) {
                a.this.d(jSONObject);
            } else {
                a aVar = a.this;
                aVar.d(aVar.W0);
            }
            a.this.W0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class b implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8614a;

        b(com.duoduo.util.w0.f fVar) {
            this.f8614a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(a.b1, "榜单获取失败：" + this.f8614a.g());
            a aVar = a.this;
            aVar.B0 = false;
            aVar.U0.setVisibility(8);
            a.this.T0.setVisibility(0);
            a.this.T0.setText(R.string.util_loading_fail);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8616a;

        c(com.duoduo.util.w0.f fVar) {
            this.f8616a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(a.b1, "缓存榜单获取成功：" + this.f8616a.g());
            a.this.W0 = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.c<JSONObject> {
        d() {
        }

        public void a(JSONObject jSONObject) {
            int i2;
            a.this.X0++;
            try {
                i2 = jSONObject.getInt("RetCode");
            } catch (JSONException e2) {
                e2.printStackTrace();
                i2 = 0;
            }
            if (i2 != 304 || a.this.W0 == null) {
                a.this.d(jSONObject);
            } else {
                a aVar = a.this;
                aVar.d(aVar.W0);
            }
            a.this.W0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class e implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8619a;

        e(com.duoduo.util.w0.f fVar) {
            this.f8619a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(a.b1, "榜单获取失败：" + this.f8619a.g());
            a aVar = a.this;
            aVar.B0 = false;
            aVar.U0.setVisibility(8);
            a.this.T0.setVisibility(0);
            a.this.T0.setText(R.string.util_loading_fail);
        }
    }

    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.footer_more_btn) {
                a.this.L0();
            }
        }
    }

    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    class g implements AbsListView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        private int f8622a;

        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
            this.f8622a = i2 + i3;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.duoduo.dj.App] */
        /* JADX WARN: Type inference failed for: r1v9, types: [android.content.Context, com.duoduo.dj.App] */
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i2) {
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
            if (i2 == 0 && this.f8622a >= ((ListAdapter) a.this.S0.getAdapter()).getCount()) {
                a.this.L0();
            }
        }
    }

    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    class h implements SwipeRefreshLayout.j {
        h() {
        }

        public void a() {
            a.this.H0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class i implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8625a;

        i(com.duoduo.util.w0.f fVar) {
            this.f8625a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(a.b1, "缓存榜单获取成功：" + this.f8625a.g());
            a aVar = a.this;
            aVar.X0 = aVar.X0 + 1;
            aVar.d(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class j implements d.c<JSONObject> {
        j() {
        }

        public void a(JSONObject jSONObject) {
            a aVar = a.this;
            aVar.X0++;
            aVar.d(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class k implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8628a;

        k(com.duoduo.util.w0.f fVar) {
            this.f8628a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(a.b1, "榜单获取失败：" + this.f8628a.g());
            a aVar = a.this;
            aVar.B0 = false;
            aVar.U0.setVisibility(8);
            a.this.T0.setVisibility(0);
            a.this.T0.setText(R.string.util_loading_fail);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class l implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8630a;

        l(com.duoduo.util.w0.f fVar) {
            this.f8630a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(a.b1, "缓存榜单获取成功：" + this.f8630a.g());
            a aVar = a.this;
            aVar.X0 = aVar.X0 + 1;
            aVar.d(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class m implements d.c<JSONObject> {
        m() {
        }

        public void a(JSONObject jSONObject) {
            a aVar = a.this;
            aVar.X0++;
            aVar.d(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class n implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8633a;

        n(com.duoduo.util.w0.f fVar) {
            this.f8633a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(a.b1, "榜单获取失败：" + this.f8633a.g());
            a aVar = a.this;
            aVar.B0 = false;
            aVar.U0.setVisibility(8);
            a.this.T0.setVisibility(0);
            a.this.T0.setText(R.string.util_loading_fail);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppendableFragment.java */
    /* loaded from: classes.dex */
    public class o implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8635a;

        o(com.duoduo.util.w0.f fVar) {
            this.f8635a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(a.b1, "缓存榜单获取成功：" + this.f8635a.g());
            a.this.W0 = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0() {
        if (!this.B0 && !this.V0) {
            this.B0 = true;
            this.U0.setVisibility(0);
            this.T0.setVisibility(0);
            this.T0.setText(R.string.util_loading);
            com.duoduo.util.w0.f j2 = j(this.X0);
            if (j2 == null) {
                this.U0.setVisibility(8);
                this.T0.setVisibility(8);
            } else if (this.M0) {
                a(j2);
            } else {
                b(j2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void H0() {
        this.X0 = 0;
        super.H0();
        this.V0 = false;
        this.X0 = 1;
    }

    protected void I0() {
        this.V0 = false;
        this.X0 = 1;
        L0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void J0() {
        this.V0 = true;
        this.U0.setVisibility(8);
        this.T0.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void K0() {
        this.U0.setVisibility(4);
        this.T0.setVisibility(4);
    }

    protected void c(JSONObject jSONObject) {
    }

    protected abstract void e(View view);

    /* JADX INFO: Access modifiers changed from: protected */
    public com.duoduo.util.w0.f j(int i2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void d(View view) {
        this.S0 = (AbsListView) this.v0;
        if (!this.V0) {
            View inflate = b().getLayoutInflater().inflate(R.layout.footer_of_listview, (ViewGroup) null);
            this.T0 = (Button) inflate.findViewById(R.id.footer_more_btn);
            this.U0 = (ProgressBar) inflate.findViewById(R.id.footer_more_loading);
            this.T0.setOnClickListener(this.a1);
            e(inflate);
        }
        this.S0.setOnScrollListener(new g());
        this.Z0 = view.findViewById(R.id.swipe_refresh_layout);
        SwipeRefreshLayout swipeRefreshLayout = this.Z0;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(this.Y0);
            this.Z0.setOnRefreshListener(new h());
        }
    }

    private void b(com.duoduo.util.w0.f fVar) {
        if (this.L0) {
            com.duoduo.util.w0.k.b().a(fVar, new o(fVar), new C0235a(), new b(fVar));
        } else {
            com.duoduo.util.w0.k.c().a(fVar, new c(fVar), new d(), new e(fVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void a(int i2, JSONObject jSONObject) {
        SwipeRefreshLayout swipeRefreshLayout = this.Z0;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        super.a(i2, jSONObject);
    }

    private void a(com.duoduo.util.w0.f fVar) {
        if (this.L0) {
            com.duoduo.util.w0.k.b().a(fVar, (d.a<JSONObject>) new i(fVar), true, true, (d.c<JSONObject>) new j(), (d.b) new k(fVar));
        } else {
            com.duoduo.util.w0.k.c().a(fVar, (d.a<JSONObject>) new l(fVar), true, true, (d.c<JSONObject>) new m(), (d.b) new n(fVar));
        }
    }

    @Override // d.e.d.h1.m
    protected void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            J0();
        } else if (jSONObject.optInt("HasMore") != 1) {
            J0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(JSONObject jSONObject) {
        this.U0.setVisibility(8);
        this.T0.setVisibility(8);
        this.B0 = false;
        if (jSONObject != null) {
            c(jSONObject);
            a(jSONObject);
        }
    }
}
