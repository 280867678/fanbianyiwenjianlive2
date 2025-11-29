package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d;

/* loaded from: classes.dex */
public class BadgePagerTitleView extends FrameLayout implements b {

    /* renamed from: a  reason: collision with root package name */
    private d f13103a;

    /* renamed from: b  reason: collision with root package name */
    private View f13104b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f13105c = true;

    /* renamed from: d  reason: collision with root package name */
    private b f13106d;

    /* renamed from: e  reason: collision with root package name */
    private b f13107e;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void a(int i2, int i3) {
        d dVar = this.f13103a;
        if (dVar != null) {
            dVar.a(i2, i3);
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void b(int i2, int i3) {
        d dVar = this.f13103a;
        if (dVar != null) {
            dVar.b(i2, i3);
        }
        if (this.f13105c) {
            setBadgeView(null);
        }
    }

    public View getBadgeView() {
        return this.f13104b;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b
    public int getContentBottom() {
        d dVar = this.f13103a;
        if (dVar instanceof b) {
            return ((b) dVar).getContentBottom();
        }
        return getBottom();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b
    public int getContentLeft() {
        if (this.f13103a instanceof b) {
            return getLeft() + ((b) this.f13103a).getContentLeft();
        }
        return getLeft();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b
    public int getContentRight() {
        if (this.f13103a instanceof b) {
            return getLeft() + ((b) this.f13103a).getContentRight();
        }
        return getRight();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b
    public int getContentTop() {
        d dVar = this.f13103a;
        if (dVar instanceof b) {
            return ((b) dVar).getContentTop();
        }
        return getTop();
    }

    public d getInnerPagerTitleView() {
        return this.f13103a;
    }

    public b getXBadgeRule() {
        return this.f13106d;
    }

    public b getYBadgeRule() {
        return this.f13107e;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        d dVar = this.f13103a;
        if ((dVar instanceof View) && this.f13104b != null) {
            int[] iArr = new int[14];
            View view = (View) dVar;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            d dVar2 = this.f13103a;
            if (dVar2 instanceof b) {
                b bVar = (b) dVar2;
                iArr[4] = bVar.getContentLeft();
                iArr[5] = bVar.getContentTop();
                iArr[6] = bVar.getContentRight();
                iArr[7] = bVar.getContentBottom();
            } else {
                for (int i6 = 4; i6 < 8; i6++) {
                    iArr[i6] = iArr[i6 - 4];
                }
            }
            iArr[8] = view.getWidth() / 2;
            iArr[9] = view.getHeight() / 2;
            iArr[10] = iArr[4] / 2;
            iArr[11] = iArr[5] / 2;
            iArr[12] = iArr[6] + ((iArr[2] - iArr[6]) / 2);
            iArr[13] = iArr[7] + ((iArr[3] - iArr[7]) / 2);
            b bVar2 = this.f13106d;
            if (bVar2 != null) {
                int b2 = iArr[bVar2.a().ordinal()] + this.f13106d.b();
                View view2 = this.f13104b;
                view2.offsetLeftAndRight(b2 - view2.getLeft());
            }
            b bVar3 = this.f13107e;
            if (bVar3 != null) {
                int b3 = iArr[bVar3.a().ordinal()] + this.f13107e.b();
                View view3 = this.f13104b;
                view3.offsetTopAndBottom(b3 - view3.getTop());
            }
        }
    }

    public void setAutoCancelBadge(boolean z) {
        this.f13105c = z;
    }

    public void setBadgeView(View view) {
        if (this.f13104b != view) {
            this.f13104b = view;
            removeAllViews();
            if (this.f13103a instanceof View) {
                addView((View) this.f13103a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f13104b != null) {
                addView(this.f13104b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setInnerPagerTitleView(d dVar) {
        if (this.f13103a != dVar) {
            this.f13103a = dVar;
            removeAllViews();
            if (this.f13103a instanceof View) {
                addView((View) this.f13103a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f13104b != null) {
                addView(this.f13104b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setXBadgeRule(b bVar) {
        a a2;
        if (bVar == null || (a2 = bVar.a()) == a.LEFT || a2 == a.RIGHT || a2 == a.CONTENT_LEFT || a2 == a.CONTENT_RIGHT || a2 == a.CENTER_X || a2 == a.LEFT_EDGE_CENTER_X || a2 == a.RIGHT_EDGE_CENTER_X) {
            this.f13106d = bVar;
            return;
        }
        throw new IllegalArgumentException("x badge rule is wrong.");
    }

    public void setYBadgeRule(b bVar) {
        a a2;
        if (bVar == null || (a2 = bVar.a()) == a.TOP || a2 == a.BOTTOM || a2 == a.CONTENT_TOP || a2 == a.CONTENT_BOTTOM || a2 == a.CENTER_Y || a2 == a.TOP_EDGE_CENTER_Y || a2 == a.BOTTOM_EDGE_CENTER_Y) {
            this.f13107e = bVar;
            return;
        }
        throw new IllegalArgumentException("y badge rule is wrong.");
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        d dVar = this.f13103a;
        if (dVar != null) {
            dVar.a(i2, i3, f2, z);
        }
    }

    public boolean a() {
        return this.f13105c;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        d dVar = this.f13103a;
        if (dVar != null) {
            dVar.b(i2, i3, f2, z);
        }
    }
}
