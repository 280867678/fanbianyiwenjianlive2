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
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerTemplateUtil;
import com.toad.jccustomer.presenter.MessagePresenterImpl;
import com.toad.jccustomer.util.JCCustomerUiUtils;
import com.toad.jccustomer.view.MessageActivity;
import p477jc.customer.p481c.AbstractC18838i;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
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
        this.messageBubble = (FrameLayout) view.findViewById(C14030R.C14033id.messageBubble);
        this.ll_ts = (LinearLayout) view.findViewById(C14030R.C14033id.ll_ts);
        this.messageText = (ImageView) view.findViewById(C14030R.C14033id.messageText);
        this.messageMeta = (TextView) view.findViewById(C14030R.C14033id.messageMeta);
        this.messageViewedIcon = (ImageView) view.findViewById(C14030R.C14033id.messageViewedIcon);
        this.messageViewedIconError = (ImageView) view.findViewById(C14030R.C14033id.messageViewedIconError);
        this.aurora_pb_msgitem_sending = (ProgressBar) view.findViewById(C14030R.C14033id.aurora_pb_msgitem_sending);
    }

    private void render(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC18838i iVar;
        int i;
        ImageView imageView;
        StringBuilder sb;
        this.messageMeta.setText(JCCustomerUiUtils.m25338a(storedMessage.f3987ts));
        this.messageText.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jccustomer.holder.SendImageSourceViewHolder.1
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
            this.messageText.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.holder.SendImageSourceViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MessageActivity messageActivity = MessageActivity.f48816C;
                    StoredMessage storedMessage2 = storedMessage;
                    messageActivity.m25300d(storedMessage2 == null ? 0 : storedMessage2.seq);
                }
            });
        }
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            this.messageText.setAlpha(0.1f);
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.holder.SendImageSourceViewHolder.3
                @Override // java.lang.Runnable
                public void run() {
                    SendImageSourceViewHolder.this.messageText.setAlpha(1.0f);
                    ninePatchDrawable.setColorFilter(JCCustomerTemplateUtil.getInstance().getThemeSendMessageColor(), PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(255);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(JCCustomerTemplateUtil.getInstance().getThemeSendMessageColor(), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(255);
        }
        MessageActivity messageActivity = MessageActivity.f48816C;
        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f48816C.isFinishing() && (iVar = MessageActivity.f48816C.f48836s) != null) {
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) iVar;
            if (messagePresenterImpl.f48665a != null) {
                Topic topic = messagePresenterImpl.f48665a;
                int i2 = storedMessage.status;
                if (i2 != 8) {
                    if (i2 != 2 && i2 != 3) {
                        if (i2 < 4 || topic.msgReadCount(storedMessage.seq) <= 0) {
                            this.messageViewedIconError.setVisibility(8);
                            imageView = this.messageViewedIcon;
                            i = C14030R.C14032drawable.jccore_chat_icon_sendsuccess_white_fasong;
                        } else {
                            this.messageViewedIconError.setVisibility(8);
                            imageView = this.messageViewedIcon;
                            i = C14030R.C14032drawable.jccore_chat_icon_sendsuccess_white_readed;
                        }
                        imageView.setImageResource(i);
                        this.aurora_pb_msgitem_sending.setVisibility(8);
                    } else if (topic.comtainsSendingKey(storedMessage.f3951id) || topic.comtainsSendingSuccessKey(storedMessage.f3951id)) {
                        this.messageViewedIconError.setVisibility(8);
                        this.aurora_pb_msgitem_sending.setVisibility(0);
                        this.messageViewedIcon.setImageResource(C14030R.C14032drawable.jccore_chat_icon_gray_fasong);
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
