package com.limit.cache.adapter.chat;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.bean.UserInfo;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.p344j.C5599e;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ChatConversationAdapter extends BaseQuickAdapter<ReceiptItemBean, BaseViewHolder> {
    public ChatConversationAdapter() {
        super((int) R.layout.item_conversation);
    }

    /* renamed from: c */
    private final void m8575c(BaseViewHolder baseViewHolder, TextView textView, final ReceiptItemBean receiptItemBean) {
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.chat.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatConversationAdapter.m8574d(ChatConversationAdapter.this, receiptItemBean, view);
            }
        });
        UserInfo m15538h = ApplicationC3387b.f13696a.m15538h();
        String str = null;
        String valueOf = String.valueOf(receiptItemBean == null ? null : Integer.valueOf(receiptItemBean.getFrom_id()));
        if (m15538h != null) {
            str = m15538h.getUserId();
        }
        textView.setVisibility(C7603l.m1984a(valueOf, str) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m8574d(ChatConversationAdapter chatConversationAdapter, ReceiptItemBean receiptItemBean, View view) {
        C7603l.m1980e(chatConversationAdapter, "this$0");
        Context context = chatConversationAdapter.mContext;
        C7603l.m1981d(context, "mContext");
        C5477j.m8310d(context, receiptItemBean);
    }

    /* renamed from: e */
    private final void m8573e(TextView textView, ReceiptItemBean receiptItemBean) {
        C5599e.f23422a.m7831e(textView, Integer.valueOf(receiptItemBean.getNo_read()));
    }

    /* renamed from: f */
    private final void m8572f(BaseViewHolder baseViewHolder, ReceiptItemBean receiptItemBean) {
        String from_name;
        Integer valueOf;
        String str;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        if (C7603l.m1984a(m15538h.getUserId(), String.valueOf(receiptItemBean.getFrom_id()))) {
            str = m15538h.getAvatar();
            from_name = m15538h.getNick_name();
            valueOf = Integer.valueOf(m15538h.getSex());
        } else {
            String from_avatar = receiptItemBean.getFrom_avatar();
            from_name = receiptItemBean.getFrom_name();
            valueOf = Integer.valueOf(receiptItemBean.getSex());
            str = from_avatar;
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover_item_chat_user);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sex_item_chat_user);
        C1457d.C1458a c1458a = C1457d.f6844a;
        C7603l.m1981d(imageView, "cover");
        c1458a.m21749b(str, imageView, R.drawable.ic_head_l);
        ((TextView) baseViewHolder.getView(R.id.tv_name_item_chat_user)).setText(from_name);
        C5599e c5599e = C5599e.f23422a;
        C7603l.m1981d(imageView2, "ivSex");
        c5599e.m7832d(imageView2, valueOf.intValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ReceiptItemBean receiptItemBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(receiptItemBean, "item");
        m8572f(baseViewHolder, receiptItemBean);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_hint_item_chat_user);
        m8573e((TextView) baseViewHolder.getView(R.id.tv_msg_item_conversation), receiptItemBean);
        C7603l.m1981d(textView, "tvHint");
        m8575c(baseViewHolder, textView, receiptItemBean);
    }
}
