package tencent.p176et;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.LinearLayout;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p239gt.IPagerTitleView;
import tencent.p270ht.PositionData;

/* renamed from: tencent.et.a */
/* loaded from: classes.dex */
public class NavigatorHelper {

    /* renamed from: a */
    public SparseBooleanArray f8592a = new SparseBooleanArray();

    /* renamed from: b */
    public SparseArray<Float> f8593b = new SparseArray<>();

    /* renamed from: c */
    public int f8594c;

    /* renamed from: d */
    public int f8595d;

    /* renamed from: e */
    public int f8596e;

    /* renamed from: f */
    public float f8597f;

    /* renamed from: g */
    public int f8598g;

    /* renamed from: h */
    public boolean f8599h;

    /* renamed from: i */
    public AbstractC1794a f8600i;

    /* compiled from: NavigatorHelper.java */
    /* renamed from: tencent.et.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1794a {
    }

    /* renamed from: a */
    public final void m8862a(int i) {
        AbstractC1794a aVar = this.f8600i;
        if (aVar != null) {
            int i2 = this.f8594c;
            LinearLayout linearLayout = ((CommonNavigator) aVar).f5020b;
            if (linearLayout != null) {
                View childAt = linearLayout.getChildAt(i);
                if (childAt instanceof IPagerTitleView) {
                    ((IPagerTitleView) childAt).mo8389a(i, i2);
                }
            }
        }
        this.f8592a.put(i, true);
    }

    /* renamed from: b */
    public final void m8861b(int i, float f, boolean z, boolean z2) {
        if (this.f8599h || i == this.f8595d || this.f8598g == 1 || z2) {
            AbstractC1794a aVar = this.f8600i;
            if (aVar != null) {
                int i2 = this.f8594c;
                LinearLayout linearLayout = ((CommonNavigator) aVar).f5020b;
                if (linearLayout != null) {
                    View childAt = linearLayout.getChildAt(i);
                    if (childAt instanceof IPagerTitleView) {
                        ((IPagerTitleView) childAt).mo8388b(i, i2, f, z);
                    }
                }
            }
            this.f8593b.put(i, Float.valueOf(1.0f - f));
        }
    }

    /* renamed from: c */
    public final void m8860c(int i, float f, boolean z, boolean z2) {
        if (!(this.f8599h || i == this.f8596e || this.f8598g == 1)) {
            int i2 = this.f8595d;
            if ((!(i == i2 - 1 || i == i2 + 1) || this.f8593b.get(i, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        AbstractC1794a aVar = this.f8600i;
        if (aVar != null) {
            int i3 = this.f8594c;
            LinearLayout linearLayout = ((CommonNavigator) aVar).f5020b;
            if (linearLayout != null) {
                View childAt = linearLayout.getChildAt(i);
                if (childAt instanceof IPagerTitleView) {
                    ((IPagerTitleView) childAt).mo8386d(i, i3, f, z);
                }
            }
        }
        this.f8593b.put(i, Float.valueOf(f));
    }

    /* renamed from: d */
    public final void m8859d(int i) {
        AbstractC1794a aVar = this.f8600i;
        if (aVar != null) {
            int i2 = this.f8594c;
            CommonNavigator commonNavigator = (CommonNavigator) aVar;
            LinearLayout linearLayout = commonNavigator.f5020b;
            if (linearLayout != null) {
                View childAt = linearLayout.getChildAt(i);
                if (childAt instanceof IPagerTitleView) {
                    ((IPagerTitleView) childAt).mo8387c(i, i2);
                }
                if (!commonNavigator.f5025g && !commonNavigator.f5029k && commonNavigator.f5019a != null && commonNavigator.f5034p.size() > 0) {
                    PositionData aVar2 = commonNavigator.f5034p.get(Math.min(commonNavigator.f5034p.size() - 1, i));
                    if (commonNavigator.f5026h) {
                        float a = aVar2.m8220a() - (commonNavigator.f5019a.getWidth() * commonNavigator.f5027i);
                        if (commonNavigator.f5028j) {
                            commonNavigator.f5019a.smoothScrollTo((int) a, 0);
                        } else {
                            commonNavigator.f5019a.scrollTo((int) a, 0);
                        }
                    } else {
                        int scrollX = commonNavigator.f5019a.getScrollX();
                        int i3 = aVar2.f10430a;
                        if (scrollX <= i3) {
                            int width = commonNavigator.getWidth() + commonNavigator.f5019a.getScrollX();
                            int i4 = aVar2.f10432c;
                            if (width < i4) {
                                if (commonNavigator.f5028j) {
                                    commonNavigator.f5019a.smoothScrollTo(i4 - commonNavigator.getWidth(), 0);
                                } else {
                                    commonNavigator.f5019a.scrollTo(i4 - commonNavigator.getWidth(), 0);
                                }
                            }
                        } else if (commonNavigator.f5028j) {
                            commonNavigator.f5019a.smoothScrollTo(i3, 0);
                        } else {
                            commonNavigator.f5019a.scrollTo(i3, 0);
                        }
                    }
                }
            }
        }
        this.f8592a.put(i, false);
    }

    /* renamed from: e */
    public void m8858e(int i) {
        this.f8594c = i;
        this.f8592a.clear();
        this.f8593b.clear();
    }
}
