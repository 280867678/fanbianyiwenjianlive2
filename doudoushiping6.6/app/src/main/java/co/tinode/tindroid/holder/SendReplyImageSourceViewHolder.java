package co.tinode.tindroid.holder;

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
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.ComTopic;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.android.exoplayer2.trackselection.C6676a;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class SendReplyImageSourceViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public ProgressBar aurora_pb_msgitem_sending;
    public LinearLayout ll_reply;
    public LinearLayout ll_ts;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public ImageView messageText;
    public ImageView messageViewedIcon;
    public ImageView messageViewedIconError;
    public TextView reply_content;
    public ImageView reply_head_logo;
    public TextView reply_nickname;

    public SendReplyImageSourceViewHolder(View view) {
        super(view);
    }

    public SendReplyImageSourceViewHolder(View view, boolean z) {
        super(view);
        this.ll_reply = (LinearLayout) view.findViewById(C1528R.C1531id.ll_reply);
        this.aurora_pb_msgitem_sending = (ProgressBar) view.findViewById(C1528R.C1531id.aurora_pb_msgitem_sending);
        this.messageViewedIcon = (ImageView) view.findViewById(C1528R.C1531id.messageViewedIcon);
        this.messageViewedIconError = (ImageView) view.findViewById(C1528R.C1531id.messageViewedIconError);
        this.messageBubble = (FrameLayout) view.findViewById(C1528R.C1531id.messageBubble);
        this.ll_ts = (LinearLayout) view.findViewById(C1528R.C1531id.ll_ts_img);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.messageText = (ImageView) view.findViewById(C1528R.C1531id.messageText);
        this.reply_nickname = (TextView) view.findViewById(C1528R.C1531id.reply_nickname);
        this.reply_content = (TextView) view.findViewById(C1528R.C1531id.reply_content);
        this.reply_head_logo = (ImageView) view.findViewById(C1528R.C1531id.reply_head_logo);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((SendReplyImageSourceViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            render(message, storedMessage);
        }
    }

    public void render(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC18987d dVar;
        ComTopic<VxCard> comTopic;
        int i;
        ImageView imageView;
        String str;
        int i2;
        ImageView imageView2;
        ImageLoader imageLoader;
        this.messageMeta.setText(JCUIInterface.shortDate(storedMessage.f3987ts));
        Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "RP");
        if (!(entityByTp == null || entityByTp.getData() == null)) {
            Object obj = entityByTp.getData().get("text");
            String userNickname = Cache.getTinode().getUserNickname("" + entityByTp.getData().get("to"));
            Object obj2 = entityByTp.getData().get("reVal");
            final Object obj3 = entityByTp.getData().get(TopicDb.COLUMN_NAME_SEQ);
            this.reply_nickname.setText("" + userNickname);
            if (obj != null && !JCCoreHttpInterface.isNull(obj.toString().trim())) {
                this.reply_content.setText("" + obj);
                this.reply_head_logo.setVisibility(8);
            } else if (obj2 != null) {
                this.reply_content.setText("[图片]");
                this.reply_head_logo.setVisibility(0);
                this.mImageLoader.loadImageMulti(4, this.reply_head_logo, "" + obj2);
            }
            this.ll_reply.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.SendReplyImageSourceViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Object obj4 = obj3;
                    if (obj4 instanceof Integer) {
                        Integer num = (Integer) obj4;
                        MessageActivity messageActivity = MessageActivity.f3700t;
                        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f3700t.isFinishing()) {
                            MessageActivity.f3700t.m68563a(num.intValue());
                        }
                    }
                }
            });
        }
        Drafty.Entity entityByTp2 = SpanFormatter.getEntityByTp(storedMessage, "IM");
        if (!(entityByTp2 == null || entityByTp2.getData() == null)) {
            if (("" + entityByTp2.getData().get("ref")).startsWith("file")) {
                str = "" + entityByTp2.getData().get("ref");
            } else {
                str = Cache.getTinode().getBaseUrlStr() + entityByTp2.getData().get("ref");
            }
            if (str.startsWith("file")) {
                imageLoader = this.mImageLoader;
                imageView2 = this.messageText;
                i2 = 6;
            } else {
                imageLoader = this.mImageLoader;
                imageView2 = this.messageText;
                i2 = 7;
            }
            imageLoader.loadImageMulti(i2, imageView2, str);
            this.messageText.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.SendReplyImageSourceViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MessageActivity messageActivity = MessageActivity.f3700t;
                    StoredMessage storedMessage2 = storedMessage;
                    messageActivity.m68550d(storedMessage2 == null ? 0 : storedMessage2.seq);
                }
            });
        }
        this.messageBubble.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.tinode.tindroid.holder.SendReplyImageSourceViewHolder.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) SendReplyImageSourceViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) SendReplyImageSourceViewHolder.this).mMsgLongClickListener.onMessageLongClick(SendReplyImageSourceViewHolder.this.messageBubble, message);
                return true;
            }
        });
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            this.messageText.setAlpha(0.1f);
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.holder.SendReplyImageSourceViewHolder.4
                @Override // java.lang.Runnable
                public void run() {
                    SendReplyImageSourceViewHolder.this.messageText.setAlpha(1.0f);
                    ninePatchDrawable.setColorFilter(JCUITemplateUtil.getInstance().getThemeSendMessageColor(), PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(255);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(JCUITemplateUtil.getInstance().getThemeSendMessageColor(), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(255);
        }
        MessageActivity messageActivity = MessageActivity.f3700t;
        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f3700t.isFinishing() && (dVar = MessageActivity.f3700t.f3704d) != null) {
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) dVar;
            if (messagePresenterImpl.f3905g != null && (comTopic = messagePresenterImpl.f3905g) != null) {
                int i3 = storedMessage.status;
                if (i3 != 8) {
                    if (i3 == 2 || i3 == 3) {
                        if (comTopic.comtainsSendingKey(storedMessage.f3951id) || comTopic.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                            this.messageViewedIconError.setVisibility(8);
                            this.aurora_pb_msgitem_sending.setVisibility(0);
                            imageView = this.messageViewedIcon;
                            i = C1528R.C1530drawable.jccore_chat_icon_gray_fasong;
                        }
                    } else if (i3 < 4 || comTopic.msgReadCount(storedMessage.seq) <= 0) {
                        this.messageViewedIconError.setVisibility(8);
                        this.messageViewedIcon.setImageResource(C1528R.C1530drawable.jccore_chat_icon_gray_fasong);
                        this.aurora_pb_msgitem_sending.setVisibility(8);
                        return;
                    } else {
                        this.messageViewedIconError.setVisibility(8);
                        this.aurora_pb_msgitem_sending.setVisibility(8);
                        imageView = this.messageViewedIcon;
                        i = C1528R.C1530drawable.jccore_chat_icon_gray_readed;
                    }
                    imageView.setImageResource(i);
                    return;
                }
                this.messageViewedIconError.setVisibility(0);
                this.aurora_pb_msgitem_sending.setVisibility(8);
                this.messageViewedIcon.setImageDrawable(null);
            }
        }
    }
}
