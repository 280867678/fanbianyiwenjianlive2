package e.c.a.e;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.blmvl.blvl.adapter.VideoSmallCoverAdapter;
import com.blmvl.blvl.bean.FeaturedVideoBean;
import com.comod.baselib.util.GridSpacingItemDecoration;
import e.f.a.b.d;
import e.f.a.d.n;
import e.f.a.d.v;
import me.pzyhe.gdlrup.R;

/* compiled from: MainFeaturedVideoBodyVHDelegate.java */
/* loaded from: classes.dex */
public class v0 extends d<FeaturedVideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f8263g;

    /* renamed from: h  reason: collision with root package name */
    public VideoSmallCoverAdapter f8264h;

    public final void b(View view) {
        this.f8263g = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f8263g.setLayoutManager(new GridLayoutManager(b(), 2));
        this.f8263g.addItemDecoration(new GridSpacingItemDecoration(2, n.a(b(), 10), true, false, true));
        this.f8264h = new VideoSmallCoverAdapter();
        this.f8263g.setAdapter(this.f8264h);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_main_featured_video_body;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(FeaturedVideoBean featuredVideoBean, int i2) {
        super.a((v0) featuredVideoBean, i2);
        if (featuredVideoBean != null) {
            try {
                if (v.b(featuredVideoBean.getItemList())) {
                    this.f8264h.refreshAddItems(featuredVideoBean.getItemList());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
