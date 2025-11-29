package com.toad.jccustomer.holder;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerTemplateUtil;
import com.toad.jccustomer.util.JCCustomerUiUtils;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class RecvTxtViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public TextView messageText;

    public RecvTxtViewHolder(View view) {
        super(view);
    }

    public RecvTxtViewHolder(View view, boolean z) {
        super(view);
        this.messageBubble = (FrameLayout) view.findViewById(C14030R.C14033id.messageBubble);
        this.messageText = (TextView) view.findViewById(C14030R.C14033id.messageText);
        this.messageMeta = (TextView) view.findViewById(C14030R.C14033id.messageMeta);
        this.avatar = (RoundedImageView) view.findViewById(C14030R.C14033id.avatar);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((RecvTxtViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            render(message, storedMessage);
        }
    }

    public void render(final MESSAGE message, StoredMessage storedMessage) {
        String a = JCCustomerUiUtils.m25338a(storedMessage.f3987ts);
        this.messageMeta.setText(a);
        Drafty drafty = storedMessage.content;
        String str = (drafty == null && drafty.txt == null) ? "" : storedMessage.content.txt;
        resetViewLayout(this.messageText, JCUtil.getStringWidth(a, this.messageMeta.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 22.0f)));
        this.messageText.setText(str);
        this.messageText.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jccustomer.holder.RecvTxtViewHolder.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (((BaseMessageViewHolder) RecvTxtViewHolder.this).mMsgLongClickListener == null) {
                    return true;
                }
                ((BaseMessageViewHolder) RecvTxtViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                return true;
            }
        });
        final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
        if (storedMessage.isLight()) {
            ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(25);
            storedMessage.setLight(false);
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.holder.RecvTxtViewHolder.2
                @Override // java.lang.Runnable
                public void run() {
                    ninePatchDrawable.setColorFilter(JCCustomerTemplateUtil.getInstance().getThemeRecvMessageColor(), PorterDuff.Mode.SRC_ATOP);
                    ninePatchDrawable.setAlpha(255);
                }
            }, C6676a.f21793f);
        } else {
            ninePatchDrawable.setColorFilter(JCCustomerTemplateUtil.getInstance().getThemeRecvMessageColor(), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(255);
        }
        if (message.getFromUser() != null) {
            this.mImageLoader.loadAvatarImage(this.avatar, message.getFromUser().getAvatarFilePath());
        }
    }
}
