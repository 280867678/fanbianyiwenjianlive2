package co.tinode.tindroid.holder.fast;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18986c;

/* loaded from: classes2.dex */
public class RecvImageSourceFastViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public ImageView messageText;

    public RecvImageSourceFastViewHolder(View view) {
        super(view);
    }

    public RecvImageSourceFastViewHolder(View view, boolean z) {
        super(view);
        this.messageBubble = (FrameLayout) view.findViewById(C1528R.C1531id.messageBubble);
        this.messageText = (ImageView) view.findViewById(C1528R.C1531id.messageText);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.avatar = (RoundedImageView) view.findViewById(C1528R.C1531id.avatar);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((RecvImageSourceFastViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            renderImage(message, storedMessage);
        }
    }

    public void renderImage(final MESSAGE message, final StoredMessage storedMessage) {
        AbstractC18986c cVar;
        StringBuilder sb;
        int i;
        ImageView imageView;
        ImageLoader imageLoader;
        this.messageMeta.setText(JCUIInterface.shortDate(storedMessage.f3987ts));
        this.messageText.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.tinode.tindroid.holder.fast.RecvImageSourceFastViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) RecvImageSourceFastViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) RecvImageSourceFastViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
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
                imageLoader = this.mImageLoader;
                imageView = this.messageText;
                i = 2;
            } else {
                imageLoader = this.mImageLoader;
                imageView = this.messageText;
                i = 3;
            }
            imageLoader.loadImageMulti(i, imageView, sb3);
            this.messageText.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.holder.fast.RecvImageSourceFastViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MessageAgentActivity messageAgentActivity = MessageAgentActivity.f3720o;
                    StoredMessage storedMessage2 = storedMessage;
                    messageAgentActivity.m68537d(storedMessage2 == null ? 0 : storedMessage2.seq);
                }
            });
        }
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            this.messageText.setAlpha(0.1f);
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.holder.fast.RecvImageSourceFastViewHolder.3
                @Override // java.lang.Runnable
                public void run() {
                    RecvImageSourceFastViewHolder.this.messageText.setAlpha(1.0f);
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
