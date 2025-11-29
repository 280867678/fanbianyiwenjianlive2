package androidx.constraintlayout.motion.widget;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintSet;
import java.io.PrintStream;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.motion.widget.d */
/* loaded from: classes.dex */
public class DesignTool implements AbstractC0346t {

    /* renamed from: a */
    static final HashMap<Pair<Integer, Integer>, String> f2185a = new HashMap<>();

    /* renamed from: b */
    static final HashMap<String, String> f2186b = new HashMap<>();

    /* renamed from: c */
    private static final boolean f2187c = false;

    /* renamed from: d */
    private static final String f2188d = "DesignTool";

    /* renamed from: e */
    private final MotionLayout f2189e;

    /* renamed from: f */
    private MotionScene f2190f;

    /* renamed from: g */
    private String f2191g = null;

    /* renamed from: h */
    private String f2192h = null;

    /* renamed from: i */
    private int f2193i = -1;

    /* renamed from: j */
    private int f2194j = -1;

    public DesignTool(MotionLayout motionLayout) {
        this.f2189e = motionLayout;
    }

    static {
        f2185a.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        f2185a.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        f2185a.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        f2185a.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        f2185a.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        f2185a.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        f2185a.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        f2185a.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        f2185a.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        f2185a.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        f2185a.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        f2185a.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        f2185a.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        f2186b.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        f2186b.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        f2186b.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        f2186b.put("layout_constraintTop_toTopOf", "layout_marginTop");
        f2186b.put("layout_constraintStart_toStartOf", "layout_marginStart");
        f2186b.put("layout_constraintStart_toEndOf", "layout_marginStart");
        f2186b.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        f2186b.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        f2186b.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        f2186b.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        f2186b.put("layout_constraintRight_toRightOf", "layout_marginRight");
        f2186b.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    /* renamed from: a */
    private static int m41892a(int i, String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(100)) == -1) {
            return 0;
        }
        return (int) ((Integer.valueOf(str.substring(0, indexOf)).intValue() * i) / 160.0f);
    }

    /* renamed from: a */
    private static void m41893a(int i, ConstraintSet cVar, View view, HashMap<String, String> hashMap, int i2, int i3) {
        String str = f2185a.get(Pair.create(Integer.valueOf(i2), Integer.valueOf(i3)));
        String str2 = hashMap.get(str);
        if (str2 != null) {
            String str3 = f2186b.get(str);
            cVar.m40589a(view.getId(), i2, Integer.parseInt(str2), i3, str3 != null ? m41892a(i, hashMap.get(str3)) : 0);
        }
    }

    /* renamed from: a */
    private static void m41891a(ConstraintSet cVar, View view, HashMap<String, String> hashMap, int i) {
        String str = "layout_constraintHorizontal_bias";
        if (i == 1) {
            str = "layout_constraintVertical_bias";
        }
        String str2 = hashMap.get(str);
        if (str2 == null) {
            return;
        }
        if (i == 0) {
            cVar.m40595a(view.getId(), Float.parseFloat(str2));
        } else if (i == 1) {
            cVar.m40558b(view.getId(), Float.parseFloat(str2));
        }
    }

    /* renamed from: a */
    private static void m41894a(int i, ConstraintSet cVar, View view, HashMap<String, String> hashMap, int i2) {
        String str = "layout_width";
        if (i2 == 1) {
            str = "layout_height";
        }
        String str2 = hashMap.get(str);
        if (str2 != null) {
            int i3 = -2;
            if (!str2.equalsIgnoreCase("wrap_content")) {
                i3 = m41892a(i, str2);
            }
            if (i2 == 0) {
                cVar.m40503j(view.getId(), i3);
            } else {
                cVar.m40506i(view.getId(), i3);
            }
        }
    }

    /* renamed from: a */
    private static void m41895a(int i, ConstraintSet cVar, View view, HashMap<String, String> hashMap) {
        String str = hashMap.get("layout_editor_absoluteX");
        if (str != null) {
            cVar.m40512g(view.getId(), m41892a(i, str));
        }
        String str2 = hashMap.get("layout_editor_absoluteY");
        if (str2 != null) {
            cVar.m40509h(view.getId(), m41892a(i, str2));
        }
    }

    /* renamed from: a */
    public int m41885a(Object obj, float[] fArr, int i) {
        if (this.f2189e.f2119i == null) {
            return -1;
        }
        MotionController pVar = this.f2189e.f2123m.get(obj);
        if (pVar == null) {
            return 0;
        }
        pVar.m41667a(fArr, i);
        return i;
    }

    /* renamed from: a */
    public void m41886a(Object obj, float[] fArr) {
        if (this.f2189e.f2119i != null) {
            int g = this.f2189e.f2119i.m41583g() / 16;
            MotionController pVar = this.f2189e.f2123m.get(obj);
            if (pVar != null) {
                pVar.m41655c(fArr, g);
            }
        }
    }

    /* renamed from: b */
    public int m41879b(Object obj, float[] fArr) {
        if (this.f2189e.f2119i == null) {
            return -1;
        }
        int g = this.f2189e.f2119i.m41583g() / 16;
        MotionController pVar = this.f2189e.f2123m.get(obj);
        if (pVar == null) {
            return 0;
        }
        pVar.m41666a(fArr, (int[]) null);
        return g;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: a */
    public void mo41528a(float f) {
        if (this.f2189e.f2119i == null) {
            this.f2189e.f2119i = this.f2190f;
        }
        this.f2189e.setProgress(f);
        this.f2189e.m42001a(true);
        this.f2189e.requestLayout();
        this.f2189e.invalidate();
    }

    /* renamed from: a */
    public void m41883a(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (this.f2191g != str) {
            this.f2191g = str;
            this.f2192h = null;
            if (this.f2189e.f2119i == null) {
                this.f2189e.f2119i = this.f2190f;
            }
            int a = str != null ? this.f2189e.m42002a(str) : C0416R.C0418id.motion_base;
            this.f2193i = a;
            if (a != 0) {
                if (a == this.f2189e.getStartState()) {
                    this.f2189e.setProgress(0.0f);
                } else if (a == this.f2189e.getEndState()) {
                    this.f2189e.setProgress(1.0f);
                } else {
                    this.f2189e.m41999b(a);
                    this.f2189e.setProgress(1.0f);
                }
            }
            this.f2189e.requestLayout();
        }
    }

    /* renamed from: a */
    public String m41897a() {
        int startState = this.f2189e.getStartState();
        if (this.f2193i == startState) {
            return this.f2191g;
        }
        String f = this.f2189e.m41978f(startState);
        if (f != null) {
            this.f2191g = f;
            this.f2193i = startState;
        }
        return this.f2189e.m41978f(startState);
    }

    /* renamed from: b */
    public String m41880b() {
        int endState = this.f2189e.getEndState();
        if (this.f2194j == endState) {
            return this.f2192h;
        }
        String f = this.f2189e.m41978f(endState);
        if (f != null) {
            this.f2192h = f;
            this.f2194j = endState;
        }
        return f;
    }

    /* renamed from: c */
    public float m41877c() {
        return this.f2189e.getProgress();
    }

    /* renamed from: d */
    public String m41876d() {
        if (!(this.f2191g == null || this.f2192h == null)) {
            float c = m41877c();
            if (c <= 0.01f) {
                return this.f2191g;
            }
            if (c >= 0.99f) {
                return this.f2192h;
            }
        }
        return this.f2191g;
    }

    /* renamed from: e */
    public boolean m41875e() {
        return (this.f2191g == null || this.f2192h == null) ? false : true;
    }

    /* renamed from: a */
    public void m41882a(String str, String str2) {
        if (this.f2189e.f2119i == null) {
            this.f2189e.f2119i = this.f2190f;
        }
        int a = this.f2189e.m42002a(str);
        int a2 = this.f2189e.m42002a(str2);
        this.f2189e.m42014a(a, a2);
        this.f2193i = a;
        this.f2194j = a2;
        this.f2191g = str;
        this.f2192h = str2;
    }

    /* renamed from: a */
    public void m41881a(boolean z) {
        this.f2189e.m41988c(z);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: f */
    public long mo41520f() {
        return this.f2189e.getTransitionTimeMs();
    }

    /* renamed from: a */
    public int m41884a(Object obj, int[] iArr, float[] fArr) {
        MotionController pVar = this.f2189e.f2123m.get((View) obj);
        if (pVar == null) {
            return 0;
        }
        return pVar.m41665a(iArr, fArr);
    }

    /* renamed from: a */
    public int m41888a(Object obj, int i, int[] iArr) {
        MotionController pVar = this.f2189e.f2123m.get((View) obj);
        if (pVar == null) {
            return 0;
        }
        return pVar.m41676a(i, iArr);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: a */
    public float mo41524a(Object obj, int i, float f, float f2) {
        return this.f2189e.f2123m.get((View) obj).m41679a(i, f, f2);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: a */
    public void mo41522a(Object obj, int i, String str, Object obj2) {
        if (this.f2189e.f2119i != null) {
            this.f2189e.f2119i.m41617a((View) obj, i, str, obj2);
            MotionLayout motionLayout = this.f2189e;
            motionLayout.f2126p = i / 100.0f;
            motionLayout.f2125o = 0.0f;
            motionLayout.m41975g();
            this.f2189e.m42001a(true);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: a */
    public boolean mo41523a(Object obj, int i, int i2, float f, float f2) {
        if (this.f2189e.f2119i == null) {
            return false;
        }
        MotionController pVar = this.f2189e.f2123m.get(obj);
        int i3 = (int) (this.f2189e.f2124n * 100.0f);
        if (pVar == null) {
            return false;
        }
        View view = (View) obj;
        if (!this.f2189e.f2119i.m41618a(view, i3)) {
            return false;
        }
        float a = pVar.m41679a(2, f, f2);
        float a2 = pVar.m41679a(5, f, f2);
        this.f2189e.f2119i.m41617a(view, i3, "motion:percentX", Float.valueOf(a));
        this.f2189e.f2119i.m41617a(view, i3, "motion:percentY", Float.valueOf(a2));
        this.f2189e.m41975g();
        this.f2189e.m42001a(true);
        this.f2189e.invalidate();
        return true;
    }

    /* renamed from: a */
    public void m41890a(Object obj, int i) {
        MotionController pVar = this.f2189e.f2123m.get(obj);
        if (pVar != null) {
            pVar.m41656c(i);
            this.f2189e.invalidate();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: a */
    public int mo41526a(int i, String str, Object obj, float[] fArr, int i2, float[] fArr2, int i3) {
        MotionController pVar;
        View view = (View) obj;
        if (i == 0) {
            pVar = null;
        } else if (this.f2189e.f2119i == null || view == null || (pVar = this.f2189e.f2123m.get(view)) == null) {
            return -1;
        }
        switch (i) {
            case 0:
                return 1;
            case 1:
                int g = this.f2189e.f2119i.m41583g() / 16;
                pVar.m41667a(fArr2, g);
                return g;
            case 2:
                int g2 = this.f2189e.f2119i.m41583g() / 16;
                pVar.m41666a(fArr2, (int[]) null);
                return g2;
            case 3:
                int g3 = this.f2189e.f2119i.m41583g() / 16;
                return pVar.m41669a(str, fArr2, i3);
            default:
                return -1;
        }
    }

    /* renamed from: a */
    public Object m41896a(int i, int i2, int i3) {
        if (this.f2189e.f2119i == null) {
            return null;
        }
        return this.f2189e.f2119i.m41622a(this.f2189e.getContext(), i, i2, i3);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: a */
    public Object mo41525a(Object obj, float f, float f2) {
        MotionController pVar;
        View view = (View) obj;
        if (this.f2189e.f2119i == null) {
            return -1;
        }
        if (view == null || (pVar = this.f2189e.f2123m.get(view)) == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return pVar.m41678a(viewGroup.getWidth(), viewGroup.getHeight(), f, f2);
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: a */
    public Boolean mo41521a(Object obj, Object obj2, float f, float f2, String[] strArr, float[] fArr) {
        if (!(obj instanceof KeyPositionBase)) {
            return false;
        }
        View view = (View) obj2;
        this.f2189e.f2123m.get(view).m41673a(view, (KeyPositionBase) obj, f, f2, strArr, fArr);
        this.f2189e.m41975g();
        this.f2189e.f2127q = true;
        return true;
    }

    /* renamed from: a */
    public Object m41889a(Object obj, int i, int i2) {
        if (this.f2189e.f2119i == null) {
            return null;
        }
        return this.f2189e.f2119i.m41622a(this.f2189e.getContext(), i, ((View) obj).getId(), i2);
    }

    /* renamed from: a */
    public void m41887a(Object obj, String str, Object obj2) {
        if (obj instanceof Key) {
            ((Key) obj).mo41710a(str, obj2);
            this.f2189e.m41975g();
            this.f2189e.f2127q = true;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0346t
    /* renamed from: a */
    public void mo41527a(int i, String str, Object obj, Object obj2) {
        View view = (View) obj;
        HashMap hashMap = (HashMap) obj2;
        int a = this.f2189e.m42002a(str);
        ConstraintSet c = this.f2189e.f2119i.m41594c(a);
        if (c != null) {
            c.m40559b(view.getId());
            m41894a(i, c, view, hashMap, 0);
            m41894a(i, c, view, hashMap, 1);
            m41893a(i, c, view, hashMap, 6, 6);
            m41893a(i, c, view, hashMap, 6, 7);
            m41893a(i, c, view, hashMap, 7, 7);
            m41893a(i, c, view, hashMap, 7, 6);
            m41893a(i, c, view, hashMap, 1, 1);
            m41893a(i, c, view, hashMap, 1, 2);
            m41893a(i, c, view, hashMap, 2, 2);
            m41893a(i, c, view, hashMap, 2, 1);
            m41893a(i, c, view, hashMap, 3, 3);
            m41893a(i, c, view, hashMap, 3, 4);
            m41893a(i, c, view, hashMap, 4, 3);
            m41893a(i, c, view, hashMap, 4, 4);
            m41893a(i, c, view, hashMap, 5, 5);
            m41891a(c, view, hashMap, 0);
            m41891a(c, view, hashMap, 1);
            m41895a(i, c, view, hashMap);
            this.f2189e.m42013a(a, c);
            this.f2189e.requestLayout();
        }
    }

    /* renamed from: b */
    public void m41878b(String str) {
        if (this.f2189e.f2119i == null) {
            this.f2189e.f2119i = this.f2190f;
        }
        int a = this.f2189e.m42002a(str);
        PrintStream printStream = System.out;
        printStream.println(" dumping  " + str + " (" + a + ")");
        try {
            this.f2189e.f2119i.m41594c(a).m40571a(this.f2189e.f2119i, new int[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
