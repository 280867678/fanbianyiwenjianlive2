package com.niming.weipa.p274ui.vip;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lili.dwalulu.R;
import com.niming.weipa.p274ui.vip.p285a.VipPrivilegeViewAdapter;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.VipPrivilegeView */
/* loaded from: classes2.dex */
public class VipPrivilegeView extends RelativeLayout {

    /* renamed from: a */
    private Context f28810a;

    /* renamed from: b */
    private RecyclerView f28811b;

    /* renamed from: c */
    private VipPrivilegeViewAdapter f28812c;

    public VipPrivilegeView(Context context) {
        this(context, null);
    }

    public VipPrivilegeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VipPrivilegeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28810a = context;
        m6719a();
    }

    /* renamed from: a */
    private void m6719a() {
        LayoutInflater.from(this.f28810a).inflate(R.layout.view_vip_privilege, this);
        this.f28811b = (RecyclerView) findViewById(R.id.recycler_view);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f28810a, 4);
        gridLayoutManager.mo11877b(1);
        this.f28811b.setLayoutManager(gridLayoutManager);
        this.f28812c = new VipPrivilegeViewAdapter(this.f28810a);
        this.f28811b.setAdapter(this.f28812c);
    }

    public void setData(List<VipPrivilege> list) {
        this.f28812c.replaceAll(list);
    }
}
