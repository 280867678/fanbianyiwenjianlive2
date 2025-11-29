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
import co.tinode.tinodesdk.ComTopic;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18987d;

/* loaded from: classes2.dex */
public class SendTxtViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public ProgressBar aurora_pb_msgitem_sending;
    public LinearLayout ll_ts;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public TextView messageText;
    public ImageView messageViewedIcon;
    public ImageView messageViewedIconError;

    public SendTxtViewHolder(View view) {
        super(view);
    }

    public SendTxtViewHolder(View view, boolean z) {
        super(view);
        this.messageBubble = (FrameLayout) view.findViewById(C1528R.C1531id.messageBubble);
        this.ll_ts = (LinearLayout) view.findViewById(C1528R.C1531id.ll_ts);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.messageViewedIcon = (ImageView) view.findViewById(C1528R.C1531id.messageViewedIcon);
        this.messageViewedIconError = (ImageView) view.findViewById(C1528R.C1531id.messageViewedIconError);
        this.aurora_pb_msgitem_sending = (ProgressBar) view.findViewById(C1528R.C1531id.aurora_pb_msgitem_sending);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((SendTxtViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            render(message, storedMessage);
        }
    }

    public void render(final MESSAGE message, StoredMessage storedMessage) {
        AbstractC18987d dVar;
        ComTopic<VxCard> comTopic;
        int i;
        ImageView imageView;
        String shortDate = JCUIInterface.shortDate(storedMessage.f3987ts);
        this.messageMeta.setText(shortDate);
        resetViewLayout(this.messageText, JCUtil.getStringWidth(shortDate, this.messageMeta.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
        TextView textView = this.messageText;
        String str = "";
        if (storedMessage.content != null) {
            str = str + storedMessage.content.txt;
        }
        textView.setText(str);
        this.messageText.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.tinode.tindroid.holder.SendTxtViewHolder.1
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
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.holder.SendTxtViewHolder.2
                @Override // java.lang.Runnable
                public void run() {
                    ninePatchDrawable.setColorFilter(JCUITemplateUtil.getInstance().getThemeSendMessageColor(), PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(102);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(JCUITemplateUtil.getInstance().getThemeSendMessageColor(), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(102);
        }
        MessageActivity messageActivity = MessageActivity.f3700t;
        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f3700t.isFinishing() && (dVar = MessageActivity.f3700t.f3704d) != null) {
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) dVar;
            if (messagePresenterImpl.f3905g != null && (comTopic = messagePresenterImpl.f3905g) != null) {
                int i2 = storedMessage.status;
                if (i2 != 8) {
                    if (i2 == 2 || i2 == 3) {
                        if (comTopic.comtainsSendingKey(storedMessage.f3951id) || comTopic.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                            this.messageViewedIconError.setVisibility(8);
                            this.aurora_pb_msgitem_sending.setVisibility(0);
                            imageView = this.messageViewedIcon;
                            i = C1528R.C1530drawable.jccore_chat_icon_gray_fasong;
                        }
                    } else if (i2 < 4 || comTopic.msgReadCount(storedMessage.seq) <= 0) {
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
