package com;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* compiled from: ۢۢۖۖۢۖۢۢۖۖۖۢۢۖۢۖۢۢۢۢۖۖۢۢۖۖۖۖۖۖ */
/* renamed from: com.ea */
/* loaded from: classes6.dex */
public class C4573ea {

    /* renamed from: a */
    public ViewParent f13292a;

    /* renamed from: b */
    public ViewParent f13293b;

    /* renamed from: c */
    public final View f13294c;

    /* renamed from: d */
    public boolean f13295d;

    /* renamed from: e */
    public int[] f13296e;

    public C4573ea(View view) {
        this.f13294c = view;
    }

    /* renamed from: a */
    public final ViewParent m55382a(int i) {
        if (i == 0) {
            return this.f13292a;
        }
        if (i != 1) {
            return null;
        }
        return this.f13293b;
    }

    /* renamed from: a */
    public boolean m55383a(float f, float f2, boolean z) {
        ViewParent a;
        if (!this.f13295d || (a = m55382a(0)) == null) {
            return false;
        }
        View view = this.f13294c;
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return a.onNestedFling(view, f, f2, z);
            } catch (AbstractMethodError unused) {
                String str = "ViewParent " + a + " does not implement interface method onNestedFling";
                return false;
            }
        } else if (a instanceof AbstractC4553eG) {
            return ((AbstractC4553eG) a).onNestedFling(view, f, f2, z);
        } else {
            return false;
        }
    }

    /* renamed from: b */
    public boolean m55378b(int i) {
        return m55382a(i) != null;
    }

    /* renamed from: c */
    public void m55377c(int i) {
        ViewParent a = m55382a(i);
        if (a != null) {
            View view = this.f13294c;
            if (a instanceof AbstractC4554eH) {
                ((AbstractC4554eH) a).m55417a(view, i);
            } else if (i == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        a.onStopNestedScroll(view);
                    } catch (AbstractMethodError unused) {
                        String str = "ViewParent " + a + " does not implement interface method onStopNestedScroll";
                    }
                } else if (a instanceof AbstractC4553eG) {
                    ((AbstractC4553eG) a).onStopNestedScroll(view);
                }
            }
            if (i == 0) {
                this.f13292a = null;
            } else if (i == 1) {
                this.f13293b = null;
            }
        }
    }

    /* renamed from: a */
    public boolean m55384a(float f, float f2) {
        ViewParent a;
        if (!this.f13295d || (a = m55382a(0)) == null) {
            return false;
        }
        View view = this.f13294c;
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return a.onNestedPreFling(view, f, f2);
            } catch (AbstractMethodError unused) {
                String str = "ViewParent " + a + " does not implement interface method onNestedPreFling";
                return false;
            }
        } else if (a instanceof AbstractC4553eG) {
            return ((AbstractC4553eG) a).onNestedPreFling(view, f, f2);
        } else {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m55379a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent a;
        int i4;
        int i5;
        int[] iArr3;
        if (!this.f13295d || (a = m55382a(i3)) == null) {
            return false;
        }
        if (i != 0 || i2 != 0) {
            if (iArr2 != null) {
                this.f13294c.getLocationInWindow(iArr2);
                i5 = iArr2[0];
                i4 = iArr2[1];
            } else {
                i5 = 0;
                i4 = 0;
            }
            if (iArr == null) {
                if (this.f13296e == null) {
                    this.f13296e = new int[2];
                }
                iArr3 = this.f13296e;
            } else {
                iArr3 = iArr;
            }
            iArr3[0] = 0;
            iArr3[1] = 0;
            View view = this.f13294c;
            if (a instanceof AbstractC4554eH) {
                ((AbstractC4554eH) a).m55415a(view, i, i2, iArr3, i3);
            } else if (i3 == 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        a.onNestedPreScroll(view, i, i2, iArr3);
                    } catch (AbstractMethodError unused) {
                        String str = "ViewParent " + a + " does not implement interface method onNestedPreScroll";
                    }
                } else if (a instanceof AbstractC4553eG) {
                    ((AbstractC4553eG) a).onNestedPreScroll(view, i, i2, iArr3);
                }
            }
            if (iArr2 != null) {
                this.f13294c.getLocationInWindow(iArr2);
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

    /* renamed from: a */
    public boolean m55380a(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        ViewParent a;
        int i6;
        int i7;
        if (!this.f13295d || (a = m55382a(i5)) == null) {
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
            this.f13294c.getLocationInWindow(iArr);
            i7 = iArr[0];
            i6 = iArr[1];
        } else {
            i7 = 0;
            i6 = 0;
        }
        View view = this.f13294c;
        if (a instanceof AbstractC4554eH) {
            ((AbstractC4554eH) a).m55416a(view, i, i2, i3, i4, i5);
        } else if (i5 == 0) {
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    a.onNestedScroll(view, i, i2, i3, i4);
                } catch (AbstractMethodError unused) {
                    String str = "ViewParent " + a + " does not implement interface method onNestedScroll";
                }
            } else if (a instanceof AbstractC4553eG) {
                ((AbstractC4553eG) a).onNestedScroll(view, i, i2, i3, i4);
            }
        }
        if (iArr != null) {
            this.f13294c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i7;
            iArr[1] = iArr[1] - i6;
        }
        return true;
    }

    /* renamed from: a */
    public boolean m55381a(int i, int i2) {
        boolean z;
        if (m55382a(i2) != null) {
            return true;
        }
        if (this.f13295d) {
            View view = this.f13294c;
            for (ViewParent parent = this.f13294c.getParent(); parent != null; parent = parent.getParent()) {
                View view2 = this.f13294c;
                boolean z2 = parent instanceof AbstractC4554eH;
                if (z2) {
                    z = ((AbstractC4554eH) parent).m55413b(view, view2, i, i2);
                } else {
                    if (i2 == 0) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            try {
                                z = parent.onStartNestedScroll(view, view2, i);
                            } catch (AbstractMethodError unused) {
                                String str = "ViewParent " + parent + " does not implement interface method onStartNestedScroll";
                            }
                        } else if (parent instanceof AbstractC4553eG) {
                            z = ((AbstractC4553eG) parent).onStartNestedScroll(view, view2, i);
                        }
                    }
                    z = false;
                }
                if (z) {
                    if (i2 == 0) {
                        this.f13292a = parent;
                    } else if (i2 == 1) {
                        this.f13293b = parent;
                    }
                    View view3 = this.f13294c;
                    if (z2) {
                        ((AbstractC4554eH) parent).m55414a(view, view3, i, i2);
                    } else if (i2 == 0) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            try {
                                parent.onNestedScrollAccepted(view, view3, i);
                            } catch (AbstractMethodError unused2) {
                                String str2 = "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted";
                            }
                        } else if (parent instanceof AbstractC4553eG) {
                            ((AbstractC4553eG) parent).onNestedScrollAccepted(view, view3, i);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = parent;
                }
            }
        }
        return false;
    }
}
