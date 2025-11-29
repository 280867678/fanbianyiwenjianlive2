package d.e.d.y0;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.duoduo.data.model.n;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.g;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.q;
import com.duoduo.util.w0.f;
import com.duoduo.util.w0.l;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.t;
import g.s;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: MessageListFragment.java */
/* loaded from: classes.dex */
public class e extends t implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    private ListView Z0;
    private d.e.d.h1.b a1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageListFragment.java */
    /* loaded from: classes.dex */
    public class a implements o {
        a() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!k0.e(e2)) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    n0.a("删除成功");
                } else if (i3 == 0) {
                    n0.c(k0.b((int) R.string.user_action_del_fail) + a2);
                } else {
                    q.a(a2.f5080b, (int) R.string.user_action_del_fail);
                }
            } else {
                n0.d("未知错误：" + str);
            }
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageListFragment.java */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f9272a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9273b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9274c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f9275d;

        b(Dialog dialog, int i2, int i3, int i4) {
            this.f9272a = dialog;
            this.f9273b = i2;
            this.f9274c = i3;
            this.f9275d = i4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f9272a;
            if (dialog != null) {
                dialog.dismiss();
            }
            e.this.a1.a(this.f9273b);
            if (d.e.b.g.q.k().c() == this.f9274c) {
                f0.b("CleanMsg" + d.e.b.g.q.k().c() + this.f9275d, System.currentTimeMillis());
            } else {
                f0.b("CleanMsg" + d.e.b.g.q.k().c() + this.f9274c, System.currentTimeMillis());
            }
            n0.a("清空成功");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageListFragment.java */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f9277a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9278b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9279c;

        c(Dialog dialog, int i2, int i3) {
            this.f9277a = dialog;
            this.f9278b = i2;
            this.f9279c = i3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f9277a;
            if (dialog != null) {
                dialog.dismiss();
            }
            e.this.j(this.f9278b);
            e.this.a1.a(this.f9279c);
        }
    }

    public e() {
        this.X0 = false;
        this.L0 = true;
    }

    private void I0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.W0 = (com.duoduo.data.model.q) g2.getSerializable("request");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i2) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("FUid", d.e.b.g.q.k().f8059c.f3717a);
            jSONObject.put("TUid", i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject.toString()));
        aVar.a("act", "forbid");
        q.a(d.e.b.c.q(), aVar, new a());
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        com.duoduo.data.model.q qVar = this.W0;
        if (qVar != null) {
            return d.e.b.c.b(d.e.b.g.q.k().c(), this.W0);
        }
        return d.e.b.c.b(0, qVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        if (this.W0.f3679c == q.c.Notification) {
            List<n> a2 = n.a(jSONObject);
            if (a2 != null) {
                this.z0 = true;
                ((h) this.a1).c(a2);
                return;
            }
            return;
        }
        List<n> a3 = n.a(jSONObject);
        if (a3 != null) {
            this.z0 = true;
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < a3.size(); i3++) {
                n nVar = a3.get(i3);
                long a4 = f0.a("CleanMsg" + d.e.b.g.q.k().c() + nVar.a(), 0L);
                if (a4 == 0 || d(nVar.f3658c) > a4) {
                    arrayList.add(nVar);
                }
            }
            ((d) this.a1).c(arrayList);
        }
    }

    public final void c(Bundle bundle) {
        e.super.c(bundle);
        I0();
        com.duoduo.data.model.q qVar = this.W0;
        if (qVar == null || qVar.f3679c != q.c.Notification) {
            this.a1 = new d(b());
        } else {
            this.a1 = new h(b());
        }
    }

    @Override // d.e.d.h1.t, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.Z0 = (ListView) this.v0;
        this.Z0.setAdapter((ListAdapter) this.a1);
        this.Z0.setOnItemClickListener(this);
        this.Z0.setOnItemLongClickListener(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        n nVar = (n) this.a1.getItem(i2);
        if (nVar == null) {
            return;
        }
        if (this.W0.f3679c == q.c.Chat) {
            v vVar = new v();
            int c2 = d.e.b.g.q.k().c();
            int i3 = nVar.f3660e;
            if (c2 != i3) {
                vVar.f3717a = i3;
                vVar.f3720d = nVar.f3661f;
                vVar.f3723g = nVar.f3662g;
            } else {
                vVar.f3717a = nVar.f3663h;
                vVar.f3720d = nVar.f3664i;
                vVar.f3723g = nVar.f3665j;
            }
            d.e.d.o.a(b(), vVar);
            return;
        }
        q.c cVar = q.c.MVCategory;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        n nVar = (n) this.a1.getItem(i2);
        if (nVar == null || this.W0.f3679c != q.c.Chat) {
            return false;
        }
        a(i2, nVar.f3660e, nVar.f3663h);
        return true;
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_message_list;
    }

    public static e a(com.duoduo.data.model.q qVar) {
        e eVar = new e();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        eVar.m(bundle);
        return eVar;
    }

    private long d(String str) {
        return Timestamp.valueOf(str).getTime();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void a(int i2, int i3, int i4) {
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.comment_click_choice, (ViewGroup) null, false);
        g a2 = new g.a(b()).a(inflate).a();
        inflate.findViewById(R.id.tv_action_more_2).setVisibility(8);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_0);
        textView.setVisibility(0);
        textView.setText("清空该用户消息");
        textView.setOnClickListener(new b(a2, i2, i3, i4));
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_action_more_1);
        textView2.setVisibility(0);
        textView2.setText("删除并拉黑");
        textView2.setOnClickListener(new c(a2, i3, i2));
        a2.show();
    }
}
