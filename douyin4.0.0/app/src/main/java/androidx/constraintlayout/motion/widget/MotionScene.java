package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.p016a.Easing;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.StateSet;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.motion.widget.s */
/* loaded from: classes.dex */
public class MotionScene {

    /* renamed from: a */
    public static final String f2550a = "MotionScene";

    /* renamed from: b */
    static final int f2551b = 0;

    /* renamed from: c */
    static final int f2552c = 1;

    /* renamed from: d */
    public static final int f2553d = -1;

    /* renamed from: g */
    public static final int f2554g = 0;

    /* renamed from: h */
    public static final int f2555h = 1;

    /* renamed from: k */
    static final int f2556k = 0;

    /* renamed from: l */
    static final int f2557l = 1;

    /* renamed from: m */
    static final int f2558m = 2;

    /* renamed from: n */
    static final int f2559n = 3;

    /* renamed from: o */
    static final int f2560o = 4;

    /* renamed from: p */
    static final int f2561p = 5;

    /* renamed from: q */
    private static final boolean f2562q = false;

    /* renamed from: r */
    private static final int f2563r = -1;

    /* renamed from: s */
    private static final int f2564s = -2;

    /* renamed from: E */
    private MotionEvent f2569E;

    /* renamed from: H */
    private MotionLayout.AbstractC0315d f2572H;

    /* renamed from: I */
    private boolean f2573I;

    /* renamed from: i */
    float f2576i;

    /* renamed from: j */
    float f2577j;

    /* renamed from: t */
    private final MotionLayout f2578t;

    /* renamed from: e */
    StateSet f2574e = null;

    /* renamed from: f */
    C0344a f2575f = null;

    /* renamed from: u */
    private boolean f2579u = false;

    /* renamed from: v */
    private ArrayList<C0344a> f2580v = new ArrayList<>();

    /* renamed from: w */
    private C0344a f2581w = null;

    /* renamed from: x */
    private ArrayList<C0344a> f2582x = new ArrayList<>();

    /* renamed from: y */
    private SparseArray<ConstraintSet> f2583y = new SparseArray<>();

    /* renamed from: z */
    private HashMap<String, Integer> f2584z = new HashMap<>();

    /* renamed from: A */
    private SparseIntArray f2565A = new SparseIntArray();

    /* renamed from: B */
    private boolean f2566B = false;

    /* renamed from: C */
    private int f2567C = 400;

    /* renamed from: D */
    private int f2568D = 0;

    /* renamed from: F */
    private boolean f2570F = false;

    /* renamed from: G */
    private boolean f2571G = false;

    /* renamed from: a */
    protected void m41609a(boolean z, int i, int i2, int i3, int i4) {
    }

    /* renamed from: b */
    public float m41603b(View view, int i) {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41626a(int i, int i2) {
        int i3;
        int i4;
        StateSet eVar = this.f2574e;
        if (eVar != null) {
            i4 = eVar.m40448a(i, -1, -1);
            if (i4 == -1) {
                i4 = i;
            }
            i3 = this.f2574e.m40448a(i2, -1, -1);
            if (i3 == -1) {
                i3 = i2;
            }
        } else {
            i4 = i;
            i3 = i2;
        }
        Iterator<C0344a> it = this.f2580v.iterator();
        while (it.hasNext()) {
            C0344a next = it.next();
            if ((next.f2595i == i3 && next.f2596j == i4) || (next.f2595i == i2 && next.f2596j == i)) {
                this.f2575f = next;
                C0344a aVar = this.f2575f;
                if (aVar != null && aVar.f2604r != null) {
                    this.f2575f.f2604r.m41482a(this.f2573I);
                    return;
                }
                return;
            }
        }
        C0344a aVar2 = this.f2581w;
        Iterator<C0344a> it2 = this.f2582x.iterator();
        while (it2.hasNext()) {
            C0344a next2 = it2.next();
            if (next2.f2595i == i2) {
                aVar2 = next2;
            }
        }
        C0344a aVar3 = new C0344a(this, aVar2);
        aVar3.f2596j = i4;
        aVar3.f2595i = i3;
        if (i4 != -1) {
            this.f2580v.add(aVar3);
        }
        this.f2575f = aVar3;
    }

    /* renamed from: a */
    public void m41613a(C0344a aVar) {
        int d = m41589d(aVar);
        if (d == -1) {
            this.f2580v.add(aVar);
        } else {
            this.f2580v.set(d, aVar);
        }
    }

    /* renamed from: b */
    public void m41600b(C0344a aVar) {
        int d = m41589d(aVar);
        if (d != -1) {
            this.f2580v.remove(d);
        }
    }

    /* renamed from: d */
    private int m41589d(C0344a aVar) {
        int i = aVar.f2593g;
        if (i != -1) {
            for (int i2 = 0; i2 < this.f2580v.size(); i2++) {
                if (this.f2580v.get(i2).f2593g == i) {
                    return i2;
                }
            }
            return -1;
        }
        throw new IllegalArgumentException("The transition must have an id");
    }

    /* renamed from: a */
    public boolean m41616a(MotionLayout motionLayout) {
        return motionLayout == this.f2578t && motionLayout.f2119i == this;
    }

    /* renamed from: c */
    public void m41593c(C0344a aVar) {
        this.f2575f = aVar;
        C0344a aVar2 = this.f2575f;
        if (aVar2 != null && aVar2.f2604r != null) {
            this.f2575f.f2604r.m41482a(this.f2573I);
        }
    }

    /* renamed from: g */
    private int m41582g(int i) {
        int a;
        StateSet eVar = this.f2574e;
        return (eVar == null || (a = eVar.m40448a(i, -1, -1)) == -1) ? i : a;
    }

    /* renamed from: a */
    public List<C0344a> m41628a(int i) {
        int g = m41582g(i);
        ArrayList arrayList = new ArrayList();
        Iterator<C0344a> it = this.f2580v.iterator();
        while (it.hasNext()) {
            C0344a next = it.next();
            if (next.f2596j == g || next.f2595i == g) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m41615a(MotionLayout motionLayout, int i) {
        Iterator<C0344a> it = this.f2580v.iterator();
        while (it.hasNext()) {
            C0344a next = it.next();
            if (next.f2605s.size() > 0) {
                Iterator it2 = next.f2605s.iterator();
                while (it2.hasNext()) {
                    ((C0344a.View$OnClickListenerC0345a) it2.next()).m41531a(motionLayout);
                }
            }
        }
        Iterator<C0344a> it3 = this.f2582x.iterator();
        while (it3.hasNext()) {
            C0344a next2 = it3.next();
            if (next2.f2605s.size() > 0) {
                Iterator it4 = next2.f2605s.iterator();
                while (it4.hasNext()) {
                    ((C0344a.View$OnClickListenerC0345a) it4.next()).m41531a(motionLayout);
                }
            }
        }
        Iterator<C0344a> it5 = this.f2580v.iterator();
        while (it5.hasNext()) {
            C0344a next3 = it5.next();
            if (next3.f2605s.size() > 0) {
                Iterator it6 = next3.f2605s.iterator();
                while (it6.hasNext()) {
                    ((C0344a.View$OnClickListenerC0345a) it6.next()).m41530a(motionLayout, i, next3);
                }
            }
        }
        Iterator<C0344a> it7 = this.f2582x.iterator();
        while (it7.hasNext()) {
            C0344a next4 = it7.next();
            if (next4.f2605s.size() > 0) {
                Iterator it8 = next4.f2605s.iterator();
                while (it8.hasNext()) {
                    ((C0344a.View$OnClickListenerC0345a) it8.next()).m41530a(motionLayout, i, next4);
                }
            }
        }
    }

    /* renamed from: a */
    public C0344a m41627a(int i, float f, float f2, MotionEvent motionEvent) {
        if (i == -1) {
            return this.f2575f;
        }
        List<C0344a> a = m41628a(i);
        float f3 = 0.0f;
        C0344a aVar = null;
        RectF rectF = new RectF();
        for (C0344a aVar2 : a) {
            if (!aVar2.f2607u && aVar2.f2604r != null) {
                aVar2.f2604r.m41482a(this.f2573I);
                RectF a2 = aVar2.f2604r.m41483a(this.f2578t, rectF);
                if (a2 == null || motionEvent == null || a2.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF a3 = aVar2.f2604r.m41483a(this.f2578t, rectF);
                    if (a3 == null || motionEvent == null || a3.contains(motionEvent.getX(), motionEvent.getY())) {
                        float g = aVar2.f2604r.m41468g(f, f2);
                        float f4 = aVar2.f2595i == i ? g * (-1.0f) : g * 1.1f;
                        if (f4 > f3) {
                            aVar = aVar2;
                            f3 = f4;
                        }
                    }
                }
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public ArrayList<C0344a> m41630a() {
        return this.f2580v;
    }

    /* renamed from: b */
    public C0344a m41606b(int i) {
        Iterator<C0344a> it = this.f2580v.iterator();
        while (it.hasNext()) {
            C0344a next = it.next();
            if (next.f2593g == i) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: b */
    public int[] m41608b() {
        int[] iArr = new int[this.f2583y.size()];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = this.f2583y.keyAt(i);
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m41601b(MotionLayout motionLayout, int i) {
        if (m41573n() || this.f2579u) {
            return false;
        }
        Iterator<C0344a> it = this.f2580v.iterator();
        while (it.hasNext()) {
            C0344a next = it.next();
            if (!(next.f2606t == 0 || this.f2575f == next)) {
                if (i == next.f2596j && (next.f2606t == 4 || next.f2606t == 2)) {
                    motionLayout.setState(MotionLayout.EnumC0319h.FINISHED);
                    motionLayout.setTransition(next);
                    if (next.f2606t == 4) {
                        motionLayout.m41991c();
                        motionLayout.setState(MotionLayout.EnumC0319h.SETUP);
                        motionLayout.setState(MotionLayout.EnumC0319h.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m42001a(true);
                        motionLayout.setState(MotionLayout.EnumC0319h.SETUP);
                        motionLayout.setState(MotionLayout.EnumC0319h.MOVING);
                        motionLayout.setState(MotionLayout.EnumC0319h.FINISHED);
                        motionLayout.m41987d();
                    }
                    return true;
                } else if (i == next.f2595i && (next.f2606t == 3 || next.f2606t == 1)) {
                    motionLayout.setState(MotionLayout.EnumC0319h.FINISHED);
                    motionLayout.setTransition(next);
                    if (next.f2606t == 3) {
                        motionLayout.m42000b();
                        motionLayout.setState(MotionLayout.EnumC0319h.SETUP);
                        motionLayout.setState(MotionLayout.EnumC0319h.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m42001a(true);
                        motionLayout.setState(MotionLayout.EnumC0319h.SETUP);
                        motionLayout.setState(MotionLayout.EnumC0319h.MOVING);
                        motionLayout.setState(MotionLayout.EnumC0319h.FINISHED);
                        motionLayout.m41987d();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: n */
    private boolean m41573n() {
        return this.f2572H != null;
    }

    /* renamed from: a */
    public void m41610a(boolean z) {
        this.f2573I = z;
        C0344a aVar = this.f2575f;
        if (aVar != null && aVar.f2604r != null) {
            this.f2575f.f2604r.m41482a(this.f2573I);
        }
    }

    /* compiled from: MotionScene.java */
    /* renamed from: androidx.constraintlayout.motion.widget.s$a */
    /* loaded from: classes.dex */
    public static class C0344a {

        /* renamed from: a */
        public static final int f2587a = 0;

        /* renamed from: b */
        public static final int f2588b = 1;

        /* renamed from: c */
        public static final int f2589c = 2;

        /* renamed from: d */
        public static final int f2590d = 3;

        /* renamed from: e */
        public static final int f2591e = 4;

        /* renamed from: f */
        static final int f2592f = 1;

        /* renamed from: g */
        private int f2593g;

        /* renamed from: h */
        private boolean f2594h;

        /* renamed from: i */
        private int f2595i;

        /* renamed from: j */
        private int f2596j;

        /* renamed from: k */
        private int f2597k;

        /* renamed from: l */
        private String f2598l;

        /* renamed from: m */
        private int f2599m;

        /* renamed from: n */
        private int f2600n;

        /* renamed from: o */
        private float f2601o;

        /* renamed from: p */
        private final MotionScene f2602p;

        /* renamed from: q */
        private ArrayList<KeyFrames> f2603q;

        /* renamed from: r */
        private TouchResponse f2604r;

        /* renamed from: s */
        private ArrayList<View$OnClickListenerC0345a> f2605s;

        /* renamed from: t */
        private int f2606t;

        /* renamed from: u */
        private boolean f2607u;

        /* renamed from: v */
        private int f2608v;

        /* renamed from: w */
        private int f2609w;

        /* renamed from: x */
        private int f2610x;

        /* renamed from: a */
        public int m41572a() {
            return this.f2609w;
        }

        /* renamed from: a */
        public void m41568a(Context context, XmlPullParser xmlPullParser) {
            this.f2605s.add(new View$OnClickListenerC0345a(context, this, xmlPullParser));
        }

        /* renamed from: a */
        public void m41570a(int i) {
            this.f2606t = i;
        }

        /* renamed from: b */
        public int m41561b() {
            return this.f2606t;
        }

        /* renamed from: c */
        public int m41557c() {
            return this.f2593g;
        }

        /* renamed from: d */
        public int m41554d() {
            return this.f2595i;
        }

        /* renamed from: e */
        public int m41551e() {
            return this.f2596j;
        }

        /* renamed from: b */
        public void m41560b(int i) {
            this.f2600n = i;
        }

        /* renamed from: f */
        public int m41549f() {
            return this.f2600n;
        }

        /* renamed from: g */
        public float m41547g() {
            return this.f2601o;
        }

        /* renamed from: h */
        public List<KeyFrames> m41545h() {
            return this.f2603q;
        }

        /* renamed from: i */
        public List<View$OnClickListenerC0345a> m41543i() {
            return this.f2605s;
        }

        /* renamed from: j */
        public TouchResponse m41541j() {
            return this.f2604r;
        }

        /* renamed from: a */
        public void m41571a(float f) {
            this.f2601o = f;
        }

        /* renamed from: c */
        public void m41556c(int i) {
            this.f2608v = i;
        }

        /* renamed from: k */
        public int m41539k() {
            return this.f2608v;
        }

        /* renamed from: l */
        public boolean m41537l() {
            return !this.f2607u;
        }

        /* renamed from: a */
        public void m41562a(boolean z) {
            this.f2607u = !z;
        }

        /* renamed from: a */
        public String m41569a(Context context) {
            String resourceEntryName = this.f2596j == -1 ? "null" : context.getResources().getResourceEntryName(this.f2596j);
            if (this.f2595i == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.f2595i);
        }

        /* renamed from: d */
        public boolean m41553d(int i) {
            return (i & this.f2610x) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MotionScene.java */
        /* renamed from: androidx.constraintlayout.motion.widget.s$a$a */
        /* loaded from: classes.dex */
        public static class View$OnClickListenerC0345a implements View.OnClickListener {

            /* renamed from: c */
            public static final int f2611c = 1;

            /* renamed from: d */
            public static final int f2612d = 17;

            /* renamed from: e */
            public static final int f2613e = 16;

            /* renamed from: f */
            public static final int f2614f = 256;

            /* renamed from: g */
            public static final int f2615g = 4096;

            /* renamed from: a */
            int f2616a;

            /* renamed from: b */
            int f2617b;

            /* renamed from: h */
            private final C0344a f2618h;

            public View$OnClickListenerC0345a(Context context, C0344a aVar, XmlPullParser xmlPullParser) {
                this.f2616a = -1;
                this.f2617b = 17;
                this.f2618h = aVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416R.styleable.OnClick);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == C0416R.styleable.OnClick_targetId) {
                        this.f2616a = obtainStyledAttributes.getResourceId(index, this.f2616a);
                    } else if (index == C0416R.styleable.OnClick_clickAction) {
                        this.f2617b = obtainStyledAttributes.getInt(index, this.f2617b);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* renamed from: a */
            public void m41530a(MotionLayout motionLayout, int i, C0344a aVar) {
                int i2 = this.f2616a;
                View view = motionLayout;
                if (i2 != -1) {
                    view = motionLayout.findViewById(i2);
                }
                if (view == null) {
                    Log.e(MotionScene.f2550a, "OnClick could not find id " + this.f2616a);
                    return;
                }
                int i3 = aVar.f2596j;
                int i4 = aVar.f2595i;
                if (i3 == -1) {
                    view.setOnClickListener(this);
                    return;
                }
                boolean z = true;
                boolean z2 = ((this.f2617b & 1) != 0 && i == i3) | ((this.f2617b & 1) != 0 && i == i3) | ((this.f2617b & 256) != 0 && i == i3) | ((this.f2617b & 16) != 0 && i == i4);
                if ((this.f2617b & 4096) == 0 || i != i4) {
                    z = false;
                }
                if (z2 || z) {
                    view.setOnClickListener(this);
                }
            }

            /* renamed from: a */
            public void m41531a(MotionLayout motionLayout) {
                int i = this.f2616a;
                if (i != -1) {
                    View findViewById = motionLayout.findViewById(i);
                    if (findViewById == null) {
                        Log.e(MotionScene.f2550a, " (*)  could not find id " + this.f2616a);
                        return;
                    }
                    findViewById.setOnClickListener(null);
                }
            }

            /* renamed from: a */
            boolean m41529a(C0344a aVar, MotionLayout motionLayout) {
                C0344a aVar2 = this.f2618h;
                if (aVar2 == aVar) {
                    return true;
                }
                int i = aVar2.f2595i;
                int i2 = this.f2618h.f2596j;
                return i2 == -1 ? motionLayout.f2122l != i : motionLayout.f2122l == i2 || motionLayout.f2122l == i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f2618h.f2602p.f2578t;
                if (motionLayout.m41969i()) {
                    if (this.f2618h.f2596j == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m41999b(this.f2618h.f2595i);
                            return;
                        }
                        C0344a aVar = new C0344a(this.f2618h.f2602p, this.f2618h);
                        aVar.f2596j = currentState;
                        aVar.f2595i = this.f2618h.f2595i;
                        motionLayout.setTransition(aVar);
                        motionLayout.m41991c();
                        return;
                    }
                    C0344a aVar2 = this.f2618h.f2602p.f2575f;
                    int i = this.f2617b;
                    boolean z = ((i & 1) == 0 && (i & 256) == 0) ? false : true;
                    int i2 = this.f2617b;
                    boolean z2 = ((i2 & 16) == 0 && (i2 & 4096) == 0) ? false : true;
                    if (z && z2) {
                        C0344a aVar3 = this.f2618h.f2602p.f2575f;
                        C0344a aVar4 = this.f2618h;
                        if (aVar3 != aVar4) {
                            motionLayout.setTransition(aVar4);
                        }
                        if (motionLayout.getCurrentState() == motionLayout.getEndState() || motionLayout.getProgress() > 0.5f) {
                            z = false;
                        } else {
                            z2 = false;
                        }
                    }
                    if (!m41529a(aVar2, motionLayout)) {
                        return;
                    }
                    if (z && (this.f2617b & 1) != 0) {
                        motionLayout.setTransition(this.f2618h);
                        motionLayout.m41991c();
                    } else if (z2 && (this.f2617b & 16) != 0) {
                        motionLayout.setTransition(this.f2618h);
                        motionLayout.m42000b();
                    } else if (z && (this.f2617b & 256) != 0) {
                        motionLayout.setTransition(this.f2618h);
                        motionLayout.setProgress(1.0f);
                    } else if (z2 && (this.f2617b & 4096) != 0) {
                        motionLayout.setTransition(this.f2618h);
                        motionLayout.setProgress(0.0f);
                    }
                }
            }
        }

        C0344a(MotionScene sVar, C0344a aVar) {
            this.f2593g = -1;
            this.f2594h = false;
            this.f2595i = -1;
            this.f2596j = -1;
            this.f2597k = 0;
            this.f2598l = null;
            this.f2599m = -1;
            this.f2600n = 400;
            this.f2601o = 0.0f;
            this.f2603q = new ArrayList<>();
            this.f2604r = null;
            this.f2605s = new ArrayList<>();
            this.f2606t = 0;
            this.f2607u = false;
            this.f2608v = -1;
            this.f2609w = 0;
            this.f2610x = 0;
            this.f2602p = sVar;
            if (aVar != null) {
                this.f2608v = aVar.f2608v;
                this.f2597k = aVar.f2597k;
                this.f2598l = aVar.f2598l;
                this.f2599m = aVar.f2599m;
                this.f2600n = aVar.f2600n;
                this.f2603q = aVar.f2603q;
                this.f2601o = aVar.f2601o;
                this.f2609w = aVar.f2609w;
            }
        }

        public C0344a(int i, MotionScene sVar, int i2, int i3) {
            this.f2593g = -1;
            this.f2594h = false;
            this.f2595i = -1;
            this.f2596j = -1;
            this.f2597k = 0;
            this.f2598l = null;
            this.f2599m = -1;
            this.f2600n = 400;
            this.f2601o = 0.0f;
            this.f2603q = new ArrayList<>();
            this.f2604r = null;
            this.f2605s = new ArrayList<>();
            this.f2606t = 0;
            this.f2607u = false;
            this.f2608v = -1;
            this.f2609w = 0;
            this.f2610x = 0;
            this.f2593g = i;
            this.f2602p = sVar;
            this.f2596j = i2;
            this.f2595i = i3;
            this.f2600n = sVar.f2567C;
            this.f2609w = sVar.f2568D;
        }

        C0344a(MotionScene sVar, Context context, XmlPullParser xmlPullParser) {
            this.f2593g = -1;
            this.f2594h = false;
            this.f2595i = -1;
            this.f2596j = -1;
            this.f2597k = 0;
            this.f2598l = null;
            this.f2599m = -1;
            this.f2600n = 400;
            this.f2601o = 0.0f;
            this.f2603q = new ArrayList<>();
            this.f2604r = null;
            this.f2605s = new ArrayList<>();
            this.f2606t = 0;
            this.f2607u = false;
            this.f2608v = -1;
            this.f2609w = 0;
            this.f2610x = 0;
            this.f2600n = sVar.f2567C;
            this.f2609w = sVar.f2568D;
            this.f2602p = sVar;
            m41563a(sVar, context, Xml.asAttributeSet(xmlPullParser));
        }

        /* renamed from: a */
        private void m41563a(MotionScene sVar, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.Transition);
            m41564a(sVar, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        private void m41564a(MotionScene sVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                if (index == C0416R.styleable.Transition_constraintSetEnd) {
                    this.f2595i = typedArray.getResourceId(index, this.f2595i);
                    if (TtmlNode.f19469j.equals(context.getResources().getResourceTypeName(this.f2595i))) {
                        ConstraintSet cVar = new ConstraintSet();
                        cVar.m40550b(context, this.f2595i);
                        sVar.f2583y.append(this.f2595i, cVar);
                    }
                } else if (index == C0416R.styleable.Transition_constraintSetStart) {
                    this.f2596j = typedArray.getResourceId(index, this.f2596j);
                    if (TtmlNode.f19469j.equals(context.getResources().getResourceTypeName(this.f2596j))) {
                        ConstraintSet cVar2 = new ConstraintSet();
                        cVar2.m40550b(context, this.f2596j);
                        sVar.f2583y.append(this.f2596j, cVar2);
                    }
                } else if (index == C0416R.styleable.Transition_motionInterpolator) {
                    TypedValue peekValue = typedArray.peekValue(index);
                    if (peekValue.type == 1) {
                        this.f2599m = typedArray.getResourceId(index, -1);
                        if (this.f2599m != -1) {
                            this.f2597k = -2;
                        }
                    } else if (peekValue.type == 3) {
                        this.f2598l = typedArray.getString(index);
                        if (this.f2598l.indexOf("/") > 0) {
                            this.f2599m = typedArray.getResourceId(index, -1);
                            this.f2597k = -2;
                        } else {
                            this.f2597k = -1;
                        }
                    } else {
                        this.f2597k = typedArray.getInteger(index, this.f2597k);
                    }
                } else if (index == C0416R.styleable.Transition_duration) {
                    this.f2600n = typedArray.getInt(index, this.f2600n);
                } else if (index == C0416R.styleable.Transition_staggered) {
                    this.f2601o = typedArray.getFloat(index, this.f2601o);
                } else if (index == C0416R.styleable.Transition_autoTransition) {
                    this.f2606t = typedArray.getInteger(index, this.f2606t);
                } else if (index == C0416R.styleable.Transition_android_id) {
                    this.f2593g = typedArray.getResourceId(index, this.f2593g);
                } else if (index == C0416R.styleable.Transition_transitionDisable) {
                    this.f2607u = typedArray.getBoolean(index, this.f2607u);
                } else if (index == C0416R.styleable.Transition_pathMotionArc) {
                    this.f2608v = typedArray.getInteger(index, -1);
                } else if (index == C0416R.styleable.Transition_layoutDuringTransition) {
                    this.f2609w = typedArray.getInteger(index, 0);
                } else if (index == C0416R.styleable.Transition_transitionFlags) {
                    this.f2610x = typedArray.getInteger(index, 0);
                }
            }
            if (this.f2596j == -1) {
                this.f2594h = true;
            }
        }
    }

    public MotionScene(MotionLayout motionLayout) {
        this.f2578t = motionLayout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MotionScene(Context context, MotionLayout motionLayout, int i) {
        this.f2578t = motionLayout;
        m41623a(context, i);
        this.f2583y.put(C0416R.C0418id.motion_base, new ConstraintSet());
        this.f2584z.put("motion_base", Integer.valueOf(C0416R.C0418id.motion_base));
    }

    /* renamed from: a */
    private void m41623a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        C0344a aVar = null;
        try {
            int eventType = xml.getEventType();
            while (true) {
                char c = 1;
                if (eventType != 1) {
                    if (eventType != 0) {
                        switch (eventType) {
                            case 2:
                                String name = xml.getName();
                                if (this.f2566B) {
                                    PrintStream printStream = System.out;
                                    printStream.println("parsing = " + name);
                                }
                                switch (name.hashCode()) {
                                    case -1349929691:
                                        if (name.equals("ConstraintSet")) {
                                            c = 5;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1239391468:
                                        if (name.equals("KeyFrameSet")) {
                                            c = 6;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 269306229:
                                        if (name.equals("Transition")) {
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 312750793:
                                        if (name.equals("OnClick")) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 327855227:
                                        if (name.equals("OnSwipe")) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 793277014:
                                        if (name.equals(f2550a)) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1382829617:
                                        if (name.equals("StateSet")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    default:
                                        c = 65535;
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                        m41620a(context, xml);
                                        continue;
                                    case 1:
                                        ArrayList<C0344a> arrayList = this.f2580v;
                                        C0344a aVar2 = new C0344a(this, context, xml);
                                        arrayList.add(aVar2);
                                        if (this.f2575f == null && !aVar2.f2594h) {
                                            this.f2575f = aVar2;
                                            if (!(this.f2575f == null || this.f2575f.f2604r == null)) {
                                                this.f2575f.f2604r.m41482a(this.f2573I);
                                            }
                                        }
                                        if (aVar2.f2594h) {
                                            if (aVar2.f2595i == -1) {
                                                this.f2581w = aVar2;
                                            } else {
                                                this.f2582x.add(aVar2);
                                            }
                                            this.f2580v.remove(aVar2);
                                        }
                                        aVar = aVar2;
                                        continue;
                                    case 2:
                                        if (aVar == null) {
                                            String resourceEntryName = context.getResources().getResourceEntryName(i);
                                            int lineNumber = xml.getLineNumber();
                                            Log.v(f2550a, " OnSwipe (" + resourceEntryName + ".xml:" + lineNumber + ")");
                                        }
                                        aVar.f2604r = new TouchResponse(context, this.f2578t, xml);
                                        continue;
                                    case 3:
                                        aVar.m41568a(context, xml);
                                        continue;
                                    case 4:
                                        this.f2574e = new StateSet(context, xml);
                                        continue;
                                    case 5:
                                        m41604b(context, xml);
                                        continue;
                                    case 6:
                                        aVar.f2603q.add(new KeyFrames(context, xml));
                                        continue;
                                        continue;
                                    default:
                                        Log.v(f2550a, "WARNING UNKNOWN ATTRIBUTE " + name);
                                        continue;
                                }
                            case 3:
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        xml.getName();
                    }
                    eventType = xml.next();
                } else {
                    return;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m41620a(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416R.styleable.MotionScene);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == C0416R.styleable.MotionScene_defaultDuration) {
                this.f2567C = obtainStyledAttributes.getInt(index, this.f2567C);
            } else if (index == C0416R.styleable.MotionScene_layoutDuringTransition) {
                this.f2568D = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    private int m41605b(Context context, String str) {
        int i;
        if (str.contains("/")) {
            i = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.f2566B) {
                PrintStream printStream = System.out;
                printStream.println("id getMap res = " + i);
            }
        } else {
            i = -1;
        }
        if (i != -1) {
            return i;
        }
        if (str != null && str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e(f2550a, "error in parsing id");
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        if (r8.equals("deriveConstraintsFrom") != false) goto L_0x0058;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m41604b(android.content.Context r14, org.xmlpull.v1.XmlPullParser r15) {
        /*
            r13 = this;
            androidx.constraintlayout.widget.c r0 = new androidx.constraintlayout.widget.c
            r0.<init>()
            r1 = 0
            r0.m40562a(r1)
            int r2 = r15.getAttributeCount()
            r3 = -1
            r4 = 0
            r5 = -1
            r6 = -1
        L_0x0011:
            r7 = 1
            if (r4 >= r2) goto L_0x0075
            java.lang.String r8 = r15.getAttributeName(r4)
            java.lang.String r9 = r15.getAttributeValue(r4)
            boolean r10 = r13.f2566B
            if (r10 == 0) goto L_0x0036
            java.io.PrintStream r10 = java.lang.System.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "id string = "
            r11.append(r12)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            r10.println(r11)
        L_0x0036:
            int r10 = r8.hashCode()
            r11 = -1496482599(0xffffffffa6cd7cd9, float:-1.4258573E-15)
            if (r10 == r11) goto L_0x004e
            r7 = 3355(0xd1b, float:4.701E-42)
            if (r10 == r7) goto L_0x0044
            goto L_0x0057
        L_0x0044:
            java.lang.String r7 = "id"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L_0x0057
            r7 = 0
            goto L_0x0058
        L_0x004e:
            java.lang.String r10 = "deriveConstraintsFrom"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L_0x0057
            goto L_0x0058
        L_0x0057:
            r7 = -1
        L_0x0058:
            switch(r7) {
                case 0: goto L_0x0061;
                case 1: goto L_0x005c;
                default: goto L_0x005b;
            }
        L_0x005b:
            goto L_0x0072
        L_0x005c:
            int r6 = r13.m41605b(r14, r9)
            goto L_0x0072
        L_0x0061:
            int r5 = r13.m41605b(r14, r9)
            java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r13.f2584z
            java.lang.String r8 = m41611a(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r7.put(r8, r9)
        L_0x0072:
            int r4 = r4 + 1
            goto L_0x0011
        L_0x0075:
            if (r5 == r3) goto L_0x008f
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r13.f2578t
            int r1 = r1.f2129v
            if (r1 == 0) goto L_0x0080
            r0.m40544b(r7)
        L_0x0080:
            r0.m40574a(r14, r15)
            if (r6 == r3) goto L_0x008a
            android.util.SparseIntArray r14 = r13.f2565A
            r14.put(r5, r6)
        L_0x008a:
            android.util.SparseArray<androidx.constraintlayout.widget.c> r14 = r13.f2583y
            r14.put(r5, r0)
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionScene.m41604b(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* renamed from: a */
    public ConstraintSet m41621a(Context context, String str) {
        if (this.f2566B) {
            PrintStream printStream = System.out;
            printStream.println("id " + str);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.f2583y.size());
        }
        for (int i = 0; i < this.f2583y.size(); i++) {
            int keyAt = this.f2583y.keyAt(i);
            String resourceName = context.getResources().getResourceName(keyAt);
            if (this.f2566B) {
                PrintStream printStream3 = System.out;
                printStream3.println("Id for <" + i + "> is <" + resourceName + "> looking for <" + str + ">");
            }
            if (str.equals(resourceName)) {
                return this.f2583y.get(keyAt);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ConstraintSet m41594c(int i) {
        return m41625a(i, -1, -1);
    }

    /* renamed from: a */
    ConstraintSet m41625a(int i, int i2, int i3) {
        int a;
        if (this.f2566B) {
            PrintStream printStream = System.out;
            printStream.println("id " + i);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.f2583y.size());
        }
        StateSet eVar = this.f2574e;
        if (!(eVar == null || (a = eVar.m40448a(i, i2, i3)) == -1)) {
            i = a;
        }
        if (this.f2583y.get(i) != null) {
            return this.f2583y.get(i);
        }
        Log.e(f2550a, "Warning could not find ConstraintSet id/" + Debug.m41909a(this.f2578t.getContext(), i) + " In MotionScene");
        SparseArray<ConstraintSet> sparseArray = this.f2583y;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    /* renamed from: a */
    public void m41624a(int i, ConstraintSet cVar) {
        this.f2583y.put(i, cVar);
    }

    /* renamed from: a */
    public void m41614a(MotionController pVar) {
        C0344a aVar = this.f2575f;
        if (aVar == null) {
            C0344a aVar2 = this.f2581w;
            if (aVar2 != null) {
                Iterator it = aVar2.f2603q.iterator();
                while (it.hasNext()) {
                    ((KeyFrames) it.next()).m41769a(pVar);
                }
                return;
            }
            return;
        }
        Iterator it2 = aVar.f2603q.iterator();
        while (it2.hasNext()) {
            ((KeyFrames) it2.next()).m41769a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Key m41622a(Context context, int i, int i2, int i3) {
        C0344a aVar = this.f2575f;
        if (aVar == null) {
            return null;
        }
        Iterator it = aVar.f2603q.iterator();
        while (it.hasNext()) {
            KeyFrames jVar = (KeyFrames) it.next();
            for (Integer num : jVar.m41773a()) {
                if (i2 == num.intValue()) {
                    Iterator<Key> it2 = jVar.m41772a(num.intValue()).iterator();
                    while (it2.hasNext()) {
                        Key next = it2.next();
                        if (next.f2214b == i3 && next.f2217e == i) {
                            return next;
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    int m41590d(int i) {
        Iterator<C0344a> it = this.f2580v.iterator();
        while (it.hasNext()) {
            if (it.next().f2596j == i) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m41618a(View view, int i) {
        C0344a aVar = this.f2575f;
        if (aVar == null) {
            return false;
        }
        Iterator it = aVar.f2603q.iterator();
        while (it.hasNext()) {
            Iterator<Key> it2 = ((KeyFrames) it.next()).m41772a(view.getId()).iterator();
            while (it2.hasNext()) {
                if (it2.next().f2214b == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m41617a(View view, int i, String str, Object obj) {
        C0344a aVar = this.f2575f;
        if (aVar != null) {
            Iterator it = aVar.f2603q.iterator();
            while (it.hasNext()) {
                Iterator<Key> it2 = ((KeyFrames) it.next()).m41772a(view.getId()).iterator();
                while (it2.hasNext()) {
                    if (it2.next().f2214b == i) {
                        int i2 = ((obj != null ? ((Float) obj).floatValue() : 0.0f) > 0.0f ? 1 : ((obj != null ? ((Float) obj).floatValue() : 0.0f) == 0.0f ? 0 : -1));
                        str.equalsIgnoreCase("app:PerpendicularPath_percent");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m41596c() {
        Iterator<C0344a> it = this.f2580v.iterator();
        while (it.hasNext()) {
            if (it.next().f2604r != null) {
                return true;
            }
        }
        C0344a aVar = this.f2575f;
        return (aVar == null || aVar.f2604r == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41619a(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.AbstractC0315d dVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f2572H == null) {
            this.f2572H = this.f2578t.m42021a();
        }
        this.f2572H.mo41929a(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z = false;
            if (action == 0) {
                this.f2576i = motionEvent.getRawX();
                this.f2577j = motionEvent.getRawY();
                this.f2569E = motionEvent;
                this.f2570F = false;
                if (this.f2575f.f2604r != null) {
                    RectF b = this.f2575f.f2604r.m41478b(this.f2578t, rectF);
                    if (b == null || b.contains(this.f2569E.getX(), this.f2569E.getY())) {
                        RectF a = this.f2575f.f2604r.m41483a(this.f2578t, rectF);
                        if (a == null || a.contains(this.f2569E.getX(), this.f2569E.getY())) {
                            this.f2571G = false;
                        } else {
                            this.f2571G = true;
                        }
                        this.f2575f.f2604r.m41479b(this.f2576i, this.f2577j);
                        return;
                    }
                    this.f2569E = null;
                    this.f2570F = true;
                    return;
                }
                return;
            } else if (action == 2 && !this.f2570F) {
                float rawY = motionEvent.getRawY() - this.f2577j;
                float rawX = motionEvent.getRawX() - this.f2576i;
                if ((rawX != 0.0d || rawY != 0.0d) && (motionEvent2 = this.f2569E) != null) {
                    C0344a a2 = m41627a(i, rawX, rawY, motionEvent2);
                    if (a2 != null) {
                        motionLayout.setTransition(a2);
                        RectF a3 = this.f2575f.f2604r.m41483a(this.f2578t, rectF);
                        if (a3 != null && !a3.contains(this.f2569E.getX(), this.f2569E.getY())) {
                            z = true;
                        }
                        this.f2571G = z;
                        this.f2575f.f2604r.m41488a(this.f2576i, this.f2577j);
                    }
                } else {
                    return;
                }
            }
        }
        if (!this.f2570F) {
            C0344a aVar = this.f2575f;
            if (!(aVar == null || aVar.f2604r == null || this.f2571G)) {
                this.f2575f.f2604r.m41484a(motionEvent, this.f2572H, i, this);
            }
            this.f2576i = motionEvent.getRawX();
            this.f2577j = motionEvent.getRawY();
            if (motionEvent.getAction() == 1 && (dVar = this.f2572H) != null) {
                dVar.mo41932a();
                this.f2572H = null;
                if (motionLayout.f2122l != -1) {
                    m41601b(motionLayout, motionLayout.f2122l);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41629a(float f, float f2) {
        C0344a aVar = this.f2575f;
        if (aVar != null && aVar.f2604r != null) {
            this.f2575f.f2604r.m41472e(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m41607b(float f, float f2) {
        C0344a aVar = this.f2575f;
        if (aVar != null && aVar.f2604r != null) {
            this.f2575f.f2604r.m41474d(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m41595c(float f, float f2) {
        C0344a aVar = this.f2575f;
        if (aVar == null || aVar.f2604r == null) {
            return 0.0f;
        }
        return this.f2575f.f2604r.m41476c(f, f2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m41591d() {
        C0344a aVar = this.f2575f;
        if (aVar == null) {
            return -1;
        }
        return aVar.f2596j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m41587e() {
        C0344a aVar = this.f2575f;
        if (aVar == null) {
            return -1;
        }
        return aVar.f2595i;
    }

    /* renamed from: f */
    public Interpolator m41585f() {
        switch (this.f2575f.f2597k) {
            case -2:
                return AnimationUtils.loadInterpolator(this.f2578t.getContext(), this.f2575f.f2599m);
            case -1:
                final Easing a = Easing.m42070a(this.f2575f.f2598l);
                return new Interpolator() { // from class: androidx.constraintlayout.motion.widget.s.1
                    @Override // android.animation.TimeInterpolator
                    public float getInterpolation(float f) {
                        return (float) a.mo42069a(f);
                    }
                };
            case 0:
                return new AccelerateDecelerateInterpolator();
            case 1:
                return new AccelerateInterpolator();
            case 2:
                return new DecelerateInterpolator();
            case 3:
                return null;
            case 4:
                return new AnticipateInterpolator();
            case 5:
                return new BounceInterpolator();
            default:
                return null;
        }
    }

    /* renamed from: g */
    public int m41583g() {
        C0344a aVar = this.f2575f;
        if (aVar != null) {
            return aVar.f2600n;
        }
        return this.f2567C;
    }

    /* renamed from: e */
    public void m41586e(int i) {
        C0344a aVar = this.f2575f;
        if (aVar != null) {
            aVar.m41560b(i);
        } else {
            this.f2567C = i;
        }
    }

    /* renamed from: h */
    public int m41581h() {
        C0344a aVar = this.f2575f;
        if (aVar != null) {
            return aVar.f2608v;
        }
        return -1;
    }

    /* renamed from: i */
    public float m41579i() {
        C0344a aVar = this.f2575f;
        if (aVar != null) {
            return aVar.f2601o;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public float m41577j() {
        C0344a aVar = this.f2575f;
        if (aVar == null || aVar.f2604r == null) {
            return 0.0f;
        }
        return this.f2575f.f2604r.m41477c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public float m41576k() {
        C0344a aVar = this.f2575f;
        if (aVar == null || aVar.f2604r == null) {
            return 0.0f;
        }
        return this.f2575f.f2604r.m41475d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m41575l() {
        C0344a aVar = this.f2575f;
        if (aVar != null && aVar.f2604r != null) {
            this.f2575f.f2604r.m41490a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public boolean m41574m() {
        C0344a aVar = this.f2575f;
        if (aVar == null || aVar.f2604r == null) {
            return false;
        }
        return this.f2575f.f2604r.m41473e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m41602b(MotionLayout motionLayout) {
        for (int i = 0; i < this.f2583y.size(); i++) {
            int keyAt = this.f2583y.keyAt(i);
            if (m41580h(keyAt)) {
                Log.e(f2550a, "Cannot be derived from yourself");
                return;
            } else {
                m41578i(keyAt);
            }
        }
        for (int i2 = 0; i2 < this.f2583y.size(); i2++) {
            this.f2583y.valueAt(i2).m40568a(motionLayout);
        }
    }

    /* renamed from: h */
    private boolean m41580h(int i) {
        int i2 = this.f2565A.get(i);
        int size = this.f2565A.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            size--;
            if (size < 0) {
                return true;
            }
            i2 = this.f2565A.get(i2);
        }
        return false;
    }

    /* renamed from: i */
    private void m41578i(int i) {
        int i2 = this.f2565A.get(i);
        if (i2 > 0) {
            m41578i(this.f2565A.get(i));
            ConstraintSet cVar = this.f2583y.get(i);
            ConstraintSet cVar2 = this.f2583y.get(i2);
            if (cVar2 == null) {
                Log.e(f2550a, "ERROR! invalid deriveConstraintsFrom: @id/" + Debug.m41909a(this.f2578t.getContext(), i2));
                return;
            }
            cVar.m40564a(cVar2);
            this.f2565A.put(i, -1);
        }
    }

    /* renamed from: a */
    public static String m41611a(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }

    /* renamed from: b */
    public int m41598b(String str) {
        return this.f2584z.get(str).intValue();
    }

    /* renamed from: f */
    public String m41584f(int i) {
        for (Map.Entry<String, Integer> entry : this.f2584z.entrySet()) {
            if (entry.getValue().intValue() == i) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m41597b(boolean z) {
        this.f2579u = z;
    }
}
