package com.limit.cache.adapter.msg;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.bean.UserInfo;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.chat.msg.ReceiptUInfoBean;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.p344j.C5599e;
import com.limit.cache.p343f.p344j.C5603h;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1467b0;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ChatRoomUserAdapter extends BaseQuickAdapter<ReceiptUInfoBean, BaseViewHolder> {

    /* renamed from: a */
    private final int f22993a;

    /* renamed from: b */
    private final boolean f22994b;

    /* renamed from: c */
    private final String f22995c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomUserAdapter(int i, boolean z, String str) {
        super((int) R.layout.item_chat_room_user);
        C7603l.m1980e(str, "adminId");
        this.f22993a = i;
        this.f22994b = z;
        this.f22995c = str;
    }

    /* renamed from: e */
    private final void m8543e(final ReceiptUInfoBean receiptUInfoBean, TextView textView, TextView textView2) {
        if (!this.f22994b || C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), ApplicationC5437b.f23061h.m15538h().getUserId())) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView2.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.msg.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatRoomUserAdapter.m8542f(ChatRoomUserAdapter.this, receiptUInfoBean, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.msg.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatRoomUserAdapter.m8541g(ChatRoomUserAdapter.this, receiptUInfoBean, view);
            }
        });
        textView2.setText(receiptUInfoBean.getIs_say() == 1 ? "禁言" : "解开禁言");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m8542f(ChatRoomUserAdapter chatRoomUserAdapter, ReceiptUInfoBean receiptUInfoBean, View view) {
        C7603l.m1980e(chatRoomUserAdapter, "this$0");
        C7603l.m1980e(receiptUInfoBean, "$item");
        C5603h c5603h = C5603h.f23433a;
        int i = chatRoomUserAdapter.f22993a;
        int id = receiptUInfoBean.getId();
        String nick_name = receiptUInfoBean.getNick_name();
        C7603l.m1981d(nick_name, "item.nick_name");
        C1467b0.m21713e(ApplicationC5437b.f23061h, c5603h.m7813a(i, id, 1, nick_name) ? "踢出成功" : "踢出失败,请稍后再试");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final void m8541g(ChatRoomUserAdapter chatRoomUserAdapter, ReceiptUInfoBean receiptUInfoBean, View view) {
        C7603l.m1980e(chatRoomUserAdapter, "this$0");
        C7603l.m1980e(receiptUInfoBean, "$item");
        C5603h c5603h = C5603h.f23433a;
        int i = chatRoomUserAdapter.f22993a;
        int id = receiptUInfoBean.getId();
        int i2 = receiptUInfoBean.getIs_say() == 1 ? 2 : 3;
        String nick_name = receiptUInfoBean.getNick_name();
        C7603l.m1981d(nick_name, "item.nick_name");
        C1467b0.m21713e(ApplicationC5437b.f23061h, c5603h.m7813a(i, id, i2, nick_name) ? receiptUInfoBean.getIs_say() == 1 ? "禁言成功" : "解开禁言成功" : "禁言失败,请稍后再试");
    }

    /* renamed from: h */
    private final void m8540h(TextView textView, final ReceiptUInfoBean receiptUInfoBean) {
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.msg.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatRoomUserAdapter.m8539i(ChatRoomUserAdapter.this, receiptUInfoBean, view);
            }
        });
        UserInfo m15538h = ApplicationC3387b.f13696a.m15538h();
        int i = 0;
        if ((this.f22994b || !C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), this.f22995c)) && ((!this.f22994b || C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), ApplicationC5437b.f23061h.m15538h().getUserId())) && ((this.f22994b && C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), ApplicationC5437b.f23061h.m15538h().getUserId())) || ((!this.f22994b && C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), ApplicationC5437b.f23061h.m15538h().getUserId())) || ((!this.f22994b && !C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), ApplicationC5437b.f23061h.m15538h().getUserId())) || C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), m15538h.getUserId()) || !C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), this.f22995c)))))) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static final void m8539i(ChatRoomUserAdapter chatRoomUserAdapter, ReceiptUInfoBean receiptUInfoBean, View view) {
        C7603l.m1980e(chatRoomUserAdapter, "this$0");
        C7603l.m1980e(receiptUInfoBean, "$item");
        Context context = chatRoomUserAdapter.mContext;
        C7603l.m1981d(context, "mContext");
        C5477j.m8308e(context, receiptUInfoBean);
    }

    /* renamed from: j */
    private final void m8538j(BaseViewHolder baseViewHolder, ReceiptUInfoBean receiptUInfoBean) {
        String avatar;
        String nick_name;
        int sex;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        if (C7603l.m1984a(m15538h.getUserId(), String.valueOf(receiptUInfoBean.getId()))) {
            avatar = m15538h.getAvatar();
            nick_name = m15538h.getNick_name();
            sex = m15538h.getSex();
        } else {
            avatar = receiptUInfoBean.getAvatar();
            nick_name = receiptUInfoBean.getNick_name();
            sex = receiptUInfoBean.getSex();
        }
        Integer valueOf = Integer.valueOf(sex);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover_item_chat_user);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_admin_item_chat_room_user);
        C1457d.C1458a c1458a = C1457d.f6844a;
        C7603l.m1981d(imageView, "cover");
        c1458a.m21749b(avatar, imageView, R.drawable.ic_head_l);
        ((TextView) baseViewHolder.getView(R.id.tv_name_item_chat_user)).setText(nick_name);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sex_item_chat_user);
        C5599e c5599e = C5599e.f23422a;
        C7603l.m1981d(imageView2, "ivSex");
        c5599e.m7832d(imageView2, valueOf.intValue());
        textView.setVisibility(C7603l.m1984a(String.valueOf(receiptUInfoBean.getId()), this.f22995c) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ReceiptUInfoBean receiptUInfoBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(receiptUInfoBean, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_hint_item_chat_user);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_kick_people_item_chat_user);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_mute_item_chat_user);
        m8538j(baseViewHolder, receiptUInfoBean);
        C7603l.m1981d(textView, "tvHint");
        m8540h(textView, receiptUInfoBean);
        C7603l.m1981d(textView2, "tvKickPeople");
        C7603l.m1981d(textView3, "tvMute");
        m8543e(receiptUInfoBean, textView2, textView3);
    }
}
