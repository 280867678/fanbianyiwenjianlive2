package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p298ui.vip.p313a.PayTypeViewAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.widget.PayTypeView */
/* loaded from: classes2.dex */
public class PayTypeView extends RelativeLayout {

    /* renamed from: a */
    private Context f32355a;

    /* renamed from: b */
    private RecyclerView f32356b;

    /* renamed from: c */
    private PayTypeViewAdapter f32357c;

    /* renamed from: d */
    private String f32358d;

    public PayTypeView(Context context) {
        this(context, null);
    }

    public PayTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PayTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32358d = "";
        this.f32355a = context;
        m6863a();
    }

    /* renamed from: a */
    private void m6863a() {
        LayoutInflater.from(this.f32355a).inflate(R.layout.view_pay_type, this);
        this.f32356b = (RecyclerView) findViewById(R.id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f32356b.setLayoutManager(linearLayoutManager);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(17.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.f32356b.addItemDecoration(fVar);
        this.f32357c = new PayTypeViewAdapter(this.f32355a);
        this.f32356b.setAdapter(this.f32357c);
    }

    public void setData(List<VipListsModel.PaymentBean> list) {
        if (list != null && list.size() > 0) {
            list.get(0).setSelected(true);
        }
        this.f32357c.replaceAll(list);
    }

    public void setBalance(String str) {
        try {
            if (TextUtils.isEmpty(this.f32358d) || !this.f32358d.trim().equals(str.trim())) {
                this.f32358d = str;
                this.f32357c.notifyDataSetChanged();
            }
        } catch (Throwable unused) {
        }
    }

    public VipListsModel.PaymentBean getSelectedPayType() {
        return this.f32357c.m6905a();
    }
}
