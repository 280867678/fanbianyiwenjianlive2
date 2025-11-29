package com.toad.jcchat.widgets;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.toad.jcchat.C13465R;

/* renamed from: com.toad.jcchat.widgets.b */
/* loaded from: classes5.dex */
public class DialogC13985b extends Dialog {

    /* renamed from: a */
    Context f48482a;

    /* renamed from: b */
    AbstractC13990a f48483b;

    /* renamed from: c */
    int f48484c;

    /* renamed from: d */
    TextView f48485d;

    /* renamed from: e */
    TextView f48486e;

    /* renamed from: f */
    TextView f48487f;

    /* renamed from: com.toad.jcchat.widgets.b$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13990a {
        /* renamed from: a */
        void mo25467a(int i);
    }

    public DialogC13985b(@AbstractC0208af Context context, int i) {
        super(context, i);
        this.f48484c = 0;
    }

    public DialogC13985b(@AbstractC0208af Context context, int i, AbstractC13990a aVar) {
        super(context, C13465R.style.jcchat_dialogBotton);
        this.f48484c = 0;
        this.f48482a = context;
        this.f48484c = i;
        this.f48483b = aVar;
    }

    protected DialogC13985b(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.f48484c = 0;
    }

    /* renamed from: a */
    public void m25469a() {
        int i;
        TextView textView;
        int i2;
        TextView textView2;
        int i3;
        TextView textView3;
        if (this.f48484c == 0) {
            textView = this.f48485d;
            i = Color.parseColor("#333333");
        } else {
            textView = this.f48485d;
            i = Color.parseColor("#cccccc");
        }
        textView.setTextColor(i);
        if (this.f48484c == 1) {
            textView2 = this.f48486e;
            i2 = Color.parseColor("#333333");
        } else {
            textView2 = this.f48486e;
            i2 = Color.parseColor("#cccccc");
        }
        textView2.setTextColor(i2);
        if (this.f48484c == 2) {
            textView3 = this.f48487f;
            i3 = Color.parseColor("#333333");
        } else {
            textView3 = this.f48487f;
            i3 = Color.parseColor("#cccccc");
        }
        textView3.setTextColor(i3);
    }

    /* renamed from: b */
    public void m25468b() {
        show();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C13465R.C13469layout.jcchat_dialog_sex_layout);
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(C13465R.style.jcchat_main_menu_animStyle);
        window.setLayout(-1, -2);
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_take_photo);
        this.f48485d = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC13985b bVar = DialogC13985b.this;
                bVar.f48484c = 0;
                bVar.m25469a();
            }
        });
        TextView textView2 = (TextView) findViewById(C13465R.C13468id.tv_take_pic);
        this.f48486e = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC13985b bVar = DialogC13985b.this;
                bVar.f48484c = 1;
                bVar.m25469a();
            }
        });
        TextView textView3 = (TextView) findViewById(C13465R.C13468id.tv_cancel);
        this.f48487f = textView3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.b.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC13985b bVar = DialogC13985b.this;
                bVar.f48484c = 2;
                bVar.m25469a();
            }
        });
        findViewById(C13465R.C13468id.btn_save).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.b.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC13985b.this.dismiss();
                DialogC13985b bVar = DialogC13985b.this;
                AbstractC13990a aVar = bVar.f48483b;
                if (aVar != null) {
                    aVar.mo25467a(bVar.f48484c);
                }
            }
        });
        m25469a();
    }
}
