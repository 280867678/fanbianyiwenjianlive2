package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0416f;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: androidx.constraintlayout.motion.widget.l */
/* loaded from: classes.dex */
public class C0347l extends AbstractC0318c {

    /* renamed from: i */
    private int f1633i;

    /* renamed from: l */
    private int f1636l;

    /* renamed from: m */
    private int f1637m;

    /* renamed from: t */
    private Method f1644t;

    /* renamed from: u */
    private Method f1645u;

    /* renamed from: v */
    private Method f1646v;

    /* renamed from: w */
    private float f1647w;

    /* renamed from: g */
    private int f1631g = -1;

    /* renamed from: h */
    private String f1632h = null;

    /* renamed from: j */
    private String f1634j = null;

    /* renamed from: k */
    private String f1635k = null;

    /* renamed from: n */
    private View f1638n = null;

    /* renamed from: o */
    float f1639o = 0.1f;

    /* renamed from: p */
    private boolean f1640p = true;

    /* renamed from: q */
    private boolean f1641q = true;

    /* renamed from: r */
    private boolean f1642r = true;

    /* renamed from: s */
    private float f1643s = Float.NaN;

    /* renamed from: x */
    private boolean f1648x = false;

    /* renamed from: y */
    RectF f1649y = new RectF();

    /* renamed from: z */
    RectF f1650z = new RectF();

    /* renamed from: androidx.constraintlayout.motion.widget.l$a */
    /* loaded from: classes.dex */
    private static class C0348a {

        /* renamed from: a */
        private static SparseIntArray f1651a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1651a = sparseIntArray;
            sparseIntArray.append(C0416f.f2339X4, 8);
            f1651a.append(C0416f.f2377b5, 4);
            f1651a.append(C0416f.f2387c5, 1);
            f1651a.append(C0416f.f2397d5, 2);
            f1651a.append(C0416f.f2348Y4, 7);
            f1651a.append(C0416f.f2407e5, 6);
            f1651a.append(C0416f.f2427g5, 5);
            f1651a.append(C0416f.f2367a5, 9);
            f1651a.append(C0416f.f2357Z4, 10);
            f1651a.append(C0416f.f2417f5, 11);
        }

        /* renamed from: a */
        public static void m26167a(C0347l c0347l, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f1651a.get(index)) {
                    case 1:
                        c0347l.f1634j = typedArray.getString(index);
                        continue;
                    case 2:
                        c0347l.f1635k = typedArray.getString(index);
                        continue;
                    case 4:
                        c0347l.f1632h = typedArray.getString(index);
                        continue;
                    case 5:
                        c0347l.f1639o = typedArray.getFloat(index, c0347l.f1639o);
                        continue;
                    case 6:
                        c0347l.f1636l = typedArray.getResourceId(index, c0347l.f1636l);
                        continue;
                    case 7:
                        if (MotionLayout.f1407x) {
                            int resourceId = typedArray.getResourceId(index, c0347l.f1528c);
                            c0347l.f1528c = resourceId;
                            if (resourceId != -1) {
                                continue;
                            }
                            c0347l.f1529d = typedArray.getString(index);
                        } else {
                            if (typedArray.peekValue(index).type != 3) {
                                c0347l.f1528c = typedArray.getResourceId(index, c0347l.f1528c);
                            }
                            c0347l.f1529d = typedArray.getString(index);
                        }
                    case 8:
                        int integer = typedArray.getInteger(index, c0347l.f1527b);
                        c0347l.f1527b = integer;
                        c0347l.f1643s = (integer + 0.5f) / 100.0f;
                        continue;
                    case 9:
                        c0347l.f1637m = typedArray.getResourceId(index, c0347l.f1637m);
                        continue;
                    case 10:
                        c0347l.f1648x = typedArray.getBoolean(index, c0347l.f1648x);
                        continue;
                    case 11:
                        c0347l.f1633i = typedArray.getResourceId(index, c0347l.f1633i);
                        break;
                }
                Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1651a.get(index));
            }
        }
    }

    public C0347l() {
        int i = AbstractC0318c.f1526a;
        this.f1633i = i;
        this.f1636l = i;
        this.f1637m = i;
        this.f1530e = 5;
        this.f1531f = new HashMap<>();
    }

    /* renamed from: s */
    private void m26168s(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: a */
    public void mo26184a(HashMap<String, AbstractC0357r> hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: b */
    public void mo26183b(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0318c
    /* renamed from: c */
    public void mo26182c(Context context, AttributeSet attributeSet) {
        C0348a.m26167a(this, context.obtainStyledAttributes(attributeSet, C0416f.f2330W4), context);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00b7  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m26169r(float f, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        if (this.f1637m != AbstractC0318c.f1526a) {
            if (this.f1638n == null) {
                this.f1638n = ((ViewGroup) view.getParent()).findViewById(this.f1637m);
            }
            m26168s(this.f1649y, this.f1638n, this.f1648x);
            m26168s(this.f1650z, view, this.f1648x);
            if (this.f1649y.intersect(this.f1650z)) {
                if (this.f1640p) {
                    this.f1640p = false;
                    z = true;
                } else {
                    z = false;
                }
                if (this.f1642r) {
                    this.f1642r = false;
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.f1641q = true;
                z5 = z4;
                z3 = false;
            } else {
                if (!this.f1640p) {
                    this.f1640p = true;
                    z = true;
                } else {
                    z = false;
                }
                if (this.f1641q) {
                    this.f1641q = false;
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f1642r = true;
                z5 = false;
            }
        } else {
            if (this.f1640p) {
                float f2 = this.f1643s;
                if ((f - f2) * (this.f1647w - f2) < 0.0f) {
                    this.f1640p = false;
                    z = true;
                    if (!this.f1641q) {
                        float f3 = this.f1643s;
                        float f4 = f - f3;
                        if ((this.f1647w - f3) * f4 < 0.0f && f4 < 0.0f) {
                            this.f1641q = false;
                            z2 = true;
                            if (this.f1642r) {
                                float f5 = this.f1643s;
                                float f6 = f - f5;
                                if ((this.f1647w - f5) * f6 >= 0.0f || f6 <= 0.0f) {
                                    z5 = false;
                                } else {
                                    this.f1642r = false;
                                }
                                z3 = z2;
                            } else {
                                if (Math.abs(f - this.f1643s) > this.f1639o) {
                                    this.f1642r = true;
                                }
                                z3 = z2;
                                z5 = false;
                            }
                        }
                    } else if (Math.abs(f - this.f1643s) > this.f1639o) {
                        this.f1641q = true;
                    }
                    z2 = false;
                    if (this.f1642r) {
                    }
                }
            } else if (Math.abs(f - this.f1643s) > this.f1639o) {
                this.f1640p = true;
            }
            z = false;
            if (!this.f1641q) {
            }
            z2 = false;
            if (this.f1642r) {
            }
        }
        this.f1647w = f;
        if (z3 || z || z5) {
            ((MotionLayout) view.getParent()).m26378e0(this.f1636l, z5, f);
        }
        if (this.f1633i != AbstractC0318c.f1526a) {
            view = ((MotionLayout) view.getParent()).findViewById(this.f1633i);
        }
        if (z3 && this.f1634j != null) {
            if (this.f1645u == null) {
                try {
                    this.f1645u = view.getClass().getMethod(this.f1634j, new Class[0]);
                } catch (NoSuchMethodException unused) {
                    Log.e("KeyTrigger", "Could not find method \"" + this.f1634j + "\"on class " + view.getClass().getSimpleName() + " " + C0316a.m26316c(view));
                }
            }
            try {
                this.f1645u.invoke(view, new Object[0]);
            } catch (Exception unused2) {
                Log.e("KeyTrigger", "Exception in call \"" + this.f1634j + "\"on class " + view.getClass().getSimpleName() + " " + C0316a.m26316c(view));
            }
        }
        if (z5 && this.f1635k != null) {
            if (this.f1646v == null) {
                try {
                    this.f1646v = view.getClass().getMethod(this.f1635k, new Class[0]);
                } catch (NoSuchMethodException unused3) {
                    Log.e("KeyTrigger", "Could not find method \"" + this.f1635k + "\"on class " + view.getClass().getSimpleName() + " " + C0316a.m26316c(view));
                }
            }
            try {
                this.f1646v.invoke(view, new Object[0]);
            } catch (Exception unused4) {
                Log.e("KeyTrigger", "Exception in call \"" + this.f1635k + "\"on class " + view.getClass().getSimpleName() + " " + C0316a.m26316c(view));
            }
        }
        if (!z || this.f1632h == null) {
            return;
        }
        if (this.f1644t == null) {
            try {
                this.f1644t = view.getClass().getMethod(this.f1632h, new Class[0]);
            } catch (NoSuchMethodException unused5) {
                Log.e("KeyTrigger", "Could not find method \"" + this.f1632h + "\"on class " + view.getClass().getSimpleName() + " " + C0316a.m26316c(view));
            }
        }
        try {
            this.f1644t.invoke(view, new Object[0]);
        } catch (Exception unused6) {
            Log.e("KeyTrigger", "Exception in call \"" + this.f1632h + "\"on class " + view.getClass().getSimpleName() + " " + C0316a.m26316c(view));
        }
    }
}
