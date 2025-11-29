package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.view.View;
import com.gen.mh.webapp_extensions.R$id;
import com.gen.mh.webapp_extensions.R$layout;
import com.gen.mh.webapp_extensions.R$style;
import com.gen.mh.webapps.listener.PhotoSwitchListener;

/* renamed from: d9  reason: default package */
/* loaded from: classes.dex */
public class d9 extends Dialog implements DialogInterface.OnCancelListener {
    PhotoSwitchListener a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d9$a */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d9.this.dismiss();
            d9.this.a.onCamera();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d9$b */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d9.this.dismiss();
            d9.this.a.onAlbum();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d9$c */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d9.this.dismiss();
            d9.this.a.cancel();
        }
    }

    public d9(@NonNull Context context, PhotoSwitchListener photoSwitchListener) {
        super(context, R$style.clear_dialog_theme);
        this.a = photoSwitchListener;
    }

    private void a() {
        findViewById(R$id.tv_camera).setOnClickListener(new a());
        findViewById(R$id.tv_album).setOnClickListener(new b());
        findViewById(R$id.tv_cancel).setOnClickListener(new c());
    }

    private void b() {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.a.cancel();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_web_sdk_switch_photo);
        getWindow().setLayout(-1, -2);
        getWindow().setGravity(80);
        getWindow().setWindowAnimations(R$style.sdk_dialogWindowAnim);
        a();
        b();
        setCanceledOnTouchOutside(true);
        setOnCancelListener(this);
    }
}
