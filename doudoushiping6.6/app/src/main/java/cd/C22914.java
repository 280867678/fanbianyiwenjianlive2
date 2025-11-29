package cd;

import android.view.ActionMode;
import android.view.Window;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̙̖̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22914 extends C22911 {

    /* renamed from: ̙̗̖̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22915 f69578;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C22914(C22915 r1, Window.Callback callback) {
        super(r1, callback);
        this.f69578 = r1;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        if (this.f69578.m73398()) {
            return m68791(callback);
        }
        return super.onWindowStartingActionMode(callback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public final ActionMode m68791(ActionMode.Callback callback) {
        C22858 r0 = new C22858(this.f69578.mContext, callback);
        AbstractC22849 r3 = this.f69578.̗̙(r0);
        if (r3 != null) {
            return r0.m68926(r3);
        }
        return null;
    }
}
