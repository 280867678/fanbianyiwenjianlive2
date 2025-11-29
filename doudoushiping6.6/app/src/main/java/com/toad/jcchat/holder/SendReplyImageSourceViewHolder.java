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
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13603c;
import com.toad.jcchat.JCChatTemplateUtil;
import com.toad.jcchat.p398b.AbstractC13506ad;
import com.toad.jcchat.view.MessageActivity;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class SendReplyImageSourceViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    LinearLayout f47430a;

    /* renamed from: b */
    FrameLayout f47431b;

    /* renamed from: c */
    LinearLayout f47432c;

    /* renamed from: d */
    TextView f47433d;

    /* renamed from: e */
    TextView f47434e;

    /* renamed from: f */
    TextView f47435f;

    /* renamed from: g */
    ImageView f47436g;

    /* renamed from: h */
    ImageView f47437h;

    /* renamed from: i */
    ProgressBar f47438i;

    /* renamed from: j */
    ImageView f47439j;

    /* renamed from: k */
    ImageView f47440k;

    public SendReplyImageSourceViewHolder(View view) {
        super(view);
    }

    public SendReplyImageSourceViewHolder(View view, boolean z) {
        super(view);
        this.f47430a = (LinearLayout) view.findViewById(C13465R.C13468id.ll_reply);
        this.f47438i = (ProgressBar) view.findViewById(C13465R.C13468id.aurora_pb_msgitem_sending);
        this.f47439j = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIcon);
        this.f47440k = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIconError);
        this.f47431b = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47432c = (LinearLayout) view.findViewById(C13465R.C13468id.ll_ts_img);
        this.f47433d = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47436g = (ImageView) view.findViewById(C13465R.C13468id.messageText);
        this.f47434e = (TextView) view.findViewById(C13465R.C13468id.reply_nickname);
        this.f47435f = (TextView) view.findViewById(C13465R.C13468id.reply_content);
        this.f47437h = (ImageView) view.findViewById(C13465R.C13468id.reply_head_logo);
    }

    /* renamed from: a */
    public void m25871a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25870a((SendReplyImageSourceViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25870a(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC13506ad adVar;
        int i;
        ImageView imageView;
        String str;
        int i2;
        ImageView imageView2;
        ImageLoader imageLoader;
        this.f47433d.setText(C13603c.m25918a(storedMessage.f3987ts));
        Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "RP");
        if (!(entityByTp == null || entityByTp.getData() == null)) {
            Object obj = entityByTp.getData().get("text");
            String userNickname = Cache.getTinode().getUserNickname("" + entityByTp.getData().get("to"));
            Object obj2 = entityByTp.getData().get("reVal");
            final Object obj3 = entityByTp.getData().get(TopicDb.COLUMN_NAME_SEQ);
            this.f47434e.setText("" + userNickname);
            if (obj != null && !JCCoreHttpInterface.isNull(obj.toString().trim())) {
                this.f47435f.setText("" + obj);
                this.f47437h.setVisibility(8);
            } else if (obj2 != null) {
                this.f47435f.setText("[图片]");
                this.f47437h.setVisibility(0);
                this.mImageLoader.loadImageMulti(4, this.f47437h, "" + obj2);
            }
            this.f47430a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.SendReplyImageSourceViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Object obj4 = obj3;
                    if (obj4 instanceof Integer) {
                        Integer num = (Integer) obj4;
                        MessageActivity messageActivity = MessageActivity.f48025a;
                        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f48025a.isFinishing()) {
                            MessageActivity.f48025a.m25665d(num.intValue());
                        }
                    }
                }
            });
        }
        final Topic d = MessageActivity.f48025a.f48031f.mo25984d();
        if (d != null) {
            Drafty.Entity entityByTp2 = SpanFormatter.getEntityByTp(storedMessage, "IM");
            if (!(entityByTp2 == null || entityByTp2.getData() == null)) {
                if (("" + entityByTp2.getData().get("ref")).startsWith("file")) {
                    str = "" + entityByTp2.getData().get("ref");
                } else {
                    str = Cache.getTinode().getBaseUrlStr() + entityByTp2.getData().get("ref");
                }
                if (str.startsWith("file")) {
                    imageLoader = this.mImageLoader;
                    imageView2 = this.f47436g;
                    i2 = 6;
                } else {
                    imageLoader = this.mImageLoader;
                    imageView2 = this.f47436g;
                    i2 = 7;
                }
                imageLoader.loadImageMulti(i2, imageView2, str);
                this.f47436g.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.SendReplyImageSourceViewHolder.2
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
            this.f47431b.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.SendReplyImageSourceViewHolder.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (((BaseMessageViewHolder) SendReplyImageSourceViewHolder.this).mMsgLongClickListener == null) {
                        return true;
                    }
                    ((BaseMessageViewHolder) SendReplyImageSourceViewHolder.this).mMsgLongClickListener.onMessageLongClick(SendReplyImageSourceViewHolder.this.f47431b, message);
                    return true;
                }
            });
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47431b.getBackground();
            if (storedMessage.isLight()) {
                this.f47436g.setAlpha(0.1f);
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.SendReplyImageSourceViewHolder.4
                    @Override // java.lang.Runnable
                    public void run() {
                        SendReplyImageSourceViewHolder.this.f47436g.setAlpha(1.0f);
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
                int i3 = storedMessage.status;
                if (i3 == 8) {
                    this.f47440k.setVisibility(0);
                    this.f47438i.setVisibility(8);
                    this.f47439j.setImageDrawable(null);
                } else if (i3 == 2 || i3 == 3) {
                    if (d.comtainsSendingKey(storedMessage.f3951id) || d.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                        this.f47440k.setVisibility(8);
                        this.f47438i.setVisibility(0);
                        imageView = this.f47439j;
                        i = C13465R.C13467drawable.jccore_chat_icon_gray_fasong;
                        imageView.setImageResource(i);
                    }
                    this.f47440k.setVisibility(0);
                    this.f47439j.setImageDrawable(null);
                    this.f47438i.setVisibility(8);
                } else if (i3 < 4 || d.msgReadCount(storedMessage.seq) <= 0) {
                    this.f47440k.setVisibility(8);
                    this.f47439j.setImageResource(C13465R.C13467drawable.jccore_chat_icon_gray_fasong);
                    this.f47438i.setVisibility(8);
                } else {
                    this.f47440k.setVisibility(8);
                    this.f47438i.setVisibility(8);
                    imageView = this.f47439j;
                    i = C13465R.C13467drawable.jccore_chat_icon_gray_readed;
                    imageView.setImageResource(i);
                }
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25871a((SendReplyImageSourceViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
