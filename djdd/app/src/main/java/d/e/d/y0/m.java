package d.e.d.y0;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.duoduo.data.model.w;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.t;
import d.e.d.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: WithdrawalRecordListFragment.java */
/* loaded from: classes.dex */
public class m extends t implements AdapterView.OnItemClickListener {
    private ListView Z0;
    private BaseAdapter a1;

    public m() {
        this.X0 = true;
        this.L0 = true;
    }

    public static m I0() {
        return new m();
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        return c.K();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.t, d.e.d.h1.m
    public void C0() {
        super.C0();
        this.U0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.t, d.e.d.h1.m
    public void F0() {
        super.F0();
        o.b(b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        List<w> a2 = w.a(jSONObject);
        if (a2 != null) {
            this.z0 = true;
            ((l) this.a1).c(a2);
        }
    }

    public final void c(Bundle bundle) {
        m.super.c(bundle);
        this.a1 = new l(b());
    }

    @Override // d.e.d.h1.t, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.Z0 = (ListView) this.v0;
        this.Z0.setAdapter((ListAdapter) this.a1);
        this.Z0.setOnItemClickListener(this);
        c("提现记录");
        RootActivity.a(view);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_withdrawal_record;
    }
}
