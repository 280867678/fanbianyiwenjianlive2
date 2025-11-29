package com.one.tomato.adapter;

import android.content.Context;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.fq.ad.R;
import com.one.tomato.entity.RechargeOnLineBean;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RechargeTypeAdapter.java */
/* loaded from: classes.dex */
public class f extends a<RechargeOnLineBean> {
    private int d = -1;
    private List<String> e = new ArrayList();
    private Context f;

    public f(Context context, List<RechargeOnLineBean> list) {
        super(context, list, R.layout.item_recharge_type);
        this.f = context;
    }

    public void b(List<String> list) {
        this.e.clear();
        this.d = -1;
        if (list != null && !list.isEmpty()) {
            this.e.addAll(list);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : this.b) {
            if (this.e.contains(t.getType())) {
                arrayList.add(t);
            }
        }
        for (T t2 : this.b) {
            if (!arrayList.contains(t2)) {
                arrayList.add(t2);
            }
        }
        this.b = arrayList;
        if (this.e.isEmpty()) {
            this.d = -1;
        } else {
            this.d = 0;
        }
        notifyDataSetChanged();
    }

    public String c() {
        int i;
        return (this.b.size() <= 0 || (i = this.d) <= -1) ? "" : ((RechargeOnLineBean) this.b.get(i)).getType();
    }

    public void a(g gVar, RechargeOnLineBean rechargeOnLineBean, int i) {
        char c;
        ImageView imageView = (ImageView) gVar.a(R.id.iv_recharge);
        TextView textView = (TextView) gVar.a(R.id.tv_recharge);
        TextView textView2 = (TextView) gVar.a(R.id.tv_un_recharge);
        CheckBox checkBox = (CheckBox) gVar.a(R.id.cb_recharge);
        String type = rechargeOnLineBean.getType();
        int hashCode = type.hashCode();
        if (hashCode == -1414960566) {
            if (type.equals("alipay")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == -296504455) {
            if (type.equals("unionpay")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != -67677203) {
            if (hashCode == 3809 && type.equals("wx")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (type.equals("cloudflashpay")) {
                c = 3;
            }
            c = 65535;
        }
        if (c == 0) {
            imageView.setImageResource(R.drawable.recharge_select_alipay);
            textView.setText(rechargeOnLineBean.getPayName());
        } else if (c == 1) {
            imageView.setImageResource(R.drawable.recharge_select_wechat);
            textView.setText(R.string.recharge_type_wechat);
        } else if (c == 2) {
            imageView.setImageResource(R.drawable.recharge_select_union);
            textView.setText(R.string.recharge_type_union);
        } else if (c == 3) {
            imageView.setImageResource(R.drawable.recharge_select_cloud_pay);
            textView.setText(R.string.recharge_type_cloud_pay);
        }
        if (this.e.contains(rechargeOnLineBean.getType())) {
            textView.setTextColor(this.f.getResources().getColor(R.color.text_dark));
            textView2.setVisibility(8);
        } else {
            textView.setTextColor(this.f.getResources().getColor(R.color.disable));
            textView2.setVisibility(0);
        }
        if (this.d == i) {
            checkBox.setVisibility(0);
        } else {
            checkBox.setVisibility(4);
        }
    }

    public void a(int i) {
        if (this.e.contains(((RechargeOnLineBean) this.b.get(i)).getType()) && this.d != i) {
            this.d = i;
            notifyDataSetChanged();
        }
    }
}
