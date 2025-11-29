package razerdp.basepopup;

import android.os.Build;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: razerdp.basepopup.m */
/* loaded from: classes.dex */
public class C21667m extends AbstractC21654f {

    /* renamed from: a */
    private static final String f67280a = "PopupWindowProxy";

    public C21667m(View view, int i, int i2, BasePopupHelper basePopupHelper) {
        super(view, i, i2, basePopupHelper);
    }

    /* renamed from: c */
    public void m628c(View view, int i, int i2, int i3) {
        C21655g.m652a(this, view, i, i2, i3);
    }

    /* renamed from: a */
    public void m631a(View view, int i, int i2) {
        m628c(view, i, i2, 0);
    }

    /* renamed from: d */
    public void m627d(View view, int i, int i2, int i3) {
        C21655g.m650b(this, view, i, i2, i3);
    }

    @Override // razerdp.basepopup.AbstractC21654f
    /* renamed from: a */
    public void mo630a(View view, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 19) {
            super.showAsDropDown(view, i, i2, i3);
        } else {
            super.showAsDropDown(view, i, i2);
        }
    }

    @Override // razerdp.basepopup.AbstractC21654f
    /* renamed from: b */
    public void mo629b(View view, int i, int i2, int i3) {
        super.showAtLocation(view, i, i2, i3);
    }

    @Override // razerdp.basepopup.AbstractC21654f
    /* renamed from: a */
    public boolean mo632a() {
        return super.isShowing();
    }
}
