package com.limit.cache.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.p343ui.widget.MyRadioButton;
import com.limit.shortvideo.p348dc.AttentionData;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class FollowUpAdapter extends BaseQuickAdapter<AttentionData, BaseViewHolder> {
    public FollowUpAdapter() {
        super((int) R.layout.item_follow);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AttentionData attentionData) {
        Context context;
        int i;
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(attentionData, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.avatar);
        MyRadioButton myRadioButton = (MyRadioButton) baseViewHolder.getView(R.id.btn_follow);
        C1427c.C1428a c1428a = C1427c.f6839a;
        String avatar = attentionData.getAvatar();
        if (avatar == null) {
            avatar = "";
        }
        C7234l.m30616d(imageView, "avatar");
        c1428a.mo6738b(avatar, imageView, R.drawable.ic_head_l);
        baseViewHolder.setText(R.id.name, attentionData.getP_username());
        baseViewHolder.addOnClickListener(R.id.btn_follow);
        if (C7234l.m30613a(ApplicationC5319b.f20658h.mo12205h().getUserId(), attentionData.getP_id())) {
            if (myRadioButton.getVisibility() != 0) {
                return;
            }
            myRadioButton.setVisibility(4);
            return;
        }
        if (myRadioButton.getVisibility() != 0) {
            myRadioButton.setVisibility(0);
        }
        if (!attentionData.isAttention()) {
            myRadioButton.mo21902a(true);
            context = this.mContext;
            i = R.string.following;
        } else {
            myRadioButton.mo21902a(false);
            context = this.mContext;
            i = R.string.follow;
        }
        myRadioButton.setText(context.getString(i));
    }
}
