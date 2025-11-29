package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.StarRecommend;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class HomeActressAdapter extends BaseQuickAdapter<StarRecommend, BaseViewHolder> {
    public HomeActressAdapter(int i, List<StarRecommend> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, StarRecommend starRecommend) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(starRecommend, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        baseViewHolder.setText(R.id.tv_name, starRecommend.getUname());
        C1457d.C1458a c1458a = C1457d.f6844a;
        String avatar = starRecommend.getAvatar();
        C7603l.m1981d(imageView, "head");
        c1458a.m21749b(avatar, imageView, R.drawable.girl_default);
    }
}
