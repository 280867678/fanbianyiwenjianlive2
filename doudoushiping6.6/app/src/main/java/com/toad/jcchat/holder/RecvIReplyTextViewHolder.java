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
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.JCUtil;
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
public class RecvIReplyTextViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    LinearLayout f47347a;

    /* renamed from: b */
    FrameLayout f47348b;

    /* renamed from: c */
    TextView f47349c;

    /* renamed from: d */
    TextView f47350d;

    /* renamed from: e */
    RoundedImageView f47351e;

    /* renamed from: f */
    ImageView f47352f;

    /* renamed from: g */
    TextView f47353g;

    /* renamed from: h */
    TextView f47354h;

    public RecvIReplyTextViewHolder(View view) {
        super(view);
    }

    public RecvIReplyTextViewHolder(View view, boolean z) {
        super(view);
        this.f47347a = (LinearLayout) view.findViewById(C13465R.C13468id.ll_reply);
        this.f47348b = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47349c = (TextView) view.findViewById(C13465R.C13468id.messageText);
        this.f47350d = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47351e = (RoundedImageView) view.findViewById(C13465R.C13468id.avatar);
        this.f47352f = (ImageView) view.findViewById(C13465R.C13468id.reply_head_logo);
        this.f47353g = (TextView) view.findViewById(C13465R.C13468id.reply_nickname);
        this.f47354h = (TextView) view.findViewById(C13465R.C13468id.reply_content);
    }

    /* renamed from: a */
    public void m25903a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25902a((RecvIReplyTextViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25902a(final MESSAGE message, StoredMessage storedMessage) {
        Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "RP");
        String str = "";
        if (!(entityByTp == null || entityByTp.getData() == null)) {
            Object obj = entityByTp.getData().get("text");
            Tinode tinode = Cache.getTinode();
            String userNickname = tinode.getUserNickname(str + entityByTp.getData().get("to"));
            Object obj2 = entityByTp.getData().get("reVal");
            final Object obj3 = entityByTp.getData().get(TopicDb.COLUMN_NAME_SEQ);
            TextView textView = this.f47353g;
            textView.setText(str + userNickname);
            if (obj != null && !JCCoreHttpInterface.isNull(obj.toString().trim())) {
                TextView textView2 = this.f47354h;
                textView2.setText(str + obj);
                this.f47352f.setVisibility(8);
            } else if (obj2 != null) {
                this.f47354h.setText("[图片]");
                this.f47352f.setVisibility(0);
                ImageLoader imageLoader = this.mImageLoader;
                ImageView imageView = this.f47352f;
                imageLoader.loadImageMulti(4, imageView, str + obj2);
            }
            this.f47347a.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvIReplyTextViewHolder.1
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
        this.f47350d.setText(a);
        Drafty drafty = storedMessage.content;
        if (!(drafty == null && drafty.txt == null)) {
            str = storedMessage.content.txt;
        }
        resetViewLayout(this.f47349c, JCUtil.getStringWidth(a, this.f47350d.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
        this.f47349c.setText(str);
        this.f47348b.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.RecvIReplyTextViewHolder.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) RecvIReplyTextViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) RecvIReplyTextViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47348b.getBackground();
        if (storedMessage.isLight()) {
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.RecvIReplyTextViewHolder.3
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
            this.mImageLoader.loadAvatarImage(this.f47351e, message.getFromUser().getAvatarFilePath());
            this.f47351e.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.holder.RecvIReplyTextViewHolder.4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (((BaseMessageViewHolder) RecvIReplyTextViewHolder.this).mAvatarClickListener != null) {
                        ((BaseMessageViewHolder) RecvIReplyTextViewHolder.this).mAvatarClickListener.onAvatarClick(message);
                    }
                }
            });
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* synthetic */ void onBind(Object obj, int i) {
        m25903a((RecvIReplyTextViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
