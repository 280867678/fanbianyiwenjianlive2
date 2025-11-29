package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̖̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22791 implements AbstractC22750 {
    protected Context mContext;
    private int mId;
    protected LayoutInflater mInflater;

    /* renamed from: ̗̖̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private int f68947;

    /* renamed from: ̗̖̖̙̗̖̙  reason: not valid java name and contains not printable characters */
    private int f68948;

    /* renamed from: ̗̖̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    public AbstractC22755 f68949;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    public C22807 f68950;

    /* renamed from: ̗̙̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    protected LayoutInflater f68951;

    /* renamed from: ̗̙̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    private AbstractC22756 f68952;

    /* renamed from: ̗̙̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    protected Context f68953;

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public boolean mo69080(C22807 r1, C22817 r2) {
        return false;
    }

    /* renamed from: ̗ */
    public abstract void m69093(C22817 r1, AbstractC22754 r2);

    /* renamed from: ̗ */
    public boolean m69096(int i, C22817 r2) {
        return true;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69075(C22807 r1, C22817 r2) {
        return false;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̙̗̖̖̖ */
    public boolean mo72932() {
        return false;
    }

    public AbstractC22791(Context context, int i, int i2) {
        this.f68953 = context;
        this.f68951 = LayoutInflater.from(context);
        this.f68948 = i;
        this.f68947 = i2;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public void mo69077(Context context, C22807 r2) {
        this.mContext = context;
        this.mInflater = LayoutInflater.from(this.mContext);
        this.f68950 = r2;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖̙ */
    public AbstractC22755 mo69078(ViewGroup viewGroup) {
        if (this.f68949 == null) {
            this.f68949 = (AbstractC22755) this.f68951.inflate(this.f68948, viewGroup, false);
            this.f68949.m69110(this.f68950);
            mo72931(true);
        }
        return this.f68949;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖̖̙ */
    public void mo72931(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f68949;
        if (viewGroup != null) {
            C22807 r0 = this.f68950;
            int i = 0;
            if (r0 != null) {
                r0.m73210();
                ArrayList<C22817> arrayList = this.f68950.m73216();
                int size = arrayList.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    C22817 r5 = arrayList.get(i3);
                    if (m69096(i2, r5)) {
                        View childAt = viewGroup.getChildAt(i2);
                        C22817 itemData = childAt instanceof AbstractC22754 ? ((AbstractC22754) childAt).getItemData() : null;
                        View view = m69094(r5, childAt, viewGroup);
                        if (r5 != itemData) {
                            view.setPressed(false);
                            view.jumpDrawablesToCurrentState();
                        }
                        if (view != childAt) {
                            m69092(view, i2);
                        }
                        i2++;
                    }
                }
                i = i2;
            }
            while (i < viewGroup.getChildCount()) {
                if (!m69095(viewGroup, i)) {
                    i++;
                }
            }
        }
    }

    /* renamed from: ̙̗ */
    protected void m69092(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f68949).addView(view, i);
    }

    /* renamed from: ̗ */
    protected boolean m69095(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69081(AbstractC22756 r1) {
        this.f68952 = r1;
    }

    /* renamed from: ̙̗̙̙̗  reason: not valid java name and contains not printable characters */
    public AbstractC22756 m73192() {
        return this.f68952;
    }

    /* renamed from: ̖̗ */
    public AbstractC22754 m69097(ViewGroup viewGroup) {
        return (AbstractC22754) this.f68951.inflate(this.f68947, viewGroup, false);
    }

    /* renamed from: ̗ */
    public View m69094(C22817 r2, View view, ViewGroup viewGroup) {
        AbstractC22754 r3;
        if (view instanceof AbstractC22754) {
            r3 = (AbstractC22754) view;
        } else {
            r3 = m69097(viewGroup);
        }
        m69093(r2, r3);
        return (View) r3;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69079(C22807 r2, boolean z) {
        AbstractC22756 r0 = this.f68952;
        if (r0 != null) {
            r0.mo68778(r2, z);
        }
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69076(SubMenuC22769 r2) {
        AbstractC22756 r0 = this.f68952;
        if (r0 != null) {
            return r0.mo68777(r2);
        }
        return false;
    }

    @Override // cd.AbstractC22750
    public int getId() {
        return this.mId;
    }

    public void setId(int i) {
        this.mId = i;
    }
}
