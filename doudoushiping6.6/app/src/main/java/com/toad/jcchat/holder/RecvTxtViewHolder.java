package com.toad.jcchat.holder;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.C13603c;
import com.toad.jcchat.JCChatTemplateUtil;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class RecvTxtViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    FrameLayout f47391a;

    /* renamed from: b */
    TextView f47392b;

    /* renamed from: c */
    TextView f47393c;

    /* renamed from: d */
    TextView f47394d;

    /* renamed from: e */
    RoundedImageView f47395e;

    public RecvTxtViewHolder(View view) {
        super(view);
    }

    public RecvTxtViewHolder(View view, boolean z) {
        super(view);
        this.f47391a = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47392b = (TextView) view.findViewById(C13465R.C13468id.messageText);
        this.f47393c = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47395e = (RoundedImageView) view.findViewById(C13465R.C13468id.avatar);
        this.f47394d = (TextView) view.findViewById(C13465R.C13468id.tv_nickname);
    }

    /* renamed from: a */
    public void m25885a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25884a((RecvTxtViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25884a(final MESSAGE message, StoredMessage storedMessage) {
        TextView textView;
        StringBuilder sb;
        String a = C13603c.m25918a(storedMessage.f3987ts);
        this.f47393c.setText(a);
        Drafty drafty = storedMessage.content;
        String str = (drafty == null && drafty.txt == null) ? "" : storedMessage.content.txt;
        resetViewLayout(this.f47392b, JCUtil.getStringWidth(a, this.f47393c.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
        this.f47392b.setText(str);
        this.f47391a.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.RecvTxtViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) RecvTxtViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) RecvTxtViewHolder.this).mMsgLongClickListener.onMessageLongClick(RecvTxtViewHolder.this.f47391a, message);
                return true;
            }
        });
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47391a.getBackground();
        if (storedMessage.isLight()) {
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.RecvTxtViewHolder.2
                @Override // java.lang.Runnable
                public void run() {
                    ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(255);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(255);
        }
        if (message.getFromUser() != null) {
            this.mImageLoader.loadAvatarImage(this.f47395e, message.getFromUser().getAvatarFilePath());
            this.f47395e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvTxtViewHolder.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (((BaseMessageViewHolder) RecvTxtViewHolder.this).mAvatarClickListener != null) {
                        ((BaseMessageViewHolder) RecvTxtViewHolder.this).mAvatarClickListener.onAvatarClick(message);
                    }
                }
            });
        }
        Topic d = C13472a.m26100a().m26056d();
        if (d != null && d.isChatWorldType()) {
            this.f47394d.setVisibility(0);
            if (message.getFromUser() != null) {
                textView = this.f47394d;
                sb = new StringBuilder();
                sb.append("");
                sb.append(message.getFromUser().getDisplayName());
                textView.setText(sb.toString());
                return;
            }
            this.f47394d.setText("");
        } else if (d == null || !d.isGrpType()) {
            this.f47394d.setVisibility(8);
        } else {
            this.f47394d.setVisibility(0);
            if (message.getFromUser() != null) {
                textView = this.f47394d;
                sb = new StringBuilder();
                sb.append("");
                sb.append(message.getFromUser().getDisplayName());
                textView.setText(sb.toString());
                return;
            }
            this.f47394d.setText("");
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25885a((RecvTxtViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
