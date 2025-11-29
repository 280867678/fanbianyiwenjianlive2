package com.niming.weipa.ui.vip.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.vip.b.e;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* loaded from: classes2.dex */
public class PayTypeView extends RelativeLayout {
    private Context o0;
    private RecyclerView p0;
    private e q0;
    private String r0;

    public PayTypeView(Context context) {
        this(context, null);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_pay_type, this);
        this.p0 = (RecyclerView) findViewById(R.id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.p0.setLayoutManager(linearLayoutManager);
        f fVar = new f(t.a(17.0f));
        fVar.b(false);
        fVar.d(false);
        this.p0.addItemDecoration(fVar);
        this.q0 = new e(this.o0);
        this.p0.setAdapter(this.q0);
    }

    public VipListsModel.PaymentBean getSelectedPayType() {
        return this.q0.d();
    }

    public void setBalance(String str) {
        try {
            if (TextUtils.isEmpty(this.r0) || !this.r0.trim().equals(str.trim())) {
                this.r0 = str;
                this.q0.notifyDataSetChanged();
            }
        } catch (Throwable unused) {
        }
    }

    public void setData(List<VipListsModel.PaymentBean> list) {
        if (list != null && list.size() > 0) {
            list.get(0).setSelected(true);
        }
        this.q0.replaceAll(list);
    }

    public PayTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PayTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r0 = "";
        this.o0 = context;
        a();
    }
}
