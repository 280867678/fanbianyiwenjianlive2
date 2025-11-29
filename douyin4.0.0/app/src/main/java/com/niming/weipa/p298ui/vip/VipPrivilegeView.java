package com.niming.weipa.p298ui.vip;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p298ui.vip.p313a.VipPrivilegeViewAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.VipPrivilegeView */
/* loaded from: classes2.dex */
public class VipPrivilegeView extends RelativeLayout {

    /* renamed from: a */
    private Context f32269a;

    /* renamed from: b */
    private RecyclerView f32270b;

    /* renamed from: c */
    private TextView f32271c;

    /* renamed from: d */
    private VipPrivilegeViewAdapter f32272d;

    public VipPrivilegeView(Context context) {
        this(context, null);
    }

    public VipPrivilegeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VipPrivilegeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32269a = context;
        m6936a();
    }

    /* renamed from: a */
    private void m6936a() {
        LayoutInflater.from(this.f32269a).inflate(R.layout.view_vip_privilege, this);
        this.f32270b = (RecyclerView) findViewById(R.id.recycler_view);
        this.f32271c = (TextView) findViewById(R.id.tvTitle11);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f32269a, 2);
        gridLayoutManager.setOrientation(1);
        this.f32270b.setLayoutManager(gridLayoutManager);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(15.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        this.f32270b.addItemDecoration(fVar);
        this.f32272d = new VipPrivilegeViewAdapter(this.f32269a);
        this.f32270b.setAdapter(this.f32272d);
    }

    public void setData(List<VipListsModel.VipCardAuthorityBean> list) {
        this.f32272d.replaceAll(list);
    }

    public void setTitle(String str) {
        if (str.isEmpty()) {
            this.f32271c.setVisibility(8);
            return;
        }
        this.f32271c.setVisibility(0);
        this.f32271c.setText(str);
    }
}
