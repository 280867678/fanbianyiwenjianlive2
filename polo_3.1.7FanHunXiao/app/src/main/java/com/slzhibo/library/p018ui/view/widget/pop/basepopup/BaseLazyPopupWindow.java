package com.slzhibo.library.p018ui.view.widget.pop.basepopup;

import android.app.Dialog;
import android.content.Context;
import android.support.p001v4.app.Fragment;
import android.util.Pair;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BaseLazyPopupWindow */
/* loaded from: classes2.dex */
public abstract class BaseLazyPopupWindow extends BasePopupWindow {

    /* renamed from: l */
    public boolean f9037l = false;

    /* renamed from: m */
    public Pair<Integer, Integer> f9038m;

    public BaseLazyPopupWindow(Context context, int i, int i2) {
        super(context, i, i2);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: a */
    public void mo13578a(Object obj, int i, int i2) {
        super.mo13578a(obj, i, i2);
        this.f9038m = Pair.create(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: b */
    public void mo13569b(View view, boolean z) {
        if (!this.f9037l) {
            m13688r();
        }
        super.mo13569b(view, z);
    }

    /* renamed from: r */
    public final void m13688r() {
        this.f9037l = true;
        Pair<Integer, Integer> pair = this.f9038m;
        if (pair != null) {
            mo13594a(((Integer) pair.first).intValue(), ((Integer) this.f9038m.second).intValue());
            this.f9038m = null;
            return;
        }
        mo13594a(0, 0);
    }

    public BaseLazyPopupWindow(Fragment fragment, int i, int i2) {
        super(fragment, i, i2);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow
    /* renamed from: a */
    public void mo13594a(int i, int i2) {
        if (this.f9037l) {
            super.mo13594a(i, i2);
        }
    }

    public BaseLazyPopupWindow(Dialog dialog, int i, int i2) {
        super(dialog, i, i2);
    }
}
