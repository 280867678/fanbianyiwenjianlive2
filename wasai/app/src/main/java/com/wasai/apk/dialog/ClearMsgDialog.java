package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.ext.message.TIMManagerExt;
import com.wasai.apk.R;
import com.wasai.apk.activity.MainActivity;
import com.wasai.apk.p429d.FloatingMessageManager;
import java.util.List;

/* renamed from: com.wasai.apk.dialog.e */
/* loaded from: classes2.dex */
public class ClearMsgDialog extends Dialog {

    /* renamed from: a */
    private Activity f22195a;

    public ClearMsgDialog(Activity activity) {
        super(activity, R.style.DialogStyle_Dark_Background);
        this.f22195a = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_clear_msg_layout);
        m4261a((Dialog) this);
        Point point = new Point();
        this.f22195a.getWindowManager().getDefaultDisplay().getSize(point);
        Window window = this.f22195a.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        setCanceledOnTouchOutside(true);
    }

    /* renamed from: a */
    private void m4261a(final Dialog dialog) {
        ((ImageView) findViewById(R.id.cancel_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        ((TextView) findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.e.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                List<TIMConversation> conversationList = TIMManager.getInstance().getConversationList();
                for (int i = 0; i < conversationList.size(); i++) {
                    if (conversationList.get(i) != null) {
                        TIMManagerExt.getInstance().deleteConversationAndLocalMsgs(TIMConversationType.C2C, conversationList.get(i).getPeer());
                        FloatingMessageManager.m4437a(conversationList.get(i).getPeer());
                    }
                }
                if (ClearMsgDialog.this.f22195a.getClass() == MainActivity.class) {
                    ((MainActivity) ClearMsgDialog.this.f22195a).dealUnReadCount();
                    if (((MainActivity) ClearMsgDialog.this.f22195a).getClearListener() != null) {
                        ((MainActivity) ClearMsgDialog.this.f22195a).getClearListener().mo4128a();
                    }
                }
                dialog.dismiss();
            }
        });
    }
}
