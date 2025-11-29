package com.toad.jccustomer.holder;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.support.p019v4.app.FragmentActivity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerTemplateUtil;
import com.toad.jccustomer.util.JCCustomerUiUtils;
import com.toad.jccustomer.view.MessageActivity;
import com.toad.jccustomer.view.ProblemDetailActivity;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class PushProblemViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {
    public RoundedImageView avatar;
    public FrameLayout messageBubble;
    public TextView messageMeta;
    public TextView messageText;

    public PushProblemViewHolder(View view) {
        super(view);
    }

    public PushProblemViewHolder(View view, boolean z) {
        super(view);
        this.messageText = (TextView) view.findViewById(C14030R.C14033id.messageText);
        this.avatar = (RoundedImageView) view.findViewById(C14030R.C14033id.avatar);
        this.messageMeta = (TextView) view.findViewById(C14030R.C14033id.messageMeta);
        this.messageBubble = (FrameLayout) view.findViewById(C14030R.C14033id.messageBubble);
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p477jc.imui.commons.ViewHolder
    public /* bridge */ /* synthetic */ void onBind(Object obj, int i) {
        onBind((PushProblemViewHolder<MESSAGE>) ((IMessage) obj), i);
    }

    public void onBind(MESSAGE message, int i) {
        MessageActivity messageActivity;
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null && (messageActivity = MessageActivity.f48816C) != null && !messageActivity.isDestroyed() && !MessageActivity.f48816C.isFinishing() && MessageActivity.f48816C.f48836s != null) {
            String a = JCCustomerUiUtils.m25338a(storedMessage.f3987ts);
            this.messageMeta.setText(a);
            String jsonString = storedMessage.getJsonString("name");
            final String jsonString2 = storedMessage.getJsonString("id");
            resetViewLayout(this.messageText, JCUtil.getStringWidth(a, this.messageMeta.getPaint()) + ((int) JCUtil.dp2px(this.mContext, 0.0f)));
            this.messageText.setText(jsonString);
            this.messageText.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.holder.PushProblemViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MessageActivity messageActivity2 = MessageActivity.f48816C;
                    String str = jsonString2;
                    if (messageActivity2 == null) {
                        throw null;
                    } else if (!NetUtil.isNetConnect()) {
                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                    } else {
                        Intent intent = new Intent(messageActivity2, ProblemDetailActivity.class);
                        intent.putExtra("id", str);
                        messageActivity2.startActivity(intent);
                    }
                }
            });
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.messageBubble.getBackground();
            boolean z = false;
            if (storedMessage.isLight()) {
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.holder.PushProblemViewHolder.2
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
            if (message.getFromUser().getAvatarFilePath() != null && !message.getFromUser().getAvatarFilePath().isEmpty()) {
                z = true;
            }
            if (z) {
                Glide.with((FragmentActivity) MessageActivity.f48816C).load(message.getFromUser().getAvatarFilePath()).apply(new RequestOptions().placeholder(C14030R.C14032drawable.jccustomer_photo_left).error(C14030R.C14032drawable.jccustomer_photo_left)).into(this.avatar);
            } else {
                this.avatar.setImageResource(C14030R.C14032drawable.jccustomer_photo_left);
            }
        }
    }
}
