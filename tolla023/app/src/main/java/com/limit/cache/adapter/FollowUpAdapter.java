package com.limit.cache.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.p348ui.widget.MyRadioButton;
import com.limit.shortvideo.p352dc.AttentionData;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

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
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(attentionData, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.avatar);
        MyRadioButton myRadioButton = (MyRadioButton) baseViewHolder.getView(R.id.btn_follow);
        C1457d.C1458a c1458a = C1457d.f6844a;
        String avatar = attentionData.getAvatar();
        if (avatar == null) {
            avatar = "";
        }
        C7603l.m1981d(imageView, "avatar");
        c1458a.m21749b(avatar, imageView, R.drawable.ic_head_l);
        baseViewHolder.setText(R.id.name, attentionData.getP_username());
        baseViewHolder.addOnClickListener(R.id.btn_follow);
        if (C7603l.m1984a(ApplicationC5437b.f23061h.m15538h().getUserId(), attentionData.getP_id())) {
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
            myRadioButton.m5380a(true);
            context = this.mContext;
            i = R.string.following;
        } else {
            myRadioButton.m5380a(false);
            context = this.mContext;
            i = R.string.follow;
        }
        myRadioButton.setText(context.getString(i));
    }
}
