package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.AppCenterTitleBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.r */
/* loaded from: classes.dex */
public class AppCenterTitleVHDelegate extends VHDelegateImpl<AppCenterTitleBean> {

    /* renamed from: g */
    public TextView f12567g;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_app_center_title;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12567g = (TextView) view.findViewById(R.id.tv_title);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(AppCenterTitleBean appCenterTitleBean, int i) {
        super.mo9233a((AppCenterTitleVHDelegate) appCenterTitleBean, i);
        if (appCenterTitleBean != null) {
            try {
                this.f12567g.setText(CustomWordUtil.m9462a(appCenterTitleBean.getName()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
