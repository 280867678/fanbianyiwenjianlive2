package d.e.d.h1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.util.w0.d;
import com.shoujiduoduo.dj.R;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LoadableFragment.java */
/* loaded from: classes.dex */
public class m extends d.e.d.h1.c {
    private static final String R0 = "LoadableFragment";
    protected TextView A0;
    private TextView D0;
    protected ImageView E0;
    protected ImageView F0;
    protected TextView G0;
    protected q H0;
    protected boolean M0;
    protected View O0;
    protected View v0;
    protected View w0;
    protected View x0;
    protected View y0;
    protected boolean z0 = false;
    protected boolean B0 = false;
    protected boolean C0 = false;
    protected boolean I0 = false;
    protected Boolean J0 = true;
    protected Boolean K0 = true;
    protected boolean L0 = false;
    private JSONObject N0 = null;
    private View.OnClickListener P0 = new f();
    private View.OnClickListener Q0 = new e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class a implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8674a;

        a(com.duoduo.util.w0.f fVar) {
            this.f8674a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(m.R0, "榜单获取失败：" + this.f8674a.g());
            m.this.I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class b implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8676a;

        b(com.duoduo.util.w0.f fVar) {
            this.f8676a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.b(m.R0, "缓存榜单获取成功：" + this.f8676a.g());
            m.this.a(0, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8678a;

        c(com.duoduo.util.w0.f fVar) {
            this.f8678a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.b(m.R0, "网络榜单获取成功：" + this.f8678a.g() + "---RetCode=" + jSONObject.optInt("RetCode"));
            m.this.a(1, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8680a;

        d(com.duoduo.util.w0.f fVar) {
            this.f8680a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(m.R0, "榜单获取失败：" + this.f8680a.g());
            m.this.I0();
        }
    }

    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.btn_reload) {
                m.this.H0();
            }
        }
    }

    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.iv_left_btn) {
                m.this.F0();
            } else if (id == R.id.iv_right_btn || id == R.id.tv_right_btn) {
                m.this.G0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class g implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8684a;

        g(com.duoduo.util.w0.f fVar) {
            this.f8684a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(m.R0, "缓存榜单获取成功：" + this.f8684a.g());
            m.this.N0 = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class h implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8686a;

        h(com.duoduo.util.w0.f fVar) {
            this.f8686a = fVar;
        }

        public void a(JSONObject jSONObject) {
            int i2;
            com.duoduo.util.v0.a.c(m.R0, "网络榜单获取成功：" + this.f8686a.g());
            try {
                i2 = jSONObject.getInt("RetCode");
            } catch (JSONException e2) {
                e2.printStackTrace();
                i2 = 0;
            }
            if (i2 != 304 || m.this.N0 == null) {
                m.this.a(1, jSONObject);
            } else {
                m mVar = m.this;
                mVar.a(0, mVar.N0);
            }
            m.this.N0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class i implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8688a;

        i(com.duoduo.util.w0.f fVar) {
            this.f8688a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(m.R0, "榜单获取失败：" + this.f8688a.g());
            m.this.I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class j implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8690a;

        j(com.duoduo.util.w0.f fVar) {
            this.f8690a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.b(m.R0, "缓存榜单获取成功：" + this.f8690a.g());
            m.this.N0 = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class k implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8692a;

        k(com.duoduo.util.w0.f fVar) {
            this.f8692a = fVar;
        }

        public void a(JSONObject jSONObject) {
            int i2;
            com.duoduo.util.v0.a.b(m.R0, "网络榜单获取成功：" + this.f8692a.g() + "---RetCode=" + jSONObject.optInt("RetCode"));
            try {
                i2 = jSONObject.getInt("RetCode");
            } catch (JSONException e2) {
                e2.printStackTrace();
                i2 = 0;
            }
            if (i2 != 304 || m.this.N0 == null) {
                m.this.a(1, jSONObject);
            } else {
                m mVar = m.this;
                mVar.a(0, mVar.N0);
            }
            m.this.N0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class l implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8694a;

        l(com.duoduo.util.w0.f fVar) {
            this.f8694a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(m.R0, "榜单获取失败：" + this.f8694a.g());
            m.this.I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* renamed from: d.e.d.h1.m$m  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0239m implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8696a;

        C0239m(com.duoduo.util.w0.f fVar) {
            this.f8696a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(m.R0, "缓存榜单获取成功：" + this.f8696a.g());
            m.this.a(0, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadableFragment.java */
    /* loaded from: classes.dex */
    public class n implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8698a;

        n(com.duoduo.util.w0.f fVar) {
            this.f8698a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(m.R0, "网络榜单获取成功：" + this.f8698a.g());
            m.this.a(1, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0() {
        if (this.O0 == null) {
            this.B0 = false;
        } else if (!this.z0) {
            this.w0.setVisibility(8);
            if (this.K0.booleanValue()) {
                h(0);
                View view = this.v0;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                h(8);
                View view2 = this.v0;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
            this.B0 = false;
            i(8);
        }
    }

    private void e(View view) {
        this.D0 = (TextView) view.findViewById(R.id.tv_fragment_title);
        this.D0.setText(this.f0);
        this.E0 = (ImageView) view.findViewById(R.id.iv_left_btn);
        this.E0.setOnClickListener(this.P0);
        C0();
        this.F0 = (ImageView) view.findViewById(R.id.iv_right_btn);
        this.F0.setOnClickListener(this.P0);
        this.G0 = (TextView) view.findViewById(R.id.tv_right_btn);
        TextView textView = this.G0;
        if (textView != null) {
            textView.setOnClickListener(this.P0);
        }
        D0();
        s.a(view);
    }

    private void n(boolean z) {
        if (z || (!this.B0 && !this.C0 && this.w0 != null)) {
            this.B0 = true;
            if (this.J0.booleanValue()) {
                this.w0.setVisibility(0);
            } else {
                this.w0.setVisibility(8);
            }
            com.duoduo.util.w0.f A0 = A0();
            if (A0 == null) {
                this.w0.setVisibility(8);
            } else if (this.M0) {
                a(A0);
            } else {
                b(A0);
            }
        }
    }

    protected com.duoduo.util.w0.f A0() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void B0() {
        if (this.h0 && !this.z0) {
            if (!E0() || this.i0) {
                n(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void C0() {
    }

    protected void D0() {
    }

    protected boolean E0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void F0() {
    }

    protected void G0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void H0() {
        this.C0 = false;
        h(8);
        i(8);
        n(true);
    }

    protected void a(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(int i2, JSONObject jSONObject) {
    }

    protected void c(String str) {
        this.D0.setText(str);
    }

    public void c0() {
        m.super.c0();
        this.O0 = null;
        this.v0 = null;
        this.w0 = null;
        this.x0 = null;
        this.y0 = null;
        this.A0 = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d(View view) {
    }

    @Override // d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
        n(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(int i2) {
        View view = this.O0;
        if (view != null) {
            if (this.x0 == null) {
                ViewStub viewStub = (ViewStub) view.findViewById(R.id.stub_state_loading_error);
                if (viewStub.getParent() != null) {
                    viewStub.inflate();
                }
                this.x0 = this.O0.findViewById(R.id.state_loading_error);
                ((Button) this.O0.findViewById(R.id.btn_reload)).setOnClickListener(this.Q0);
            }
            this.x0.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(int i2) {
        View view = this.O0;
        if (view != null) {
            if (this.y0 == null) {
                ViewStub viewStub = (ViewStub) view.findViewById(R.id.stub_state_no_content);
                if (viewStub.getParent() != null) {
                    viewStub.inflate();
                }
                this.y0 = this.O0.findViewById(R.id.state_no_content);
                this.A0 = (TextView) this.O0.findViewById(R.id.tv_tips_nocontent);
            }
            this.y0.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.c
    public void m(boolean z) {
        B0();
    }

    protected int z0() {
        return 0;
    }

    private void b(com.duoduo.util.w0.f fVar) {
        if (this.L0) {
            com.duoduo.util.w0.k.b().a(fVar, (d.a<JSONObject>) new g(fVar), false, true, (d.c<JSONObject>) new h(fVar), (d.b) new i(fVar));
        } else {
            com.duoduo.util.w0.k.c().a(fVar, (d.a<JSONObject>) new j(fVar), false, true, (d.c<JSONObject>) new k(fVar), (d.b) new l(fVar));
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(z0(), viewGroup, false);
        this.O0 = inflate;
        this.w0 = inflate.findViewById(R.id.state_loading);
        this.v0 = inflate.findViewById(R.id.data_view);
        if (this.B0) {
            this.w0.setVisibility(0);
            this.v0.setVisibility(8);
        } else if (this.z0) {
            this.w0.setVisibility(8);
            this.v0.setVisibility(0);
        }
        if (this.I0) {
            e(inflate);
        } else {
            View findViewById = inflate.findViewById(R.id.header);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
        }
        d(inflate);
        this.h0 = true;
        B0();
        return inflate;
    }

    public static boolean b(JSONObject jSONObject) {
        int i2;
        try {
            i2 = jSONObject.getInt("RetCode");
        } catch (JSONException e2) {
            e2.printStackTrace();
            i2 = 0;
        }
        return i2 == 304;
    }

    private void a(com.duoduo.util.w0.f fVar) {
        if (this.L0) {
            com.duoduo.util.w0.k.b().a(fVar, (d.a<JSONObject>) new C0239m(fVar), true, true, (d.c<JSONObject>) new n(fVar), (d.b) new a(fVar));
        } else {
            com.duoduo.util.w0.k.c().a(fVar, (d.a<JSONObject>) new b(fVar), true, true, (d.c<JSONObject>) new c(fVar), (d.b) new d(fVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i2, JSONObject jSONObject) {
        if (this.O0 == null) {
            this.B0 = false;
            return;
        }
        if (jSONObject != null) {
            this.w0.setVisibility(8);
            this.v0.setVisibility(0);
            View view = this.x0;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.y0;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (!b(jSONObject)) {
                b(i2, jSONObject);
                a(jSONObject);
            }
            this.C0 = true;
        } else {
            this.w0.setVisibility(8);
            h(0);
            View view3 = this.y0;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        this.B0 = false;
    }
}
