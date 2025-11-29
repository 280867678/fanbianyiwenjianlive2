package p067e.p103c.p104a.p107e;

import android.view.View;
import android.view.ViewGroup;
import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.a0 */
/* loaded from: classes.dex */
public class CreateVideoCollectAddVHDelegate extends VHDelegateImpl {
    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        try {
            ViewGroup.LayoutParams layoutParams = m9227f().getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = ((((ScreenUtil.m9202b(m9232b()) - (DpUtil.m9101a(m9232b(), 12) * 3)) / 2) * 9) / 16) + DpUtil.m9101a(m9232b(), 20);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_create_video_collect_add;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: a */
    public void mo9233a(BaseListViewAdapter.C0890c cVar, int i) {
        super.mo9233a((CreateVideoCollectAddVHDelegate) cVar, i);
    }
}
