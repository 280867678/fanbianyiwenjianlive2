package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.WithdrawRecordBean;
import com.comod.baselib.view.CustomTextView;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DateFormatUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.y2 */
/* loaded from: classes.dex */
public class WithdrawRecordVHDelegate extends VHDelegateImpl<WithdrawRecordBean> {

    /* renamed from: g */
    public CustomTextView f12706g;

    /* renamed from: h */
    public TextView f12707h;

    /* renamed from: i */
    public CustomTextView f12708i;

    /* renamed from: b */
    public final void m9953b(View view) {
        this.f12706g = (CustomTextView) view.findViewById(R.id.tv_date);
        this.f12707h = (TextView) view.findViewById(R.id.tv_status);
        this.f12708i = (CustomTextView) view.findViewById(R.id.tv_num);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_withdraw_record;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m9953b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(WithdrawRecordBean withdrawRecordBean, int i) {
        super.mo9233a((WithdrawRecordVHDelegate) withdrawRecordBean, i);
        if (withdrawRecordBean != null) {
            try {
                if (!TextUtils.isEmpty(withdrawRecordBean.getCreated_at_str())) {
                    this.f12706g.setText(DateFormatUtil.m9131a(withdrawRecordBean.getCreated_at_str()));
                } else {
                    this.f12706g.setText("");
                }
                this.f12707h.setText(CustomWordUtil.m9462a(withdrawRecordBean.getStatus_str()));
                if (withdrawRecordBean.getStatus() == 4) {
                    this.f12707h.setTextColor(m9232b().getResources().getColor(R.color.color_ff4a4a));
                } else {
                    this.f12707h.setTextColor(m9232b().getResources().getColor(R.color.color_333));
                }
                this.f12708i.setText(String.valueOf(withdrawRecordBean.getAmount()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
