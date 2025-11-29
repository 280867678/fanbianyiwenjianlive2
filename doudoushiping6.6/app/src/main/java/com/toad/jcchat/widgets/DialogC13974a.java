package com.toad.jcchat.widgets;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.Window;
import com.toad.jcchat.C13465R;

/* renamed from: com.toad.jcchat.widgets.a */
/* loaded from: classes5.dex */
public class DialogC13974a extends Dialog {

    /* renamed from: a */
    Context f48347a;

    /* renamed from: b */
    AbstractC13978a f48348b;

    /* renamed from: com.toad.jcchat.widgets.a$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13978a {
        /* renamed from: a */
        void mo25528a(int i);
    }

    public DialogC13974a(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    public DialogC13974a(@AbstractC0208af Context context, AbstractC13978a aVar) {
        super(context, C13465R.style.jcchat_dialogBotton);
        this.f48347a = context;
        this.f48348b = aVar;
    }

    protected DialogC13974a(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    /* renamed from: a */
    public void m25529a() {
        show();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C13465R.C13469layout.jcchat_dialog_imageloadtype_layout);
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(C13465R.style.jcchat_main_menu_animStyle);
        window.setLayout(-1, -2);
        findViewById(C13465R.C13468id.tv_take_photo).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC13974a.this.dismiss();
                AbstractC13978a aVar = DialogC13974a.this.f48348b;
                if (aVar != null) {
                    aVar.mo25528a(0);
                }
            }
        });
        findViewById(C13465R.C13468id.tv_take_pic).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC13974a.this.dismiss();
                AbstractC13978a aVar = DialogC13974a.this.f48348b;
                if (aVar != null) {
                    aVar.mo25528a(1);
                }
            }
        });
        findViewById(C13465R.C13468id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.a.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC13974a.this.dismiss();
                AbstractC13978a aVar = DialogC13974a.this.f48348b;
                if (aVar != null) {
                    aVar.mo25528a(2);
                }
            }
        });
    }
}
