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
import co.tinode.tinodesdk.Tinode;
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
public class SendReplyImageViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    LinearLayout f47450a;

    /* renamed from: b */
    FrameLayout f47451b;

    /* renamed from: c */
    LinearLayout f47452c;

    /* renamed from: d */
    TextView f47453d;

    /* renamed from: e */
    TextView f47454e;

    /* renamed from: f */
    TextView f47455f;

    /* renamed from: g */
    ImageView f47456g;

    /* renamed from: h */
    ImageView f47457h;

    /* renamed from: i */
    ImageView f47458i;

    /* renamed from: j */
    ProgressBar f47459j;

    /* renamed from: k */
    ImageView f47460k;

    public SendReplyImageViewHolder(View view) {
        super(view);
    }

    public SendReplyImageViewHolder(View view, boolean z) {
        super(view);
        this.f47450a = (LinearLayout) view.findViewById(C13465R.C13468id.ll_reply);
        this.f47451b = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47452c = (LinearLayout) view.findViewById(C13465R.C13468id.ll_ts_img);
        this.f47453d = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47456g = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIcon);
        this.f47457h = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIconError);
        this.f47459j = (ProgressBar) view.findViewById(C13465R.C13468id.aurora_pb_msgitem_sending);
        this.f47458i = (ImageView) view.findViewById(C13465R.C13468id.messageText);
        this.f47454e = (TextView) view.findViewById(C13465R.C13468id.reply_nickname);
        this.f47455f = (TextView) view.findViewById(C13465R.C13468id.reply_content);
        this.f47460k = (ImageView) view.findViewById(C13465R.C13468id.reply_head_logo);
    }

    /* renamed from: a */
    public void m25867a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25866a((SendReplyImageViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25866a(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC13506ad adVar;
        int i;
        ImageView imageView;
        Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "RP");
        if (!(entityByTp == null || entityByTp.getData() == null)) {
            Object obj = entityByTp.getData().get("text");
            Tinode tinode = Cache.getTinode();
            String userNickname = tinode.getUserNickname("" + entityByTp.getData().get("to"));
            Object obj2 = entityByTp.getData().get("reVal");
            final Object obj3 = entityByTp.getData().get(TopicDb.COLUMN_NAME_SEQ);
            TextView textView = this.f47454e;
            textView.setText("" + userNickname);
            if (obj != null && !JCCoreHttpInterface.isNull(obj.toString().trim())) {
                TextView textView2 = this.f47455f;
                textView2.setText("" + obj);
                this.f47460k.setVisibility(8);
            } else if (obj2 != null) {
                this.f47455f.setText("[图片]");
                this.f47460k.setVisibility(0);
                ImageLoader imageLoader = this.mImageLoader;
                ImageView imageView2 = this.f47460k;
                imageLoader.loadImageMulti(4, imageView2, "" + obj2);
            }
            this.f47450a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.SendReplyImageViewHolder.1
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
                this.mImageLoader.loadImageMulti(5, this.f47458i, "" + entityByTp2.getData().get("val"));
                this.f47458i.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.SendReplyImageViewHolder.2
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
            this.f47458i.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.SendReplyImageViewHolder.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (((BaseMessageViewHolder) SendReplyImageViewHolder.this).mMsgLongClickListener == null) {
                        return true;
                    }
                    ((BaseMessageViewHolder) SendReplyImageViewHolder.this).mMsgLongClickListener.onMessageLongClick(SendReplyImageViewHolder.this.f47451b, message);
                    return true;
                }
            });
            this.f47453d.setText(C13603c.m25918a(storedMessage.f3987ts));
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47451b.getBackground();
            if (storedMessage.isLight()) {
                this.f47458i.setAlpha(0.1f);
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.SendReplyImageViewHolder.4
                    @Override // java.lang.Runnable
                    public void run() {
                        SendReplyImageViewHolder.this.f47458i.setAlpha(1.0f);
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
                if (i2 == 8) {
                    this.f47457h.setVisibility(0);
                    this.f47459j.setVisibility(8);
                    this.f47456g.setImageDrawable(null);
                } else if (i2 == 2 || i2 == 3) {
                    if (d.comtainsSendingKey(storedMessage.f3951id) || d.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                        this.f47457h.setVisibility(8);
                        this.f47459j.setVisibility(0);
                        imageView = this.f47456g;
                        i = C13465R.C13467drawable.jccore_chat_icon_gray_fasong;
                        imageView.setImageResource(i);
                    }
                    this.f47457h.setVisibility(0);
                    this.f47456g.setImageDrawable(null);
                    this.f47459j.setVisibility(8);
                } else if (i2 < 4 || d.msgReadCount(storedMessage.seq) <= 0) {
                    this.f47457h.setVisibility(8);
                    this.f47456g.setImageResource(C13465R.C13467drawable.jccore_chat_icon_gray_fasong);
                    this.f47459j.setVisibility(8);
                } else {
                    this.f47457h.setVisibility(8);
                    this.f47459j.setVisibility(8);
                    imageView = this.f47456g;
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
        m25867a((SendReplyImageViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
