package com.toad.jcchat.holder;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.C13603c;
import com.toad.jcchat.JCChatTemplateUtil;
import com.toad.jcchat.view.MessageActivity;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class RecvImageViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    FrameLayout f47377a;

    /* renamed from: b */
    TextView f47378b;

    /* renamed from: c */
    TextView f47379c;

    /* renamed from: d */
    RoundedImageView f47380d;

    /* renamed from: e */
    ImageView f47381e;

    public RecvImageViewHolder(View view) {
        super(view);
    }

    public RecvImageViewHolder(View view, boolean z) {
        super(view);
        this.f47377a = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47381e = (ImageView) view.findViewById(C13465R.C13468id.messageText);
        this.f47378b = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47380d = (RoundedImageView) view.findViewById(C13465R.C13468id.avatar);
        this.f47379c = (TextView) view.findViewById(C13465R.C13468id.tv_nickname);
    }

    /* renamed from: a */
    public void m25891a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25890a((RecvImageViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25890a(final MESSAGE message, final StoredMessage storedMessage) {
        TextView textView;
        StringBuilder sb;
        this.f47378b.setText(C13603c.m25918a(storedMessage.f3987ts));
        this.f47377a.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.RecvImageViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) RecvImageViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) RecvImageViewHolder.this).mMsgLongClickListener.onMessageLongClick(RecvImageViewHolder.this.f47377a, message);
                return true;
            }
        });
        final Topic d = C13472a.m26100a().m26056d();
        if (d != null) {
            Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "IM");
            if (!(entityByTp == null || entityByTp.getData() == null)) {
                this.mImageLoader.loadImageMulti(1, this.f47381e, "" + entityByTp.getData().get("val"));
                this.f47381e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvImageViewHolder.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (d.isChatWorldType()) {
                            MessageActivity messageActivity = MessageActivity.f48025a;
                            StoredMessage storedMessage2 = storedMessage;
                            messageActivity.m25677a(storedMessage2 == null ? 0L : storedMessage2.f3951id);
                            return;
                        }
                        MessageActivity messageActivity2 = MessageActivity.f48025a;
                        StoredMessage storedMessage3 = storedMessage;
                        messageActivity2.m25667c(storedMessage3 == null ? 0 : storedMessage3.seq);
                    }
                });
            }
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47377a.getBackground();
            if (storedMessage.isLight()) {
                this.f47381e.setAlpha(0.1f);
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.RecvImageViewHolder.3
                    @Override // java.lang.Runnable
                    public void run() {
                        RecvImageViewHolder.this.f47381e.setAlpha(1.0f);
                        ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
                        ninePatchDrawable.setAlpha(255);
                    }
                }, C6676a.f21793f);
            } else {
                ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(255);
            }
            if (message.getFromUser() != null) {
                this.mImageLoader.loadAvatarImage(this.f47380d, message.getFromUser().getAvatarFilePath());
                this.f47380d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvImageViewHolder.4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (((BaseMessageViewHolder) RecvImageViewHolder.this).mAvatarClickListener != null) {
                            ((BaseMessageViewHolder) RecvImageViewHolder.this).mAvatarClickListener.onAvatarClick(message);
                        }
                    }
                });
            }
            if (d != null && d.isChatWorldType()) {
                this.f47379c.setVisibility(0);
                if (message.getFromUser() != null) {
                    textView = this.f47379c;
                    sb = new StringBuilder();
                    sb.append("");
                    sb.append(message.getFromUser().getDisplayName());
                    textView.setText(sb.toString());
                    return;
                }
                this.f47379c.setText("");
            } else if (d == null || !d.isGrpType()) {
                this.f47379c.setVisibility(8);
            } else {
                this.f47379c.setVisibility(0);
                if (message.getFromUser() != null) {
                    textView = this.f47379c;
                    sb = new StringBuilder();
                    sb.append("");
                    sb.append(message.getFromUser().getDisplayName());
                    textView.setText(sb.toString());
                    return;
                }
                this.f47379c.setText("");
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25891a((RecvImageViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
