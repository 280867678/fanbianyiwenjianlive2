package com.toad.jccustomer.holder;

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
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerTemplateUtil;
import com.toad.jccustomer.presenter.MessagePresenterImpl;
import com.toad.jccustomer.util.JCCustomerUiUtils;
import com.toad.jccustomer.view.MessageActivity;
import p477jc.customer.p481c.AbstractC18838i;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class SendReplyTextViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public ProgressBar aurora_pb_msgitem_sending;
    public LinearLayout ll_reply;
    public LinearLayout ll_ts;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public TextView messageText;
    public ImageView messageViewedIcon;
    public ImageView messageViewedIconError;
    public TextView reply_content;
    public ImageView reply_head_logo;
    public TextView reply_nickname;

    public SendReplyTextViewHolder(View view) {
        super(view);
    }

    public SendReplyTextViewHolder(View view, boolean z) {
        super(view);
        this.ll_reply = (LinearLayout) view.findViewById(C14030R.C14033id.ll_reply);
        this.messageBubble = (FrameLayout) view.findViewById(C14030R.C14033id.messageBubble);
        this.ll_ts = (LinearLayout) view.findViewById(C14030R.C14033id.ll_ts);
        this.messageText = (TextView) view.findViewById(C14030R.C14033id.messageText);
        this.messageMeta = (TextView) view.findViewById(C14030R.C14033id.messageMeta);
        this.messageViewedIcon = (ImageView) view.findViewById(C14030R.C14033id.messageViewedIcon);
        this.messageViewedIconError = (ImageView) view.findViewById(C14030R.C14033id.messageViewedIconError);
        this.aurora_pb_msgitem_sending = (ProgressBar) view.findViewById(C14030R.C14033id.aurora_pb_msgitem_sending);
        this.reply_nickname = (TextView) view.findViewById(C14030R.C14033id.reply_nickname);
        this.reply_head_logo = (ImageView) view.findViewById(C14030R.C14033id.reply_head_logo);
        this.reply_content = (TextView) view.findViewById(C14030R.C14033id.reply_content);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((SendReplyTextViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            render(message, storedMessage);
        }
    }

    public void render(final MESSAGE message, StoredMessage storedMessage) {
        AbstractC18838i iVar;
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
            TextView textView = this.reply_nickname;
            textView.setText(str + userNickname);
            if (obj != null && !JCCoreHttpInterface.isNull(obj.toString().trim())) {
                TextView textView2 = this.reply_content;
                textView2.setText(str + obj);
                this.reply_head_logo.setVisibility(8);
            } else if (obj2 != null) {
                this.reply_content.setText("[图片]");
                this.reply_head_logo.setVisibility(0);
                ImageLoader imageLoader = this.mImageLoader;
                ImageView imageView2 = this.reply_head_logo;
                imageLoader.loadImageMulti(4, imageView2, str + obj2);
            }
            this.ll_reply.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.holder.SendReplyTextViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Object obj4 = obj3;
                    if (obj4 instanceof Integer) {
                        Integer num = (Integer) obj4;
                        MessageActivity messageActivity = MessageActivity.f48816C;
                        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f48816C.isFinishing()) {
                            MessageActivity.f48816C.m25314a(num.intValue());
                        }
                    }
                }
            });
        }
        String a = JCCustomerUiUtils.m25338a(storedMessage.f3987ts);
        this.messageMeta.setText(a);
        Drafty drafty = storedMessage.content;
        if (!(drafty == null && drafty.txt == null)) {
            str = storedMessage.content.txt;
        }
        resetViewLayout(this.messageText, JCUtil.getStringWidth(a, this.messageMeta.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
        this.messageText.setText(str);
        this.messageBubble.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jccustomer.holder.SendReplyTextViewHolder.2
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
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.holder.SendReplyTextViewHolder.3
                @Override // java.lang.Runnable
                public void run() {
                    ninePatchDrawable.setColorFilter(JCCustomerTemplateUtil.getInstance().getThemeSendMessageColor(), PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(102);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(JCCustomerTemplateUtil.getInstance().getThemeSendMessageColor(), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(102);
        }
        MessageActivity messageActivity = MessageActivity.f48816C;
        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f48816C.isFinishing() && (iVar = MessageActivity.f48816C.f48836s) != null) {
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) iVar;
            if (messagePresenterImpl.f48665a != null) {
                Topic topic = messagePresenterImpl.f48665a;
                int i2 = storedMessage.status;
                if (i2 == 8) {
                    this.messageViewedIconError.setVisibility(0);
                    this.aurora_pb_msgitem_sending.setVisibility(8);
                    this.messageViewedIcon.setImageDrawable(null);
                } else if (i2 == 2 || i2 == 3) {
                    if (topic.comtainsSendingKey(storedMessage.f3951id) || topic.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                        this.messageViewedIconError.setVisibility(8);
                        this.aurora_pb_msgitem_sending.setVisibility(0);
                        imageView = this.messageViewedIcon;
                        i = C14030R.C14032drawable.jccore_chat_icon_gray_fasong;
                        imageView.setImageResource(i);
                    }
                    this.messageViewedIconError.setVisibility(0);
                    this.messageViewedIcon.setImageDrawable(null);
                    this.aurora_pb_msgitem_sending.setVisibility(8);
                } else if (i2 < 4 || topic.msgReadCount(storedMessage.seq) <= 0) {
                    this.messageViewedIconError.setVisibility(8);
                    this.messageViewedIcon.setImageResource(C14030R.C14032drawable.jccore_chat_icon_gray_fasong);
                    this.aurora_pb_msgitem_sending.setVisibility(8);
                } else {
                    this.messageViewedIconError.setVisibility(8);
                    this.aurora_pb_msgitem_sending.setVisibility(8);
                    imageView = this.messageViewedIcon;
                    i = C14030R.C14032drawable.jccore_chat_icon_gray_readed;
                    imageView.setImageResource(i);
                }
            }
        }
    }
}
