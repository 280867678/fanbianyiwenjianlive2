package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class BadgePagerTitleView extends FrameLayout implements lw {
    private nw a;
    private View b;
    private boolean c = true;
    private a d;
    private a e;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    public View getBadgeView() {
        return this.b;
    }

    @Override // defpackage.lw
    public int getContentBottom() {
        nw nwVar = this.a;
        if (nwVar instanceof lw) {
            return ((lw) nwVar).getContentBottom();
        }
        return getBottom();
    }

    @Override // defpackage.lw
    public int getContentLeft() {
        if (this.a instanceof lw) {
            return getLeft() + ((lw) this.a).getContentLeft();
        }
        return getLeft();
    }

    @Override // defpackage.lw
    public int getContentRight() {
        if (this.a instanceof lw) {
            return getLeft() + ((lw) this.a).getContentRight();
        }
        return getRight();
    }

    @Override // defpackage.lw
    public int getContentTop() {
        nw nwVar = this.a;
        if (nwVar instanceof lw) {
            return ((lw) nwVar).getContentTop();
        }
        return getTop();
    }

    public nw getInnerPagerTitleView() {
        return this.a;
    }

    public a getXBadgeRule() {
        return this.d;
    }

    public a getYBadgeRule() {
        return this.e;
    }

    @Override // defpackage.nw
    public void onDeselected(int i, int i2) {
        nw nwVar = this.a;
        if (nwVar != null) {
            nwVar.onDeselected(i, i2);
        }
    }

    @Override // defpackage.nw
    public void onEnter(int i, int i2, float f, boolean z) {
        nw nwVar = this.a;
        if (nwVar != null) {
            nwVar.onEnter(i, i2, f, z);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        nw nwVar = this.a;
        if ((nwVar instanceof View) && this.b != null) {
            int[] iArr = new int[14];
            View view = (View) nwVar;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            nw nwVar2 = this.a;
            if (nwVar2 instanceof lw) {
                lw lwVar = (lw) nwVar2;
                iArr[4] = lwVar.getContentLeft();
                iArr[5] = lwVar.getContentTop();
                iArr[6] = lwVar.getContentRight();
                iArr[7] = lwVar.getContentBottom();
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
            a aVar = this.d;
            if (aVar == null) {
                a aVar2 = this.e;
                if (aVar2 != null) {
                    aVar2.a();
                    throw null;
                }
                return;
            }
            aVar.a();
            throw null;
        }
    }

    @Override // defpackage.nw
    public void onLeave(int i, int i2, float f, boolean z) {
        nw nwVar = this.a;
        if (nwVar != null) {
            nwVar.onLeave(i, i2, f, z);
        }
    }

    @Override // defpackage.nw
    public void onSelected(int i, int i2) {
        nw nwVar = this.a;
        if (nwVar != null) {
            nwVar.onSelected(i, i2);
        }
        if (this.c) {
            setBadgeView(null);
        }
    }

    public void setAutoCancelBadge(boolean z) {
        this.c = z;
    }

    public void setBadgeView(View view) {
        if (this.b != view) {
            this.b = view;
            removeAllViews();
            if (this.a instanceof View) {
                addView((View) this.a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.b != null) {
                addView(this.b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setInnerPagerTitleView(nw nwVar) {
        if (this.a != nwVar) {
            this.a = nwVar;
            removeAllViews();
            if (this.a instanceof View) {
                addView((View) this.a, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.b != null) {
                addView(this.b, new FrameLayout.LayoutParams(-2, -2));
            }
        }
    }

    public void setXBadgeRule(a aVar) {
        if (aVar == null) {
            this.d = aVar;
        } else {
            aVar.a();
            throw null;
        }
    }

    public void setYBadgeRule(a aVar) {
        if (aVar == null) {
            this.e = aVar;
        } else {
            aVar.a();
            throw null;
        }
    }
}
