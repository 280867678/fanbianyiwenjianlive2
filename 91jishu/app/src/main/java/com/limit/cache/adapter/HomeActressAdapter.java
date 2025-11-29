package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.StarRecommend;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1445c;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class HomeActressAdapter extends BaseQuickAdapter<StarRecommend, BaseViewHolder> {
    public HomeActressAdapter(int i, List<StarRecommend> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, StarRecommend starRecommend) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(starRecommend, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        baseViewHolder.setText(R.id.tv_name, starRecommend.getUname());
        C1445c.C1446a c1446a = C1445c.f6845a;
        String avatar = starRecommend.getAvatar();
        C7261l.m1864d(imageView, "head");
        c1446a.m20706b(avatar, imageView, R.drawable.girl_default);
    }
}
