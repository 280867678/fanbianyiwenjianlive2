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
import co.tinode.tinodesdk.basic.JCUtil;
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
public class SendTxtViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    FrameLayout f47487a;

    /* renamed from: b */
    LinearLayout f47488b;

    /* renamed from: c */
    TextView f47489c;

    /* renamed from: d */
    TextView f47490d;

    /* renamed from: e */
    ImageView f47491e;

    /* renamed from: f */
    ImageView f47492f;

    /* renamed from: g */
    ProgressBar f47493g;

    public SendTxtViewHolder(View view) {
        super(view);
    }

    public SendTxtViewHolder(View view, boolean z) {
        super(view);
        this.f47487a = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47488b = (LinearLayout) view.findViewById(C13465R.C13468id.ll_ts);
        this.f47489c = (TextView) view.findViewById(C13465R.C13468id.messageText);
        this.f47490d = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47491e = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIcon);
        this.f47492f = (ImageView) view.findViewById(C13465R.C13468id.messageViewedIconError);
        this.f47493g = (ProgressBar) view.findViewById(C13465R.C13468id.aurora_pb_msgitem_sending);
    }

    /* renamed from: a */
    public void m25859a(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            m25858a((SendTxtViewHolder<MESSAGE>) message, storedMessage);
        }
    }

    /* renamed from: a */
    public void m25858a(final MESSAGE message, StoredMessage storedMessage) {
        AbstractC13506ad adVar;
        int i;
        ImageView imageView;
        String a = C13603c.m25918a(storedMessage.f3987ts);
        this.f47490d.setText(a);
        Drafty drafty = storedMessage.content;
        String str = (drafty == null && drafty.txt == null) ? "" : storedMessage.content.txt;
        resetViewLayout(this.f47489c, JCUtil.getStringWidth(a, this.f47490d.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
        this.f47489c.setText(str);
        this.f47489c.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.SendTxtViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) SendTxtViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) SendTxtViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47487a.getBackground();
        if (storedMessage.isLight()) {
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.SendTxtViewHolder.2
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
                this.f47492f.setVisibility(0);
                this.f47493g.setVisibility(8);
                this.f47491e.setImageDrawable(null);
            } else if (i2 == 2 || i2 == 3) {
                if (d.comtainsSendingKey(storedMessage.f3951id) || d.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                    this.f47492f.setVisibility(8);
                    this.f47493g.setVisibility(0);
                    imageView = this.f47491e;
                    i = C13465R.C13467drawable.jccore_chat_icon_gray_fasong;
                    imageView.setImageResource(i);
                }
                this.f47492f.setVisibility(0);
                this.f47491e.setImageDrawable(null);
                this.f47493g.setVisibility(8);
            } else if (i2 < 4 || d.msgReadCount(storedMessage.seq) <= 0) {
                this.f47492f.setVisibility(8);
                this.f47491e.setImageResource(C13465R.C13467drawable.jccore_chat_icon_gray_fasong);
                this.f47493g.setVisibility(8);
            } else {
                this.f47492f.setVisibility(8);
                this.f47493g.setVisibility(8);
                imageView = this.f47491e;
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
        m25859a((SendTxtViewHolder<MESSAGE>) ((IMessage) obj), i);
    }
}
