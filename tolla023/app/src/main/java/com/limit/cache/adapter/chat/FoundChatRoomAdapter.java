package com.limit.cache.adapter.chat;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.chat.ChatRoomBean;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p346h.C5671m;
import com.limit.cache.p346h.C5672n;
import com.p490wr.p491xf0493707.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1474g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class FoundChatRoomAdapter extends BaseQuickAdapter<ChatRoomBean, BaseViewHolder> {
    public FoundChatRoomAdapter() {
        super((int) R.layout.item_chat_room);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    private final void m8569c(BaseViewHolder baseViewHolder, ImageView imageView, TextView textView, final ChatRoomBean chatRoomBean) {
        int i;
        long start_time = chatRoomBean.getStart_time();
        long j = (long) IjkMediaCodecInfo.RANK_MAX;
        final long j2 = start_time * j;
        final long end_time = chatRoomBean.getEnd_time() * j;
        final long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis < j2) {
            textView.setText(C7603l.m1974k("开启: ", new SimpleDateFormat("MM.dd/HH:mm", Locale.getDefault()).format(new Date(j2))));
            i = 8;
        } else {
            int i2 = (currentTimeMillis > end_time ? 1 : (currentTimeMillis == end_time ? 0 : -1));
            if (i2 <= 0) {
                if (1 + j2 <= currentTimeMillis && i2 < 0) {
                    textView.setText("热聊中");
                    imageView.setVisibility(0);
                }
                baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.chat.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FoundChatRoomAdapter.m8568d(FoundChatRoomAdapter.this, currentTimeMillis, j2, end_time, chatRoomBean, view);
                    }
                });
            }
            textView.setText("已关闭");
            i = 4;
        }
        imageView.setVisibility(i);
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.chat.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FoundChatRoomAdapter.m8568d(FoundChatRoomAdapter.this, currentTimeMillis, j2, end_time, chatRoomBean, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m8568d(FoundChatRoomAdapter foundChatRoomAdapter, long j, long j2, long j3, ChatRoomBean chatRoomBean, View view) {
        C5672n c5672n;
        Activity activity;
        String str;
        C7603l.m1980e(foundChatRoomAdapter, "this$0");
        C7603l.m1980e(chatRoomBean, "$item");
        if (C5671m.m7667b()) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8339D(foundChatRoomAdapter.mContext);
                return;
            }
            if (j < j2) {
                c5672n = C5672n.f23530a;
                activity = (Activity) foundChatRoomAdapter.mContext;
                str = "聊天室暂未开启\n";
            } else if (j <= j3) {
                if (chatRoomBean.getType() == 1 || chatRoomBean.getType() == 2) {
                    C5603h.f23433a.m7806h(chatRoomBean.getId());
                    return;
                } else {
                    C1474g.f6864a.m21704a("helper.itemView.setOnClickListener==else");
                    return;
                }
            } else {
                c5672n = C5672n.f23530a;
                activity = (Activity) foundChatRoomAdapter.mContext;
                str = "聊天室已经关闭\n";
            }
            c5672n.m7655l(activity, "提示\n", str, "关闭");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ChatRoomBean chatRoomBean) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(chatRoomBean, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_group_item_chat_room);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_bg_item_chat_room);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_hint_item_chat_room);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_lock_item_chat_room);
        ((TextView) baseViewHolder.getView(R.id.tv_title_item_chat_room)).setText(C7603l.m1974k("话题:", chatRoomBean.getTitle()));
        C7603l.m1981d(imageView, "ivGroupIcon");
        C7603l.m1981d(textView, "tvTint");
        m8569c(baseViewHolder, imageView, textView, chatRoomBean);
        imageView3.setVisibility(chatRoomBean.getType() == 1 ? 8 : 0);
        C1457d.f6844a.m21745f(imageView2, chatRoomBean.getBack_img());
    }
}
