package com.niming.weipa.p274ui.vip.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p274ui.vip.p285a.PayTypeViewAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.widget.PayTypeView */
/* loaded from: classes2.dex */
public class PayTypeView extends RelativeLayout {

    /* renamed from: a */
    private Context f28871a;

    /* renamed from: b */
    private RecyclerView f28872b;

    /* renamed from: c */
    private PayTypeViewAdapter f28873c;

    /* renamed from: d */
    private String f28874d;

    public PayTypeView(Context context) {
        this(context, null);
    }

    public PayTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PayTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28874d = "";
        this.f28871a = context;
        m6683a();
    }

    /* renamed from: a */
    private void m6683a() {
        LayoutInflater.from(this.f28871a).inflate(R.layout.view_pay_type, this);
        this.f28872b = (RecyclerView) findViewById(R.id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.mo11877b(1);
        this.f28872b.setLayoutManager(linearLayoutManager);
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(17.0f));
        cVar.m6141a(false);
        cVar.m6140b(true);
        this.f28872b.m32970a(cVar);
        this.f28873c = new PayTypeViewAdapter(this.f28871a);
        this.f28872b.setAdapter(this.f28873c);
    }

    public void setData(List<VipListsModel.PaymentBean> list) {
        this.f28873c.replaceAll(list);
    }

    public void setBalance(String str) {
        try {
            if (TextUtils.isEmpty(this.f28874d) || !this.f28874d.trim().equals(str.trim())) {
                this.f28874d = str;
                this.f28873c.notifyDataSetChanged();
            }
        } catch (Throwable unused) {
        }
    }

    public VipListsModel.PaymentBean getSelectedPayType() {
        return this.f28873c.m6715a();
    }
}
