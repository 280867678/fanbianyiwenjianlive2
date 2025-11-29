package com.toad.jcchat.holder;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13603c;
import com.toad.jcchat.JCChatTemplateUtil;
import com.toad.jcchat.view.MessageActivity;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class RecvIReplyImageSourceViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    LinearLayout f47309a;

    /* renamed from: b */
    FrameLayout f47310b;

    /* renamed from: c */
    TextView f47311c;

    /* renamed from: d */
    RoundedImageView f47312d;

    /* renamed from: e */
    ImageView f47313e;

    /* renamed from: f */
    ImageView f47314f;

    /* renamed from: g */
    TextView f47315g;

    /* renamed from: h */
    TextView f47316h;

    public RecvIReplyImageSourceViewHolder(View view) {
        super(view);
    }

    public RecvIReplyImageSourceViewHolder(View view, boolean z) {
        super(view);
        this.f47309a = (LinearLayout) view.findViewById(C13465R.C13468id.ll_reply);
        this.f47310b = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47313e = (ImageView) view.findViewById(C13465R.C13468id.messageText);
        this.f47311c = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47312d = (RoundedImageView) view.findViewById(C13465R.C13468id.avatar);
        this.f47314f = (ImageView) view.findViewById(C13465R.C13468id.reply_head_logo);
        this.f47315g = (TextView) view.findViewById(C13465R.C13468id.reply_nickname);
        this.f47316h = (TextView) view.findViewById(C13465R.C13468id.reply_content);
    }

    /* renamed from: a */
    private void m25914a(final MESSAGE message, final StoredMessage storedMessage) {
        String str;
        int i;
        ImageView imageView;
        ImageLoader imageLoader;
        this.f47311c.setText(C13603c.m25918a(storedMessage.f3987ts));
        Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "RP");
        if (!(entityByTp == null || entityByTp.getData() == null)) {
            Object obj = entityByTp.getData().get("text");
            String userNickname = Cache.getTinode().getUserNickname("" + entityByTp.getData().get("to"));
            Object obj2 = entityByTp.getData().get("reVal");
            final Object obj3 = entityByTp.getData().get(TopicDb.COLUMN_NAME_SEQ);
            this.f47315g.setText("" + userNickname);
            if (obj != null && !JCCoreHttpInterface.isNull(obj.toString().trim())) {
                this.f47316h.setText("" + obj);
                this.f47314f.setVisibility(8);
            } else if (obj2 != null) {
                this.f47316h.setText("[图片]");
                this.f47314f.setVisibility(0);
                this.mImageLoader.loadImageMulti(4, this.f47314f, "" + obj2);
            }
            this.f47309a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvIReplyImageSourceViewHolder.1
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
                    imageView = this.f47313e;
                    i = 6;
                } else {
                    imageLoader = this.mImageLoader;
                    imageView = this.f47313e;
                    i = 7;
                }
                imageLoader.loadImageMulti(i, imageView, str);
                this.f47313e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvIReplyImageSourceViewHolder.2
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
            this.f47313e.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.RecvIReplyImageSourceViewHolder.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (((BaseMessageViewHolder) RecvIReplyImageSourceViewHolder.this).mMsgLongClickListener == null) {
                        return true;
                    }
                    ((BaseMessageViewHolder) RecvIReplyImageSourceViewHolder.this).mMsgLongClickListener.onMessageLongClick(RecvIReplyImageSourceViewHolder.this.f47310b, message);
                    return true;
                }
            });
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47310b.getBackground();
            if (storedMessage.isLight()) {
                this.f47313e.setAlpha(0.1f);
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.RecvIReplyImageSourceViewHolder.4
                    @Override // java.lang.Runnable
                    public void run() {
                        RecvIReplyImageSourceViewHolder.this.f47313e.setAlpha(1.0f);
                        ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
                        ninePatchDrawable.setAlpha(255);
                    }
                }, C6676a.f21793f);
            } else {
                ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(255);
            }
            if (message.getFromUser() != null) {
                this.mImageLoader.loadAvatarImage(this.f47312d, message.getFromUser().getAvatarFilePath());
                this.f47312d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvIReplyImageSourceViewHolder.5
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (((BaseMessageViewHolder) RecvIReplyImageSourceViewHolder.this).mAvatarClickListener != null) {
                            ((BaseMessageViewHolder) RecvIReplyImageSourceViewHolder.this).mAvatarClickListener.onAvatarClick(message);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public void m25915a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25914a((RecvIReplyImageSourceViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25915a((RecvIReplyImageSourceViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
