package p067e.p103c.p104a.p107e;

import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.adapter.MoreGameItemAdapter;
import com.blmvl.blvl.bean.GameInfoBean;
import com.comod.baselib.util.GridSpacingItemDecoration;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.f1 */
/* loaded from: classes.dex */
public class MoreGameVHDelegate extends VHDelegateImpl<GameInfoBean> {

    /* renamed from: g */
    public TextView f12391g;

    /* renamed from: h */
    public RecyclerView f12392h;

    /* renamed from: i */
    public MoreGameItemAdapter f12393i;

    /* renamed from: b */
    public final void m10135b(View view) {
        this.f12391g = (TextView) view.findViewById(R.id.tv_title);
        this.f12392h = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f12392h.setHasFixedSize(true);
        this.f12392h.setLayoutManager(new GridLayoutManager(m9232b(), 2));
        this.f12392h.addItemDecoration(new GridSpacingItemDecoration(2, DpUtil.m9101a(m9232b(), 12), true, false, true));
        this.f12393i = new MoreGameItemAdapter();
        this.f12392h.setAdapter(this.f12393i);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.layout_title_recyclerview;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10135b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameInfoBean gameInfoBean, int i) {
        super.mo9233a((MoreGameVHDelegate) gameInfoBean, i);
        if (ObjUtil.m9224a(gameInfoBean)) {
            this.f12391g.setText(CustomWordUtil.m9462a(gameInfoBean.getTitle()));
            this.f12393i.refreshAddItems(gameInfoBean.getGameBeanList());
        }
    }
}
