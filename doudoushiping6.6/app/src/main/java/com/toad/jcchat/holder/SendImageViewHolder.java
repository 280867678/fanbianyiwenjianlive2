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
public class SendImageViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    FrameLayout f47416a;

    /* renamed from: b */
    LinearLayout f47417b;

    /* renamed from: c */
    TextView f47418c;

    /* renamed from: d */
    ImageView f47419d;

    /* renamed from: e */
    ImageView f47420e;

    /* renamed from: f */
    ImageView f47421f;

    /* renamed from: g */
    ProgressBar f47422g;

    public SendImageViewHolder(View view) {
        super(view);
    }

    public SendImageViewHolder(View view, boolean z) {
        super(view);
        this.f47416a = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47417b = (LinearLayout) view.findViewById(C13465R.C13468id.ll_ts);
        this.f47421f = (ImageView) view.findViewById(C13465R.C13468id.messageText);
        this.f47418c = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47419d = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIcon);
        this.f47420e = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIconError);
        this.f47422g = (ProgressBar) view.findViewById(C13465R.C13468id.aurora_pb_msgitem_sending);
    }

    /* renamed from: a */
    public void m25875a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25874a((SendImageViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25874a(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC13506ad adVar;
        int i;
        ImageView imageView;
        this.f47418c.setText(C13603c.m25918a(storedMessage.f3987ts));
        this.f47421f.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.SendImageViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) SendImageViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) SendImageViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        final Topic d = MessageActivity.f48025a.f48031f.mo25984d();
        if (d != null) {
            Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "IM");
            if (!(entityByTp == null || entityByTp.getData() == null)) {
                this.mImageLoader.loadImageMulti(1, this.f47421f, "" + entityByTp.getData().get("val"));
                this.f47421f.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.SendImageViewHolder.2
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
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47416a.getBackground();
            if (storedMessage.isLight()) {
                this.f47421f.setAlpha(0.1f);
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.SendImageViewHolder.3
                    @Override // java.lang.Runnable
                    public void run() {
                        SendImageViewHolder.this.f47421f.setAlpha(1.0f);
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
                            this.f47420e.setVisibility(8);
                            imageView = this.f47419d;
                            i = C13465R.C13467drawable.jccore_chat_icon_sendsuccess_white_fasong;
                        } else {
                            this.f47420e.setVisibility(8);
                            imageView = this.f47419d;
                            i = C13465R.C13467drawable.jccore_chat_icon_sendsuccess_white_readed;
                        }
                        imageView.setImageResource(i);
                        this.f47422g.setVisibility(8);
                    } else if (d.comtainsSendingKey(storedMessage.f3951id) || d.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                        this.f47420e.setVisibility(8);
                        this.f47422g.setVisibility(0);
                        this.f47419d.setImageResource(C13465R.C13467drawable.jccore_chat_icon_gray_fasong);
                        return;
                    }
                }
                this.f47420e.setVisibility(0);
                this.f47419d.setImageDrawable(null);
                this.f47422g.setVisibility(8);
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25875a((SendImageViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
