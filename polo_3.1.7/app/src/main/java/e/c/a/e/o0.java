package e.c.a.e;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.blmvl.blvl.activity.VideoCollectDetailActivity;
import com.blmvl.blvl.adapter.DiscoverHotCollectAdapter;
import com.blmvl.blvl.bean.MainHotVideoCollectBean;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import e.f.a.b.d;
import e.f.a.d.n;
import me.pzyhe.gdlrup.R;

/* compiled from: HotCollectVHDelegate.java */
/* loaded from: classes.dex */
public class o0 extends d<MainHotVideoCollectBean> {

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f8192g;

    /* renamed from: h  reason: collision with root package name */
    public DiscoverHotCollectAdapter f8193h;

    public final void b(View view) {
        try {
            this.f8192g = (RecyclerView) view.findViewById(R.id.recyclerView);
            this.f8192g.setLayoutManager(new GridLayoutManager(b(), 2));
            this.f8192g.addItemDecoration(new GridSpacingItemDecoration(2, n.a(b(), 10), true, false, true));
            this.f8193h = new DiscoverHotCollectAdapter();
            this.f8192g.setAdapter(this.f8193h);
            this.f8193h.setOnItemClickListener(new BaseListViewAdapter.a() { // from class: e.c.a.e.f
                @Override // com.comod.baselib.list.BaseListViewAdapter.a
                public final void a(View view2, Object obj, int i2) {
                    o0.this.a(view2, (VideoCollectInfoBean) obj, i2);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_discover_hot;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public /* synthetic */ void a(View view, VideoCollectInfoBean videoCollectInfoBean, int i2) {
        if (videoCollectInfoBean != null) {
            VideoCollectDetailActivity.a(b(), videoCollectInfoBean.getId());
        }
    }

    public void a(MainHotVideoCollectBean mainHotVideoCollectBean, int i2) {
        super.a((o0) mainHotVideoCollectBean, i2);
        if (mainHotVideoCollectBean != null) {
            try {
                this.f8193h.refreshAddItems(mainHotVideoCollectBean.getItem());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
