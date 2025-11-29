package com.fanchen.imovie.view;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;

/* loaded from: classes.dex */
public class VerificationButton extends Button implements View.OnClickListener {

    /* renamed from: a */
    public View.OnClickListener f12973a;

    /* renamed from: b */
    public CharSequence f12974b;

    /* renamed from: c */
    public Activity f12975c;

    /* renamed from: d */
    public boolean f12976d = false;

    /* renamed from: e */
    public Handler f12977e = new Handler(Looper.getMainLooper()) { // from class: com.fanchen.imovie.view.VerificationButton.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (VerificationButton.this.f12976d || VerificationButton.this.f12975c.isFinishing()) {
                VerificationButton.this.f12976d = false;
                VerificationButton.this.setEnabled(true);
                VerificationButton.this.setClickable(true);
                VerificationButton verificationButton = VerificationButton.this;
                verificationButton.setText(verificationButton.f12974b);
                return;
            }
            int i = message.what;
            if (i == 1) {
                VerificationButton.this.setEnabled(true);
                VerificationButton.this.setClickable(true);
                VerificationButton verificationButton2 = VerificationButton.this;
                verificationButton2.setText(verificationButton2.f12974b);
            } else if (i == 2) {
                Message obtain = Message.obtain();
                Integer num = (Integer) message.obj;
                if (num.intValue() == 1) {
                    obtain.what = 1;
                    VerificationButton.this.f12977e.sendMessageDelayed(obtain, 1000L);
                    return;
                }
                VerificationButton.this.setText(String.valueOf(num));
                obtain.what = 2;
                obtain.obj = Integer.valueOf(num.intValue() - 1);
                VerificationButton.this.f12977e.sendMessageDelayed(obtain, 1000L);
            }
        }
    };

    public VerificationButton(Context context) {
        super(context);
        super.setOnClickListener(this);
        if (context instanceof Activity) {
            this.f12975c = (Activity) context;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isClickable() && isEnabled()) {
            View.OnClickListener onClickListener = this.f12973a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            setClickable(false);
            setEnabled(false);
            this.f12974b = getText();
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.obj = 30;
            this.f12977e.sendMessageDelayed(obtain, 1000L);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f12973a = onClickListener;
    }

    public void setStopDown(boolean z) {
        this.f12976d = z;
    }

    public VerificationButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setOnClickListener(this);
        if (context instanceof Activity) {
            this.f12975c = (Activity) context;
        }
    }

    public VerificationButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setOnClickListener(this);
        if (context instanceof Activity) {
            this.f12975c = (Activity) context;
        }
    }
}
