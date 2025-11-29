package d.e.d.h1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ProgressBar;
import com.duoduo.ui.widgets.h;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.shoujiduoduo.dj.R;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PullableFragment.java */
/* loaded from: classes.dex */
public abstract class q extends m {
    private static final String Z0 = "PullableFragment";
    protected static final int a1 = 0;
    protected static final int b1 = 1;
    protected h S0;
    private Button T0;
    private ProgressBar U0;
    protected boolean V0 = false;
    private JSONObject W0 = null;
    protected int X0 = 1;
    private View.OnClickListener Y0 = new f();

    /* compiled from: PullableFragment.java */
    /* loaded from: classes.dex */
    class a implements h.a {
        a() {
        }

        @Override // com.duoduo.ui.widgets.h.a
        public void a() {
            q.this.j(0);
        }
    }

    /* compiled from: PullableFragment.java */
    /* loaded from: classes.dex */
    class b implements AbsListView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        private int f8710a;

        b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
            this.f8710a = i2 + i3;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i2) {
            if (i2 == 0 && this.f8710a >= q.this.S0.getViewAdapter().getCount() - 8) {
                q.this.j(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PullableFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8712a;

        c(com.duoduo.util.w0.f fVar) {
            this.f8712a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(q.Z0, "缓存榜单获取成功：" + this.f8712a.g());
            q.this.W0 = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PullableFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8714a;

        d(int i2) {
            this.f8714a = i2;
        }

        public void a(JSONObject jSONObject) {
            int i2;
            q.this.X0++;
            try {
                i2 = jSONObject.getInt("RetCode");
            } catch (JSONException e2) {
                e2.printStackTrace();
                i2 = 0;
            }
            if (i2 != 304 || q.this.W0 == null) {
                q.this.b(jSONObject, this.f8714a);
                return;
            }
            q qVar = q.this;
            qVar.b(qVar.W0, this.f8714a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PullableFragment.java */
    /* loaded from: classes.dex */
    public class e implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8716a;

        e(com.duoduo.util.w0.f fVar) {
            this.f8716a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(q.Z0, "榜单获取失败：" + this.f8716a.g());
            q qVar = q.this;
            qVar.B0 = false;
            qVar.S0.a(false);
            q.this.U0.setVisibility(8);
            q.this.T0.setVisibility(0);
            q.this.T0.setText(R.string.util_loading_fail);
        }
    }

    /* compiled from: PullableFragment.java */
    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.footer_more_btn) {
                q.this.j(1);
            }
        }
    }

    protected void I0() {
        this.V0 = true;
        this.S0.a(true);
        this.U0.setVisibility(8);
        this.T0.setVisibility(8);
    }

    protected void J0() {
        this.U0.setVisibility(4);
        this.T0.setVisibility(4);
    }

    protected void a(JSONObject jSONObject, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void d(View view) {
        this.S0 = (h) this.v0;
        if (!this.V0) {
            View inflate = b().getLayoutInflater().inflate(R.layout.footer_of_listview, (ViewGroup) null);
            this.T0 = (Button) inflate.findViewById(R.id.footer_more_btn);
            this.U0 = (ProgressBar) inflate.findViewById(R.id.footer_more_loading);
            this.T0.setOnClickListener(this.Y0);
            e(inflate);
        }
        this.S0.setOnRefreshListener(new a());
        this.S0.setOnExtScrollListener(new b());
    }

    protected abstract void e(View view);

    protected void j(int i2) {
        if (this.B0 || this.V0) {
            this.S0.a(false);
            return;
        }
        this.B0 = true;
        this.U0.setVisibility(0);
        this.T0.setVisibility(0);
        this.T0.setText(R.string.util_loading);
        com.duoduo.util.w0.f k2 = k(this.X0);
        if (k2 != null) {
            k.c().a(k2, (d.a<JSONObject>) new c(k2), false, true, (d.c<JSONObject>) new d(i2), (d.b) new e(k2));
        }
    }

    protected com.duoduo.util.w0.f k(int i2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject, int i2) {
        this.S0.a(true);
        this.B0 = false;
        if (jSONObject != null) {
            a(jSONObject, i2);
        } else {
            this.T0.setVisibility(0);
        }
    }
}
