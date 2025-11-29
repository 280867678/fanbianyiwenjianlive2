package a.h.j;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public ViewParent f900a;

    /* renamed from: b  reason: collision with root package name */
    public ViewParent f901b;

    /* renamed from: c  reason: collision with root package name */
    public final View f902c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f903d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f904e;

    public e(View view) {
        this.f902c = view;
    }

    public boolean a(float f2, float f3, boolean z) {
        ViewParent g2;
        if (!this.f903d || (g2 = g(0)) == null) {
            return false;
        }
        View view = this.f902c;
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return g2.onNestedFling(view, f2, f3, z);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + g2 + " does not implement interface method onNestedFling", e2);
                return false;
            }
        } else if (g2 instanceof h) {
            return ((h) g2).onNestedFling(view, f2, f3, z);
        } else {
            return false;
        }
    }

    public boolean b(float f2, float f3) {
        ViewParent g2;
        if (!this.f903d || (g2 = g(0)) == null) {
            return false;
        }
        View view = this.f902c;
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return g2.onNestedPreFling(view, f2, f3);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + g2 + " does not implement interface method onNestedPreFling", e2);
                return false;
            }
        } else if (g2 instanceof h) {
            return ((h) g2).onNestedPreFling(view, f2, f3);
        } else {
            return false;
        }
    }

    public boolean c(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent g2;
        int i4;
        int i5;
        int[] iArr3;
        if (!this.f903d || (g2 = g(i3)) == null) {
            return false;
        }
        if (i != 0 || i2 != 0) {
            if (iArr2 != null) {
                this.f902c.getLocationInWindow(iArr2);
                i5 = iArr2[0];
                i4 = iArr2[1];
            } else {
                i5 = 0;
                i4 = 0;
            }
            if (iArr == null) {
                if (this.f904e == null) {
                    this.f904e = new int[2];
                }
                iArr3 = this.f904e;
            } else {
                iArr3 = iArr;
            }
            iArr3[0] = 0;
            iArr3[1] = 0;
            View view = this.f902c;
            if (g2 instanceof f) {
                ((f) g2).j(view, i, i2, iArr3, i3);
            } else if (i3 == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        g2.onNestedPreScroll(view, i, i2, iArr3);
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + g2 + " does not implement interface method onNestedPreScroll", e2);
                    }
                } else if (g2 instanceof h) {
                    ((h) g2).onNestedPreScroll(view, i, i2, iArr3);
                }
            }
            if (iArr2 != null) {
                this.f902c.getLocationInWindow(iArr2);
                iArr2[0] = iArr2[0] - i5;
                iArr2[1] = iArr2[1] - i4;
            }
            if (!(iArr3[0] == 0 && iArr3[1] == 0)) {
                return true;
            }
        } else if (iArr2 != null) {
            iArr2[0] = 0;
            iArr2[1] = 0;
        }
        return false;
    }

    public void d(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        f(i, i2, i3, i4, null, i5, iArr2);
    }

    public boolean e(int i, int i2, int i3, int i4, int[] iArr) {
        return f(i, i2, i3, i4, iArr, 0, null);
    }

    public final boolean f(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent g2;
        int i6;
        int i7;
        int[] iArr3;
        if (!this.f903d || (g2 = g(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f902c.getLocationInWindow(iArr);
            i7 = iArr[0];
            i6 = iArr[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        if (iArr2 == null) {
            if (this.f904e == null) {
                this.f904e = new int[2];
            }
            int[] iArr4 = this.f904e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view = this.f902c;
        if (g2 instanceof g) {
            ((g) g2).m(view, i, i2, i3, i4, i5, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i3;
            iArr3[1] = iArr3[1] + i4;
            if (g2 instanceof f) {
                ((f) g2).n(view, i, i2, i3, i4, i5);
            } else if (i5 == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        g2.onNestedScroll(view, i, i2, i3, i4);
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + g2 + " does not implement interface method onNestedScroll", e2);
                    }
                } else if (g2 instanceof h) {
                    ((h) g2).onNestedScroll(view, i, i2, i3, i4);
                }
            }
        }
        if (iArr != null) {
            this.f902c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i6;
        }
        return true;
    }

    public final ViewParent g(int i) {
        if (i == 0) {
            return this.f900a;
        }
        if (i != 1) {
            return null;
        }
        return this.f901b;
    }

    public boolean h(int i) {
        return g(i) != null;
    }

    public void i(boolean z) {
        if (this.f903d) {
            View view = this.f902c;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            if (Build.VERSION.SDK_INT >= 21) {
                view.stopNestedScroll();
            } else if (view instanceof d) {
                ((d) view).stopNestedScroll();
            }
        }
        this.f903d = z;
    }

    public boolean j(int i, int i2) {
        boolean z;
        int i3 = Build.VERSION.SDK_INT;
        if (g(i2) != null) {
            return true;
        }
        if (this.f903d) {
            View view = this.f902c;
            for (ViewParent parent = this.f902c.getParent(); parent != null; parent = parent.getParent()) {
                View view2 = this.f902c;
                boolean z2 = parent instanceof f;
                if (z2) {
                    z = ((f) parent).o(view, view2, i, i2);
                } else {
                    if (i2 == 0) {
                        if (i3 >= 21) {
                            try {
                                z = parent.onStartNestedScroll(view, view2, i);
                            } catch (AbstractMethodError e2) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e2);
                            }
                        } else if (parent instanceof h) {
                            z = ((h) parent).onStartNestedScroll(view, view2, i);
                        }
                    }
                    z = false;
                }
                if (z) {
                    if (i2 == 0) {
                        this.f900a = parent;
                    } else if (i2 == 1) {
                        this.f901b = parent;
                    }
                    View view3 = this.f902c;
                    if (z2) {
                        ((f) parent).h(view, view3, i, i2);
                    } else if (i2 == 0) {
                        if (i3 >= 21) {
                            try {
                                parent.onNestedScrollAccepted(view, view3, i);
                            } catch (AbstractMethodError e3) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e3);
                            }
                        } else if (parent instanceof h) {
                            ((h) parent).onNestedScrollAccepted(view, view3, i);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    public void k(int i) {
        ViewParent g2 = g(i);
        if (g2 != null) {
            View view = this.f902c;
            if (g2 instanceof f) {
                ((f) g2).i(view, i);
            } else if (i == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        g2.onStopNestedScroll(view);
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + g2 + " does not implement interface method onStopNestedScroll", e2);
                    }
                } else if (g2 instanceof h) {
                    ((h) g2).onStopNestedScroll(view);
                }
            }
            if (i == 0) {
                this.f900a = null;
            } else if (i == 1) {
                this.f901b = null;
            }
        }
    }
}
