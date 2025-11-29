package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import com.blmvl.blvl.bean.GameBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.GameJumpUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.WordUtil;

/* renamed from: e.c.a.e.p0 */
/* loaded from: classes.dex */
public class HotGameItemVHDelegate extends VHDelegateImpl<GameBean> {

    /* renamed from: g */
    public ImageView f12540g;

    /* renamed from: b */
    public final void m10056b(View view) {
        this.f12540g = (ImageView) view.findViewById(R.id.img_game);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_hot_game;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10056b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, GameBean gameBean, int i) {
        super.mo9235a(view, (View) gameBean, i);
        GameJumpUtil.m9432a(m9232b(), gameBean.getId());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameBean gameBean, int i) {
        super.mo9233a((HotGameItemVHDelegate) gameBean, i);
        if (ObjUtil.m9224a(gameBean)) {
            ImgLoader.m9424b(WordUtil.m9084a(gameBean.getIcons()), this.f12540g, (int) R.drawable.bg_cover_default);
        }
    }
}
