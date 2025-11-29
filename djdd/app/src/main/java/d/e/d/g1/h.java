package d.e.d.g1;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.n;
import d.e.d.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: SelNetSongFragment.java */
/* loaded from: classes.dex */
public class h extends n implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String j1 = "SongListFragment";
    private EditText c1;
    private ImageView d1;
    private String e1;
    protected i f1;
    private List<r> g1;
    private View.OnClickListener h1 = new b();
    private TextView.OnEditorActionListener i1 = new c();

    /* compiled from: SelNetSongFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemLongClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            return false;
        }
    }

    /* compiled from: SelNetSongFragment.java */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.iv_right_btn /* 2131296731 */:
                    h.this.a(q.c.UserSearch);
                    return;
                case R.id.list_item_hotword_a /* 2131296844 */:
                case R.id.list_item_hotword_b /* 2131296845 */:
                    h.this.a((String) view.getTag(), q.c.HotSearch);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: SelNetSongFragment.java */
    /* loaded from: classes.dex */
    class c implements TextView.OnEditorActionListener {
        c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            if (i2 != 3) {
                return false;
            }
            h.this.a(q.c.UserSearch);
            return false;
        }
    }

    private f M0() {
        return null;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return M0();
    }

    public final void a0() {
        h.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        com.duoduo.util.v0.a.a(j1, "onLoadFinished, from " + i2);
        this.g1 = r.b(jSONObject);
        List<r> list = this.g1;
        if (list != null) {
            this.z0 = true;
            this.f1.c(list);
            com.duoduo.util.v0.a.a(j1, "onRefreshFinished, from " + i2);
            return;
        }
        J0();
    }

    public final void c(Bundle bundle) {
        h.super.c(bundle);
        this.H0 = (q) g().getSerializable("request");
        this.f1 = new i(b());
        this.f1.a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setOnItemClickListener(this);
        this.S0.setOnItemLongClickListener(new a());
        L0().setAdapter((ListAdapter) this.f1);
        this.c1 = (EditText) view.findViewById(R.id.ev_search_query);
        this.c1.requestFocus();
        this.c1.setOnEditorActionListener(this.i1);
        this.d1 = (ImageView) view.findViewById(R.id.iv_right_btn);
        this.d1.setOnClickListener(this.h1);
    }

    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        q qVar = this.H0;
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Recommend) {
            return d.e.b.c.e(qVar, i2);
        }
        if (cVar == q.c.Category) {
            return d.e.b.c.h(qVar, i2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void m(boolean z) {
        if (z && this.h0) {
            this.f1.d();
        }
        super.m(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_song_select && view.getTag() != null) {
            r item = this.f1.getItem(((Integer) view.getTag()).intValue());
            d.e.b.a.CurUploadType = 1;
            r rVar = d.e.b.a.CurSelUploadSong;
            if (!(rVar == null || item.f3687a == rVar.f3687a)) {
                d.e.b.a.CurSongName = "";
            }
            d.e.b.a.CurSelUploadSong = item;
            o.s(b());
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        r item;
        if (i2 >= 0 && i2 < this.f1.getCount() && (item = this.f1.getItem(i2)) != null) {
            FragmentActivity b2 = b();
            d.e.d.u0.c.a((Activity) b2, this.H0.c(), this.f1.b(), i2, this.f0, "" + this.H0.f3678b, "" + this.H0.f3679c);
            this.f1.d();
            d.e.b.a.CurUploadType = 1;
            d.e.b.a.CurSelUploadSong = item;
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_ugc_sel_netsong;
    }

    public static h a(q qVar) {
        h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        hVar.m(bundle);
        return hVar;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<r> b2 = r.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.f1.a(b2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + b2.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q.c cVar) {
        if (NetworkStateUtil.l()) {
            String obj = this.c1.getText().toString();
            if (k0.e(obj) || k0.e(obj.trim())) {
                n0.a(k0.b((int) R.string.input_search_key));
            } else {
                a(obj, cVar);
            }
        } else {
            n0.a(k0.b((int) R.string.ple_check_net));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, q.c cVar) {
        if (str.length() > 10) {
            n0.a(k0.b((int) R.string.search_tips));
            return;
        }
        if (cVar == q.c.UserSearch) {
            o0.d(o0.EVENT_ACTION, o0.ACTION_SEARCH_INPUT);
        } else {
            o0.d(o0.EVENT_ACTION, o0.ACTION_SEARCH_HOT);
        }
        this.e1 = str;
        this.z0 = false;
        this.C0 = false;
        B0();
        ((InputMethodManager) b().getSystemService("input_method")).hideSoftInputFromWindow(b().getCurrentFocus().getWindowToken(), 2);
    }
}
