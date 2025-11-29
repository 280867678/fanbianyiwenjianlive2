package cd;

import android.content.Context;
import android.view.Window;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22935(24)
/* renamed from: cd.̗̙̖̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22910 extends C22919 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C22910(Context context, Window window, AbstractC22982 r3) {
        super(context, window, r3);
    }

    @Override // cd.C22919, cd.C22915
    /* renamed from: ̗ */
    Window.Callback mo68787(Window.Callback callback) {
        return new C22916(this, callback);
    }
}
