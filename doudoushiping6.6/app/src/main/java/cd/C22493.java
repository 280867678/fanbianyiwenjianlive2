package cd;

import android.app.Activity;
import android.widget.Toast;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import java.util.Hashtable;
import java.util.Map;

@Dex2C
/* renamed from: cd.̖̗̗̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22493 {

    /* renamed from: ̙̙̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    private static C22493 f68293;

    /* renamed from: ̖̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    private boolean f68294 = false;

    /* renamed from: ̙̙̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    private Map<Activity, AlertDialogC22379> f68295 = new Hashtable();

    /* renamed from: ̗̙̗̗̗̖  reason: not valid java name and contains not printable characters */
    public static C22493 m72888() {
        if (f68293 == null) {
            synchronized (C22493.class) {
                f68293 = new C22493();
            }
        }
        return f68293;
    }

    /* renamed from: ̗ */
    public void m69382(C22463 r6) {
        if (r6.m72816().isEmpty()) {
            this.f68294 = true;
        }
        if (!this.f68294) {
            for (C22462 r0 : r6.m72816()) {
                boolean z = C22367.m69619(App.getContext(), r0.getPackageName());
                if (r0.getType() == 1 && z) {
                    m69383(r0);
                } else if (r0.getType() == 2 && !z) {
                    m69383(r0);
                }
            }
        }
    }

    /* renamed from: ̗ */
    private void m69383(C22462 r3) {
        switch (r3.m72809()) {
            case 1:
                System.exit(0);
                return;
            case 2:
                Toast.makeText(App.getContext(), r3.getMessage(), 0).show();
                this.f68294 = true;
                return;
            case 3:
                m69384(r3);
                AlertDialogC22379 r32 = m72886();
                if (r32 != null) {
                    r32.show();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: ̖ */
    private void m69384(C22462 r11) {
        Activity activity = App.m73469();
        AlertDialogC22379 r7 = new AlertDialogC22379(activity);
        if (C22415.m72736(r11.m72805())) {
            r7.mo69582(r11.m72805(), new View$OnClickListenerC22492(this, r11.m72811(), r11.m72804(), activity, r7));
        }
        if (C22415.m72736(r11.m72812())) {
            r7.mo69583(r11.m72812(), new View$OnClickListenerC22492(this, r11.m72810(), r11.m72806(), activity, r7));
        }
        if (C22415.m72736(r11.m72803())) {
            r7.mo69581(r11.m72803(), new View$OnClickListenerC22492(this, r11.m72807(), r11.m72808(), activity, r7));
        }
        r7.setTitle(r11.getTitle());
        r7.setMessage(r11.getMessage());
        r7.setCancelable(false);
        this.f68295.put(activity, r7);
    }

    /* renamed from: ̗̗̖̖̖̗  reason: not valid java name and contains not printable characters */
    private AlertDialogC22379 m72886() {
        if (C22415.m69530(this.f68295)) {
            return null;
        }
        return this.f68295.get(App.m73469());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̖̙̖̙  reason: not valid java name and contains not printable characters */
    public void m72887() {
        this.f68295.clear();
    }
}
