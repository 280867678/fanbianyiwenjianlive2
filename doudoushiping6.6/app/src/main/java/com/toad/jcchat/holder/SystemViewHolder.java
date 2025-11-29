package com.toad.jcchat.holder;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13603c;
import com.toad.jcchat.JCChatTemplateUtil;
import com.umeng.socialize.net.dplus.C16398a;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.BaseMessageViewHolder;
import p477jc.imui.messages.MessageListStyle;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class SystemViewHolder<MESSAGE extends IMessage> extends BaseMessageViewHolder<MESSAGE> implements MsgListAdapter.DefaultMessageViewHolder {

    /* renamed from: a */
    FrameLayout f47498a;

    /* renamed from: b */
    TextView f47499b;

    /* renamed from: c */
    TextView f47500c;

    /* renamed from: d */
    TextView f47501d;

    /* renamed from: e */
    RoundedImageView f47502e;

    public SystemViewHolder(View view) {
        super(view);
    }

    public SystemViewHolder(View view, boolean z) {
        super(view);
        this.f47498a = (FrameLayout) view.findViewById(C13465R.C13468id.messageBubble);
        this.f47499b = (TextView) view.findViewById(C13465R.C13468id.messageText);
        this.f47500c = (TextView) view.findViewById(C13465R.C13468id.messageMeta);
        this.f47502e = (RoundedImageView) view.findViewById(C13465R.C13468id.avatar);
        this.f47501d = (TextView) view.findViewById(C13465R.C13468id.tv_title);
    }

    /* renamed from: a */
    public void onBind(final MESSAGE message, int i) {
        StoredMessage storedMessage = (StoredMessage) message;
        if (storedMessage != null) {
            String jsonString = storedMessage.getJsonString("title");
            this.f47501d.setText("" + jsonString);
            this.f47500c.setText(C13603c.m25918a(storedMessage.f3987ts));
            this.f47499b.setText("" + storedMessage.getJsonString(C16398a.f51310e));
            this.f47498a.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.toad.jcchat.holder.SystemViewHolder.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (((BaseMessageViewHolder) SystemViewHolder.this).mMsgLongClickListener == null) {
                        return true;
                    }
                    ((BaseMessageViewHolder) SystemViewHolder.this).mMsgLongClickListener.onMessageLongClick(view, message);
                    return true;
                }
            });
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) this.f47498a.getBackground();
            if (storedMessage.isLight()) {
                ninePatchDrawable.setColorFilter(Color.parseColor("#000000"), PorterDuff.Mode.SRC_ATOP);
                ninePatchDrawable.setAlpha(25);
                storedMessage.setLight(false);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.holder.SystemViewHolder.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
                        ninePatchDrawable.setAlpha(255);
                    }
                }, C6676a.f21793f);
                return;
            }
            ninePatchDrawable.setColorFilter(JCChatTemplateUtil.m26123a().m26115f(), PorterDuff.Mode.SRC_ATOP);
            ninePatchDrawable.setAlpha(255);
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.DefaultMessageViewHolder
    public void applyStyle(MessageListStyle messageListStyle) {
    }
}
