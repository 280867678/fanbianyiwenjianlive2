package co.tinode.tindroid.holder.fast;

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
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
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
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18986c;

/* loaded from: classes2.dex */
public class RecvIReplyTextFastViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public LinearLayout ll_reply;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public TextView messageText;
    public TextView reply_content;
    public ImageView reply_head_logo;
    public TextView reply_nickname;

    public RecvIReplyTextFastViewHolder(View view) {
        super(view);
    }

    public RecvIReplyTextFastViewHolder(View view, boolean z) {
        super(view);
        this.ll_reply = (LinearLayout) view.findViewById(C1528R.C1531id.ll_reply);
        this.messageBubble = (FrameLayout) view.findViewById(C1528R.C1531id.messageBubble);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.avatar = (RoundedImageView) view.findViewById(C1528R.C1531id.avatar);
        this.reply_head_logo = (ImageView) view.findViewById(C1528R.C1531id.reply_head_logo);
        this.reply_nickname = (TextView) view.findViewById(C1528R.C1531id.reply_nickname);
        this.reply_content = (TextView) view.findViewById(C1528R.C1531id.reply_content);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((RecvIReplyTextFastViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            render(message, storedMessage);
        }
    }

    public void render(final MESSAGE message, StoredMessage storedMessage) {
        AbstractC18986c cVar;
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
                ImageView imageView = this.reply_head_logo;
                imageLoader.loadImageMulti(4, imageView, str + obj2);
            }
            this.ll_reply.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.RecvIReplyTextFastViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Object obj4 = obj3;
                    if (obj4 instanceof Integer) {
                        Integer num = (Integer) obj4;
                        MessageAgentActivity messageAgentActivity = MessageAgentActivity.f3720o;
                        if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing()) {
                            MessageAgentActivity.f3720o.m68547a(num.intValue());
                        }
                    }
                }
            });
        }
        String shortDate = JCUIInterface.shortDate(storedMessage.f3987ts);
        this.messageMeta.setText(shortDate);
        resetViewLayout(this.messageText, JCUtil.getStringWidth(shortDate, this.messageMeta.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
        TextView textView3 = this.messageText;
        Drafty drafty = storedMessage.content;
        if (drafty != null) {
            str = drafty.txt;
        }
        textView3.setText(str);
        this.messageBubble.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.tinode.tindroid.holder.fast.RecvIReplyTextFastViewHolder.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) RecvIReplyTextFastViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) RecvIReplyTextFastViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.holder.fast.RecvIReplyTextFastViewHolder.3
                @Override // java.lang.Runnable
                public void run() {
                    ninePatchDrawable.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(255);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(255);
        }
        MessageAgentActivity messageAgentActivity = MessageAgentActivity.f3720o;
        if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && !MessageAgentActivity.f3720o.isFinishing() && (cVar = MessageAgentActivity.f3720o.f3724d) != null) {
            MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) cVar;
            if (messageAgentPresenterImpl.f3887d != null) {
                this.mImageLoader.loadAvatarImage(this.avatar, Cache.getTinode().getUserPhoto(messageAgentPresenterImpl.f3887d.getName()));
            }
        }
    }
}
