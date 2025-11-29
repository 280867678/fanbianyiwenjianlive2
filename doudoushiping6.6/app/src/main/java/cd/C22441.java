package cd;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import java.util.Hashtable;
import java.util.Map;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22441 {

    /* renamed from: ̖̙̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    private static C22441 f68087;

    /* renamed from: ̖̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    public volatile boolean f68088 = false;

    /* renamed from: ̙̙̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    private Map<Activity, AlertDialogC22379> f68089 = new Hashtable();

    /* renamed from: ̗̗̖̖̙̖  reason: not valid java name and contains not printable characters */
    public static C22441 m72756() {
        if (f68087 == null) {
            f68087 = new C22441();
        }
        return f68087;
    }

    /* renamed from: ̗ */
    public void m69425(C22392 r2) {
        if (!this.f68088) {
            m69426(r2);
            m72755();
        }
    }

    /* renamed from: ̖ */
    private void m69426(final C22392 r11) {
        Activity activity = App.m73469();
        final boolean z = true;
        if (r11.m72698() != 1) {
            z = false;
        }
        final AlertDialogC22385 r7 = new AlertDialogC22385(activity);
        r7.setTitle(r11.getTitle());
        r7.setMessage(r11.getMessage());
        r7.setCancelable(!z);
        r7.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cd.-$$Lambda$̖̗̖̖̙̙$Y-RPxTByOduGw-s3AXfYe6scLIg
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C22441.this.m69422(z, dialogInterface);
            }
        });
        r7.mo69582(CryptoBox.decrypt("D6953CE052C20DFD"), new View.OnClickListener() { // from class: cd.-$$Lambda$̖̗̖̖̙̙$PWXTbAQzcFDmLS-ayDdpx46q76U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C22441.m69424(C22392.this, z, r7, view);
            }
        });
        if (C22415.m72736(r11.m72703())) {
            r7.mo69583(r11.m72703(), new View$OnClickListenerC22440(this, r11.m72702(), r11.m72696(), activity, r7));
        }
        if (C22415.m72736(r11.m72695())) {
            r7.mo69581(r11.m72695(), new View$OnClickListenerC22440(this, r11.m72697(), r11.m72699(), activity, r7));
        }
        this.f68089.put(activity, r7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public /* synthetic */ void m69422(boolean z, DialogInterface dialogInterface) {
        if (!z) {
            this.f68088 = true;
        }
        m72757();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗ */
    public static /* synthetic */ void m69424(C22392 r0, boolean z, AlertDialogC22385 r2, View view) {
        C22361.m69630(App.getContext(), r0.m72701());
        if (!z) {
            r2.dismiss();
        }
    }

    /* renamed from: ̗̗̖̖̖̗  reason: not valid java name and contains not printable characters */
    private AlertDialogC22379 m72754() {
        return this.f68089.get(App.m73469());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̖̙̖̙  reason: not valid java name and contains not printable characters */
    public void m72757() {
        this.f68089.clear();
    }

    /* renamed from: ̗̗̖̖̗̙  reason: not valid java name and contains not printable characters */
    private void m72755() {
        AlertDialogC22379 r0 = m72754();
        if (r0 != null) {
            r0.show();
        }
    }
}
