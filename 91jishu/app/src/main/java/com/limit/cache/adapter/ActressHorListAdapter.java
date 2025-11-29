package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Actor;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class ActressHorListAdapter extends BaseQuickAdapter<Actor, BaseViewHolder> {
    public ActressHorListAdapter(int i, List<? extends Actor> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Actor actor) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(actor, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        C1462i.m20662k(actor.getUname(), (TextView) baseViewHolder.getView(R.id.tv_name));
        if (TextUtils.isEmpty(actor.getAvatar())) {
            imageView.setImageResource(R.drawable.girl_default);
        } else {
            C1445c.C1446a c1446a = C1445c.f6845a;
            String avatar = actor.getAvatar();
            C7261l.m1864d(imageView, "ivHead");
            c1446a.m20706b(avatar, imageView, R.drawable.girl_default);
        }
        baseViewHolder.setImageResource(R.id.ic_follow, actor.getIs_subscrib() == 0 ? R.drawable.icon_actress_follow : R.drawable.icon_actress_followed);
        baseViewHolder.addOnClickListener(R.id.ic_follow);
    }
}
