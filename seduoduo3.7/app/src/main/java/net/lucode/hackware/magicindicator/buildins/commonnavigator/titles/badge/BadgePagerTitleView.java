package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

/* loaded from: classes3.dex */
public class BadgePagerTitleView extends FrameLayout implements IMeasurablePagerTitleView {

    /* renamed from: a */
    public IPagerTitleView f41253a;

    /* renamed from: b */
    public View f41254b;

    /* renamed from: c */
    public boolean f41255c = true;

    /* renamed from: d */
    public BadgeRule f41256d;

    /* renamed from: e */
    public BadgeRule f41257e;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: a */
    public void mo3443a(int i, int i2) {
        IPagerTitleView iPagerTitleView = this.f41253a;
        if (iPagerTitleView != null) {
            iPagerTitleView.mo3443a(i, i2);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: b */
    public void mo3441b(int i, int i2) {
        IPagerTitleView iPagerTitleView = this.f41253a;
        if (iPagerTitleView != null) {
            iPagerTitleView.mo3441b(i, i2);
        }
        if (this.f41255c) {
            setBadgeView(null);
        }
    }

    public View getBadgeView() {
        return this.f41254b;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentBottom() {
        IPagerTitleView iPagerTitleView = this.f41253a;
        if (iPagerTitleView instanceof IMeasurablePagerTitleView) {
            return ((IMeasurablePagerTitleView) iPagerTitleView).getContentBottom();
        }
        return getBottom();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentLeft() {
        if (this.f41253a instanceof IMeasurablePagerTitleView) {
            return getLeft() + ((IMeasurablePagerTitleView) this.f41253a).getContentLeft();
        }
        return getLeft();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentRight() {
        if (this.f41253a instanceof IMeasurablePagerTitleView) {
            return getLeft() + ((IMeasurablePagerTitleView) this.f41253a).getContentRight();
        }
        return getRight();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentTop() {
        IPagerTitleView iPagerTitleView = this.f41253a;
        if (iPagerTitleView instanceof IMeasurablePagerTitleView) {
            return ((IMeasurablePagerTitleView) iPagerTitleView).getContentTop();
        }
        return getTop();
    }

    public IPagerTitleView getInnerPagerTitleView() {
        return this.f41253a;
    }

    public BadgeRule getXBadgeRule() {
        return this.f41256d;
    }

    public BadgeRule getYBadgeRule() {
        return this.f41257e;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        IPagerTitleView iPagerTitleView = this.f41253a;
        if ((iPagerTitleView instanceof View) && this.f41254b != null) {
            int[] iArr = new int[14];
            View view = (View) iPagerTitleView;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            IPagerTitleView iPagerTitleView2 = this.f41253a;
            if (iPagerTitleView2 instanceof IMeasurablePagerTitleView) {
                IMeasurablePagerTitleView iMeasurablePagerTitleView = (IMeasurablePagerTitleView) iPagerTitleView2;
                iArr[4] = iMeasurablePagerTitleView.getContentLeft();
                iArr[5] = iMeasurablePagerTitleView.getContentTop();
                iArr[6] = iMeasurablePagerTitleView.getContentRight();
                iArr[7] = iMeasurablePagerTitleView.getContentBottom();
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
            BadgeRule badgeRule = this.f41256d;
            if (badgeRule != null) {
                int b = iArr[badgeRule.m3439a().ordinal()] + this.f41256d.m3438b();
                View view2 = this.f41254b;
                view2.offsetLeftAndRight(b - view2.getLeft());
            }
            BadgeRule badgeRule2 = this.f41257e;
            if (badgeRule2 != null) {
                int b2 = iArr[badgeRule2.m3439a().ordinal()] + this.f41257e.m3438b();
                View view3 = this.f41254b;
                view3.offsetTopAndBottom(b2 - view3.getTop());
            }
        }
    }

    public void setAutoCancelBadge(boolean z) {
        this.f41255c = z;
    }

    public void setBadgeView(View view) {
        if (this.f41254b != view) {
            this.f41254b = view;
            removeAllViews();
            if (this.f41253a instanceof View) {
                addView((View) this.f41253a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f41254b != null) {
                addView(this.f41254b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setInnerPagerTitleView(IPagerTitleView iPagerTitleView) {
        if (this.f41253a != iPagerTitleView) {
            this.f41253a = iPagerTitleView;
            removeAllViews();
            if (this.f41253a instanceof View) {
                addView((View) this.f41253a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f41254b != null) {
                addView(this.f41254b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setXBadgeRule(BadgeRule badgeRule) {
        BadgeAnchor a;
        if (badgeRule == null || (a = badgeRule.m3439a()) == BadgeAnchor.LEFT || a == BadgeAnchor.RIGHT || a == BadgeAnchor.CONTENT_LEFT || a == BadgeAnchor.CONTENT_RIGHT || a == BadgeAnchor.CENTER_X || a == BadgeAnchor.LEFT_EDGE_CENTER_X || a == BadgeAnchor.RIGHT_EDGE_CENTER_X) {
            this.f41256d = badgeRule;
            return;
        }
        throw new IllegalArgumentException("x badge rule is wrong.");
    }

    public void setYBadgeRule(BadgeRule badgeRule) {
        BadgeAnchor a;
        if (badgeRule == null || (a = badgeRule.m3439a()) == BadgeAnchor.TOP || a == BadgeAnchor.BOTTOM || a == BadgeAnchor.CONTENT_TOP || a == BadgeAnchor.CONTENT_BOTTOM || a == BadgeAnchor.CENTER_Y || a == BadgeAnchor.TOP_EDGE_CENTER_Y || a == BadgeAnchor.BOTTOM_EDGE_CENTER_Y) {
            this.f41257e = badgeRule;
            return;
        }
        throw new IllegalArgumentException("y badge rule is wrong.");
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: a */
    public void mo3442a(int i, int i2, float f, boolean z) {
        IPagerTitleView iPagerTitleView = this.f41253a;
        if (iPagerTitleView != null) {
            iPagerTitleView.mo3442a(i, i2, f, z);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: b */
    public void mo3440b(int i, int i2, float f, boolean z) {
        IPagerTitleView iPagerTitleView = this.f41253a;
        if (iPagerTitleView != null) {
            iPagerTitleView.mo3440b(i, i2, f, z);
        }
    }
}
