package com.niming.weipa.ui.vip;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.z0;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.vip.b.j;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* loaded from: classes2.dex */
public class VipPrivilegeView extends RelativeLayout {
    private Context o0;
    private RecyclerView p0;
    private TextView q0;
    private j r0;

    public VipPrivilegeView(Context context) {
        this(context, null);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_vip_privilege, this);
        this.p0 = (RecyclerView) findViewById(R.id.recycler_view);
        this.q0 = (TextView) findViewById(R.id.tvTitle11);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.o0, 2);
        gridLayoutManager.setOrientation(1);
        this.p0.setLayoutManager(gridLayoutManager);
        f fVar = new f(z0.a(15.0f));
        fVar.b(true);
        fVar.d(true);
        this.p0.addItemDecoration(fVar);
        this.r0 = new j(this.o0);
        this.p0.setAdapter(this.r0);
    }

    public void setData(List<VipListsModel.VipCardAuthorityBean> list) {
        this.r0.replaceAll(list);
    }

    public void setTitle(String str) {
        if (str.isEmpty()) {
            this.q0.setVisibility(8);
            return;
        }
        this.q0.setVisibility(0);
        this.q0.setText(str);
    }

    public VipPrivilegeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VipPrivilegeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a();
    }
}
