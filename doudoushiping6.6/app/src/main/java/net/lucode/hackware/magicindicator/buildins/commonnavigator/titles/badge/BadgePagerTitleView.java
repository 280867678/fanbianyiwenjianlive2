package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d;

/* loaded from: classes.dex */
public class BadgePagerTitleView extends FrameLayout implements AbstractC19955b {

    /* renamed from: a */
    private AbstractC19957d f61296a;

    /* renamed from: b */
    private View f61297b;

    /* renamed from: c */
    private boolean f61298c = true;

    /* renamed from: d */
    private C19961a f61299d;

    /* renamed from: e */
    private C19961a f61300e;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onSelected(int i, int i2) {
        AbstractC19957d dVar = this.f61296a;
        if (dVar != null) {
            dVar.onSelected(i, i2);
        }
        if (this.f61298c) {
            setBadgeView(null);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onDeselected(int i, int i2) {
        AbstractC19957d dVar = this.f61296a;
        if (dVar != null) {
            dVar.onDeselected(i, i2);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onLeave(int i, int i2, float f, boolean z) {
        AbstractC19957d dVar = this.f61296a;
        if (dVar != null) {
            dVar.onLeave(i, i2, f, z);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onEnter(int i, int i2, float f, boolean z) {
        AbstractC19957d dVar = this.f61296a;
        if (dVar != null) {
            dVar.onEnter(i, i2, f, z);
        }
    }

    public AbstractC19957d getInnerPagerTitleView() {
        return this.f61296a;
    }

    public void setInnerPagerTitleView(AbstractC19957d dVar) {
        if (this.f61296a != dVar) {
            this.f61296a = dVar;
            removeAllViews();
            if (this.f61296a instanceof View) {
                addView((View) this.f61296a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f61297b != null) {
                addView(this.f61297b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public View getBadgeView() {
        return this.f61297b;
    }

    public void setBadgeView(View view) {
        if (this.f61297b != view) {
            this.f61297b = view;
            removeAllViews();
            if (this.f61296a instanceof View) {
                addView((View) this.f61296a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f61297b != null) {
                addView(this.f61297b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AbstractC19957d dVar = this.f61296a;
        if ((dVar instanceof View) && this.f61297b != null) {
            int[] iArr = new int[14];
            View view = (View) dVar;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            AbstractC19957d dVar2 = this.f61296a;
            if (dVar2 instanceof AbstractC19955b) {
                AbstractC19955b bVar = (AbstractC19955b) dVar2;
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
            C19961a aVar = this.f61299d;
            if (aVar != null) {
                int b = iArr[aVar.m8618a().ordinal()] + this.f61299d.m8615b();
                View view2 = this.f61297b;
                view2.offsetLeftAndRight(b - view2.getLeft());
            }
            C19961a aVar2 = this.f61300e;
            if (aVar2 != null) {
                int b2 = iArr[aVar2.m8618a().ordinal()] + this.f61300e.m8615b();
                View view3 = this.f61297b;
                view3.offsetTopAndBottom(b2 - view3.getTop());
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentLeft() {
        if (this.f61296a instanceof AbstractC19955b) {
            return getLeft() + ((AbstractC19955b) this.f61296a).getContentLeft();
        }
        return getLeft();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentTop() {
        AbstractC19957d dVar = this.f61296a;
        if (dVar instanceof AbstractC19955b) {
            return ((AbstractC19955b) dVar).getContentTop();
        }
        return getTop();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentRight() {
        if (this.f61296a instanceof AbstractC19955b) {
            return getLeft() + ((AbstractC19955b) this.f61296a).getContentRight();
        }
        return getRight();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentBottom() {
        AbstractC19957d dVar = this.f61296a;
        if (dVar instanceof AbstractC19955b) {
            return ((AbstractC19955b) dVar).getContentBottom();
        }
        return getBottom();
    }

    public C19961a getXBadgeRule() {
        return this.f61299d;
    }

    public void setXBadgeRule(C19961a aVar) {
        BadgeAnchor a;
        if (aVar == null || (a = aVar.m8618a()) == BadgeAnchor.LEFT || a == BadgeAnchor.RIGHT || a == BadgeAnchor.CONTENT_LEFT || a == BadgeAnchor.CONTENT_RIGHT || a == BadgeAnchor.CENTER_X || a == BadgeAnchor.LEFT_EDGE_CENTER_X || a == BadgeAnchor.RIGHT_EDGE_CENTER_X) {
            this.f61299d = aVar;
            return;
        }
        throw new IllegalArgumentException("x badge rule is wrong.");
    }

    public C19961a getYBadgeRule() {
        return this.f61300e;
    }

    public void setYBadgeRule(C19961a aVar) {
        BadgeAnchor a;
        if (aVar == null || (a = aVar.m8618a()) == BadgeAnchor.TOP || a == BadgeAnchor.BOTTOM || a == BadgeAnchor.CONTENT_TOP || a == BadgeAnchor.CONTENT_BOTTOM || a == BadgeAnchor.CENTER_Y || a == BadgeAnchor.TOP_EDGE_CENTER_Y || a == BadgeAnchor.BOTTOM_EDGE_CENTER_Y) {
            this.f61300e = aVar;
            return;
        }
        throw new IllegalArgumentException("y badge rule is wrong.");
    }

    /* renamed from: a */
    public boolean m8619a() {
        return this.f61298c;
    }

    public void setAutoCancelBadge(boolean z) {
        this.f61298c = z;
    }
}
