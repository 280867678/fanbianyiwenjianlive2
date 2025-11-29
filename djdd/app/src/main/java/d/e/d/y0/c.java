package d.e.d.y0;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import com.duoduo.data.model.e;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.b0;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.f;
import com.duoduo.util.w0.l;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.m;
import d.e.d.h1.n;
import d.e.d.o;
import g.s;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ChatFragment.java */
/* loaded from: classes.dex */
public class c extends n implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String h1 = "ChatFragment";
    protected d.e.d.y0.b c1;
    private com.duoduo.data.model.n d1;
    private v e1;
    private int f1;
    private EditText g1;

    /* compiled from: ChatFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemLongClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            return false;
        }
    }

    public c() {
        this.f0 = k0.b((int) R.string.mine_chat_name);
        this.L0 = true;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Chat) {
            return d.e.b.c.a(d.e.b.g.q.k().c(), this.f1, this.H0);
        }
        if (cVar == q.c.User) {
            return d.e.b.c.h(qVar.f3681e, 0);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        this.F0.setVisibility(8);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        o.b(b());
    }

    @Override // d.e.d.h1.m
    protected void G0() {
    }

    public final void a0() {
        c.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<e> list;
        com.duoduo.util.v0.a.a(h1, "onLoadFinished, from " + i2);
        if (!m.b(jSONObject)) {
            com.duoduo.data.model.n b2 = com.duoduo.data.model.n.b(jSONObject);
            if (b2 == null || (list = b2.f3666k) == null) {
                J0();
                return;
            }
            this.z0 = true;
            this.c1.c(list);
            this.S0.setSelection(this.c1.getCount());
            J0();
            com.duoduo.util.v0.a.a(h1, "onRefreshFinished, from " + i2);
        }
    }

    public final void c(Bundle bundle) {
        c.super.c(bundle);
        this.H0 = (q) g().getSerializable("request");
        HashMap hashMap = new HashMap();
        hashMap.put(Integer.valueOf(this.e1.f3717a), this.e1.b());
        hashMap.put(Integer.valueOf(d.e.b.g.q.k().c()), d.e.b.g.q.k().f8059c.b());
        this.c1 = new d.e.d.y0.b(b(), hashMap);
        this.c1.a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setOnItemClickListener(this);
        this.S0.setOnItemLongClickListener(new a());
        L0().setAdapter((ListAdapter) this.c1);
        this.g1 = (EditText) view.findViewById(R.id.et_chat_content);
        view.findViewById(R.id.tv_send_chat).setOnClickListener(this);
        L0().addFooterView(LayoutInflater.from(i()).inflate(R.layout.list_item_bottom, (ViewGroup) null));
        RootActivity.a(view);
    }

    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        return A0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.list_song_select) {
            if (id == R.id.tv_send_chat) {
                String trim = this.g1.getText().toString().trim();
                if (!k0.e(trim)) {
                    d(trim);
                }
            }
        } else if (view.getTag() != null) {
            this.c1.getItem(((Integer) view.getTag()).intValue());
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (i2 >= 0 && i2 < this.c1.getCount()) {
            this.c1.getItem(i2);
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_chat_list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatFragment.java */
    /* loaded from: classes.dex */
    public class b implements com.duoduo.util.w0.o {
        b() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a(c.h1, iOException.getMessage());
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!k0.e(e2)) {
                JSONObject jSONObject = null;
                try {
                    jSONObject = new JSONObject(e2);
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    c.this.b(1, jSONObject);
                    n0.a(k0.b((int) R.string.mine_send_suc));
                    c.this.g1.setText("");
                } else if (i3 == 0) {
                    n0.a(k0.b((int) R.string.mine_send_suc) + a2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.mine_send_suc);
                }
            } else {
                n0.d("未知错误：" + str);
            }
        }
    }

    public static c a(q qVar, v vVar) {
        c cVar = new c();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        cVar.I0 = true;
        cVar.m(bundle);
        cVar.e1 = vVar;
        if (vVar != null) {
            cVar.f1 = vVar.f3717a;
            cVar.f0 = vVar.f3720d;
        }
        return cVar;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        b(1, jSONObject);
    }

    private void d(String str) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", 0);
            jSONObject.put("Type", 1);
            v vVar = d.e.b.g.q.k().f8059c;
            v vVar2 = this.e1;
            if (this.e1.f3717a < d.e.b.g.q.k().c()) {
                vVar = this.e1;
                vVar2 = d.e.b.g.q.k().f8059c;
            }
            jSONObject.put("FUid", vVar.f3717a);
            jSONObject.put("FUser", vVar.f3720d);
            jSONObject.put("FUserIcon", vVar.f3723g);
            jSONObject.put("TUid", vVar2.f3717a);
            jSONObject.put("TUser", vVar2.f3720d);
            jSONObject.put("TUserIcon", vVar2.f3723g);
            jSONObject.put("Msg", str);
            jSONObject.put("Time", "");
            long a2 = f0.a("CleanMsg" + d.e.b.g.q.k().c() + this.e1.f3717a, 0L);
            if (a2 > 0) {
                jSONObject.put("Timestamp", a2);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("Uid", d.e.b.g.q.k().c());
            jSONObject2.put("Msg", str);
            jSONObject2.put("Time", "");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("List", jSONArray);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (b0.a("PostChat", 2000L).booleanValue()) {
            String jSONObject3 = jSONObject.toString();
            aVar.a("act", "send");
            aVar.a("data", com.duoduo.util.s0.c.h(jSONObject3));
            com.duoduo.util.q.a(d.e.b.c.q(), aVar, new b());
            return;
        }
        n0.a(g.TIP_TOO_MANY_COMMENT);
    }
}
