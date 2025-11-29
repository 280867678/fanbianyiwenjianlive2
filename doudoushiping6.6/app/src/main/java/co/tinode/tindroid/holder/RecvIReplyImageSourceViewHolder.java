package co.tinode.tindroid.holder;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.media.SpanFormatter;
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
public class RecvIReplyImageSourceViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public LinearLayout ll_reply;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public ImageView messageText;
    public TextView reply_content;
    public ImageView reply_head_logo;
    public TextView reply_nickname;

    public RecvIReplyImageSourceViewHolder(View view) {
        super(view);
    }

    public RecvIReplyImageSourceViewHolder(View view, boolean z) {
        super(view);
        this.ll_reply = (LinearLayout) view.findViewById(C1528R.C1531id.ll_reply);
        this.messageBubble = (FrameLayout) view.findViewById(C1528R.C1531id.messageBubble);
        this.messageText = (ImageView) view.findViewById(C1528R.C1531id.messageText);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.avatar = (RoundedImageView) view.findViewById(C1528R.C1531id.avatar);
        this.reply_head_logo = (ImageView) view.findViewById(C1528R.C1531id.reply_head_logo);
        this.reply_nickname = (TextView) view.findViewById(C1528R.C1531id.reply_nickname);
        this.reply_content = (TextView) view.findViewById(C1528R.C1531id.reply_content);
    }

    private void render(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC18987d dVar;
        String str;
        int i;
        ImageView imageView;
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
            this.ll_reply.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.RecvIReplyImageSourceViewHolder.1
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
                imageView = this.messageText;
                i = 6;
            } else {
                imageLoader = this.mImageLoader;
                imageView = this.messageText;
                i = 7;
            }
            imageLoader.loadImageMulti(i, imageView, str);
            this.messageText.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.RecvIReplyImageSourceViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MessageActivity messageActivity = MessageActivity.f3700t;
                    StoredMessage storedMessage2 = storedMessage;
                    messageActivity.m68550d(storedMessage2 == null ? 0 : storedMessage2.seq);
                }
            });
        }
        this.messageText.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.tinode.tindroid.holder.RecvIReplyImageSourceViewHolder.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) RecvIReplyImageSourceViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) RecvIReplyImageSourceViewHolder.this).mMsgLongClickListener.onMessageLongClick(RecvIReplyImageSourceViewHolder.this.messageBubble, message);
                return true;
            }
        });
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            this.messageText.setAlpha(0.1f);
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.holder.RecvIReplyImageSourceViewHolder.4
                @Override // java.lang.Runnable
                public void run() {
                    RecvIReplyImageSourceViewHolder.this.messageText.setAlpha(1.0f);
                    ninePatchDrawable.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(255);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(255);
        }
        MessageActivity messageActivity = MessageActivity.f3700t;
        if (messageActivity != null && !messageActivity.isDestroyed() && !MessageActivity.f3700t.isFinishing() && (dVar = MessageActivity.f3700t.f3704d) != null) {
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) dVar;
            if (messagePresenterImpl.f3907i != null) {
                this.mImageLoader.loadAvatarImage(this.avatar, messagePresenterImpl.f3907i.getAgentLogo());
            }
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((RecvIReplyImageSourceViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            render(message, storedMessage);
        }
    }
}
