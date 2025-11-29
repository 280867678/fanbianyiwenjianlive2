package com.limit.cache.adapter.msg;

import android.view.View;
import android.widget.ImageView;
import com.basics.frame.bean.UserInfo;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.p343f.p344j.C5599e;
import com.limit.cache.p343f.p344j.EnumC5595a;
import com.limit.cache.p343f.p344j.EnumC5598d;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ChatUserAdapter extends BaseMultiItemQuickAdapter<ReceiptItemBean, BaseViewHolder> {

    /* renamed from: a */
    public static final C5401a f22996a = new C5401a(null);

    /* renamed from: com.limit.cache.adapter.msg.ChatUserAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5401a {
        private C5401a() {
        }

        public /* synthetic */ C5401a(C7598g c7598g) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatUserAdapter(List<ReceiptItemBean> list) {
        super(list);
        C7603l.m1980e(list, "data");
        addItemType(EnumC5595a.SEND.ordinal(), R.layout.item_text_send);
        addItemType(EnumC5595a.RECEIVE.ordinal(), R.layout.item_text_receive);
    }

    /* renamed from: c */
    private final void m8535c(BaseViewHolder baseViewHolder, final ReceiptItemBean receiptItemBean) {
        String from_avatar;
        String from_name;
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
            baseViewHolder.setText(R.id.tv_name, from_name);
            baseViewHolder.setText(R.id.item_tv_time, C1478j.m21691c(false, receiptItemBean.getSend_time()));
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.chat_item_header);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sex);
            C5599e c5599e = C5599e.f23422a;
            C7603l.m1981d(imageView2, "ivSex");
            c5599e.m7832d(imageView2, valueOf.intValue());
            C1457d.C1458a c1458a = C1457d.f6844a;
            C7603l.m1981d(imageView, "headImg");
            c1458a.m21749b(from_avatar, imageView, R.drawable.ic_head_l);
            baseViewHolder.getView(R.id.chat_item_content_text).setOnLongClickListener(new View.OnLongClickListener() { // from class: com.limit.cache.adapter.msg.f
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean m8534d;
                    m8534d = ChatUserAdapter.m8534d(ReceiptItemBean.this, this, view);
                    return m8534d;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final boolean m8534d(ReceiptItemBean receiptItemBean, ChatUserAdapter chatUserAdapter, View view) {
        C7603l.m1980e(chatUserAdapter, "this$0");
        C1465a0.m21729b(receiptItemBean.getContent(), chatUserAdapter.mContext);
        return true;
    }

    /* renamed from: e */
    private final void m8533e(BaseViewHolder baseViewHolder, ReceiptItemBean receiptItemBean) {
    }

    /* renamed from: f */
    private final void m8532f(BaseViewHolder baseViewHolder, ReceiptItemBean receiptItemBean) {
        BaseViewHolder visible;
        EnumC5598d sentStatus = receiptItemBean == null ? null : receiptItemBean.getSentStatus();
        if (sentStatus == EnumC5598d.SENDING) {
            visible = baseViewHolder.setVisible(R.id.chat_item_progress, true);
        } else if (sentStatus == EnumC5598d.FAILED) {
            baseViewHolder.setVisible(R.id.chat_item_progress, false).setVisible(R.id.chat_item_fail, true);
            return;
        } else if (sentStatus != EnumC5598d.SENT) {
            return;
        } else {
            visible = baseViewHolder.setVisible(R.id.chat_item_progress, false);
        }
        visible.setVisible(R.id.chat_item_fail, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ReceiptItemBean receiptItemBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == EnumC5595a.SEND.ordinal() || itemViewType == EnumC5595a.RECEIVE.ordinal()) {
            m8535c(baseViewHolder, receiptItemBean);
            m8532f(baseViewHolder, receiptItemBean);
            m8533e(baseViewHolder, receiptItemBean);
        }
    }
}
