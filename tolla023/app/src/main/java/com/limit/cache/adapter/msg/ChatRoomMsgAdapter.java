package com.limit.cache.adapter.msg;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.DialogC3419n;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.p343f.p344j.C5599e;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p343f.p344j.EnumC5595a;
import com.limit.cache.p346h.C5672n;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ChatRoomMsgAdapter extends BaseMultiItemQuickAdapter<ReceiptItemBean, BaseViewHolder> {

    /* renamed from: a */
    public static final C5398a f22987a = new C5398a(null);

    /* renamed from: b */
    private final String f22988b;

    /* renamed from: com.limit.cache.adapter.msg.ChatRoomMsgAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5398a {
        private C5398a() {
        }

        public /* synthetic */ C5398a(C7598g c7598g) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.adapter.msg.ChatRoomMsgAdapter$b */
    /* loaded from: classes.dex */
    public static final class C5399b extends AbstractC7605m implements AbstractC7578l<DialogC3419n, C7487r> {

        /* renamed from: c */
        final /* synthetic */ ReceiptItemBean f22990c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5399b(ReceiptItemBean receiptItemBean) {
            super(1);
            this.f22990c = receiptItemBean;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(DialogC3419n dialogC3419n) {
            m8549d(dialogC3419n);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m8549d(DialogC3419n dialogC3419n) {
            C7603l.m1980e(dialogC3419n, "it");
            ChatRoomMsgAdapter.this.m8558c(this.f22990c, dialogC3419n);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.adapter.msg.ChatRoomMsgAdapter$c */
    /* loaded from: classes.dex */
    public static final class C5400c extends AbstractC7605m implements AbstractC7578l<DialogC3419n, C7487r> {

        /* renamed from: c */
        final /* synthetic */ ReceiptItemBean f22992c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5400c(ReceiptItemBean receiptItemBean) {
            super(1);
            this.f22992c = receiptItemBean;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(DialogC3419n dialogC3419n) {
            m8548d(dialogC3419n);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m8548d(DialogC3419n dialogC3419n) {
            C7603l.m1980e(dialogC3419n, "it");
            ChatRoomMsgAdapter.this.m8557d(this.f22992c, dialogC3419n);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomMsgAdapter(List<ReceiptItemBean> list, String str) {
        super(list);
        C7603l.m1980e(list, "data");
        C7603l.m1980e(str, "adminId");
        this.f22988b = str;
        addItemType(EnumC5595a.HINT.ordinal(), R.layout.item_chat_room_msg_hint);
        addItemType(EnumC5595a.SEND.ordinal(), R.layout.item_text_send);
        addItemType(EnumC5595a.RECEIVE.ordinal(), R.layout.item_text_receive);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m8558c(ReceiptItemBean receiptItemBean, DialogC3419n dialogC3419n) {
        C5603h c5603h = C5603h.f23433a;
        int from_id = receiptItemBean.getFrom_id();
        String from_name = receiptItemBean.getFrom_name();
        C7603l.m1981d(from_name, "item.from_name");
        boolean m7813a = c5603h.m7813a(0, from_id, 1, from_name);
        C1467b0.m21713e(ApplicationC5437b.f23061h, m7813a ? "踢出成功" : "踢出失败,请稍后再试");
        if (m7813a) {
            dialogC3419n.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m8557d(ReceiptItemBean receiptItemBean, DialogC3419n dialogC3419n) {
        C5603h c5603h = C5603h.f23433a;
        int from_id = receiptItemBean.getFrom_id();
        String from_name = receiptItemBean.getFrom_name();
        C7603l.m1981d(from_name, "item.from_name");
        boolean m7813a = c5603h.m7813a(0, from_id, 2, from_name);
        C1467b0.m21713e(ApplicationC5437b.f23061h, m7813a ? "禁言成功" : "禁言失败,请稍后再试");
        if (m7813a) {
            dialogC3419n.dismiss();
        }
    }

    /* renamed from: h */
    private final void m8553h(BaseViewHolder baseViewHolder, final ReceiptItemBean receiptItemBean) {
        String from_avatar;
        final String from_name;
        int sex;
        if (receiptItemBean != null) {
            UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
            if (C7603l.m1984a(m15538h.getUserId(), String.valueOf(receiptItemBean.getFrom_id()))) {
                from_avatar = m15538h.getAvatar();
                from_name = m15538h.getNick_name();
                sex = m15538h.getSex();
            } else {
                from_avatar = receiptItemBean.getFrom_avatar();
                from_name = receiptItemBean.getFrom_name();
                sex = receiptItemBean.getSex();
            }
            Integer valueOf = Integer.valueOf(sex);
            baseViewHolder.setText(R.id.chat_item_content_text, receiptItemBean.getContent());
            baseViewHolder.setText(R.id.item_tv_time, C1478j.m21691c(true, receiptItemBean.getSend_time()));
            baseViewHolder.setText(R.id.tv_name, from_name);
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sex);
            C5599e c5599e = C5599e.f23422a;
            C7603l.m1981d(imageView, "ivSex");
            c5599e.m7832d(imageView, valueOf.intValue());
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.chat_item_header);
            C1457d.C1458a c1458a = C1457d.f6844a;
            C7603l.m1981d(imageView2, "headImg");
            c1458a.m21749b(from_avatar, imageView2, R.drawable.ic_head_l);
            baseViewHolder.getView(R.id.chat_item_content_text).setOnLongClickListener(new View.OnLongClickListener() { // from class: com.limit.cache.adapter.msg.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean m8552i;
                    m8552i = ChatRoomMsgAdapter.m8552i(ReceiptItemBean.this, this, view);
                    return m8552i;
                }
            });
            if (!C7603l.m1984a(this.f22988b, ApplicationC5437b.f23061h.m15538h().getUserId())) {
                return;
            }
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.msg.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatRoomMsgAdapter.m8551j(ChatRoomMsgAdapter.this, from_name, receiptItemBean, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static final boolean m8552i(ReceiptItemBean receiptItemBean, ChatRoomMsgAdapter chatRoomMsgAdapter, View view) {
        C7603l.m1980e(chatRoomMsgAdapter, "this$0");
        C1465a0.m21729b(receiptItemBean.getContent(), chatRoomMsgAdapter.mContext);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static final void m8551j(ChatRoomMsgAdapter chatRoomMsgAdapter, String str, ReceiptItemBean receiptItemBean, View view) {
        C7603l.m1980e(chatRoomMsgAdapter, "this$0");
        C5672n c5672n = C5672n.f23530a;
        Context context = chatRoomMsgAdapter.mContext;
        C7603l.m1981d(context, "mContext");
        c5672n.m7659h(context, "提示", C7603l.m1974k("操作:", str), "踢出", "禁言", "取消", new C5399b(receiptItemBean), new C5400c(receiptItemBean));
    }

    /* renamed from: k */
    private final void m8550k(BaseViewHolder baseViewHolder, ReceiptItemBean receiptItemBean) {
        if (receiptItemBean != null) {
            baseViewHolder.setText(R.id.tv_hint_item_chat_room_msg, receiptItemBean.getContent());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: e */
    public void convert(BaseViewHolder baseViewHolder, ReceiptItemBean receiptItemBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        if (receiptItemBean == null) {
            return;
        }
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == EnumC5595a.HINT.ordinal()) {
            m8550k(baseViewHolder, receiptItemBean);
        } else if (itemViewType != EnumC5595a.SEND.ordinal() && itemViewType != EnumC5595a.RECEIVE.ordinal()) {
        } else {
            m8553h(baseViewHolder, receiptItemBean);
        }
    }
}
