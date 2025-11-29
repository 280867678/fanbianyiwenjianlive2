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
import com.limit.cache.bean.chat.ChatUserBean;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.p344j.C5599e;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class FoundChatUserAdapter extends BaseQuickAdapter<ChatUserBean, BaseViewHolder> {
    public FoundChatUserAdapter() {
        super((int) R.layout.item_chat_user);
    }

    /* renamed from: c */
    private final void m8565c(TextView textView, final ChatUserBean chatUserBean) {
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.chat.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FoundChatUserAdapter.m8564d(FoundChatUserAdapter.this, chatUserBean, view);
            }
        });
        UserInfo m15538h = ApplicationC3387b.f13696a.m15538h();
        String str = null;
        String valueOf = String.valueOf(chatUserBean == null ? null : Integer.valueOf(chatUserBean.getUser_id()));
        if (m15538h != null) {
            str = m15538h.getUserId();
        }
        textView.setVisibility(C7603l.m1984a(valueOf, str) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m8564d(FoundChatUserAdapter foundChatUserAdapter, ChatUserBean chatUserBean, View view) {
        C7603l.m1980e(foundChatUserAdapter, "this$0");
        C5477j c5477j = C5477j.f23175a;
        Context context = foundChatUserAdapter.mContext;
        C7603l.m1981d(context, "mContext");
        c5477j.m8312c(context, chatUserBean);
    }

    /* renamed from: e */
    private final void m8563e(BaseViewHolder baseViewHolder, ChatUserBean chatUserBean) {
        String nick_name;
        Integer valueOf;
        String str;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        if (C7603l.m1984a(m15538h.getUserId(), String.valueOf(chatUserBean.getUser_id()))) {
            str = m15538h.getAvatar();
            nick_name = m15538h.getNick_name();
            valueOf = Integer.valueOf(m15538h.getSex());
        } else {
            String avatar = chatUserBean.getAvatar();
            nick_name = chatUserBean.getNick_name();
            valueOf = Integer.valueOf(chatUserBean.getSex());
            str = avatar;
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover_item_chat_user);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sex_item_chat_user);
        C1457d.C1458a c1458a = C1457d.f6844a;
        C7603l.m1981d(imageView, "cover");
        c1458a.m21749b(str, imageView, R.drawable.ic_head_l);
        ((TextView) baseViewHolder.getView(R.id.tv_name_item_chat_user)).setText(nick_name);
        C5599e c5599e = C5599e.f23422a;
        C7603l.m1981d(imageView2, "ivSex");
        c5599e.m7832d(imageView2, valueOf.intValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ChatUserBean chatUserBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(chatUserBean, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_hint_item_chat_user);
        m8563e(baseViewHolder, chatUserBean);
        C7603l.m1981d(textView, "tvHint");
        m8565c(textView, chatUserBean);
    }
}
