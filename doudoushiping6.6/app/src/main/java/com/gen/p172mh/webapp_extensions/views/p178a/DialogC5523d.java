package com.gen.p172mh.webapp_extensions.views.p178a;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapps.listener.PhotoSwitchListener;

/* renamed from: com.gen.mh.webapp_extensions.views.a.d */
/* loaded from: classes4.dex */
public class DialogC5523d extends Dialog implements DialogInterface.OnCancelListener {

    /* renamed from: a */
    PhotoSwitchListener f16079a;

    /* renamed from: b */
    private void m51983b() {
    }

    public DialogC5523d(@AbstractC0208af Context context, PhotoSwitchListener photoSwitchListener) {
        super(context, C5201R.style.clear_dialog_theme);
        this.f16079a = photoSwitchListener;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5201R.C5205layout.dialog_web_sdk_switch_photo);
        getWindow().setLayout(-1, -2);
        getWindow().setGravity(80);
        getWindow().setWindowAnimations(C5201R.style.sdk_dialogWindowAnim);
        m51984a();
        m51983b();
        setCanceledOnTouchOutside(true);
        setOnCancelListener(this);
    }

    /* renamed from: a */
    private void m51984a() {
        findViewById(C5201R.C5204id.tv_camera).setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.a.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC5523d.this.dismiss();
                DialogC5523d.this.f16079a.onCamera();
            }
        });
        findViewById(C5201R.C5204id.tv_album).setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.a.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC5523d.this.dismiss();
                DialogC5523d.this.f16079a.onAlbum();
            }
        });
        findViewById(C5201R.C5204id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.a.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC5523d.this.dismiss();
                DialogC5523d.this.f16079a.cancel();
            }
        });
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f16079a.cancel();
    }
}
