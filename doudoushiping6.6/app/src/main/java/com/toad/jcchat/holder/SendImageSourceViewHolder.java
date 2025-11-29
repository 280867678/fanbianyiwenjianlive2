package com.toad.jcchat.holder;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13603c;
import com.toad.jcchat.JCChatTemplateUtil;
import com.toad.jcchat.p398b.AbstractC13506ad;
import com.toad.jcchat.view.MessageActivity;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class SendImageSourceViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    FrameLayout f47402a;

    /* renamed from: b */
    LinearLayout f47403b;

    /* renamed from: c */
    TextView f47404c;

    /* renamed from: d */
    ImageView f47405d;

    /* renamed from: e */
    ImageView f47406e;

    /* renamed from: f */
    ImageView f47407f;

    /* renamed from: g */
    ProgressBar f47408g;

    public SendImageSourceViewHolder(View view) {
        super(view);
    }

    public SendImageSourceViewHolder(View view, boolean z) {
        super(view);
        this.f47402a = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47403b = (LinearLayout) view.findViewById(C13465R.C13468id.ll_ts);
        this.f47407f = (ImageView) view.findViewById(C13465R.C13468id.messageText);
        this.f47404c = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47405d = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIcon);
        this.f47406e = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIconError);
        this.f47408g = (ProgressBar) view.findViewById(C13465R.C13468id.aurora_pb_msgitem_sending);
    }

    /* renamed from: a */
    private void m25878a(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC13506ad adVar;
        int i;
        ImageView imageView;
        StringBuilder sb;
        this.f47404c.setText(C13603c.m25918a(storedMessage.f3987ts));
        this.f47407f.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.SendImageSourceViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) SendImageSourceViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) SendImageSourceViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        final Topic d = MessageActivity.f48025a.f48031f.mo25984d();
        if (d != null) {
            Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "IM");
            if (!(entityByTp == null || entityByTp.getData() == null)) {
                StringBuilder sb2 = new StringBuilder();
                String str = "";
                sb2.append(str);
                sb2.append(entityByTp.getData().get("ref"));
                if (sb2.toString().startsWith("file")) {
                    sb = new StringBuilder();
                } else {
                    sb = new StringBuilder();
                    str = Cache.getTinode().getBaseUrlStr();
                }
                sb.append(str);
                sb.append(entityByTp.getData().get("ref"));
                String sb3 = sb.toString();
                if (sb3.startsWith("file")) {
                    this.mImageLoader.loadImageMulti(2, this.f47407f, sb3);
                } else {
                    this.mImageLoader.loadImageMulti(3, this.f47407f, sb3);
                }
                this.f47407f.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.SendImageSourceViewHolder.2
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
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47402a.getBackground();
            if (storedMessage.isLight()) {
                this.f47407f.setAlpha(0.1f);
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.SendImageSourceViewHolder.3
                    @Override // java.lang.Runnable
                    public void run() {
                        SendImageSourceViewHolder.this.f47407f.setAlpha(1.0f);
                        ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26116e(), PorterDuff.Mode.SRC_ATOP);
                        ninePatchDrawable.setAlpha(255);
                    }
                }, C6676a.f21793f);
            } else {
                ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26116e(), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(255);
            }
            MessageActivity messageActivity = MessageActivity.f48025a;
            if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f48025a.isFinishing() && (adVar = MessageActivity.f48025a.f48031f) != null && adVar.mo25984d() != null) {
                int i2 = storedMessage.status;
                if (i2 != 8) {
                    if (i2 != 2 && i2 != 3) {
                        if (i2 < 4 || d.msgReadCount(storedMessage.seq) <= 0) {
                            this.f47406e.setVisibility(8);
                            imageView = this.f47405d;
                            i = C13465R.C13467drawable.jccore_chat_icon_sendsuccess_white_fasong;
                        } else {
                            this.f47406e.setVisibility(8);
                            imageView = this.f47405d;
                            i = C13465R.C13467drawable.jccore_chat_icon_sendsuccess_white_readed;
                        }
                        imageView.setImageResource(i);
                        this.f47408g.setVisibility(8);
                    } else if (d.comtainsSendingKey(storedMessage.f3951id) || d.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                        this.f47406e.setVisibility(8);
                        this.f47408g.setVisibility(0);
                        this.f47405d.setImageResource(C13465R.C13467drawable.jccore_chat_icon_gray_fasong);
                        return;
                    }
                }
                this.f47406e.setVisibility(0);
                this.f47405d.setImageDrawable(null);
                this.f47408g.setVisibility(8);
            }
        }
    }

    /* renamed from: a */
    public void m25879a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25878a((SendImageSourceViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25879a((SendImageSourceViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
