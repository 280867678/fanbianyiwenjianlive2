package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.p432g.AudioVideoRequester;

/* renamed from: com.wasai.apk.dialog.c */
/* loaded from: classes2.dex */
public class ChatPriceDialog extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    private int f22182a;

    /* renamed from: b */
    private Activity f22183b;

    /* renamed from: c */
    private int f22184c;

    /* renamed from: d */
    private boolean f22185d;

    public ChatPriceDialog(Activity activity, int i, int i2, boolean z) {
        super(activity);
        this.f22182a = i;
        this.f22183b = activity;
        this.f22185d = z;
        this.f22184c = i2;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_chat_price);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        findViewById(R.id.confirm_tv).setOnClickListener(this);
        findViewById(R.id.cancel_tv).setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.price_tv);
        Object[] objArr = new Object[2];
        objArr[0] = this.f22185d ? "视频" : "语音";
        objArr[1] = Integer.valueOf(this.f22184c);
        textView.setText(String.format("将向对方发起%s通话\n%s金币/分钟", objArr));
        TextView textView2 = (TextView) findViewById(R.id.confirm_tv);
        textView2.setCompoundDrawablesWithIntrinsicBounds(this.f22185d ? R.drawable.actor_price_video : R.drawable.actor_price_audio, 0, 0, 0);
        Object[] objArr2 = new Object[1];
        objArr2[0] = this.f22185d ? "视频" : "语音";
        textView2.setText(String.format("与Ta%s", objArr2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.confirm_tv) {
            m4274a();
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        if (this.f22184c == 0) {
            m4274a();
        } else {
            super.show();
        }
    }

    /* renamed from: a */
    private void m4274a() {
        AudioVideoRequester bVar = new AudioVideoRequester(this.f22183b, true, this.f22182a, null, null);
        if (this.f22185d) {
            bVar.m4052b();
        } else {
            bVar.m4050c();
        }
    }
}
