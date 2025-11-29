package com.netease.nis.captcha;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p002v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* renamed from: com.netease.nis.captcha.c */
public class DialogC2340c extends Dialog {

    /* renamed from: a */
    private Context f1691a;

    /* renamed from: b */
    private TextView f1692b;

    /* renamed from: c */
    private ImageView f1693c;

    /* renamed from: d */
    private RelativeLayout f1694d;

    /* renamed from: e */
    private boolean f1695e = false;

    /* renamed from: f */
    private int f1696f;

    /* renamed from: g */
    private String f1697g;

    /* renamed from: h */
    private int f1698h;

    public DialogC2340c(@NonNull Context context) {
        super(context);
        this.f1691a = context;
    }

    /* renamed from: a */
    private void m2027a() {
        setContentView(C2331R.C2335layout.dialog_captcha_tip);
        this.f1692b = (TextView) findViewById(C2331R.C2334id.tv_status);
        this.f1693c = (ImageView) findViewById(C2331R.C2334id.iv_loading);
        this.f1694d = (RelativeLayout) findViewById(C2331R.C2334id.tip_dialog_rl);
        this.f1694d.setOnClickListener(new View.OnClickListener() {
            /* class com.netease.nis.captcha.DialogC2340c.View$OnClickListenerC23411 */

            public void onClick(View view) {
                if (C2342d.m2044a(DialogC2340c.this.f1691a)) {
                    if (DialogC2340c.this.f1695e) {
                        Captcha.getInstance().mo35706a();
                    } else {
                        Captcha.getInstance().mo35709c().mo35753c();
                    }
                    DialogC2340c.this.m2028b();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: b */
    private void m2028b() {
        int i = this.f1696f;
        if (i == 0) {
            if (!TextUtils.isEmpty(this.f1697g)) {
                mo35765b(this.f1697g);
                return;
            }
            i = C2331R.string.tip_loading;
        }
        mo35766c(i);
    }

    /* renamed from: c */
    private void m2030c() {
        Context context;
        int i = this.f1698h;
        if (i == 0 || (context = this.f1691a) == null) {
            this.f1693c.setImageResource(C2331R.C2333drawable.nis_captcha_anim_loading);
        } else {
            this.f1693c.setImageDrawable(ContextCompat.getDrawable(context, i));
        }
        ((AnimationDrawable) this.f1693c.getDrawable()).start();
    }

    /* renamed from: d */
    private void m2032d() {
        try {
            AnimationDrawable animationDrawable = (AnimationDrawable) this.f1693c.getDrawable();
            if (animationDrawable != null) {
                animationDrawable.stop();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void mo35762a(int i) {
        this.f1696f = i;
    }

    /* renamed from: a */
    public void mo35763a(String str) {
        this.f1697g = str;
    }

    /* renamed from: b */
    public void mo35764b(int i) {
        this.f1698h = i;
    }

    /* renamed from: b */
    public void mo35765b(String str) {
        this.f1692b.setText(str);
        if (!TextUtils.isEmpty(this.f1697g) && this.f1697g.equals(str)) {
            m2030c();
        }
    }

    /* renamed from: c */
    public void mo35766c(int i) {
        TextView textView = this.f1692b;
        if (textView != null) {
            textView.setText(i);
            if (i == C2331R.string.tip_init_timeout || i == C2331R.string.tip_load_failed || i == C2331R.string.tip_no_network) {
                this.f1693c.setImageResource(C2331R.mipmap.ic_error);
                if (i == C2331R.string.tip_no_network) {
                    this.f1695e = true;
                }
            } else if (i == C2331R.string.tip_loading || i == this.f1696f) {
                m2030c();
            }
        }
    }

    public void dismiss() {
        try {
            if (this.f1691a != null && !((Activity) this.f1691a).isFinishing()) {
                super.dismiss();
            }
        } catch (Exception e) {
            C2342d.m2045b(Captcha.TAG, "Captcha Tip Dialog dismiss Error: %s", e.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        m2027a();
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        m2030c();
        m2028b();
        this.f1695e = false;
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        m2032d();
        super.onStop();
    }

    public void show() {
        try {
            if (this.f1691a != null && !((Activity) this.f1691a).isFinishing()) {
                super.show();
            }
        } catch (Exception e) {
            C2342d.m2045b("Captcha Tip Dialog show Error:%s", e.toString());
        }
    }
}
