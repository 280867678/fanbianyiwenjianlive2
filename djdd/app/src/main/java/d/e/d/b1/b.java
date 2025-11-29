package d.e.d.b1;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.d.h1.l;
import d.e.d.h1.m;
import d.e.d.o;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: SearchFragment.java */
/* loaded from: classes.dex */
public class b extends m implements AdapterView.OnItemClickListener {
    private static final String a1 = k0.b((int) R.string.hot_search);
    private EditText S0;
    private TextView T0;
    private ImageView U0;
    private ListView V0;
    private d.e.d.b1.a W0;
    private String X0 = "";
    private View.OnClickListener Y0 = new View$OnClickListenerC0214b();
    private TextView.OnEditorActionListener Z0 = new c();

    /* compiled from: SearchFragment.java */
    /* loaded from: classes.dex */
    class a extends c.d {
        a() {
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            b bVar = b.this;
            bVar.a(bVar.X0, q.c.HotSearch);
        }
    }

    /* compiled from: SearchFragment.java */
    /* renamed from: d.e.d.b1.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0214b implements View.OnClickListener {
        View$OnClickListenerC0214b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.iv_back /* 2131296694 */:
                    o.b(b.this.b());
                    return;
                case R.id.iv_right_btn /* 2131296731 */:
                    b.this.a(q.c.UserSearch);
                    o0.d("Search", "点击搜索");
                    return;
                case R.id.list_item_layout_a /* 2131296848 */:
                case R.id.list_item_layout_b /* 2131296849 */:
                    b.this.a((String) view.getTag(), q.c.HotSearch);
                    o0.d("Search", o0.ACTION_SEARCH_HOT);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: SearchFragment.java */
    /* loaded from: classes.dex */
    class c implements TextView.OnEditorActionListener {
        c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            if (i2 != 3) {
                return false;
            }
            b.this.a(q.c.UserSearch);
            o0.d("Search", "点击搜索");
            return false;
        }
    }

    private void e(View view) {
        this.V0 = (ListView) this.v0;
        this.V0.setAdapter((ListAdapter) this.W0);
        this.V0.setOnItemClickListener(this);
    }

    private void f(View view) {
        this.T0 = (TextView) view.findViewById(R.id.tv_fragment_title);
        this.T0.setText(a1);
        this.S0 = (EditText) view.findViewById(R.id.ev_search_query);
        this.S0.requestFocus();
        this.S0.setOnEditorActionListener(this.Z0);
        this.U0 = (ImageView) view.findViewById(R.id.iv_right_btn);
        this.U0.setOnClickListener(this.Y0);
        view.findViewById(R.id.iv_back).setOnClickListener(this.Y0);
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return d.e.b.c.n();
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        ArrayList<String> a2 = l.a(jSONObject);
        if (a2 != null) {
            this.z0 = true;
            this.W0.c(a2);
        }
    }

    public void c(Bundle bundle) {
        b.super.c(bundle);
        this.W0 = new d.e.d.b1.a(b());
        this.W0.b(this.Y0);
    }

    public void d(String str) {
        this.X0 = str;
    }

    public void f0() {
        b.super.f0();
    }

    public void g0() {
        b.super.g0();
    }

    public void h0() {
        b.super.h0();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (NetworkStateUtil.l()) {
            String item = this.W0.getItem(i2);
            a(item, q.c.HotSearch);
            this.S0.setText(item);
            this.S0.setSelection(item.length());
        } else {
            n0.a(k0.b((int) R.string.ple_check_net));
        }
        o0.d("Search", o0.ACTION_SEARCH_HOT);
    }

    @Override // d.e.d.h1.c
    public void x0() {
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_search;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void d(View view) {
        f(view);
        e(view);
        RootActivity.a(view);
        if (!k0.e(this.X0)) {
            d.e.a.a.c.b().a(500, new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, q.c cVar) {
        InputMethodManager inputMethodManager;
        if (str.length() > 20) {
            n0.a(k0.b((int) R.string.search_tips));
            return;
        }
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
            o.a(b(), this, str, cVar);
            FragmentActivity b2 = b();
            if (b2 != null && b2.getCurrentFocus() != null && (inputMethodManager = (InputMethodManager) b2.getSystemService("input_method")) != null) {
                inputMethodManager.hideSoftInputFromWindow(b2.getCurrentFocus().getWindowToken(), 2);
                return;
            }
            return;
        }
        v vVar = new v();
        vVar.f3717a = i2;
        o.b(b(), vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q.c cVar) {
        if (NetworkStateUtil.l()) {
            String obj = this.S0.getText().toString();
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
