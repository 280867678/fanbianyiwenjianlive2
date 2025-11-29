package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.StarRecommend;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1427c;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class HomeActressAdapter extends BaseQuickAdapter<StarRecommend, BaseViewHolder> {
    public HomeActressAdapter(int i, List<StarRecommend> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, StarRecommend starRecommend) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(starRecommend, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        baseViewHolder.setText(R.id.tv_name, starRecommend.getUname());
        C1427c.C1428a c1428a = C1427c.f6839a;
        String avatar = starRecommend.getAvatar();
        C7234l.m30616d(imageView, "head");
        c1428a.mo6738b(avatar, imageView, R.drawable.girl_default);
    }
}
