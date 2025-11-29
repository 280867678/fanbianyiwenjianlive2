package com.wasai.apk.p435im;

import android.content.Context;
import android.graphics.Color;
import com.tencent.imsdk.TIMCustomElem;
import com.tencent.qcloud.tim.uikit.modules.chat.ChatLayout;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.ICustomMessageViewGroup;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.IOnCustomMessageDrawListener;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;

/* renamed from: com.wasai.apk.im.a */
/* loaded from: classes2.dex */
public class ChatLayoutHelper {

    /* renamed from: a */
    private static final String f23021a = "a";

    /* renamed from: b */
    private Context f23022b;

    public ChatLayoutHelper(Context context) {
        this.f23022b = context;
    }

    /* renamed from: a */
    public void m3949a(ChatLayout chatLayout) {
        MessageLayout messageLayout = chatLayout.getMessageLayout();
        messageLayout.setRightChatContentFontColor(Color.parseColor("#FFFFFF"));
        messageLayout.setLeftChatContentFontColor(Color.parseColor("#333333"));
        messageLayout.setOnCustomMessageDrawListener(new C6029a());
        chatLayout.getInputLayout();
    }

    /* compiled from: ChatLayoutHelper.java */
    /* renamed from: com.wasai.apk.im.a$a */
    /* loaded from: classes2.dex */
    public class C6029a implements IOnCustomMessageDrawListener {
        public C6029a() {
        }

        @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.IOnCustomMessageDrawListener
        public void onDraw(ICustomMessageViewGroup iCustomMessageViewGroup, MessageInfo messageInfo) {
            if (messageInfo.getElement() instanceof TIMCustomElem) {
            }
        }
    }
}
