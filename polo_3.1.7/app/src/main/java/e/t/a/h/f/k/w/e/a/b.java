package e.t.a.h.f.k.w.e.a;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.widget.Toast;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog;

/* compiled from: IncapableCause.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public int f13635a = 0;

    /* renamed from: b  reason: collision with root package name */
    public String f13636b;

    /* renamed from: c  reason: collision with root package name */
    public String f13637c;

    public b(String str) {
        this.f13637c = str;
    }

    public static void a(Context context, b bVar) {
        if (bVar != null) {
            int i2 = bVar.f13635a;
            if (i2 == 1) {
                IncapableDialog.a(bVar.f13636b, bVar.f13637c).show(((FragmentActivity) context).getSupportFragmentManager(), IncapableDialog.class.getName());
            } else if (i2 != 2) {
                Toast.makeText(context, bVar.f13637c, 0).show();
            }
        }
    }
}
