package e.c.a.e;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.HelpCenterActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.PaySortBean;
import com.blmvl.blvl.bean.RechargeRecordBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.n;
import e.c.a.k.w;
import e.f.a.b.d;
import e.f.a.d.m0;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: RechargeRecordVHDelegate.java */
/* loaded from: classes.dex */
public class p1 extends d<RechargeRecordBean> implements View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8202g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8203h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8204i;
    public TextView j;
    public TextView k;
    public CustomTextView l;
    public LinearLayout m;
    public TextView n;

    public /* synthetic */ void b(View view) {
        try {
            HelpCenterActivity.a(b());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_recharge_record;
    }

    public final void g() {
        try {
            ((ClipboardManager) b().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("boluo_order_num", c().getOrder_id()));
            m0.c(b(), b().getResources().getString(R.string.copy_success));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g();
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8202g = (CustomTextView) view.findViewById(R.id.tv_order);
        this.f8203h = (CustomTextView) view.findViewById(R.id.tv_type);
        this.f8204i = (CustomTextView) view.findViewById(R.id.tv_price);
        this.j = (TextView) view.findViewById(R.id.tv_pay_type);
        this.k = (TextView) view.findViewById(R.id.tv_pay_status);
        this.l = (CustomTextView) view.findViewById(R.id.tv_date);
        this.m = (LinearLayout) view.findViewById(R.id.layout_contact);
        this.m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                p1.this.b(view2);
            }
        });
        this.n = (TextView) view.findViewById(R.id.tv_copy);
        this.n.setOnClickListener(this);
    }

    public void a(RechargeRecordBean rechargeRecordBean, int i2) {
        super.a((p1) rechargeRecordBean, i2);
        if (rechargeRecordBean != null) {
            try {
                this.f8202g.setText(String.format("訂單編號:%s", n.a(rechargeRecordBean.getOrder_id())));
                this.l.setText(n.a(rechargeRecordBean.getCreated_str()));
                this.f8204i.setText(String.format("¥%s", n.a(rechargeRecordBean.getAmount_rmb())));
                if (!TextUtils.isEmpty(rechargeRecordBean.getDescp())) {
                    this.f8203h.setText(n.a(rechargeRecordBean.getDescp()));
                }
                if (rechargeRecordBean.getStatus() == 3) {
                    this.k.setTextColor(b().getResources().getColor(R.color.color_20cb64));
                } else {
                    this.k.setTextColor(b().getResources().getColor(R.color.color_ff4a4a));
                }
                this.k.setText(w.a(rechargeRecordBean.getStatus()));
                this.j.setText(String.format("%s-%s", a(rechargeRecordBean), w.c(rechargeRecordBean.getPayway())));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final String a(RechargeRecordBean rechargeRecordBean) {
        try {
            List<PaySortBean> paySortList = AppConfig.getInstance().getPaySortList();
            for (int i2 = 0; i2 < paySortList.size(); i2++) {
                if (paySortList.get(i2).getKey().equals(rechargeRecordBean.getPay_type())) {
                    return paySortList.get(i2).getValue();
                }
            }
            return "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }
}
