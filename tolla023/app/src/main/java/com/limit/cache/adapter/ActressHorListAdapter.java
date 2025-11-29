package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Actor;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ActressHorListAdapter extends BaseQuickAdapter<Actor, BaseViewHolder> {
    public ActressHorListAdapter(int i, List<? extends Actor> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Actor actor) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(actor, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        C1478j.m21679o(actor.getUname(), (TextView) baseViewHolder.getView(R.id.tv_name));
        if (TextUtils.isEmpty(actor.getAvatar())) {
            imageView.setImageResource(R.drawable.girl_default);
        } else {
            C1457d.C1458a c1458a = C1457d.f6844a;
            String avatar = actor.getAvatar();
            C7603l.m1981d(imageView, "ivHead");
            c1458a.m21749b(avatar, imageView, R.drawable.girl_default);
        }
        baseViewHolder.setImageResource(R.id.ic_follow, actor.getIs_subscrib() == 0 ? R.drawable.icon_actress_follow : R.drawable.icon_actress_followed);
        baseViewHolder.addOnClickListener(R.id.ic_follow);
    }
}
