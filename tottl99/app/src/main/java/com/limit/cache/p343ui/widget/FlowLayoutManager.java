package com.limit.cache.p343ui.widget;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import p063c.p089d.p090a.p093l.C1441g;

/* renamed from: com.limit.cache.ui.widget.FlowLayoutManager */
/* loaded from: classes.dex */
public class FlowLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: s */
    private int f22381s;

    /* renamed from: t */
    private int f22382t;

    /* renamed from: u */
    private int f22383u;

    /* renamed from: v */
    private SparseArray<Rect> f22384v = new SparseArray<>();

    public FlowLayoutManager() {
        mo3935J1(true);
    }

    /* renamed from: X1 */
    private int m26667X1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, int i) {
        int i2;
        int i3;
        int i4;
        int mo3980h0;
        int max;
        int paddingTop = getPaddingTop();
        if (mo3956U() > 0) {
            for (int mo3956U = mo3956U() - 1; mo3956U >= 0; mo3956U--) {
                View mo3955T = mo3955T(mo3956U);
                if (i > 0) {
                    if (mo3964Z(mo3955T) - i < paddingTop) {
                        mo4013w1(mo3955T, c0681v);
                        this.f22382t++;
                    }
                } else if (i < 0 && mo3972f0(mo3955T) - i > mo3980h0() - getPaddingBottom()) {
                    mo4013w1(mo3955T, c0681v);
                    this.f22383u--;
                }
            }
        }
        int paddingLeft = getPaddingLeft();
        if (i < 0) {
            int mo3983j0 = mo3983j0() - 1;
            this.f22382t = 0;
            if (mo3956U() > 0) {
                mo3983j0 = mo3994o0(mo3955T(0)) - 1;
            }
            int i5 = mo3983j0;
            while (true) {
                if (i5 < this.f22382t) {
                    break;
                }
                Rect rect = this.f22384v.get(i5);
                if ((rect.bottom - this.f22381s) - i < getPaddingTop()) {
                    this.f22382t = i5 + 1;
                    break;
                }
                View mo4237o = c0681v.mo4237o(i5);
                mo3996p(mo4237o, 0);
                mo3934J0(mo4237o, 0, 0);
                int i6 = rect.left;
                int i7 = rect.top;
                int i8 = this.f22381s;
                mo3933I0(mo4237o, i6, i7 - i8, rect.right, rect.bottom - i8);
                i5--;
            }
        } else {
            int i9 = this.f22382t;
            this.f22383u = mo3983j0() - 1;
            if (mo3956U() > 0) {
                View mo3955T2 = mo3955T(mo3956U() - 1);
                i9 = mo3994o0(mo3955T2) + 1;
                int mo3972f0 = mo3972f0(mo3955T2);
                i3 = mo3970e0(mo3955T2);
                i4 = Math.max(0, mo21863a2(mo3955T2));
                paddingTop = mo3972f0;
            } else {
                i3 = paddingLeft;
                i4 = 0;
            }
            int i10 = paddingTop;
            int i11 = i4;
            int i12 = i3;
            for (int i13 = i9; i13 <= this.f22383u; i13++) {
                View mo4237o2 = c0681v.mo4237o(i13);
                mo3993o(mo4237o2);
                mo3934J0(mo4237o2, 0, 0);
                if (mo21862Z1(mo4237o2) + i12 <= mo21864b2()) {
                    mo3933I0(mo4237o2, i12, i10, i12 + mo21862Z1(mo4237o2), i10 + mo21863a2(mo4237o2));
                    this.f22384v.put(i13, new Rect(i12, this.f22381s + i10, mo21862Z1(mo4237o2) + i12, mo21863a2(mo4237o2) + i10 + this.f22381s));
                    i12 += mo21862Z1(mo4237o2);
                    max = Math.max(i11, mo21863a2(mo4237o2));
                } else {
                    i12 = getPaddingLeft();
                    i10 += i11;
                    if (i10 - i > mo3980h0() - getPaddingBottom()) {
                        mo4013w1(mo4237o2, c0681v);
                        this.f22383u = i13 - 1;
                        i11 = 0;
                    } else {
                        mo3933I0(mo4237o2, i12, i10, i12 + mo21862Z1(mo4237o2), i10 + mo21863a2(mo4237o2));
                        this.f22384v.put(i13, new Rect(i12, this.f22381s + i10, mo21862Z1(mo4237o2) + i12, mo21863a2(mo4237o2) + i10 + this.f22381s));
                        i12 += mo21862Z1(mo4237o2);
                        max = Math.max(0, mo21863a2(mo4237o2));
                    }
                }
                i11 = max;
            }
            View mo3955T3 = mo3955T(mo3956U() - 1);
            if (mo3994o0(mo3955T3) == mo3983j0() - 1 && (mo3980h0 = (mo3980h0() - getPaddingBottom()) - mo3964Z(mo3955T3)) > 0) {
                i2 = i - mo3980h0;
                C1441g.m7354b("TAG", "count= [" + mo3956U() + "],[recycler.getScrapList().size():" + c0681v.mo4233k().size() + ", sp:" + i2 + ",  mVerticalOffset" + this.f22381s + ", ");
                return i2;
            }
        }
        i2 = i;
        C1441g.m7354b("TAG", "count= [" + mo3956U() + "],[recycler.getScrapList().size():" + c0681v.mo4233k().size() + ", sp:" + i2 + ",  mVerticalOffset" + this.f22381s + ", ");
        return i2;
    }

    /* renamed from: Y1 */
    private void m26668Y1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        m26667X1(c0681v, c0652a0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo3649I1(int i, RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (i == 0 || mo3956U() == 0) {
            return 0;
        }
        int i2 = this.f22381s;
        if (i2 + i < 0) {
            i = -i2;
        } else if (i > 0) {
            View mo3955T = mo3955T(mo3956U() - 1);
            if (mo3994o0(mo3955T) == mo3983j0() - 1) {
                int mo3980h0 = (mo3980h0() - getPaddingBottom()) - mo3964Z(mo3955T);
                i = mo3980h0 > 0 ? -mo3980h0 : mo3980h0 == 0 ? 0 : Math.min(i, -mo3980h0);
            }
        }
        int m26667X1 = m26667X1(c0681v, c0652a0, i);
        this.f22381s += m26667X1;
        mo3943M0(-m26667X1);
        return m26667X1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0674p mo3651O() {
        return new RecyclerView.C0674p(-2, -2);
    }

    /* renamed from: Z1 */
    public int mo21862Z1(View view) {
        RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
        return mo3969d0(view) + ((ViewGroup.MarginLayoutParams) c0674p).leftMargin + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin;
    }

    /* renamed from: a2 */
    public int mo21863a2(View view) {
        RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
        return mo3968c0(view) + ((ViewGroup.MarginLayoutParams) c0674p).topMargin + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin;
    }

    /* renamed from: b2 */
    public int mo21864b2() {
        return (mo4010v0() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo3665g1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0) {
        if (mo3983j0() == 0) {
            mo3930H(c0681v);
        } else if (mo3956U() == 0 && c0652a0.mo4030e()) {
        } else {
            mo3930H(c0681v);
            this.f22381s = 0;
            this.f22382t = 0;
            this.f22383u = mo3983j0();
            m26668Y1(c0681v, c0652a0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo3722w() {
        return true;
    }
}
