package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import com.blmvl.blvl.bean.ComplaintOptionsBean;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.w */
/* loaded from: classes.dex */
public class ComplaintOptionsVHDelegate extends VHDelegateImpl<ComplaintOptionsBean> {

    /* renamed from: g */
    public TextView f12662g;

    /* renamed from: h */
    public RadioButton f12663h;

    /* renamed from: b */
    public final void m9983b(View view) {
        this.f12662g = (TextView) view.findViewById(R.id.tv_title);
        this.f12663h = (RadioButton) view.findViewById(R.id.radioButton);
        this.f12663h.setEnabled(false);
        this.f12663h.setFocusable(false);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.layout_complaint_options;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m9983b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(ComplaintOptionsBean complaintOptionsBean, int i) {
        super.mo9233a((ComplaintOptionsVHDelegate) complaintOptionsBean, i);
        if (complaintOptionsBean != null) {
            try {
                this.f12662g.setText(CustomWordUtil.m9462a(complaintOptionsBean.getName()));
                this.f12663h.setChecked(complaintOptionsBean.isChecked());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
