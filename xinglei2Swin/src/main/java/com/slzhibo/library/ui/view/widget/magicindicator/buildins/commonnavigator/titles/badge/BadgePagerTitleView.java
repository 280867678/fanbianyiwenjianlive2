package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

public class BadgePagerTitleView extends FrameLayout implements IMeasurablePagerTitleView {
    private boolean mAutoCancelBadge = true;
    private View mBadgeView;
    private IPagerTitleView mInnerPagerTitleView;
    private BadgeRule mXBadgeRule;
    private BadgeRule mYBadgeRule;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    public void onSelected(int i, int i2) {
        IPagerTitleView iPagerTitleView = this.mInnerPagerTitleView;
        if (iPagerTitleView != null) {
            iPagerTitleView.onSelected(i, i2);
        }
        if (this.mAutoCancelBadge != 0) {
            setBadgeView(0);
        }
    }

    public void onDeselected(int i, int i2) {
        IPagerTitleView iPagerTitleView = this.mInnerPagerTitleView;
        if (iPagerTitleView != null) {
            iPagerTitleView.onDeselected(i, i2);
        }
    }

    public void onLeave(int i, int i2, float f, boolean z) {
        IPagerTitleView iPagerTitleView = this.mInnerPagerTitleView;
        if (iPagerTitleView != null) {
            iPagerTitleView.onLeave(i, i2, f, z);
        }
    }

    public void onEnter(int i, int i2, float f, boolean z) {
        IPagerTitleView iPagerTitleView = this.mInnerPagerTitleView;
        if (iPagerTitleView != null) {
            iPagerTitleView.onEnter(i, i2, f, z);
        }
    }

    public IPagerTitleView getInnerPagerTitleView() {
        return this.mInnerPagerTitleView;
    }

    public void setInnerPagerTitleView(IPagerTitleView iPagerTitleView) {
        if (this.mInnerPagerTitleView != iPagerTitleView) {
            this.mInnerPagerTitleView = iPagerTitleView;
            removeAllViews();
            if ((this.mInnerPagerTitleView instanceof View) != null) {
                addView((View) this.mInnerPagerTitleView, new LayoutParams(-1, -1));
            }
            if (this.mBadgeView != null) {
                addView(this.mBadgeView, new LayoutParams(-2, -2));
            }
        }
    }

    public View getBadgeView() {
        return this.mBadgeView;
    }

    public void setBadgeView(View view) {
        if (this.mBadgeView != view) {
            this.mBadgeView = view;
            removeAllViews();
            if ((this.mInnerPagerTitleView instanceof View) != null) {
                addView((View) this.mInnerPagerTitleView, new LayoutParams(-1, -1));
            }
            if (this.mBadgeView != null) {
                addView(this.mBadgeView, new LayoutParams(-2, -2));
            }
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z = this.mInnerPagerTitleView;
        if ((z instanceof View) != 0 && this.mBadgeView != 0) {
            i = new int[14];
            View view = (View) z;
            i[0] = view.getLeft();
            i[1] = view.getTop();
            i[2] = view.getRight();
            i[3] = view.getBottom();
            i2 = this.mInnerPagerTitleView;
            if (i2 instanceof IMeasurablePagerTitleView) {
                IMeasurablePagerTitleView iMeasurablePagerTitleView = (IMeasurablePagerTitleView) i2;
                i[4] = iMeasurablePagerTitleView.getContentLeft();
                i[5] = iMeasurablePagerTitleView.getContentTop();
                i[6] = iMeasurablePagerTitleView.getContentRight();
                i[7] = iMeasurablePagerTitleView.getContentBottom();
            } else {
                for (i2 = 4; i2 < 8; i2++) {
                    i[i2] = i[i2 - 4];
                }
            }
            i[8] = view.getWidth() / 2;
            i[9] = view.getHeight() / true;
            i[true] = i[4] / 2;
            i[true] = i[5] / 2;
            i[true] = i[6] + ((i[2] - i[6]) / 2);
            i[true] = i[7] + ((i[3] - i[7]) / 2);
            z = this.mXBadgeRule;
            if (z) {
                z = i[z.getAnchor().ordinal()] + this.mXBadgeRule.getOffset();
                i2 = this.mBadgeView;
                i2.offsetLeftAndRight(z - i2.getLeft());
            }
            z = this.mYBadgeRule;
            if (z) {
                z = i[z.getAnchor().ordinal()] + this.mYBadgeRule.getOffset();
                i = this.mBadgeView;
                i.offsetTopAndBottom(z - i.getTop());
            }
        }
    }

    public int getContentLeft() {
        if (this.mInnerPagerTitleView instanceof IMeasurablePagerTitleView) {
            return getLeft() + ((IMeasurablePagerTitleView) this.mInnerPagerTitleView).getContentLeft();
        }
        return getLeft();
    }

    public int getContentTop() {
        IPagerTitleView iPagerTitleView = this.mInnerPagerTitleView;
        if (iPagerTitleView instanceof IMeasurablePagerTitleView) {
            return ((IMeasurablePagerTitleView) iPagerTitleView).getContentTop();
        }
        return getTop();
    }

    public int getContentRight() {
        if (this.mInnerPagerTitleView instanceof IMeasurablePagerTitleView) {
            return getLeft() + ((IMeasurablePagerTitleView) this.mInnerPagerTitleView).getContentRight();
        }
        return getRight();
    }

    public int getContentBottom() {
        IPagerTitleView iPagerTitleView = this.mInnerPagerTitleView;
        if (iPagerTitleView instanceof IMeasurablePagerTitleView) {
            return ((IMeasurablePagerTitleView) iPagerTitleView).getContentBottom();
        }
        return getBottom();
    }

    public BadgeRule getXBadgeRule() {
        return this.mXBadgeRule;
    }

    public void setXBadgeRule(BadgeRule badgeRule) {
        if (badgeRule != null) {
            BadgeAnchor anchor = badgeRule.getAnchor();
            if (!(anchor == BadgeAnchor.LEFT || anchor == BadgeAnchor.RIGHT || anchor == BadgeAnchor.CONTENT_LEFT || anchor == BadgeAnchor.CONTENT_RIGHT || anchor == BadgeAnchor.CENTER_X || anchor == BadgeAnchor.LEFT_EDGE_CENTER_X)) {
                if (anchor != BadgeAnchor.RIGHT_EDGE_CENTER_X) {
                    throw new IllegalArgumentException("x badge rule is wrong.");
                }
            }
        }
        this.mXBadgeRule = badgeRule;
    }

    public BadgeRule getYBadgeRule() {
        return this.mYBadgeRule;
    }

    public void setYBadgeRule(BadgeRule badgeRule) {
        if (badgeRule != null) {
            BadgeAnchor anchor = badgeRule.getAnchor();
            if (!(anchor == BadgeAnchor.TOP || anchor == BadgeAnchor.BOTTOM || anchor == BadgeAnchor.CONTENT_TOP || anchor == BadgeAnchor.CONTENT_BOTTOM || anchor == BadgeAnchor.CENTER_Y || anchor == BadgeAnchor.TOP_EDGE_CENTER_Y)) {
                if (anchor != BadgeAnchor.BOTTOM_EDGE_CENTER_Y) {
                    throw new IllegalArgumentException("y badge rule is wrong.");
                }
            }
        }
        this.mYBadgeRule = badgeRule;
    }

    public boolean isAutoCancelBadge() {
        return this.mAutoCancelBadge;
    }

    public void setAutoCancelBadge(boolean z) {
        this.mAutoCancelBadge = z;
    }
}
