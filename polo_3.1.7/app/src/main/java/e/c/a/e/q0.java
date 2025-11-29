package e.c.a.e;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.adapter.HotGameItemAdapter;
import com.blmvl.blvl.bean.GameInfoBean;
import com.comod.baselib.util.SpacesItemDecoration;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.n;
import me.pzyhe.gdlrup.R;

/* compiled from: HotGameVHDelegate.java */
/* loaded from: classes.dex */
public class q0 extends d<GameInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8211g;

    /* renamed from: h  reason: collision with root package name */
    public RecyclerView f8212h;

    /* renamed from: i  reason: collision with root package name */
    public HotGameItemAdapter f8213i;

    public final void b(View view) {
        this.f8211g = (TextView) view.findViewById(R.id.tv_title);
        this.f8212h = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f8212h.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(b());
        linearLayoutManager.setOrientation(0);
        this.f8212h.setLayoutManager(linearLayoutManager);
        this.f8212h.addItemDecoration(new SpacesItemDecoration(n.a(b(), 12)));
        this.f8213i = new HotGameItemAdapter();
        this.f8212h.setAdapter(this.f8213i);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.layout_title_recyclerview;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(GameInfoBean gameInfoBean, int i2) {
        super.a((q0) gameInfoBean, i2);
        if (a0.a(gameInfoBean)) {
            this.f8211g.setText(e.c.a.k.n.a(gameInfoBean.getTitle()));
            this.f8213i.refreshAddItems(gameInfoBean.getGameBeanList());
        }
    }
}
