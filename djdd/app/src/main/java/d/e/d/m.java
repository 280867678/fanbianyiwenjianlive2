package d.e.d;

import a.b.a.g0;
import a.b.a.h0;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.data.model.d;
import com.duoduo.data.model.q;
import com.duoduo.ui.widgets.i;
import com.duoduo.util.f0;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EditItemFragment.java */
/* loaded from: classes.dex */
public class m extends d.e.d.h1.c {
    private int A0;
    private RecyclerView v0;
    private l w0;
    private c x0;
    private List<n0> y0;
    private List<Integer> z0;

    /* compiled from: EditItemFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (m.this.x0 != null) {
                m.this.x0.onCancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditItemFragment.java */
    /* loaded from: classes.dex */
    public class b implements o {
        b() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("RetCode") == 200) {
                    List<d> a2 = d.a(jSONObject);
                    for (int i3 = 0; i3 < a2.size(); i3++) {
                        d dVar = a2.get(i3);
                        if (!m.this.z0.contains(Integer.valueOf(dVar.f3607a))) {
                            m.this.y0.add(new n0(false, dVar.f3611e, new q(q.b.SongList, q.c.HomeChn, q.c.None, dVar.f3607a, dVar.f3611e)));
                        }
                    }
                    m.this.w0.d();
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
        }
    }

    /* compiled from: EditItemFragment.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(List<n0> list);

        void onCancel();
    }

    private List<n0> A0() {
        List<n0> e2 = this.w0.e();
        if (e2 == null || e2.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < e2.size(); i2++) {
            n0 n0Var = e2.get(i2);
            if (n0Var.f8971c) {
                arrayList.add(n0Var);
            }
        }
        return arrayList;
    }

    private void B0() {
        this.y0 = n0.a(f0.a(n0.KEY_CHANNEL_STATE, (String) null));
        this.z0 = new ArrayList();
        for (int i2 = 0; i2 < this.y0.size(); i2++) {
            this.z0.add(Integer.valueOf(this.y0.get(i2).f8970b.f3681e));
        }
        for (int i3 = 0; i3 < this.y0.size() && this.y0.get(i3).f8971c; i3++) {
            this.A0++;
        }
        this.y0.add(this.A0, new n0(false, "", new q(null, null, null, -1002, "")));
        this.y0.add(0, new n0(false, "", new q(null, null, null, -1001, "")));
    }

    private void C0() {
        this.v0.setLayoutManager(new GridLayoutManager(i(), 12));
        this.w0 = new l(i(), this.A0 + 1);
        this.w0.a(this.y0);
        this.v0.setAdapter(this.w0);
        new android.support.v7.widget.k1.a(new i()).a(this.v0);
    }

    private void D0() {
        List<n0> e2 = this.w0.e();
        ArrayList arrayList = new ArrayList();
        if (!(e2 == null || e2.size() == 0)) {
            for (int i2 = 0; i2 < e2.size(); i2++) {
                int i3 = e2.get(i2).f8970b.f3681e;
                if (!(i3 == -1001 || i3 == -1002)) {
                    arrayList.add(e2.get(i2));
                }
            }
            n0.a(false, arrayList);
        }
    }

    private void z0() {
        com.duoduo.util.q.a(d.e.b.c.y(), new b());
    }

    public void h0() {
        m.super.h0();
        c cVar = this.x0;
        if (cVar != null) {
            cVar.a(A0());
            D0();
        }
    }

    public void a(c cVar) {
        this.x0 = cVar;
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_edit_item, viewGroup, false);
        this.v0 = inflate.findViewById(R.id.recycler_view);
        inflate.findViewById(R.id.iv_cancel).setOnClickListener(new a());
        return inflate;
    }

    public void a(@g0 View view, @h0 Bundle bundle) {
        m.super.a(view, bundle);
        B0();
        C0();
        z0();
    }
}
