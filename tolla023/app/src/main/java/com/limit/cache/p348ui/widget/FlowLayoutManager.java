package com.limit.cache.p348ui.widget;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import p063c.p089d.p090a.p093l.C1474g;

/* renamed from: com.limit.cache.ui.widget.FlowLayoutManager */
/* loaded from: classes.dex */
public class FlowLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: s */
    private int f25279s;

    /* renamed from: t */
    private int f25280t;

    /* renamed from: u */
    private int f25281u;

    /* renamed from: v */
    private SparseArray<Rect> f25282v = new SparseArray<>();

    public FlowLayoutManager() {
        m24691J1(true);
    }

    /* renamed from: X1 */
    private int m5405X1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        int i2;
        int i3;
        int i4;
        int m24652h0;
        int max;
        int paddingTop = getPaddingTop();
        if (m24672U() > 0) {
            for (int m24672U = m24672U() - 1; m24672U >= 0; m24672U--) {
                View m24673T = m24673T(m24672U);
                if (i > 0) {
                    if (m24661Z(m24673T) - i < paddingTop) {
                        m24618w1(m24673T, c0698v);
                        this.f25280t++;
                    }
                } else if (i < 0 && m24654f0(m24673T) - i > m24652h0() - getPaddingBottom()) {
                    m24618w1(m24673T, c0698v);
                    this.f25281u--;
                }
            }
        }
        int paddingLeft = getPaddingLeft();
        if (i < 0) {
            int m24649j0 = m24649j0() - 1;
            this.f25280t = 0;
            if (m24672U() > 0) {
                m24649j0 = m24639o0(m24673T(0)) - 1;
            }
            int i5 = m24649j0;
            while (true) {
                if (i5 < this.f25280t) {
                    break;
                }
                Rect rect = this.f25282v.get(i5);
                if ((rect.bottom - this.f25279s) - i < getPaddingTop()) {
                    this.f25280t = i5 + 1;
                    break;
                }
                View m24525o = c0698v.m24525o(i5);
                m24637p(m24525o, 0);
                m24692J0(m24525o, 0, 0);
                int i6 = rect.left;
                int i7 = rect.top;
                int i8 = this.f25279s;
                m24694I0(m24525o, i6, i7 - i8, rect.right, rect.bottom - i8);
                i5--;
            }
        } else {
            int i9 = this.f25280t;
            this.f25281u = m24649j0() - 1;
            if (m24672U() > 0) {
                View m24673T2 = m24673T(m24672U() - 1);
                i9 = m24639o0(m24673T2) + 1;
                int m24654f0 = m24654f0(m24673T2);
                i3 = m24655e0(m24673T2);
                i4 = Math.max(0, m5402a2(m24673T2));
                paddingTop = m24654f0;
            } else {
                i3 = paddingLeft;
                i4 = 0;
            }
            int i10 = paddingTop;
            int i11 = i4;
            int i12 = i3;
            for (int i13 = i9; i13 <= this.f25281u; i13++) {
                View m24525o2 = c0698v.m24525o(i13);
                m24640o(m24525o2);
                m24692J0(m24525o2, 0, 0);
                if (m5403Z1(m24525o2) + i12 <= m5401b2()) {
                    m24694I0(m24525o2, i12, i10, i12 + m5403Z1(m24525o2), i10 + m5402a2(m24525o2));
                    this.f25282v.put(i13, new Rect(i12, this.f25279s + i10, m5403Z1(m24525o2) + i12, m5402a2(m24525o2) + i10 + this.f25279s));
                    i12 += m5403Z1(m24525o2);
                    max = Math.max(i11, m5402a2(m24525o2));
                } else {
                    i12 = getPaddingLeft();
                    i10 += i11;
                    if (i10 - i > m24652h0() - getPaddingBottom()) {
                        m24618w1(m24525o2, c0698v);
                        this.f25281u = i13 - 1;
                        i11 = 0;
                    } else {
                        m24694I0(m24525o2, i12, i10, i12 + m5403Z1(m24525o2), i10 + m5402a2(m24525o2));
                        this.f25282v.put(i13, new Rect(i12, this.f25279s + i10, m5403Z1(m24525o2) + i12, m5402a2(m24525o2) + i10 + this.f25279s));
                        i12 += m5403Z1(m24525o2);
                        max = Math.max(0, m5402a2(m24525o2));
                    }
                }
                i11 = max;
            }
            View m24673T3 = m24673T(m24672U() - 1);
            if (m24639o0(m24673T3) == m24649j0() - 1 && (m24652h0 = (m24652h0() - getPaddingBottom()) - m24661Z(m24673T3)) > 0) {
                i2 = i - m24652h0;
                C1474g.m21707b("TAG", "count= [" + m24672U() + "],[recycler.getScrapList().size():" + c0698v.m24529k().size() + ", sp:" + i2 + ",  mVerticalOffset" + this.f25279s + ", ");
                return i2;
            }
        }
        i2 = i;
        C1474g.m21707b("TAG", "count= [" + m24672U() + "],[recycler.getScrapList().size():" + c0698v.m24529k().size() + ", sp:" + i2 + ",  mVerticalOffset" + this.f25279s + ", ");
        return i2;
    }

    /* renamed from: Y1 */
    private void m5404Y1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        m5405X1(c0698v, c0669a0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5324I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (i == 0 || m24672U() == 0) {
            return 0;
        }
        int i2 = this.f25279s;
        if (i2 + i < 0) {
            i = -i2;
        } else if (i > 0) {
            View m24673T = m24673T(m24672U() - 1);
            if (m24639o0(m24673T) == m24649j0() - 1) {
                int m24652h0 = (m24652h0() - getPaddingBottom()) - m24661Z(m24673T);
                i = m24652h0 > 0 ? -m24652h0 : m24652h0 == 0 ? 0 : Math.min(i, -m24652h0);
            }
        }
        int m5405X1 = m5405X1(c0698v, c0669a0, i);
        this.f25279s += m5405X1;
        mo24474M0(-m5405X1);
        return m5405X1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5406O() {
        return new RecyclerView.C0691p(-2, -2);
    }

    /* renamed from: Z1 */
    public int m5403Z1(View view) {
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        return m24656d0(view) + ((ViewGroup.MarginLayoutParams) c0691p).leftMargin + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
    }

    /* renamed from: a2 */
    public int m5402a2(View view) {
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        return m24657c0(view) + ((ViewGroup.MarginLayoutParams) c0691p).topMargin + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
    }

    /* renamed from: b2 */
    public int m5401b2() {
        return (m24621v0() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5317g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (m24649j0() == 0) {
            m24697H(c0698v);
        } else if (m24672U() == 0 && c0669a0.m24607e()) {
        } else {
            m24697H(c0698v);
            this.f25279s = 0;
            this.f25280t = 0;
            this.f25281u = m24649j0();
            m5404Y1(c0698v, c0669a0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo5400w() {
        return true;
    }
}
