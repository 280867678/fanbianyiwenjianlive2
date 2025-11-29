package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import tencent.p239gt.IMeasurablePagerTitleView;
import tencent.p239gt.IPagerTitleView;
import tencent.p301it.BadgeRule;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class BadgePagerTitleView extends FrameLayout implements IMeasurablePagerTitleView {

    /* renamed from: a */
    public IPagerTitleView f5099a;

    /* renamed from: b */
    public View f5100b;

    /* renamed from: c */
    public boolean f5101c = true;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: a */
    public void mo8389a(int i, int i2) {
        IPagerTitleView dVar = this.f5099a;
        if (dVar != null) {
            dVar.mo8389a(i, i2);
        }
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: b */
    public void mo8388b(int i, int i2, float f, boolean z) {
        IPagerTitleView dVar = this.f5099a;
        if (dVar != null) {
            dVar.mo8388b(i, i2, f, z);
        }
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: c */
    public void mo8387c(int i, int i2) {
        IPagerTitleView dVar = this.f5099a;
        if (dVar != null) {
            dVar.mo8387c(i, i2);
        }
        if (this.f5101c) {
            setBadgeView(null);
        }
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: d */
    public void mo8386d(int i, int i2, float f, boolean z) {
        IPagerTitleView dVar = this.f5099a;
        if (dVar != null) {
            dVar.mo8386d(i, i2, f, z);
        }
    }

    public View getBadgeView() {
        return this.f5100b;
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentBottom() {
        IPagerTitleView dVar = this.f5099a;
        if (dVar instanceof IMeasurablePagerTitleView) {
            return ((IMeasurablePagerTitleView) dVar).getContentBottom();
        }
        return getBottom();
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentLeft() {
        if (!(this.f5099a instanceof IMeasurablePagerTitleView)) {
            return getLeft();
        }
        return ((IMeasurablePagerTitleView) this.f5099a).getContentLeft() + getLeft();
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentRight() {
        if (!(this.f5099a instanceof IMeasurablePagerTitleView)) {
            return getRight();
        }
        return ((IMeasurablePagerTitleView) this.f5099a).getContentRight() + getLeft();
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentTop() {
        IPagerTitleView dVar = this.f5099a;
        if (dVar instanceof IMeasurablePagerTitleView) {
            return ((IMeasurablePagerTitleView) dVar).getContentTop();
        }
        return getTop();
    }

    public IPagerTitleView getInnerPagerTitleView() {
        return this.f5099a;
    }

    public BadgeRule getXBadgeRule() {
        return null;
    }

    public BadgeRule getYBadgeRule() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        IPagerTitleView dVar = this.f5099a;
        if ((dVar instanceof View) && this.f5100b != null) {
            int[] iArr = new int[14];
            View view = (View) dVar;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            IPagerTitleView dVar2 = this.f5099a;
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
            iArr[12] = outline.m3593x(iArr[2], iArr[6], 2, iArr[6]);
            iArr[13] = outline.m3593x(iArr[3], iArr[7], 2, iArr[7]);
        }
    }

    public void setAutoCancelBadge(boolean z) {
        this.f5101c = z;
    }

    public void setBadgeView(View view) {
        if (this.f5100b != view) {
            this.f5100b = view;
            removeAllViews();
            if (this.f5099a instanceof View) {
                addView((View) this.f5099a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f5100b != null) {
                addView(this.f5100b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setInnerPagerTitleView(IPagerTitleView dVar) {
        if (this.f5099a != dVar) {
            this.f5099a = dVar;
            removeAllViews();
            if (this.f5099a instanceof View) {
                addView((View) this.f5099a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f5100b != null) {
                addView(this.f5100b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setXBadgeRule(BadgeRule aVar) {
        if (aVar != null) {
            throw null;
        }
    }

    public void setYBadgeRule(BadgeRule aVar) {
        if (aVar != null) {
            throw null;
        }
    }
}
