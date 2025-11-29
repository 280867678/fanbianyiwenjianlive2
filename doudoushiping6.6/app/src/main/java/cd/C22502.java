package cd;

import android.app.Activity;
import android.widget.Toast;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import java.util.Hashtable;
import java.util.Map;

@Dex2C
/* renamed from: cd.̖̗̗̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22502 {

    /* renamed from: ̙̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    private static C22502 f68323;

    /* renamed from: ̖̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    private boolean f68324 = false;

    /* renamed from: ̙̙̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    private Map<Activity, AlertDialogC22379> f68325 = new Hashtable();

    /* renamed from: ̗̗̙̙̙̙  reason: not valid java name and contains not printable characters */
    public static C22502 m72899() {
        if (f68323 == null) {
            f68323 = new C22502();
        }
        return f68323;
    }

    /* renamed from: ̗ */
    private AlertDialogC22379 m69357(C22467 r12) {
        AlertDialogC22384 r8;
        Activity activity = App.m73469();
        switch (r12.m72857()) {
            case 2:
                r8 = new AlertDialogC22379(activity);
                break;
            case 3:
                r8 = new AlertDialogC22385(activity, r12.m72854());
                break;
            case 4:
                r8 = new AlertDialogC22316(activity);
                break;
            case 5:
                r8 = new AlertDialogC22314(activity, r12.getMessage().trim());
                break;
            case 6:
                r8 = new AlertDialogC22384(activity, r12.getMessage());
                break;
            default:
                return null;
        }
        if (C22415.m72736(r12.m72848())) {
            r8.mo69582(r12.m72848(), new View$OnClickListenerC22501(this, r12, r12.m72855(), r12.m72853(), activity, r8));
        }
        if (C22415.m72736(r12.m72859())) {
            r8.mo69583(r12.m72859(), new View$OnClickListenerC22501(this, r12, r12.m72858(), r12.m72849(), activity, r8));
        }
        if (C22415.m72736(r12.m72847())) {
            r8.mo69581(r12.m72847(), new View$OnClickListenerC22501(this, r12, r12.m72850(), r12.m72852(), activity, r8));
        }
        r8.setTitle(r12.getTitle());
        r8.setMessage(r12.getMessage());
        r8.setCancelable(r12.m72851() == 0);
        this.f68325.put(activity, r8);
        return r8;
    }

    /* renamed from: ̗̗̖̖̖̗  reason: not valid java name and contains not printable characters */
    private AlertDialogC22379 m72897() {
        if (C22415.m69530(this.f68325)) {
            return null;
        }
        return this.f68325.get(App.m73469());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̖̙̖̙  reason: not valid java name and contains not printable characters */
    public void m72898() {
        this.f68325.clear();
    }

    /* renamed from: ̖ */
    public void m69358(C22467 r4) {
        if (r4.m72856() != 1 || !C22489.m72876().equals(C22357.m72639(r4.getMessage()))) {
            switch (r4.m72857()) {
                case 1:
                    if (!this.f68324) {
                        Toast.makeText(App.getContext(), r4.getMessage(), 1).show();
                        C22489.m72880(C22357.m72639(r4.getMessage()));
                        this.f68324 = true;
                        return;
                    }
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    m69357(r4);
                    showDialog();
                    return;
                default:
                    return;
            }
        } else {
            this.f68324 = true;
        }
    }

    private void showDialog() {
        AlertDialogC22379 r0;
        if (!this.f68324 && (r0 = m72897()) != null) {
            r0.show();
        }
    }
}
