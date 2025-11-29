package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0416R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: androidx.constraintlayout.motion.widget.n */
/* loaded from: classes.dex */
public class KeyTrigger extends Key {

    /* renamed from: C */
    public static final int f2410C = 5;

    /* renamed from: D */
    private static final String f2411D = "KeyTrigger";

    /* renamed from: y */
    static final String f2412y = "KeyTrigger";

    /* renamed from: Q */
    private Method f2427Q;

    /* renamed from: R */
    private Method f2428R;

    /* renamed from: S */
    private Method f2429S;

    /* renamed from: T */
    private float f2430T;

    /* renamed from: E */
    private int f2415E = -1;

    /* renamed from: F */
    private String f2416F = null;

    /* renamed from: G */
    private int f2417G = f2195a;

    /* renamed from: H */
    private String f2418H = null;

    /* renamed from: I */
    private String f2419I = null;

    /* renamed from: J */
    private int f2420J = f2195a;

    /* renamed from: K */
    private int f2421K = f2195a;

    /* renamed from: L */
    private View f2422L = null;

    /* renamed from: z */
    float f2432z = 0.1f;

    /* renamed from: M */
    private boolean f2423M = true;

    /* renamed from: N */
    private boolean f2424N = true;

    /* renamed from: O */
    private boolean f2425O = true;

    /* renamed from: P */
    private float f2426P = Float.NaN;

    /* renamed from: U */
    private boolean f2431U = false;

    /* renamed from: A */
    RectF f2413A = new RectF();

    /* renamed from: B */
    RectF f2414B = new RectF();

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41710a(String str, Object obj) {
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41709a(HashMap<String, SplineSet> hashMap) {
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41708a(HashSet<String> hashSet) {
    }

    public KeyTrigger() {
        this.f2217e = 5;
        this.f2218f = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* renamed from: a */
    public void mo41717a(Context context, AttributeSet attributeSet) {
        C0342a.m41700a(this, context.obtainStyledAttributes(attributeSet, C0416R.styleable.KeyTrigger), context);
    }

    /* renamed from: a */
    int m41719a() {
        return this.f2415E;
    }

    /* renamed from: a */
    private void m41716a(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* renamed from: a */
    public void m41718a(float f, View view) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.f2421K != f2195a) {
            if (this.f2422L == null) {
                this.f2422L = ((ViewGroup) view.getParent()).findViewById(this.f2421K);
            }
            m41716a(this.f2413A, this.f2422L, this.f2431U);
            m41716a(this.f2414B, view, this.f2431U);
            if (this.f2413A.intersect(this.f2414B)) {
                if (this.f2423M) {
                    this.f2423M = false;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.f2425O) {
                    this.f2425O = false;
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f2424N = true;
                z = false;
            } else {
                if (!this.f2423M) {
                    this.f2423M = true;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.f2424N) {
                    this.f2424N = false;
                    z = true;
                } else {
                    z = false;
                }
                this.f2425O = true;
                z3 = false;
            }
        } else {
            if (this.f2423M) {
                float f2 = this.f2426P;
                if ((f - f2) * (this.f2430T - f2) < 0.0f) {
                    this.f2423M = false;
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                if (Math.abs(f - this.f2426P) > this.f2432z) {
                    this.f2423M = true;
                }
                z2 = false;
            }
            if (this.f2424N) {
                float f3 = this.f2426P;
                float f4 = f - f3;
                if ((this.f2430T - f3) * f4 >= 0.0f || f4 >= 0.0f) {
                    z = false;
                } else {
                    this.f2424N = false;
                    z = true;
                }
            } else {
                if (Math.abs(f - this.f2426P) > this.f2432z) {
                    this.f2424N = true;
                }
                z = false;
            }
            if (this.f2425O) {
                float f5 = this.f2426P;
                float f6 = f - f5;
                if ((this.f2430T - f5) * f6 >= 0.0f || f6 <= 0.0f) {
                    z3 = false;
                } else {
                    this.f2425O = false;
                }
            } else {
                if (Math.abs(f - this.f2426P) > this.f2432z) {
                    this.f2425O = true;
                }
                z3 = false;
            }
        }
        this.f2430T = f;
        if (z || z2 || z3) {
            ((MotionLayout) view.getParent()).m42011a(this.f2420J, z3, f);
        }
        if (this.f2417G != f2195a) {
            view = ((MotionLayout) view.getParent()).findViewById(this.f2417G);
        }
        if (z && this.f2418H != null) {
            if (this.f2428R == null) {
                try {
                    this.f2428R = view.getClass().getMethod(this.f2418H, new Class[0]);
                } catch (NoSuchMethodException unused) {
                    Log.e("KeyTrigger", "Could not find method \"" + this.f2418H + "\"on class " + view.getClass().getSimpleName() + " " + Debug.m41906a(view));
                }
            }
            try {
                this.f2428R.invoke(view, new Object[0]);
            } catch (Exception unused2) {
                Log.e("KeyTrigger", "Exception in call \"" + this.f2418H + "\"on class " + view.getClass().getSimpleName() + " " + Debug.m41906a(view));
            }
        }
        if (z3 && this.f2419I != null) {
            if (this.f2429S == null) {
                try {
                    this.f2429S = view.getClass().getMethod(this.f2419I, new Class[0]);
                } catch (NoSuchMethodException unused3) {
                    Log.e("KeyTrigger", "Could not find method \"" + this.f2419I + "\"on class " + view.getClass().getSimpleName() + " " + Debug.m41906a(view));
                }
            }
            try {
                this.f2429S.invoke(view, new Object[0]);
            } catch (Exception unused4) {
                Log.e("KeyTrigger", "Exception in call \"" + this.f2419I + "\"on class " + view.getClass().getSimpleName() + " " + Debug.m41906a(view));
            }
        }
        if (z2 && this.f2416F != null) {
            if (this.f2427Q == null) {
                try {
                    this.f2427Q = view.getClass().getMethod(this.f2416F, new Class[0]);
                } catch (NoSuchMethodException unused5) {
                    Log.e("KeyTrigger", "Could not find method \"" + this.f2416F + "\"on class " + view.getClass().getSimpleName() + " " + Debug.m41906a(view));
                }
            }
            try {
                this.f2427Q.invoke(view, new Object[0]);
            } catch (Exception unused6) {
                Log.e("KeyTrigger", "Exception in call \"" + this.f2416F + "\"on class " + view.getClass().getSimpleName() + " " + Debug.m41906a(view));
            }
        }
    }

    /* compiled from: KeyTrigger.java */
    /* renamed from: androidx.constraintlayout.motion.widget.n$a */
    /* loaded from: classes.dex */
    private static class C0342a {

        /* renamed from: a */
        private static final int f2433a = 1;

        /* renamed from: b */
        private static final int f2434b = 2;

        /* renamed from: c */
        private static final int f2435c = 4;

        /* renamed from: d */
        private static final int f2436d = 5;

        /* renamed from: e */
        private static final int f2437e = 6;

        /* renamed from: f */
        private static final int f2438f = 7;

        /* renamed from: g */
        private static final int f2439g = 8;

        /* renamed from: h */
        private static final int f2440h = 9;

        /* renamed from: i */
        private static final int f2441i = 10;

        /* renamed from: j */
        private static final int f2442j = 11;

        /* renamed from: k */
        private static SparseIntArray f2443k = new SparseIntArray();

        private C0342a() {
        }

        static {
            f2443k.append(C0416R.styleable.KeyTrigger_framePosition, 8);
            f2443k.append(C0416R.styleable.KeyTrigger_onCross, 4);
            f2443k.append(C0416R.styleable.KeyTrigger_onNegativeCross, 1);
            f2443k.append(C0416R.styleable.KeyTrigger_onPositiveCross, 2);
            f2443k.append(C0416R.styleable.KeyTrigger_motionTarget, 7);
            f2443k.append(C0416R.styleable.KeyTrigger_triggerId, 6);
            f2443k.append(C0416R.styleable.KeyTrigger_triggerSlack, 5);
            f2443k.append(C0416R.styleable.KeyTrigger_motion_triggerOnCollision, 9);
            f2443k.append(C0416R.styleable.KeyTrigger_motion_postLayoutCollision, 10);
            f2443k.append(C0416R.styleable.KeyTrigger_triggerReceiver, 11);
        }

        /* renamed from: a */
        public static void m41700a(KeyTrigger nVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (f2443k.get(index)) {
                    case 1:
                        nVar.f2418H = typedArray.getString(index);
                        continue;
                    case 2:
                        nVar.f2419I = typedArray.getString(index);
                        continue;
                    case 4:
                        nVar.f2416F = typedArray.getString(index);
                        continue;
                    case 5:
                        nVar.f2432z = typedArray.getFloat(index, nVar.f2432z);
                        continue;
                    case 6:
                        nVar.f2420J = typedArray.getResourceId(index, nVar.f2420J);
                        continue;
                    case 7:
                        if (MotionLayout.f2063h) {
                            nVar.f2215c = typedArray.getResourceId(index, nVar.f2215c);
                            if (nVar.f2215c == -1) {
                                nVar.f2216d = typedArray.getString(index);
                            } else {
                                continue;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            nVar.f2216d = typedArray.getString(index);
                        } else {
                            nVar.f2215c = typedArray.getResourceId(index, nVar.f2215c);
                        }
                    case 8:
                        nVar.f2214b = typedArray.getInteger(index, nVar.f2214b);
                        nVar.f2426P = (nVar.f2214b + 0.5f) / 100.0f;
                        continue;
                    case 9:
                        nVar.f2421K = typedArray.getResourceId(index, nVar.f2421K);
                        continue;
                    case 10:
                        nVar.f2431U = typedArray.getBoolean(index, nVar.f2431U);
                        continue;
                    case 11:
                        nVar.f2417G = typedArray.getResourceId(index, nVar.f2417G);
                        break;
                }
                Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2443k.get(index));
            }
        }
    }
}
