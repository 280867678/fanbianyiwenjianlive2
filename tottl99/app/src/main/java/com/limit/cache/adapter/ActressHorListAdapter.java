package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.Actor;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ActressHorListAdapter extends BaseQuickAdapter<Actor, BaseViewHolder> {
    public ActressHorListAdapter(int i, List<? extends Actor> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Actor actor) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(actor, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_head);
        C1444i.m7378k(actor.getUname(), (TextView) baseViewHolder.getView(R.id.tv_name));
        if (TextUtils.isEmpty(actor.getAvatar())) {
            imageView.setImageResource(R.drawable.girl_default);
        } else {
            C1427c.C1428a c1428a = C1427c.f6839a;
            String avatar = actor.getAvatar();
            C7234l.m30616d(imageView, "ivHead");
            c1428a.mo6738b(avatar, imageView, R.drawable.girl_default);
        }
        baseViewHolder.setImageResource(R.id.ic_follow, actor.getIs_subscrib() == 0 ? R.drawable.icon_actress_follow : R.drawable.icon_actress_followed);
        baseViewHolder.addOnClickListener(R.id.ic_follow);
    }
}
