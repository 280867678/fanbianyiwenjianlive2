package cd;

import android.support.p019v4.view.ViewCompat;
import android.view.View;
import java.util.Comparator;

/* renamed from: cd.̖̙̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22651 implements Comparator<View> {
    public int compare(View view, View view2) {
        float z = ViewCompat.getZ(view);
        float z2 = ViewCompat.getZ(view2);
        if (z > z2) {
            return -1;
        }
        return z < z2 ? 1 : 0;
    }
}
