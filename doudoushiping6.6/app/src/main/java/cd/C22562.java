package cd;

import android.content.Context;
import android.os.Parcelable;
import android.support.p022v7.widget.Toolbar;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: cd.̖̙̖̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22562 implements AbstractC22750 {

    /* renamed from: ̖̖̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ Toolbar f68404;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    C22807 f68405;

    /* renamed from: ̙̙̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    public C22817 f68406;

    @Override // cd.AbstractC22750
    public int getId() {
        return 0;
    }

    @Override // cd.AbstractC22750
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // cd.AbstractC22750
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69081(AbstractC22756 r1) {
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69079(C22807 r1, boolean z) {
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖̙ */
    public AbstractC22755 mo69078(ViewGroup viewGroup) {
        return null;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69076(SubMenuC22769 r1) {
        return false;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̙̗̖̖̖  reason: not valid java name and contains not printable characters */
    public boolean mo72932() {
        return false;
    }

    public C22562(Toolbar toolbar) {
        this.f68404 = toolbar;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public void mo69077(Context context, C22807 r3) {
        C22817 r0;
        C22807 r2 = this.f68405;
        if (!(r2 == null || (r0 = this.f68406) == null)) {
            r2.mo69056(r0);
        }
        this.f68405 = r3;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖̖̙  reason: not valid java name and contains not printable characters */
    public void mo72931(boolean z) {
        if (this.f68406 != null) {
            C22807 r5 = this.f68405;
            boolean z2 = false;
            if (r5 != null) {
                int size = r5.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if (this.f68405.getItem(i) == this.f68406) {
                        z2 = true;
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (!z2) {
                mo69080(this.f68405, this.f68406);
            }
        }
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69075(C22807 r3, C22817 r4) {
        this.f68404.̗̙̗̖̙̖();
        ViewParent parent = this.f68404.̙̙̖̙̖̙̖.getParent();
        Toolbar toolbar = this.f68404;
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.̙̙̖̙̖̙̖);
            }
            Toolbar toolbar2 = this.f68404;
            toolbar2.addView(toolbar2.̙̙̖̙̖̙̖);
        }
        this.f68404.̖̖̖̙̙̖̖ = r4.getActionView();
        this.f68406 = r4;
        ViewParent parent2 = this.f68404.̖̖̖̙̙̖̖.getParent();
        Toolbar toolbar3 = this.f68404;
        if (parent2 != toolbar3) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar3.̖̖̖̙̙̖̖);
            }
            Toolbar.LayoutParams layoutParams = this.f68404.̗̙̗̙̗̖();
            layoutParams.gravity = 8388611 | (this.f68404.̙̖̙̖̖̖̙ & 112);
            layoutParams.̙̙̖̙̖̗̙ = 2;
            this.f68404.̖̖̖̙̙̖̖.setLayoutParams(layoutParams);
            Toolbar toolbar4 = this.f68404;
            toolbar4.addView(toolbar4.̖̖̖̙̙̖̖);
        }
        this.f68404.̗̙̗̗̙̙();
        this.f68404.requestLayout();
        r4.m73264(true);
        if (this.f68404.̖̖̖̙̙̖̖ instanceof AbstractC22847) {
            ((AbstractC22847) this.f68404.̖̖̖̙̙̖̖).onActionViewExpanded();
        }
        return true;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public boolean mo69080(C22807 r2, C22817 r3) {
        if (this.f68404.̖̖̖̙̙̖̖ instanceof AbstractC22847) {
            ((AbstractC22847) this.f68404.̖̖̖̙̙̖̖).onActionViewCollapsed();
        }
        Toolbar toolbar = this.f68404;
        toolbar.removeView(toolbar.̖̖̖̙̙̖̖);
        Toolbar toolbar2 = this.f68404;
        toolbar2.removeView(toolbar2.̙̙̖̙̖̙̖);
        Toolbar toolbar3 = this.f68404;
        toolbar3.̖̖̖̙̙̖̖ = null;
        toolbar3.̗̖̗̙̙̙();
        this.f68406 = null;
        this.f68404.requestLayout();
        r3.m73264(false);
        return true;
    }
}
