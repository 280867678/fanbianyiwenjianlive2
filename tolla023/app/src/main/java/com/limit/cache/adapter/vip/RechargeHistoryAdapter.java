package com.limit.cache.adapter.msg;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.chat.msg.ReceiptUInfoBean;
import com.limit.cache.p343f.p344j.C5599e;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ChatRoomJoinAdapter extends BaseQuickAdapter<ReceiptUInfoBean, BaseViewHolder> {
    public ChatRoomJoinAdapter() {
        super((int) R.layout.item_chat_join_room);
    }

    /* renamed from: b */
    private final void m8561b(TextView textView, ReceiptUInfoBean receiptUInfoBean) {
        textView.setVisibility(C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), ApplicationC5437b.f23061h.m15538h().getUserId()) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ReceiptUInfoBean receiptUInfoBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(receiptUInfoBean, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover_item_chat_user);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sex_item_chat_user);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_hint_item_chat_user);
        C1457d.C1458a c1458a = C1457d.f6844a;
        String avatar = receiptUInfoBean.getAvatar();
        C7603l.m1981d(imageView, "cover");
        c1458a.m21749b(avatar, imageView, R.drawable.ic_head_l);
        ((TextView) baseViewHolder.getView(R.id.tv_name_item_chat_user)).setText(receiptUInfoBean.getNick_name());
        C5599e c5599e = C5599e.f23422a;
        C7603l.m1981d(imageView2, "ivSex");
        c5599e.m7832d(imageView2, receiptUInfoBean.getSex());
        C7603l.m1981d(textView, "tvHint");
        m8561b(textView, receiptUInfoBean);
    }
}
