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
import co.tinode.tinodesdk.basic.JCUtil;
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
public class SendReplyTextViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    LinearLayout f47470a;

    /* renamed from: b */
    FrameLayout f47471b;

    /* renamed from: c */
    LinearLayout f47472c;

    /* renamed from: d */
    TextView f47473d;

    /* renamed from: e */
    TextView f47474e;

    /* renamed from: f */
    TextView f47475f;

    /* renamed from: g */
    TextView f47476g;

    /* renamed from: h */
    ImageView f47477h;

    /* renamed from: i */
    ImageView f47478i;

    /* renamed from: j */
    ImageView f47479j;

    /* renamed from: k */
    ProgressBar f47480k;

    public SendReplyTextViewHolder(View view) {
        super(view);
    }

    public SendReplyTextViewHolder(View view, boolean z) {
        super(view);
        this.f47470a = (LinearLayout) view.findViewById(C13465R.C13468id.ll_reply);
        this.f47471b = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47472c = (LinearLayout) view.findViewById(C13465R.C13468id.ll_ts);
        this.f47473d = (TextView) view.findViewById(C13465R.C13468id.messageText);
        this.f47474e = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47477h = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIcon);
        this.f47478i = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIconError);
        this.f47480k = (ProgressBar) view.findViewById(C13465R.C13468id.aurora_pb_msgitem_sending);
        this.f47475f = (TextView) view.findViewById(C13465R.C13468id.reply_nickname);
        this.f47479j = (ImageView) view.findViewById(C13465R.C13468id.reply_head_logo);
        this.f47476g = (TextView) view.findViewById(C13465R.C13468id.reply_content);
    }

    /* renamed from: a */
    public void m25863a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25862a((SendReplyTextViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25862a(final MESSAGE message, StoredMessage storedMessage) {
        AbstractC13506ad adVar;
        int i;
        ImageView imageView;
        Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "RP");
        String str = "";
        if (!(entityByTp == null || entityByTp.getData() == null)) {
            Object obj = entityByTp.getData().get("text");
            Tinode tinode = Cache.getTinode();
            String userNickname = tinode.getUserNickname(str + entityByTp.getData().get("to"));
            Object obj2 = entityByTp.getData().get("reVal");
            final Object obj3 = entityByTp.getData().get(TopicDb.COLUMN_NAME_SEQ);
            TextView textView = this.f47475f;
            textView.setText(str + userNickname);
            if (obj != null && !JCCoreHttpInterface.isNull(obj.toString().trim())) {
                TextView textView2 = this.f47476g;
                textView2.setText(str + obj);
                this.f47479j.setVisibility(8);
            } else if (obj2 != null) {
                this.f47476g.setText("[图片]");
                this.f47479j.setVisibility(0);
                ImageLoader imageLoader = this.mImageLoader;
                ImageView imageView2 = this.f47479j;
                imageLoader.loadImageMulti(4, imageView2, str + obj2);
            }
            this.f47470a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.SendReplyTextViewHolder.1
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
        String a = C13603c.m25918a(storedMessage.f3987ts);
        this.f47474e.setText(a);
        Drafty drafty = storedMessage.content;
        if (!(drafty == null && drafty.txt == null)) {
            str = storedMessage.content.txt;
        }
        resetViewLayout(this.f47473d, JCUtil.getStringWidth(a, this.f47474e.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
        this.f47473d.setText(str);
        this.f47471b.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.SendReplyTextViewHolder.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) SendReplyTextViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) SendReplyTextViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47471b.getBackground();
        if (storedMessage.isLight()) {
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.SendReplyTextViewHolder.3
                @Override // java.lang.Runnable
                public void run() {
                    ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26116e(), PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(102);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26116e(), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(102);
        }
        MessageActivity messageActivity = MessageActivity.f48025a;
        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f48025a.isFinishing() && (adVar = MessageActivity.f48025a.f48031f) != null && adVar.mo25984d() != null) {
            Topic d = MessageActivity.f48025a.f48031f.mo25984d();
            int i2 = storedMessage.status;
            if (i2 == 8) {
                this.f47478i.setVisibility(0);
                this.f47480k.setVisibility(8);
                this.f47477h.setImageDrawable(null);
            } else if (i2 == 2 || i2 == 3) {
                if (d.comtainsSendingKey(storedMessage.f3951id) || d.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                    this.f47478i.setVisibility(8);
                    this.f47480k.setVisibility(0);
                    imageView = this.f47477h;
                    i = C13465R.C13467drawable.jccore_chat_icon_gray_fasong;
                    imageView.setImageResource(i);
                }
                this.f47478i.setVisibility(0);
                this.f47477h.setImageDrawable(null);
                this.f47480k.setVisibility(8);
            } else if (i2 < 4 || d.msgReadCount(storedMessage.seq) <= 0) {
                this.f47478i.setVisibility(8);
                this.f47477h.setImageResource(C13465R.C13467drawable.jccore_chat_icon_gray_fasong);
                this.f47480k.setVisibility(8);
            } else {
                this.f47478i.setVisibility(8);
                this.f47480k.setVisibility(8);
                imageView = this.f47477h;
                i = C13465R.C13467drawable.jccore_chat_icon_gray_readed;
                imageView.setImageResource(i);
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25863a((SendReplyTextViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
