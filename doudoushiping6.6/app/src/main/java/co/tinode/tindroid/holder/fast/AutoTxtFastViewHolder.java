package co.tinode.tindroid.holder.fast;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.umeng.socialize.net.dplus.C16398a;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.mall.p487e.AbstractC18986c;

/* loaded from: classes2.dex */
public class AutoTxtFastViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public TextView messageText;

    public AutoTxtFastViewHolder(View view) {
        super(view);
    }

    public AutoTxtFastViewHolder(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C1528R.C1531id.messageText);
        this.messageMeta = (TextView) view.findViewById(C1528R.C1531id.messageMeta);
        this.avatar = (RoundedImageView) view.findViewById(C1528R.C1531id.avatar);
        this.messageBubble = (FrameLayout) view.findViewById(C1528R.C1531id.messageBubble);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((AutoTxtFastViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(final MESSAGE message, int i) {
        AbstractC18986c cVar;
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            String shortDate = JCUIInterface.shortDate(storedMessage.f3987ts);
            resetViewLayout(this.messageText, JCUtil.getStringWidth(shortDate, this.messageMeta.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
            TextView textView = this.messageText;
            textView.setText("" + storedMessage.getJsonString(C16398a.f51310e));
            this.messageMeta.setText(shortDate);
            this.messageText.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.tinode.tindroid.holder.fast.AutoTxtFastViewHolder.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (((BaseMessageViewHolder) AutoTxtFastViewHolder.this).mMsgLongClickListener == null) {
                        return true;
                    }
                    ((BaseMessageViewHolder) AutoTxtFastViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                    return true;
                }
            });
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
            if (storedMessage.isLight()) {
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.holder.fast.AutoTxtFastViewHolder.2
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
}
