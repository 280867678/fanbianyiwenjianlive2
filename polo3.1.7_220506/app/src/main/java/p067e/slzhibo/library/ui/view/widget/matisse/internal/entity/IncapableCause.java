package p067e.slzhibo.library.ui.view.widget.matisse.internal.entity;

import android.content.Context;
import android.support.p001v4.app.FragmentActivity;
import android.widget.Toast;
import com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.widget.IncapableDialog;

/* renamed from: e.t.a.h.f.k.w.e.a.b */
/* loaded from: classes2.dex */
public class IncapableCause {

    /* renamed from: a */
    public int f19703a = 0;

    /* renamed from: b */
    public String f19704b;

    /* renamed from: c */
    public String f19705c;

    public IncapableCause(String str) {
        this.f19705c = str;
    }

    /* renamed from: a */
    public static void m2031a(Context context, IncapableCause bVar) {
        if (bVar != null) {
            int i = bVar.f19703a;
            if (i == 1) {
                IncapableDialog.m13732a(bVar.f19704b, bVar.f19705c).show(((FragmentActivity) context).getSupportFragmentManager(), IncapableDialog.class.getName());
            } else if (i != 2) {
                Toast.makeText(context, bVar.f19705c, 0).show();
            }
        }
    }
}
