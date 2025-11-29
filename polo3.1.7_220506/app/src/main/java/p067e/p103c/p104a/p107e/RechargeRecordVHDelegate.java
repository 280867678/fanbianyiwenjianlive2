package p067e.p103c.p104a.p107e;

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
import java.util.List;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.PayUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ToastUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.p1 */
/* loaded from: classes.dex */
public class RechargeRecordVHDelegate extends VHDelegateImpl<RechargeRecordBean> implements View.OnClickListener {

    /* renamed from: g */
    public CustomTextView f12541g;

    /* renamed from: h */
    public CustomTextView f12542h;

    /* renamed from: i */
    public CustomTextView f12543i;

    /* renamed from: j */
    public TextView f12544j;

    /* renamed from: k */
    public TextView f12545k;

    /* renamed from: l */
    public CustomTextView f12546l;

    /* renamed from: m */
    public LinearLayout f12547m;

    /* renamed from: n */
    public TextView f12548n;

    /* renamed from: b */
    public /* synthetic */ void m10053b(View view) {
        try {
            HelpCenterActivity.m21108a(m9232b());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_recharge_record;
    }

    /* renamed from: g */
    public final void m10052g() {
        try {
            ((ClipboardManager) m9232b().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("boluo_order_num", m9230c().getOrder_id()));
            ToastUtil.m9102c(m9232b(), m9232b().getResources().getString(R.string.copy_success));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m10052g();
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12541g = (CustomTextView) view.findViewById(R.id.tv_order);
        this.f12542h = (CustomTextView) view.findViewById(R.id.tv_type);
        this.f12543i = (CustomTextView) view.findViewById(R.id.tv_price);
        this.f12544j = (TextView) view.findViewById(R.id.tv_pay_type);
        this.f12545k = (TextView) view.findViewById(R.id.tv_pay_status);
        this.f12546l = (CustomTextView) view.findViewById(R.id.tv_date);
        this.f12547m = (LinearLayout) view.findViewById(R.id.layout_contact);
        this.f12547m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RechargeRecordVHDelegate.this.m10053b(view2);
            }
        });
        this.f12548n = (TextView) view.findViewById(R.id.tv_copy);
        this.f12548n.setOnClickListener(this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(RechargeRecordBean rechargeRecordBean, int i) {
        super.mo9233a((RechargeRecordVHDelegate) rechargeRecordBean, i);
        if (rechargeRecordBean != null) {
            try {
                this.f12541g.setText(String.format("訂單編號:%s", CustomWordUtil.m9462a(rechargeRecordBean.getOrder_id())));
                this.f12546l.setText(CustomWordUtil.m9462a(rechargeRecordBean.getCreated_str()));
                this.f12543i.setText(String.format("¥%s", CustomWordUtil.m9462a(rechargeRecordBean.getAmount_rmb())));
                if (!TextUtils.isEmpty(rechargeRecordBean.getDescp())) {
                    this.f12542h.setText(CustomWordUtil.m9462a(rechargeRecordBean.getDescp()));
                }
                if (rechargeRecordBean.getStatus() == 3) {
                    this.f12545k.setTextColor(m9232b().getResources().getColor(R.color.color_20cb64));
                } else {
                    this.f12545k.setTextColor(m9232b().getResources().getColor(R.color.color_ff4a4a));
                }
                this.f12545k.setText(PayUtil.m9406a(rechargeRecordBean.getStatus()));
                this.f12544j.setText(String.format("%s-%s", m10055a(rechargeRecordBean), PayUtil.m9403c(rechargeRecordBean.getPayway())));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final String m10055a(RechargeRecordBean rechargeRecordBean) {
        try {
            List<PaySortBean> paySortList = AppConfig.getInstance().getPaySortList();
            for (int i = 0; i < paySortList.size(); i++) {
                if (paySortList.get(i).getKey().equals(rechargeRecordBean.getPay_type())) {
                    return paySortList.get(i).getValue();
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
