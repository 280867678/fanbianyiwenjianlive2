package a.b.i;

import a.b.d.a.a;
import a.h.j.l;
import a.h.k.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* loaded from: classes.dex */
public class r extends RadioButton implements e, l {

    /* renamed from: b  reason: collision with root package name */
    public final i f440b;

    /* renamed from: c  reason: collision with root package name */
    public final e f441c;

    /* renamed from: d  reason: collision with root package name */
    public final y f442d;

    public r(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        i iVar = new i(this);
        this.f440b = iVar;
        iVar.b(attributeSet, i);
        e eVar = new e(this);
        this.f441c = eVar;
        eVar.d(attributeSet, i);
        y yVar = new y(this);
        this.f442d = yVar;
        yVar.e(attributeSet, i);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f441c;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f442d;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        i iVar = this.f440b;
        return compoundPaddingLeft;
    }

    @Override // a.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f441c;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // a.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f441c;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // a.h.k.e
    public ColorStateList getSupportButtonTintList() {
        i iVar = this.f440b;
        if (iVar != null) {
            return iVar.f367b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        i iVar = this.f440b;
        if (iVar != null) {
            return iVar.f368c;
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f441c;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f441c;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(a.b(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        i iVar = this.f440b;
        if (iVar == null) {
            return;
        }
        if (iVar.f371f) {
            iVar.f371f = false;
            return;
        }
        iVar.f371f = true;
        iVar.a();
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f441c;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f441c;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // a.h.k.e
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        i iVar = this.f440b;
        if (iVar != null) {
            iVar.f367b = colorStateList;
            iVar.f369d = true;
            iVar.a();
        }
    }

    @Override // a.h.k.e
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        i iVar = this.f440b;
        if (iVar != null) {
            iVar.f368c = mode;
            iVar.f370e = true;
            iVar.a();
        }
    }
}
