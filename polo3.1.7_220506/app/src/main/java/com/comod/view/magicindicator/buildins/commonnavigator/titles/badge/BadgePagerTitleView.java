package com.comod.view.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import p067e.p130f.p148b.p149a.p151e.p152c.p155c.p156a.BadgeRule;

/* loaded from: classes.dex */
public class BadgePagerTitleView extends FrameLayout implements IMeasurablePagerTitleView {

    /* renamed from: b */
    public IPagerTitleView f1910b;

    /* renamed from: c */
    public View f1911c;

    /* renamed from: d */
    public boolean f1912d = true;

    /* renamed from: e */
    public BadgeRule f1913e;

    /* renamed from: f */
    public BadgeRule f1914f;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: a */
    public void mo8979a(int i, int i2) {
        IPagerTitleView dVar = this.f1910b;
        if (dVar != null) {
            dVar.mo8979a(i, i2);
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: b */
    public void mo8977b(int i, int i2) {
        IPagerTitleView dVar = this.f1910b;
        if (dVar != null) {
            dVar.mo8977b(i, i2);
        }
        if (this.f1912d) {
            setBadgeView(null);
        }
    }

    public View getBadgeView() {
        return this.f1911c;
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView
    public int getContentBottom() {
        IPagerTitleView dVar = this.f1910b;
        if (dVar instanceof IMeasurablePagerTitleView) {
            return ((IMeasurablePagerTitleView) dVar).getContentBottom();
        }
        return getBottom();
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView
    public int getContentLeft() {
        if (this.f1910b instanceof IMeasurablePagerTitleView) {
            return getLeft() + ((IMeasurablePagerTitleView) this.f1910b).getContentLeft();
        }
        return getLeft();
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView
    public int getContentRight() {
        if (this.f1910b instanceof IMeasurablePagerTitleView) {
            return getLeft() + ((IMeasurablePagerTitleView) this.f1910b).getContentRight();
        }
        return getRight();
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView
    public int getContentTop() {
        IPagerTitleView dVar = this.f1910b;
        if (dVar instanceof IMeasurablePagerTitleView) {
            return ((IMeasurablePagerTitleView) dVar).getContentTop();
        }
        return getTop();
    }

    public IPagerTitleView getInnerPagerTitleView() {
        return this.f1910b;
    }

    public BadgeRule getXBadgeRule() {
        return this.f1913e;
    }

    public BadgeRule getYBadgeRule() {
        return this.f1914f;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        IPagerTitleView dVar = this.f1910b;
        if ((dVar instanceof View) && this.f1911c != null) {
            int[] iArr = new int[14];
            View view = (View) dVar;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            IPagerTitleView dVar2 = this.f1910b;
            if (dVar2 instanceof IMeasurablePagerTitleView) {
                IMeasurablePagerTitleView bVar = (IMeasurablePagerTitleView) dVar2;
                iArr[4] = bVar.getContentLeft();
                iArr[5] = bVar.getContentTop();
                iArr[6] = bVar.getContentRight();
                iArr[7] = bVar.getContentBottom();
            } else {
                for (int i5 = 4; i5 < 8; i5++) {
                    iArr[i5] = iArr[i5 - 4];
                }
            }
            iArr[8] = view.getWidth() / 2;
            iArr[9] = view.getHeight() / 2;
            iArr[10] = iArr[4] / 2;
            iArr[11] = iArr[5] / 2;
            iArr[12] = iArr[6] + ((iArr[2] - iArr[6]) / 2);
            iArr[13] = iArr[7] + ((iArr[3] - iArr[7]) / 2);
            BadgeRule aVar = this.f1913e;
            if (aVar == null) {
                BadgeRule aVar2 = this.f1914f;
                if (aVar2 != null) {
                    aVar2.m8973a();
                    throw null;
                }
                return;
            }
            aVar.m8973a();
            throw null;
        }
    }

    public void setAutoCancelBadge(boolean z) {
        this.f1912d = z;
    }

    public void setBadgeView(View view) {
        if (this.f1911c != view) {
            this.f1911c = view;
            removeAllViews();
            if (this.f1910b instanceof View) {
                addView((View) this.f1910b, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f1911c != null) {
                addView(this.f1911c, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setInnerPagerTitleView(IPagerTitleView dVar) {
        if (this.f1910b != dVar) {
            this.f1910b = dVar;
            removeAllViews();
            if (this.f1910b instanceof View) {
                addView((View) this.f1910b, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f1911c != null) {
                addView(this.f1911c, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setXBadgeRule(BadgeRule aVar) {
        if (aVar == null) {
            this.f1913e = aVar;
        } else {
            aVar.m8973a();
            throw null;
        }
    }

    public void setYBadgeRule(BadgeRule aVar) {
        if (aVar == null) {
            this.f1914f = aVar;
        } else {
            aVar.m8973a();
            throw null;
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: a */
    public void mo8978a(int i, int i2, float f, boolean z) {
        IPagerTitleView dVar = this.f1910b;
        if (dVar != null) {
            dVar.mo8978a(i, i2, f, z);
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: b */
    public void mo8976b(int i, int i2, float f, boolean z) {
        IPagerTitleView dVar = this.f1910b;
        if (dVar != null) {
            dVar.mo8976b(i, i2, f, z);
        }
    }
}
