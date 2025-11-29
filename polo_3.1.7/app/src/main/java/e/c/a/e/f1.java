package e.c.a.e;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.adapter.MoreGameItemAdapter;
import com.blmvl.blvl.bean.GameInfoBean;
import com.comod.baselib.util.GridSpacingItemDecoration;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.n;
import me.pzyhe.gdlrup.R;

/* compiled from: MoreGameVHDelegate.java */
/* loaded from: classes.dex */
public class f1 extends d<GameInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8109g;

    /* renamed from: h  reason: collision with root package name */
    public RecyclerView f8110h;

    /* renamed from: i  reason: collision with root package name */
    public MoreGameItemAdapter f8111i;

    public final void b(View view) {
        this.f8109g = (TextView) view.findViewById(R.id.tv_title);
        this.f8110h = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f8110h.setHasFixedSize(true);
        this.f8110h.setLayoutManager(new GridLayoutManager(b(), 2));
        this.f8110h.addItemDecoration(new GridSpacingItemDecoration(2, n.a(b(), 12), true, false, true));
        this.f8111i = new MoreGameItemAdapter();
        this.f8110h.setAdapter(this.f8111i);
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
        super.a((f1) gameInfoBean, i2);
        if (a0.a(gameInfoBean)) {
            this.f8109g.setText(e.c.a.k.n.a(gameInfoBean.getTitle()));
            this.f8111i.refreshAddItems(gameInfoBean.getGameBeanList());
        }
    }
}
