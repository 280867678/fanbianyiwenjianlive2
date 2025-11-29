package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.AbstractC5909b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p398c.p399a.C5913a;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView */
/* loaded from: classes2.dex */
public class BadgePagerTitleView extends FrameLayout implements AbstractC5909b {

    /* renamed from: b */
    public IPagerTitleView f8841b;

    /* renamed from: c */
    public View f8842c;

    /* renamed from: d */
    public boolean f8843d = true;

    /* renamed from: e */
    public C5913a f8844e;

    /* renamed from: f */
    public C5913a f8845f;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: a */
    public void mo2066a(int i, int i2) {
        IPagerTitleView dVar = this.f8841b;
        if (dVar != null) {
            dVar.mo2066a(i, i2);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: b */
    public void mo2064b(int i, int i2) {
        IPagerTitleView dVar = this.f8841b;
        if (dVar != null) {
            dVar.mo2064b(i, i2);
        }
        if (this.f8843d) {
            setBadgeView(null);
        }
    }

    public View getBadgeView() {
        return this.f8842c;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentBottom() {
        IPagerTitleView dVar = this.f8841b;
        if (dVar instanceof AbstractC5909b) {
            return ((AbstractC5909b) dVar).getContentBottom();
        }
        return getBottom();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentLeft() {
        if (this.f8841b instanceof AbstractC5909b) {
            return getLeft() + ((AbstractC5909b) this.f8841b).getContentLeft();
        }
        return getLeft();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentRight() {
        if (this.f8841b instanceof AbstractC5909b) {
            return getLeft() + ((AbstractC5909b) this.f8841b).getContentRight();
        }
        return getRight();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentTop() {
        IPagerTitleView dVar = this.f8841b;
        if (dVar instanceof AbstractC5909b) {
            return ((AbstractC5909b) dVar).getContentTop();
        }
        return getTop();
    }

    public IPagerTitleView getInnerPagerTitleView() {
        return this.f8841b;
    }

    public C5913a getXBadgeRule() {
        return this.f8844e;
    }

    public C5913a getYBadgeRule() {
        return this.f8845f;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        IPagerTitleView dVar = this.f8841b;
        if ((dVar instanceof View) && this.f8842c != null) {
            int[] iArr = new int[14];
            View view = (View) dVar;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            IPagerTitleView dVar2 = this.f8841b;
            if (dVar2 instanceof AbstractC5909b) {
                AbstractC5909b bVar = (AbstractC5909b) dVar2;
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
            C5913a aVar = this.f8844e;
            if (aVar == null) {
                C5913a aVar2 = this.f8845f;
                if (aVar2 != null) {
                    aVar2.m2060a();
                    throw null;
                }
                return;
            }
            aVar.m2060a();
            throw null;
        }
    }

    public void setAutoCancelBadge(boolean z) {
        this.f8843d = z;
    }

    public void setBadgeView(View view) {
        if (this.f8842c != view) {
            this.f8842c = view;
            removeAllViews();
            if (this.f8841b instanceof View) {
                addView((View) this.f8841b, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f8842c != null) {
                addView(this.f8842c, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setInnerPagerTitleView(IPagerTitleView dVar) {
        if (this.f8841b != dVar) {
            this.f8841b = dVar;
            removeAllViews();
            if (this.f8841b instanceof View) {
                addView((View) this.f8841b, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f8842c != null) {
                addView(this.f8842c, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setXBadgeRule(C5913a aVar) {
        if (aVar == null) {
            this.f8844e = aVar;
        } else {
            aVar.m2060a();
            throw null;
        }
    }

    public void setYBadgeRule(C5913a aVar) {
        if (aVar == null) {
            this.f8845f = aVar;
        } else {
            aVar.m2060a();
            throw null;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: a */
    public void mo2065a(int i, int i2, float f, boolean z) {
        IPagerTitleView dVar = this.f8841b;
        if (dVar != null) {
            dVar.mo2065a(i, i2, f, z);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: b */
    public void mo2063b(int i, int i2, float f, boolean z) {
        IPagerTitleView dVar = this.f8841b;
        if (dVar != null) {
            dVar.mo2063b(i, i2, f, z);
        }
    }
}
