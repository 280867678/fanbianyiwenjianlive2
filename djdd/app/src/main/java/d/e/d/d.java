package d.e.d;

import a.b.a.h0;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.m;
import d.e.d.h1.n;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AlbumListFragment.java */
/* loaded from: classes.dex */
public class d extends n {
    private c c1;

    /* compiled from: AlbumListFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            com.duoduo.data.model.a item = d.this.c1.getItem(i2);
            if (item != null) {
                o.a(d.this.b(), item.f3588a, item.f3589b);
            }
        }
    }

    public static d M0() {
        return new d();
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return c.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        super.b(i2, jSONObject);
        this.Z0.setRefreshing(false);
        if (!m.b(jSONObject)) {
            List<com.duoduo.data.model.a> b2 = com.duoduo.data.model.a.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.c1.c(b2);
                return;
            }
            J0();
        }
    }

    public void c(@h0 Bundle bundle) {
        d.super.c(bundle);
        this.c1 = new c(b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setAdapter((ListAdapter) this.c1);
        this.S0.setOnItemClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        return super.j(i2);
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_hifilist;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<com.duoduo.data.model.a> b2 = com.duoduo.data.model.a.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.c1.a(b2);
        }
    }
}
