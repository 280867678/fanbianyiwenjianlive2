package androidx.constraintlayout.motion.widget;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.c;
import java.io.PrintStream;
import java.util.HashMap;

/* compiled from: DesignTool.java */
/* loaded from: classes.dex */
public class d implements t {
    private static final boolean g = false;
    private static final String h = "DesignTool";
    static final HashMap<Pair<Integer, Integer>, String> i = new HashMap<>();
    static final HashMap<String, String> j = new HashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private final MotionLayout f351a;

    /* renamed from: b  reason: collision with root package name */
    private s f352b;

    /* renamed from: c  reason: collision with root package name */
    private String f353c = null;

    /* renamed from: d  reason: collision with root package name */
    private String f354d = null;
    private int e = -1;
    private int f = -1;

    static {
        i.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        i.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        i.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        i.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        i.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        i.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        i.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        i.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        i.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        i.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        i.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        i.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        i.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        j.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        j.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        j.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        j.put("layout_constraintTop_toTopOf", "layout_marginTop");
        j.put("layout_constraintStart_toStartOf", "layout_marginStart");
        j.put("layout_constraintStart_toEndOf", "layout_marginStart");
        j.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        j.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        j.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        j.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        j.put("layout_constraintRight_toRightOf", "layout_marginRight");
        j.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public d(MotionLayout motionLayout) {
        this.f351a = motionLayout;
    }

    private static int a(int i2, String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(100)) == -1) {
            return 0;
        }
        return (int) ((Integer.valueOf(str.substring(0, indexOf)).intValue() * i2) / 160.0f);
    }

    public void b(Object obj, float[] fArr) {
        s sVar = this.f351a.U0;
        if (sVar != null) {
            int d2 = sVar.d() / 16;
            p pVar = this.f351a.d1.get(obj);
            if (pVar != null) {
                pVar.c(fArr, d2);
            }
        }
    }

    public float c() {
        return this.f351a.getProgress();
    }

    public String d() {
        int startState = this.f351a.getStartState();
        if (this.e == startState) {
            return this.f353c;
        }
        String e = this.f351a.e(startState);
        if (e != null) {
            this.f353c = e;
            this.e = startState;
        }
        return this.f351a.e(startState);
    }

    public String e() {
        if (!(this.f353c == null || this.f354d == null)) {
            float c2 = c();
            if (c2 <= 0.01f) {
                return this.f353c;
            }
            if (c2 >= 0.99f) {
                return this.f354d;
            }
        }
        return this.f353c;
    }

    public boolean f() {
        return (this.f353c == null || this.f354d == null) ? false : true;
    }

    private static void a(int i2, c cVar, View view, HashMap<String, String> hashMap, int i3, int i4) {
        String str = i.get(Pair.create(Integer.valueOf(i3), Integer.valueOf(i4)));
        String str2 = hashMap.get(str);
        if (str2 != null) {
            String str3 = j.get(str);
            cVar.a(view.getId(), i3, Integer.parseInt(str2), i4, str3 != null ? a(i2, hashMap.get(str3)) : 0);
        }
    }

    public void b(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (this.f353c != str) {
            this.f353c = str;
            this.f354d = null;
            MotionLayout motionLayout = this.f351a;
            if (motionLayout.U0 == null) {
                motionLayout.U0 = this.f352b;
            }
            int a2 = str != null ? this.f351a.a(str) : R.id.motion_base;
            this.e = a2;
            if (a2 != 0) {
                if (a2 == this.f351a.getStartState()) {
                    this.f351a.setProgress(0.0f);
                } else if (a2 == this.f351a.getEndState()) {
                    this.f351a.setProgress(1.0f);
                } else {
                    this.f351a.g(a2);
                    this.f351a.setProgress(1.0f);
                }
            }
            this.f351a.requestLayout();
        }
    }

    private static void a(c cVar, View view, HashMap<String, String> hashMap, int i2) {
        String str = hashMap.get(i2 == 1 ? "layout_constraintVertical_bias" : "layout_constraintHorizontal_bias");
        if (str == null) {
            return;
        }
        if (i2 == 0) {
            cVar.f(view.getId(), Float.parseFloat(str));
        } else if (i2 == 1) {
            cVar.r(view.getId(), Float.parseFloat(str));
        }
    }

    private static void a(int i2, c cVar, View view, HashMap<String, String> hashMap, int i3) {
        String str = hashMap.get(i3 == 1 ? "layout_height" : "layout_width");
        if (str != null) {
            int i4 = -2;
            if (!str.equalsIgnoreCase("wrap_content")) {
                i4 = a(i2, str);
            }
            if (i3 == 0) {
                cVar.l(view.getId(), i4);
            } else {
                cVar.g(view.getId(), i4);
            }
        }
    }

    private static void a(int i2, c cVar, View view, HashMap<String, String> hashMap) {
        String str = hashMap.get("layout_editor_absoluteX");
        if (str != null) {
            cVar.o(view.getId(), a(i2, str));
        }
        String str2 = hashMap.get("layout_editor_absoluteY");
        if (str2 != null) {
            cVar.p(view.getId(), a(i2, str2));
        }
    }

    public String b() {
        int endState = this.f351a.getEndState();
        if (this.f == endState) {
            return this.f354d;
        }
        String e = this.f351a.e(endState);
        if (e != null) {
            this.f354d = e;
            this.f = endState;
        }
        return e;
    }

    public int a(Object obj, float[] fArr, int i2) {
        MotionLayout motionLayout = this.f351a;
        if (motionLayout.U0 == null) {
            return -1;
        }
        p pVar = motionLayout.d1.get(obj);
        if (pVar == null) {
            return 0;
        }
        pVar.b(fArr, i2);
        return i2;
    }

    public int a(Object obj, float[] fArr) {
        s sVar = this.f351a.U0;
        if (sVar == null) {
            return -1;
        }
        int d2 = sVar.d() / 16;
        p pVar = this.f351a.d1.get(obj);
        if (pVar == null) {
            return 0;
        }
        pVar.b(fArr, (int[]) null);
        return d2;
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public void a(float f) {
        MotionLayout motionLayout = this.f351a;
        if (motionLayout.U0 == null) {
            motionLayout.U0 = this.f352b;
        }
        this.f351a.setProgress(f);
        this.f351a.b(true);
        this.f351a.requestLayout();
        this.f351a.invalidate();
    }

    public void a(String str, String str2) {
        MotionLayout motionLayout = this.f351a;
        if (motionLayout.U0 == null) {
            motionLayout.U0 = this.f352b;
        }
        int a2 = this.f351a.a(str);
        int a3 = this.f351a.a(str2);
        this.f351a.a(a2, a3);
        this.e = a2;
        this.f = a3;
        this.f353c = str;
        this.f354d = str2;
    }

    public void a(boolean z) {
        this.f351a.a(z);
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public long a() {
        return this.f351a.getTransitionTimeMs();
    }

    public int a(Object obj, int[] iArr, float[] fArr) {
        p pVar = this.f351a.d1.get((View) obj);
        if (pVar == null) {
            return 0;
        }
        return pVar.a(iArr, fArr);
    }

    public int a(Object obj, int i2, int[] iArr) {
        p pVar = this.f351a.d1.get((View) obj);
        if (pVar == null) {
            return 0;
        }
        return pVar.a(i2, iArr);
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public float a(Object obj, int i2, float f, float f2) {
        return this.f351a.d1.get((View) obj).a(i2, f, f2);
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public void a(Object obj, int i2, String str, Object obj2) {
        s sVar = this.f351a.U0;
        if (sVar != null) {
            sVar.a((View) obj, i2, str, obj2);
            MotionLayout motionLayout = this.f351a;
            motionLayout.j1 = i2 / 100.0f;
            motionLayout.h1 = 0.0f;
            motionLayout.g();
            this.f351a.b(true);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public boolean a(Object obj, int i2, int i3, float f, float f2) {
        MotionLayout motionLayout = this.f351a;
        if (motionLayout.U0 == null) {
            return false;
        }
        p pVar = motionLayout.d1.get(obj);
        MotionLayout motionLayout2 = this.f351a;
        int i4 = (int) (motionLayout2.g1 * 100.0f);
        if (pVar == null) {
            return false;
        }
        View view = (View) obj;
        if (!motionLayout2.U0.b(view, i4)) {
            return false;
        }
        float a2 = pVar.a(2, f, f2);
        float a3 = pVar.a(5, f, f2);
        this.f351a.U0.a(view, i4, "motion:percentX", Float.valueOf(a2));
        this.f351a.U0.a(view, i4, "motion:percentY", Float.valueOf(a3));
        this.f351a.g();
        this.f351a.b(true);
        this.f351a.invalidate();
        return true;
    }

    public void a(Object obj, int i2) {
        p pVar = this.f351a.d1.get(obj);
        if (pVar != null) {
            pVar.b(i2);
            this.f351a.invalidate();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public int a(int i2, String str, Object obj, float[] fArr, int i3, float[] fArr2, int i4) {
        p pVar;
        View view = (View) obj;
        if (i2 != 0) {
            MotionLayout motionLayout = this.f351a;
            if (motionLayout.U0 == null || view == null || (pVar = motionLayout.d1.get(view)) == null) {
                return -1;
            }
        } else {
            pVar = null;
        }
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            int d2 = this.f351a.U0.d() / 16;
            pVar.b(fArr2, d2);
            return d2;
        } else if (i2 == 2) {
            int d3 = this.f351a.U0.d() / 16;
            pVar.b(fArr2, (int[]) null);
            return d3;
        } else if (i2 != 3) {
            return -1;
        } else {
            int d4 = this.f351a.U0.d() / 16;
            return pVar.a(str, fArr2, i4);
        }
    }

    public Object a(int i2, int i3, int i4) {
        MotionLayout motionLayout = this.f351a;
        s sVar = motionLayout.U0;
        if (sVar == null) {
            return null;
        }
        return sVar.a(motionLayout.getContext(), i2, i3, i4);
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public Object a(Object obj, float f, float f2) {
        p pVar;
        View view = (View) obj;
        MotionLayout motionLayout = this.f351a;
        if (motionLayout.U0 == null) {
            return -1;
        }
        if (view == null || (pVar = motionLayout.d1.get(view)) == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return pVar.a(viewGroup.getWidth(), viewGroup.getHeight(), f, f2);
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public Boolean a(Object obj, Object obj2, float f, float f2, String[] strArr, float[] fArr) {
        if (!(obj instanceof l)) {
            return false;
        }
        View view = (View) obj2;
        this.f351a.d1.get(view).a(view, (l) obj, f, f2, strArr, fArr);
        this.f351a.g();
        this.f351a.l1 = true;
        return true;
    }

    public Object a(Object obj, int i2, int i3) {
        if (this.f351a.U0 == null) {
            return null;
        }
        int id = ((View) obj).getId();
        MotionLayout motionLayout = this.f351a;
        return motionLayout.U0.a(motionLayout.getContext(), i2, id, i3);
    }

    public void a(Object obj, String str, Object obj2) {
        if (obj instanceof e) {
            ((e) obj).a(str, obj2);
            this.f351a.g();
            this.f351a.l1 = true;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.t
    public void a(int i2, String str, Object obj, Object obj2) {
        View view = (View) obj;
        HashMap hashMap = (HashMap) obj2;
        int a2 = this.f351a.a(str);
        c a3 = this.f351a.U0.a(a2);
        if (a3 != null) {
            a3.a(view.getId());
            a(i2, a3, view, hashMap, 0);
            a(i2, a3, view, hashMap, 1);
            a(i2, a3, view, hashMap, 6, 6);
            a(i2, a3, view, hashMap, 6, 7);
            a(i2, a3, view, hashMap, 7, 7);
            a(i2, a3, view, hashMap, 7, 6);
            a(i2, a3, view, hashMap, 1, 1);
            a(i2, a3, view, hashMap, 1, 2);
            a(i2, a3, view, hashMap, 2, 2);
            a(i2, a3, view, hashMap, 2, 1);
            a(i2, a3, view, hashMap, 3, 3);
            a(i2, a3, view, hashMap, 3, 4);
            a(i2, a3, view, hashMap, 4, 3);
            a(i2, a3, view, hashMap, 4, 4);
            a(i2, a3, view, hashMap, 5, 5);
            a(a3, view, hashMap, 0);
            a(a3, view, hashMap, 1);
            a(i2, a3, view, hashMap);
            this.f351a.a(a2, a3);
            this.f351a.requestLayout();
        }
    }

    public void a(String str) {
        MotionLayout motionLayout = this.f351a;
        if (motionLayout.U0 == null) {
            motionLayout.U0 = this.f352b;
        }
        int a2 = this.f351a.a(str);
        PrintStream printStream = System.out;
        printStream.println(" dumping  " + str + " (" + a2 + ")");
        try {
            this.f351a.U0.a(a2).a(this.f351a.U0, new int[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
