package p067e.p103c.p104a.p107e;

import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.adapter.HotGameItemAdapter;
import com.blmvl.blvl.bean.GameInfoBean;
import com.comod.baselib.util.SpacesItemDecoration;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ObjUtil;

/* renamed from: e.c.a.e.q0 */
/* loaded from: classes.dex */
public class HotGameVHDelegate extends VHDelegateImpl<GameInfoBean> {

    /* renamed from: g */
    public TextView f12557g;

    /* renamed from: h */
    public RecyclerView f12558h;

    /* renamed from: i */
    public HotGameItemAdapter f12559i;

    /* renamed from: b */
    public final void m10045b(View view) {
        this.f12557g = (TextView) view.findViewById(R.id.tv_title);
        this.f12558h = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f12558h.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(m9232b());
        linearLayoutManager.setOrientation(0);
        this.f12558h.setLayoutManager(linearLayoutManager);
        this.f12558h.addItemDecoration(new SpacesItemDecoration(DpUtil.m9101a(m9232b(), 12)));
        this.f12559i = new HotGameItemAdapter();
        this.f12558h.setAdapter(this.f12559i);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.layout_title_recyclerview;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10045b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameInfoBean gameInfoBean, int i) {
        super.mo9233a((HotGameVHDelegate) gameInfoBean, i);
        if (ObjUtil.m9224a(gameInfoBean)) {
            this.f12557g.setText(CustomWordUtil.m9462a(gameInfoBean.getTitle()));
            this.f12559i.refreshAddItems(gameInfoBean.getGameBeanList());
        }
    }
}
