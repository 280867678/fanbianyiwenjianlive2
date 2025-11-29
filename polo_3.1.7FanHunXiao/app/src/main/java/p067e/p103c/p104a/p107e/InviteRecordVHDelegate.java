package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.InviteRecordBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.u0 */
/* loaded from: classes.dex */
public class InviteRecordVHDelegate extends VHDelegateImpl<InviteRecordBean> {

    /* renamed from: g */
    public TextView f12625g;

    /* renamed from: h */
    public TextView f12626h;

    /* renamed from: i */
    public TextView f12627i;

    /* renamed from: b */
    public final void m10012b(View view) {
        this.f12625g = (TextView) view.findViewById(R.id.tv_name);
        this.f12626h = (TextView) view.findViewById(R.id.tv_date);
        this.f12627i = (TextView) view.findViewById(R.id.tv_reg_status);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_invite_record;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10012b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(InviteRecordBean inviteRecordBean, int i) {
        super.mo9233a((InviteRecordVHDelegate) inviteRecordBean, i);
        if (inviteRecordBean != null) {
            try {
                this.f12625g.setText(CustomWordUtil.m9462a(inviteRecordBean.getNickname()));
                this.f12626h.setText(CustomWordUtil.m9462a(inviteRecordBean.getRegdate_str()));
                if (inviteRecordBean.getIs_reg() == 1) {
                    this.f12627i.setText(m9232b().getString(R.string.str_registered));
                    this.f12627i.setTextColor(m9232b().getResources().getColor(R.color.color_333));
                } else if (inviteRecordBean.getIs_reg() == 0) {
                    this.f12627i.setText(m9232b().getString(R.string.str_unregistered));
                    this.f12627i.setTextColor(m9232b().getResources().getColor(R.color.color_ff4a4a));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
