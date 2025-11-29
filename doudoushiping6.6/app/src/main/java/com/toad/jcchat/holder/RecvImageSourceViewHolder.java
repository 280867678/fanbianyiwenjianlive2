package com.toad.jcchat.holder;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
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
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class RecvImageSourceViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    FrameLayout f47363a;

    /* renamed from: b */
    TextView f47364b;

    /* renamed from: c */
    TextView f47365c;

    /* renamed from: d */
    RoundedImageView f47366d;

    /* renamed from: e */
    ImageView f47367e;

    public RecvImageSourceViewHolder(View view) {
        super(view);
    }

    public RecvImageSourceViewHolder(View view, boolean z) {
        super(view);
        this.f47363a = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47367e = (ImageView) view.findViewById(C13465R.C13468id.messageText);
        this.f47364b = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47366d = (RoundedImageView) view.findViewById(C13465R.C13468id.avatar);
        this.f47365c = (TextView) view.findViewById(C13465R.C13468id.tv_nickname);
    }

    /* renamed from: a */
    public void m25897a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25896a((RecvImageSourceViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25896a(final MESSAGE message, final StoredMessage storedMessage) {
        TextView textView;
        StringBuilder sb;
        StringBuilder sb2;
        int i;
        ImageView imageView;
        ImageLoader imageLoader;
        this.f47364b.setText(C13603c.m25918a(storedMessage.f3987ts));
        this.f47367e.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.RecvImageSourceViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) RecvImageSourceViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) RecvImageSourceViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        final Topic d = C13472a.m26100a().m26056d();
        if (d != null) {
            Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "IM");
            if (!(entityByTp == null || entityByTp.getData() == null)) {
                if (("" + entityByTp.getData().get("ref")).startsWith("file")) {
                    sb2 = new StringBuilder();
                    sb2.append("");
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(Cache.getTinode().getBaseUrlStr());
                }
                sb2.append(entityByTp.getData().get("ref"));
                String sb3 = sb2.toString();
                if (sb3.startsWith("file")) {
                    imageLoader = this.mImageLoader;
                    imageView = this.f47367e;
                    i = 2;
                } else {
                    imageLoader = this.mImageLoader;
                    imageView = this.f47367e;
                    i = 3;
                }
                imageLoader.loadImageMulti(i, imageView, sb3);
                this.f47367e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvImageSourceViewHolder.2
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
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47363a.getBackground();
            if (storedMessage.isLight()) {
                this.f47367e.setAlpha(0.1f);
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.RecvImageSourceViewHolder.3
                    @Override // java.lang.Runnable
                    public void run() {
                        RecvImageSourceViewHolder.this.f47367e.setAlpha(1.0f);
                        ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
                        ninePatchDrawable.setAlpha(255);
                    }
                }, C6676a.f21793f);
            } else {
                ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(255);
            }
            if (message.getFromUser() != null) {
                this.mImageLoader.loadAvatarImage(this.f47366d, message.getFromUser().getAvatarFilePath());
                this.f47366d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvImageSourceViewHolder.4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (((BaseMessageViewHolder) RecvImageSourceViewHolder.this).mAvatarClickListener != null) {
                            ((BaseMessageViewHolder) RecvImageSourceViewHolder.this).mAvatarClickListener.onAvatarClick(message);
                        }
                    }
                });
            }
            if (d != null && d.isChatWorldType()) {
                this.f47365c.setVisibility(0);
                if (message.getFromUser() != null) {
                    textView = this.f47365c;
                    sb = new StringBuilder();
                    sb.append("");
                    sb.append(message.getFromUser().getDisplayName());
                    textView.setText(sb.toString());
                    return;
                }
                this.f47365c.setText("");
            } else if (d == null || !d.isGrpType()) {
                this.f47365c.setVisibility(8);
            } else {
                this.f47365c.setVisibility(0);
                if (message.getFromUser() != null) {
                    textView = this.f47365c;
                    sb = new StringBuilder();
                    sb.append("");
                    sb.append(message.getFromUser().getDisplayName());
                    textView.setText(sb.toString());
                    return;
                }
                this.f47365c.setText("");
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25897a((RecvImageSourceViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
