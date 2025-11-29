package d.e.d.b1;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.duoduo.data.model.m;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.b0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.u;
import d.e.d.m0;
import d.e.d.o;
import d.e.d.z0.f;
import java.util.List;
import org.json.JSONObject;

/* compiled from: SearchResultFragment.java */
/* loaded from: classes.dex */
public class c extends m0 {
    private GridView h1;
    private TextView i1;
    private TextView j1;
    private f k1;
    private List<m> l1;
    private EditText m1;
    private ImageView n1;
    private View o1;
    private View p1;
    private TextView.OnEditorActionListener q1 = new d();

    /* compiled from: SearchResultFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.k1.c(c.this.l1);
            c.this.j1.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchResultFragment.java */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o.b(c.this.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchResultFragment.java */
    /* renamed from: d.e.d.b1.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0215c implements View.OnClickListener {
        View$OnClickListenerC0215c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.a(q.c.UserSearch);
        }
    }

    /* compiled from: SearchResultFragment.java */
    /* loaded from: classes.dex */
    class d implements TextView.OnEditorActionListener {
        d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            if (i2 != 3) {
                return false;
            }
            c.this.a(q.c.UserSearch);
            return false;
        }
    }

    private void f(View view) {
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.stub_search_title);
        if (viewStub.getParent() != null) {
            viewStub.inflate();
        }
        viewStub.setVisibility(0);
        View findViewById = view.findViewById(R.id.iv_back);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new b());
        this.m1 = (EditText) view.findViewById(R.id.ev_search_query);
        this.m1.setText(this.H0.f3682f);
        this.m1.requestFocus();
        this.m1.setOnEditorActionListener(this.q1);
        this.n1 = (ImageView) view.findViewById(R.id.iv_right_btn);
        this.n1.setOnClickListener(new View$OnClickListenerC0215c());
    }

    @Override // d.e.d.m0, d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        q qVar = this.H0;
        return d.e.b.c.c(qVar.f3682f, qVar.f3679c.name(), d.e.b.g.q.k().c(), 0);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.m0, d.e.d.h1.a, d.e.d.h1.m
    @SuppressLint({"InflateParams"})
    public void d(View view) {
        super.d(view);
        RootActivity.a(view);
        this.k1 = new f(b());
        f(view);
        View inflate = LayoutInflater.from(b()).inflate(R.layout.sub_fragment_mv_header, (ViewGroup) null);
        this.i1 = (TextView) inflate.findViewById(R.id.tv_search_mv_title);
        this.j1 = (TextView) inflate.findViewById(R.id.tv_search_mv_expand);
        this.j1.setOnClickListener(new a());
        this.o1 = inflate.findViewById(R.id.tv_search_result_tips);
        this.p1 = inflate.findViewById(R.id.tv_search_no_result_tips);
        view.findViewById(R.id.layout_controller).setVisibility(0);
        u.a(h(), (int) R.id.layout_controller, (u.b) null);
        this.h1 = (GridView) inflate.findViewById(R.id.gv_search_videos);
        this.h1.setAdapter((ListAdapter) this.k1);
        try {
            L0().addHeaderView(inflate);
        } catch (Exception unused) {
        }
    }

    public void f0() {
        c.super.f0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.m0, d.e.d.h1.a
    public com.duoduo.util.w0.f j(int i2) {
        q qVar = this.H0;
        return d.e.b.c.c(qVar.f3682f, qVar.f3679c.name(), d.e.b.g.q.k().c(), i2);
    }

    @Override // d.e.d.m0, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        View currentFocus;
        super.onItemClick(adapterView, view, i2 - 1, j2);
        InputMethodManager inputMethodManager = (InputMethodManager) b().getSystemService("input_method");
        if (inputMethodManager != null && (currentFocus = b().getCurrentFocus()) != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.m0, d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        super.b(i2, jSONObject);
        d(jSONObject);
        if (jSONObject.optInt("Hit", -1) == 0) {
            this.p1.setVisibility(0);
            this.o1.setVisibility(8);
            return;
        }
        this.p1.setVisibility(8);
        this.o1.setVisibility(0);
    }

    public static c a(q qVar) {
        c cVar = new c();
        cVar.f0 = k0.b((int) R.string.search);
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        cVar.m(bundle);
        return cVar;
    }

    private void a(String str, q.c cVar) {
        InputMethodManager inputMethodManager;
        View currentFocus;
        if (str.length() > 20) {
            n0.a(k0.b((int) R.string.search_tips));
            return;
        }
        if (b0.a("SearchKey_" + str, 5000L).booleanValue()) {
            int i2 = 0;
            try {
                i2 = Integer.parseInt(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (i2 < 1000 || i2 >= 9999999) {
                if (cVar == q.c.UserSearch) {
                    o0.d(o0.EVENT_ACTION, o0.ACTION_SEARCH_INPUT);
                } else {
                    o0.d(o0.EVENT_ACTION, o0.ACTION_SEARCH_HOT);
                }
                this.H0.f3682f = str;
                H0();
                FragmentActivity b2 = b();
                if (b2 != null && (inputMethodManager = (InputMethodManager) b2.getSystemService("input_method")) != null && (currentFocus = b2.getCurrentFocus()) != null) {
                    inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
                    return;
                }
                return;
            }
            v vVar = new v();
            vVar.f3717a = i2;
            o.b(b(), vVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q.c cVar) {
        if (NetworkStateUtil.l()) {
            String obj = this.m1.getText().toString();
            if (k0.e(obj) || k0.e(obj.trim())) {
                n0.a(k0.b((int) R.string.input_search_key));
            } else {
                a(obj.trim(), cVar);
            }
        } else {
            n0.a(k0.b((int) R.string.ple_check_net));
        }
    }
}
