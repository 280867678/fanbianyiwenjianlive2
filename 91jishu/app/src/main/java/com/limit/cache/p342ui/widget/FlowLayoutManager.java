package com.limit.cache.p342ui.widget;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import p063c.p089d.p090a.p093l.C1459g;

/* renamed from: com.limit.cache.ui.widget.FlowLayoutManager */
/* loaded from: classes.dex */
public class FlowLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: s */
    private int f24533s;

    /* renamed from: t */
    private int f24534t;

    /* renamed from: u */
    private int f24535u;

    /* renamed from: v */
    private SparseArray<Rect> f24536v = new SparseArray<>();

    public FlowLayoutManager() {
        m23657J1(true);
    }

    /* renamed from: X1 */
    private int m5275X1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i) {
        int i2;
        int i3;
        int i4;
        int m23618h0;
        int max;
        int paddingTop = getPaddingTop();
        if (m23638U() > 0) {
            for (int m23638U = m23638U() - 1; m23638U >= 0; m23638U--) {
                View m23639T = m23639T(m23638U);
                if (i > 0) {
                    if (m23627Z(m23639T) - i < paddingTop) {
                        m23584w1(m23639T, c0698v);
                        this.f24534t++;
                    }
                } else if (i < 0 && m23620f0(m23639T) - i > m23618h0() - getPaddingBottom()) {
                    m23584w1(m23639T, c0698v);
                    this.f24535u--;
                }
            }
        }
        int paddingLeft = getPaddingLeft();
        if (i < 0) {
            int m23615j0 = m23615j0() - 1;
            this.f24534t = 0;
            if (m23638U() > 0) {
                m23615j0 = m23605o0(m23639T(0)) - 1;
            }
            int i5 = m23615j0;
            while (true) {
                if (i5 < this.f24534t) {
                    break;
                }
                Rect rect = this.f24536v.get(i5);
                if ((rect.bottom - this.f24533s) - i < getPaddingTop()) {
                    this.f24534t = i5 + 1;
                    break;
                }
                View m23491o = c0698v.m23491o(i5);
                m23603p(m23491o, 0);
                m23658J0(m23491o, 0, 0);
                int i6 = rect.left;
                int i7 = rect.top;
                int i8 = this.f24533s;
                m23660I0(m23491o, i6, i7 - i8, rect.right, rect.bottom - i8);
                i5--;
            }
        } else {
            int i9 = this.f24534t;
            this.f24535u = m23615j0() - 1;
            if (m23638U() > 0) {
                View m23639T2 = m23639T(m23638U() - 1);
                i9 = m23605o0(m23639T2) + 1;
                int m23620f0 = m23620f0(m23639T2);
                i3 = m23621e0(m23639T2);
                i4 = Math.max(0, m5272a2(m23639T2));
                paddingTop = m23620f0;
            } else {
                i3 = paddingLeft;
                i4 = 0;
            }
            int i10 = paddingTop;
            int i11 = i4;
            int i12 = i3;
            for (int i13 = i9; i13 <= this.f24535u; i13++) {
                View m23491o2 = c0698v.m23491o(i13);
                m23606o(m23491o2);
                m23658J0(m23491o2, 0, 0);
                if (m5273Z1(m23491o2) + i12 <= m5271b2()) {
                    m23660I0(m23491o2, i12, i10, i12 + m5273Z1(m23491o2), i10 + m5272a2(m23491o2));
                    this.f24536v.put(i13, new Rect(i12, this.f24533s + i10, m5273Z1(m23491o2) + i12, m5272a2(m23491o2) + i10 + this.f24533s));
                    i12 += m5273Z1(m23491o2);
                    max = Math.max(i11, m5272a2(m23491o2));
                } else {
                    i12 = getPaddingLeft();
                    i10 += i11;
                    if (i10 - i > m23618h0() - getPaddingBottom()) {
                        m23584w1(m23491o2, c0698v);
                        this.f24535u = i13 - 1;
                        i11 = 0;
                    } else {
                        m23660I0(m23491o2, i12, i10, i12 + m5273Z1(m23491o2), i10 + m5272a2(m23491o2));
                        this.f24536v.put(i13, new Rect(i12, this.f24533s + i10, m5273Z1(m23491o2) + i12, m5272a2(m23491o2) + i10 + this.f24533s));
                        i12 += m5273Z1(m23491o2);
                        max = Math.max(0, m5272a2(m23491o2));
                    }
                }
                i11 = max;
            }
            View m23639T3 = m23639T(m23638U() - 1);
            if (m23605o0(m23639T3) == m23615j0() - 1 && (m23618h0 = (m23618h0() - getPaddingBottom()) - m23627Z(m23639T3)) > 0) {
                i2 = i - m23618h0;
                C1459g.m20686b("TAG", "count= [" + m23638U() + "],[recycler.getScrapList().size():" + c0698v.m23495k().size() + ", sp:" + i2 + ",  mVerticalOffset" + this.f24533s + ", ");
                return i2;
            }
        }
        i2 = i;
        C1459g.m20686b("TAG", "count= [" + m23638U() + "],[recycler.getScrapList().size():" + c0698v.m23495k().size() + ", sp:" + i2 + ",  mVerticalOffset" + this.f24533s + ", ");
        return i2;
    }

    /* renamed from: Y1 */
    private void m5274Y1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        m5275X1(c0698v, c0669a0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: I1 */
    public int mo5195I1(int i, RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (i == 0 || m23638U() == 0) {
            return 0;
        }
        int i2 = this.f24533s;
        if (i2 + i < 0) {
            i = -i2;
        } else if (i > 0) {
            View m23639T = m23639T(m23638U() - 1);
            if (m23605o0(m23639T) == m23615j0() - 1) {
                int m23618h0 = (m23618h0() - getPaddingBottom()) - m23627Z(m23639T);
                i = m23618h0 > 0 ? -m23618h0 : m23618h0 == 0 ? 0 : Math.min(i, -m23618h0);
            }
        }
        int m5275X1 = m5275X1(c0698v, c0669a0, i);
        this.f24533s += m5275X1;
        mo23440M0(-m5275X1);
        return m5275X1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: O */
    public RecyclerView.C0691p mo5276O() {
        return new RecyclerView.C0691p(-2, -2);
    }

    /* renamed from: Z1 */
    public int m5273Z1(View view) {
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        return m23622d0(view) + ((ViewGroup.MarginLayoutParams) c0691p).leftMargin + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
    }

    /* renamed from: a2 */
    public int m5272a2(View view) {
        RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
        return m23623c0(view) + ((ViewGroup.MarginLayoutParams) c0691p).topMargin + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
    }

    /* renamed from: b2 */
    public int m5271b2() {
        return (m23587v0() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: g1 */
    public void mo5188g1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0) {
        if (m23615j0() == 0) {
            m23663H(c0698v);
        } else if (m23638U() == 0 && c0669a0.m23573e()) {
        } else {
            m23663H(c0698v);
            this.f24533s = 0;
            this.f24534t = 0;
            this.f24535u = m23615j0();
            m5274Y1(c0698v, c0669a0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: w */
    public boolean mo5270w() {
        return true;
    }
}
