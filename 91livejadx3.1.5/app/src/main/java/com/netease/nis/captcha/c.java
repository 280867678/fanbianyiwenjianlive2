package com.netease.nis.captcha;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class c extends Dialog {

    /* renamed from: a  reason: collision with root package name */
    private Context f573a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f574b;
    private ImageView c;
    private RelativeLayout d;
    private boolean e = false;
    private int f;
    private String g;
    private int h;

    public c(@NonNull Context context) {
        super(context);
        this.f573a = context;
    }

    private void a() {
        setContentView(R.layout.dialog_captcha_tip);
        this.f574b = (TextView) findViewById(R.id.tv_status);
        this.c = (ImageView) findViewById(R.id.iv_loading);
        this.d = (RelativeLayout) findViewById(R.id.tip_dialog_rl);
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.netease.nis.captcha.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.a(c.this.f573a)) {
                    if (c.this.e) {
                        Captcha.getInstance().a();
                    } else {
                        Captcha.getInstance().c().c();
                    }
                    c.this.b();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int i = this.f;
        if (i == 0) {
            if (!TextUtils.isEmpty(this.g)) {
                b(this.g);
                return;
            }
            i = R.string.tip_loading;
        }
        c(i);
    }

    private void c() {
        Context context;
        int i = this.h;
        if (i == 0 || (context = this.f573a) == null) {
            this.c.setImageResource(R.drawable.nis_captcha_anim_loading);
        } else {
            this.c.setImageDrawable(ContextCompat.getDrawable(context, i));
        }
        ((AnimationDrawable) this.c.getDrawable()).start();
    }

    private void d() {
        try {
            AnimationDrawable animationDrawable = (AnimationDrawable) this.c.getDrawable();
            if (animationDrawable != null) {
                animationDrawable.stop();
            }
        } catch (Exception unused) {
        }
    }

    public void a(int i) {
        this.f = i;
    }

    public void a(String str) {
        this.g = str;
    }

    public void b(int i) {
        this.h = i;
    }

    public void b(String str) {
        this.f574b.setText(str);
        if (!TextUtils.isEmpty(this.g) && this.g.equals(str)) {
            c();
        }
    }

    public void c(int i) {
        TextView textView = this.f574b;
        if (textView != null) {
            textView.setText(i);
            if (i == R.string.tip_init_timeout || i == R.string.tip_load_failed || i == R.string.tip_no_network) {
                this.c.setImageResource(R.mipmap.ic_error);
                if (i == R.string.tip_no_network) {
                    this.e = true;
                }
            } else if (i == R.string.tip_loading || i == this.f) {
                c();
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            if (this.f573a != null && !((Activity) this.f573a).isFinishing()) {
                super.dismiss();
            }
        } catch (Exception e) {
            d.b(Captcha.TAG, "Captcha Tip Dialog dismiss Error: %s", e.toString());
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        a();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        c();
        b();
        this.e = false;
    }

    @Override // android.app.Dialog
    protected void onStop() {
        d();
        super.onStop();
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            if (this.f573a != null && !((Activity) this.f573a).isFinishing()) {
                super.show();
            }
        } catch (Exception e) {
            d.b("Captcha Tip Dialog show Error:%s", e.toString());
        }
    }
}
