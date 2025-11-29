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
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class SendImageSourceViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public ProgressBar aurora_pb_msgitem_sending;
    public LinearLayout ll_ts;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public ImageView messageText;
    public ImageView messageViewedIcon;
    public ImageView messageViewedIconError;

    public SendImageSourceViewHolder(View view) {
        super(view);
    }

    public SendImageSourceViewHolder(View view, boolean z) {
        super(view);
        this.messageBubble = (FrameLayout) view.findViewById(C1528R.C1531id.messageBubble);
        this.ll_ts = (LinearLayout) view.findViewById(C1528R.C1531id.ll_ts);
        this.messageText = (ImageView) view.findViewById(C1528R.C1531id.messageText);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.messageViewedIcon = (ImageView) view.findViewById(C1528R.C1531id.messageViewedIcon);
        this.messageViewedIconError = (ImageView) view.findViewById(C1528R.C1531id.messageViewedIconError);
        this.aurora_pb_msgitem_sending = (ProgressBar) view.findViewById(C1528R.C1531id.aurora_pb_msgitem_sending);
    }

    private void render(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC18987d dVar;
        ComTopic<VxCard> comTopic;
        int i;
        ImageView imageView;
        StringBuilder sb;
        this.messageMeta.setText(JCUIInterface.shortDate(storedMessage.f3987ts));
        this.messageText.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.tinode.tindroid.holder.SendImageSourceViewHolder.1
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
                this.mImageLoader.loadImageMulti(2, this.messageText, sb3);
            } else {
                this.mImageLoader.loadImageMulti(3, this.messageText, sb3);
            }
            this.messageText.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.SendImageSourceViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MessageActivity messageActivity = MessageActivity.f3700t;
                    StoredMessage storedMessage2 = storedMessage;
                    messageActivity.m68550d(storedMessage2 == null ? 0 : storedMessage2.seq);
                }
            });
        }
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            this.messageText.setAlpha(0.1f);
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.holder.SendImageSourceViewHolder.3
                @Override // java.lang.Runnable
                public void run() {
                    SendImageSourceViewHolder.this.messageText.setAlpha(1.0f);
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
                int i2 = storedMessage.status;
                if (i2 != 8) {
                    if (i2 != 2 && i2 != 3) {
                        if (i2 < 4 || comTopic.msgReadCount(storedMessage.seq) <= 0) {
                            this.messageViewedIconError.setVisibility(8);
                            imageView = this.messageViewedIcon;
                            i = C1528R.C1530drawable.jccore_chat_icon_sendsuccess_white_fasong;
                        } else {
                            this.messageViewedIconError.setVisibility(8);
                            imageView = this.messageViewedIcon;
                            i = C1528R.C1530drawable.jccore_chat_icon_sendsuccess_white_readed;
                        }
                        imageView.setImageResource(i);
                        this.aurora_pb_msgitem_sending.setVisibility(8);
                    } else if (comTopic.comtainsSendingKey(storedMessage.f3951id) || comTopic.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                        this.messageViewedIconError.setVisibility(8);
                        this.aurora_pb_msgitem_sending.setVisibility(0);
                        this.messageViewedIcon.setImageResource(C1528R.C1530drawable.jccore_chat_icon_gray_fasong);
                        return;
                    }
                }
                this.messageViewedIconError.setVisibility(0);
                this.messageViewedIcon.setImageDrawable(null);
                this.aurora_pb_msgitem_sending.setVisibility(8);
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((SendImageSourceViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            render(message, storedMessage);
        }
    }
}
