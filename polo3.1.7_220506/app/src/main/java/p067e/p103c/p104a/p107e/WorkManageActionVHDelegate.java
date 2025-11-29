package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.WorkManageActionBean;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.a3 */
/* loaded from: classes.dex */
public class WorkManageActionVHDelegate extends VHDelegateImpl<WorkManageActionBean> {

    /* renamed from: g */
    public ImageView f12319g;

    /* renamed from: h */
    public TextView f12320h;

    /* renamed from: i */
    public TextView f12321i;

    /* renamed from: b */
    public final void m10171b(View view) {
        this.f12319g = (ImageView) view.findViewById(R.id.img_type);
        this.f12320h = (TextView) view.findViewById(R.id.tv_title);
        this.f12321i = (TextView) view.findViewById(R.id.tv_desc);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_work_manage_action;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10171b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(WorkManageActionBean workManageActionBean, int i) {
        super.mo9233a((WorkManageActionVHDelegate) workManageActionBean, i);
        if (workManageActionBean != null) {
            try {
                this.f12319g.setImageResource(workManageActionBean.getIconType());
                this.f12320h.setText(CustomWordUtil.m9462a(workManageActionBean.getTitle()));
                this.f12321i.setText(CustomWordUtil.m9462a(workManageActionBean.getDesc()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
