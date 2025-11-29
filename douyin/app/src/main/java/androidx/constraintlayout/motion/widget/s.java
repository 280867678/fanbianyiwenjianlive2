package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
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
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.e;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: MotionScene.java */
/* loaded from: classes.dex */
public class s {
    public static final int A = -1;
    public static final int B = 0;
    public static final int C = 1;
    static final int D = 0;
    static final int E = 1;
    static final int F = 2;
    static final int G = 3;
    static final int H = 4;
    static final int I = 5;
    public static final String u = "MotionScene";
    private static final boolean v = false;
    static final int w = 0;
    static final int x = 1;
    private static final int y = -1;
    private static final int z = -2;

    /* renamed from: a  reason: collision with root package name */
    private final MotionLayout f400a;
    private MotionEvent n;
    private MotionLayout.f q;
    private boolean r;
    float s;
    float t;

    /* renamed from: b  reason: collision with root package name */
    e f401b = null;

    /* renamed from: c  reason: collision with root package name */
    b f402c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f403d = false;
    private ArrayList<b> e = new ArrayList<>();
    private b f = null;
    private ArrayList<b> g = new ArrayList<>();
    private SparseArray<c> h = new SparseArray<>();
    private HashMap<String, Integer> i = new HashMap<>();
    private SparseIntArray j = new SparseIntArray();
    private boolean k = false;
    private int l = 400;
    private int m = 0;
    private boolean o = false;
    private boolean p = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MotionScene.java */
    /* loaded from: classes.dex */
    public class a implements Interpolator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b.c.a.a.c f404a;

        a(b.c.a.a.c cVar) {
            this.f404a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.f404a.a(f);
        }
    }

    /* compiled from: MotionScene.java */
    /* loaded from: classes.dex */
    public static class b {
        public static final int s = 0;
        public static final int t = 1;
        public static final int u = 2;
        public static final int v = 3;
        public static final int w = 4;
        static final int x = 1;

        /* renamed from: a  reason: collision with root package name */
        private int f406a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f407b;

        /* renamed from: c  reason: collision with root package name */
        private int f408c;

        /* renamed from: d  reason: collision with root package name */
        private int f409d;
        private int e;
        private String f;
        private int g;
        private int h;
        private float i;
        private final s j;
        private ArrayList<j> k;
        private w l;
        private ArrayList<a> m;
        private int n;
        private boolean o;
        private int p;
        private int q;
        private int r;

        b(s sVar, b bVar) {
            this.f406a = -1;
            this.f407b = false;
            this.f408c = -1;
            this.f409d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList<>();
            this.l = null;
            this.m = new ArrayList<>();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.j = sVar;
            if (bVar != null) {
                this.p = bVar.p;
                this.e = bVar.e;
                this.f = bVar.f;
                this.g = bVar.g;
                this.h = bVar.h;
                this.k = bVar.k;
                this.i = bVar.i;
                this.q = bVar.q;
            }
        }

        public int c() {
            return this.f408c;
        }

        public int d() {
            return this.f406a;
        }

        public List<j> e() {
            return this.k;
        }

        public int f() {
            return this.q;
        }

        public List<a> g() {
            return this.m;
        }

        public int h() {
            return this.p;
        }

        public float i() {
            return this.i;
        }

        public int j() {
            return this.f409d;
        }

        public w k() {
            return this.l;
        }

        public boolean l() {
            return !this.o;
        }

        public void b(int i) {
            this.n = i;
        }

        public void c(int i) {
            this.h = i;
        }

        public void d(int i) {
            this.p = i;
        }

        public void a(Context context, XmlPullParser xmlPullParser) {
            this.m.add(new a(context, this, xmlPullParser));
        }

        public int b() {
            return this.h;
        }

        public int a() {
            return this.n;
        }

        public void a(float f) {
            this.i = f;
        }

        public void a(boolean z) {
            this.o = !z;
        }

        public String a(Context context) {
            String resourceEntryName = this.f409d == -1 ? "null" : context.getResources().getResourceEntryName(this.f409d);
            if (this.f408c == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.f408c);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MotionScene.java */
        /* loaded from: classes.dex */
        public static class a implements View.OnClickListener {
            public static final int r0 = 1;
            public static final int s0 = 17;
            public static final int t0 = 16;
            public static final int u0 = 256;
            public static final int v0 = 4096;
            private final b o0;
            int p0;
            int q0;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.p0 = -1;
                this.q0 = 17;
                this.o0 = bVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.OnClick);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == R.styleable.OnClick_targetId) {
                        this.p0 = obtainStyledAttributes.getResourceId(index, this.p0);
                    } else if (index == R.styleable.OnClick_clickAction) {
                        this.q0 = obtainStyledAttributes.getInt(index, this.q0);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View] */
            public void a(MotionLayout motionLayout, int i, b bVar) {
                int i2 = this.p0;
                MotionLayout motionLayout2 = motionLayout;
                if (i2 != -1) {
                    motionLayout2 = motionLayout.findViewById(i2);
                }
                if (motionLayout2 == null) {
                    Log.e(s.u, "OnClick could not find id " + this.p0);
                    return;
                }
                int i3 = bVar.f409d;
                int i4 = bVar.f408c;
                if (i3 == -1) {
                    motionLayout2.setOnClickListener(this);
                    return;
                }
                boolean z = true;
                boolean z2 = ((this.q0 & 1) != 0 && i == i3) | ((this.q0 & 1) != 0 && i == i3) | ((this.q0 & 256) != 0 && i == i3) | ((this.q0 & 16) != 0 && i == i4);
                if ((this.q0 & 4096) == 0 || i != i4) {
                    z = false;
                }
                if (z2 || z) {
                    motionLayout2.setOnClickListener(this);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.o0.j.f400a;
                if (motionLayout.c()) {
                    if (this.o0.f409d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.g(this.o0.f408c);
                            return;
                        }
                        b bVar = new b(this.o0.j, this.o0);
                        bVar.f409d = currentState;
                        bVar.f408c = this.o0.f408c;
                        motionLayout.setTransition(bVar);
                        motionLayout.h();
                        return;
                    }
                    b bVar2 = this.o0.j.f402c;
                    int i = this.q0;
                    boolean z = ((i & 1) == 0 && (i & 256) == 0) ? false : true;
                    int i2 = this.q0;
                    boolean z2 = ((i2 & 16) == 0 && (i2 & 4096) == 0) ? false : true;
                    if (z && z2) {
                        b bVar3 = this.o0.j.f402c;
                        b bVar4 = this.o0;
                        if (bVar3 != bVar4) {
                            motionLayout.setTransition(bVar4);
                        }
                        if (motionLayout.getCurrentState() == motionLayout.getEndState() || motionLayout.getProgress() > 0.5f) {
                            z = false;
                        } else {
                            z2 = false;
                        }
                    }
                    if (!a(bVar2, motionLayout)) {
                        return;
                    }
                    if (z && (this.q0 & 1) != 0) {
                        motionLayout.setTransition(this.o0);
                        motionLayout.h();
                    } else if (z2 && (this.q0 & 16) != 0) {
                        motionLayout.setTransition(this.o0);
                        motionLayout.i();
                    } else if (z && (this.q0 & 256) != 0) {
                        motionLayout.setTransition(this.o0);
                        motionLayout.setProgress(1.0f);
                    } else if (z2 && (this.q0 & 4096) != 0) {
                        motionLayout.setTransition(this.o0);
                        motionLayout.setProgress(0.0f);
                    }
                }
            }

            public void a(MotionLayout motionLayout) {
                int i = this.p0;
                if (i != -1) {
                    View findViewById = motionLayout.findViewById(i);
                    if (findViewById == null) {
                        Log.e(s.u, " (*)  could not find id " + this.p0);
                        return;
                    }
                    findViewById.setOnClickListener(null);
                }
            }

            boolean a(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.o0;
                if (bVar2 == bVar) {
                    return true;
                }
                int i = bVar2.f408c;
                int i2 = this.o0.f409d;
                if (i2 == -1) {
                    return motionLayout.Y0 != i;
                }
                int i3 = motionLayout.Y0;
                return i3 == i2 || i3 == i;
            }
        }

        public boolean a(int i) {
            return (i & this.r) != 0;
        }

        private void a(s sVar, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Transition);
            a(sVar, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        private void a(s sVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                if (index == R.styleable.Transition_constraintSetEnd) {
                    this.f408c = typedArray.getResourceId(index, this.f408c);
                    if (com.google.android.exoplayer2.text.ttml.b.u.equals(context.getResources().getResourceTypeName(this.f408c))) {
                        c cVar = new c();
                        cVar.b(context, this.f408c);
                        sVar.h.append(this.f408c, cVar);
                    }
                } else if (index == R.styleable.Transition_constraintSetStart) {
                    this.f409d = typedArray.getResourceId(index, this.f409d);
                    if (com.google.android.exoplayer2.text.ttml.b.u.equals(context.getResources().getResourceTypeName(this.f409d))) {
                        c cVar2 = new c();
                        cVar2.b(context, this.f409d);
                        sVar.h.append(this.f409d, cVar2);
                    }
                } else if (index == R.styleable.Transition_motionInterpolator) {
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        this.g = typedArray.getResourceId(index, -1);
                        if (this.g != -1) {
                            this.e = -2;
                        }
                    } else if (i2 == 3) {
                        this.f = typedArray.getString(index);
                        if (this.f.indexOf("/") > 0) {
                            this.g = typedArray.getResourceId(index, -1);
                            this.e = -2;
                        } else {
                            this.e = -1;
                        }
                    } else {
                        this.e = typedArray.getInteger(index, this.e);
                    }
                } else if (index == R.styleable.Transition_duration) {
                    this.h = typedArray.getInt(index, this.h);
                } else if (index == R.styleable.Transition_staggered) {
                    this.i = typedArray.getFloat(index, this.i);
                } else if (index == R.styleable.Transition_autoTransition) {
                    this.n = typedArray.getInteger(index, this.n);
                } else if (index == R.styleable.Transition_android_id) {
                    this.f406a = typedArray.getResourceId(index, this.f406a);
                } else if (index == R.styleable.Transition_transitionDisable) {
                    this.o = typedArray.getBoolean(index, this.o);
                } else if (index == R.styleable.Transition_pathMotionArc) {
                    this.p = typedArray.getInteger(index, -1);
                } else if (index == R.styleable.Transition_layoutDuringTransition) {
                    this.q = typedArray.getInteger(index, 0);
                } else if (index == R.styleable.Transition_transitionFlags) {
                    this.r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f409d == -1) {
                this.f407b = true;
            }
        }

        public b(int i, s sVar, int i2, int i3) {
            this.f406a = -1;
            this.f407b = false;
            this.f408c = -1;
            this.f409d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList<>();
            this.l = null;
            this.m = new ArrayList<>();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.f406a = i;
            this.j = sVar;
            this.f409d = i2;
            this.f408c = i3;
            this.h = sVar.l;
            this.q = sVar.m;
        }

        b(s sVar, Context context, XmlPullParser xmlPullParser) {
            this.f406a = -1;
            this.f407b = false;
            this.f408c = -1;
            this.f409d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList<>();
            this.l = null;
            this.m = new ArrayList<>();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.h = sVar.l;
            this.q = sVar.m;
            this.j = sVar;
            a(sVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }

    public s(MotionLayout motionLayout) {
        this.f400a = motionLayout;
    }

    private int g(int i) {
        int a2;
        e eVar = this.f401b;
        return (eVar == null || (a2 = eVar.a(i, -1, -1)) == -1) ? i : a2;
    }

    private boolean n() {
        return this.q != null;
    }

    public float a(View view, int i) {
        return 0.0f;
    }

    protected void a(boolean z2, int i, int i2, int i3, int i4) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        b bVar = this.f402c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f408c;
    }

    public Interpolator f() {
        switch (this.f402c.e) {
            case -2:
                return AnimationUtils.loadInterpolator(this.f400a.getContext(), this.f402c.g);
            case -1:
                return new a(b.c.a.a.c.a(this.f402c.f));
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public float h() {
        b bVar = this.f402c;
        if (bVar == null || bVar.l == null) {
            return 0.0f;
        }
        return this.f402c.l.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i() {
        b bVar = this.f402c;
        if (bVar == null || bVar.l == null) {
            return false;
        }
        return this.f402c.l.f();
    }

    public float j() {
        b bVar = this.f402c;
        if (bVar != null) {
            return bVar.i;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        b bVar = this.f402c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f409d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        b bVar = this.f402c;
        if (bVar != null && bVar.l != null) {
            this.f402c.l.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m() {
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().l != null) {
                return true;
            }
        }
        b bVar = this.f402c;
        return (bVar == null || bVar.l == null) ? false : true;
    }

    private int d(b bVar) {
        int i = bVar.f406a;
        if (i != -1) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                if (this.e.get(i2).f406a == i) {
                    return i2;
                }
            }
            return -1;
        }
        throw new IllegalArgumentException("The transition must have an id");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
        if (r2 != (-1)) goto L_0x0018;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.e r0 = r6.f401b
            r1 = -1
            if (r0 == 0) goto L_0x0016
            int r0 = r0.a(r7, r1, r1)
            if (r0 == r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r0 = r7
        L_0x000d:
            androidx.constraintlayout.widget.e r2 = r6.f401b
            int r2 = r2.a(r8, r1, r1)
            if (r2 == r1) goto L_0x0017
            goto L_0x0018
        L_0x0016:
            r0 = r7
        L_0x0017:
            r2 = r8
        L_0x0018:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r3 = r6.e
            java.util.Iterator r3 = r3.iterator()
        L_0x001e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x005a
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.s$b r4 = (androidx.constraintlayout.motion.widget.s.b) r4
            int r5 = androidx.constraintlayout.motion.widget.s.b.a(r4)
            if (r5 != r2) goto L_0x0036
            int r5 = androidx.constraintlayout.motion.widget.s.b.b(r4)
            if (r5 == r0) goto L_0x0042
        L_0x0036:
            int r5 = androidx.constraintlayout.motion.widget.s.b.a(r4)
            if (r5 != r8) goto L_0x001e
            int r5 = androidx.constraintlayout.motion.widget.s.b.b(r4)
            if (r5 != r7) goto L_0x001e
        L_0x0042:
            r6.f402c = r4
            androidx.constraintlayout.motion.widget.s$b r7 = r6.f402c
            if (r7 == 0) goto L_0x0059
            androidx.constraintlayout.motion.widget.w r7 = androidx.constraintlayout.motion.widget.s.b.k(r7)
            if (r7 == 0) goto L_0x0059
            androidx.constraintlayout.motion.widget.s$b r7 = r6.f402c
            androidx.constraintlayout.motion.widget.w r7 = androidx.constraintlayout.motion.widget.s.b.k(r7)
            boolean r8 = r6.r
            r7.a(r8)
        L_0x0059:
            return
        L_0x005a:
            androidx.constraintlayout.motion.widget.s$b r7 = r6.f
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r3 = r6.g
            java.util.Iterator r3 = r3.iterator()
        L_0x0062:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0076
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.s$b r4 = (androidx.constraintlayout.motion.widget.s.b) r4
            int r5 = androidx.constraintlayout.motion.widget.s.b.a(r4)
            if (r5 != r8) goto L_0x0062
            r7 = r4
            goto L_0x0062
        L_0x0076:
            androidx.constraintlayout.motion.widget.s$b r8 = new androidx.constraintlayout.motion.widget.s$b
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.s.b.b(r8, r0)
            androidx.constraintlayout.motion.widget.s.b.a(r8, r2)
            if (r0 == r1) goto L_0x0088
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r7 = r6.e
            r7.add(r8)
        L_0x0088:
            r6.f402c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.s.a(int, int):void");
    }

    public void b(b bVar) {
        int d2 = d(bVar);
        if (d2 != -1) {
            this.e.remove(d2);
        }
    }

    public void c(b bVar) {
        this.f402c = bVar;
        b bVar2 = this.f402c;
        if (bVar2 != null && bVar2.l != null) {
            this.f402c.l.a(this.r);
        }
    }

    private boolean h(int i) {
        int i2 = this.j.get(i);
        int size = this.j.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            size--;
            if (size < 0) {
                return true;
            }
            i2 = this.j.get(i2);
        }
        return false;
    }

    private void i(int i) {
        int i2 = this.j.get(i);
        if (i2 > 0) {
            i(this.j.get(i));
            c cVar = this.h.get(i);
            c cVar2 = this.h.get(i2);
            if (cVar2 == null) {
                Log.e(u, "ERROR! invalid deriveConstraintsFrom: @id/" + c.a(this.f400a.getContext(), i2));
                return;
            }
            cVar.b(cVar2);
            this.j.put(i, -1);
        }
    }

    public String e(int i) {
        for (Map.Entry<String, Integer> entry : this.i.entrySet()) {
            if (entry.getValue().intValue() == i) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float g() {
        b bVar = this.f402c;
        if (bVar == null || bVar.l == null) {
            return 0.0f;
        }
        return this.f402c.l.d();
    }

    public boolean b(MotionLayout motionLayout) {
        return motionLayout == this.f400a && motionLayout.U0 == this;
    }

    public b b(int i) {
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f406a == i) {
                return next;
            }
        }
        return null;
    }

    public ArrayList<b> c() {
        return this.e;
    }

    int c(int i) {
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().f409d == i) {
                return 0;
            }
        }
        return 1;
    }

    public List<b> d(int i) {
        int g = g(i);
        ArrayList arrayList = new ArrayList();
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f409d == g || next.f408c == g) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public int[] b() {
        int[] iArr = new int[this.h.size()];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = this.h.keyAt(i);
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(float f, float f2) {
        b bVar = this.f402c;
        if (bVar != null && bVar.l != null) {
            this.f402c.l.d(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(MotionLayout motionLayout, int i) {
        if (n() || this.f403d) {
            return false;
        }
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (!(next.n == 0 || this.f402c == next)) {
                if (i == next.f409d && (next.n == 4 || next.n == 2)) {
                    motionLayout.setState(MotionLayout.j.FINISHED);
                    motionLayout.setTransition(next);
                    if (next.n == 4) {
                        motionLayout.h();
                        motionLayout.setState(MotionLayout.j.SETUP);
                        motionLayout.setState(MotionLayout.j.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.b(true);
                        motionLayout.setState(MotionLayout.j.SETUP);
                        motionLayout.setState(MotionLayout.j.MOVING);
                        motionLayout.setState(MotionLayout.j.FINISHED);
                        motionLayout.e();
                    }
                    return true;
                } else if (i == next.f408c && (next.n == 3 || next.n == 1)) {
                    motionLayout.setState(MotionLayout.j.FINISHED);
                    motionLayout.setTransition(next);
                    if (next.n == 3) {
                        motionLayout.i();
                        motionLayout.setState(MotionLayout.j.SETUP);
                        motionLayout.setState(MotionLayout.j.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.b(true);
                        motionLayout.setState(MotionLayout.j.SETUP);
                        motionLayout.setState(MotionLayout.j.MOVING);
                        motionLayout.setState(MotionLayout.j.FINISHED);
                        motionLayout.e();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public int d() {
        b bVar = this.f402c;
        if (bVar != null) {
            return bVar.h;
        }
        return this.l;
    }

    public void f(int i) {
        b bVar = this.f402c;
        if (bVar != null) {
            bVar.c(i);
        } else {
            this.l = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(Context context, MotionLayout motionLayout, int i) {
        this.f400a = motionLayout;
        a(context, i);
        this.h.put(R.id.motion_base, new c());
        this.i.put("motion_base", Integer.valueOf(R.id.motion_base));
    }

    public void a(b bVar) {
        int d2 = d(bVar);
        if (d2 == -1) {
            this.e.add(bVar);
        } else {
            this.e.set(d2, bVar);
        }
    }

    public void a(MotionLayout motionLayout, int i) {
        Iterator<b> it = this.e.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.m.size() > 0) {
                Iterator it2 = next.m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).a(motionLayout);
                }
            }
        }
        Iterator<b> it3 = this.g.iterator();
        while (it3.hasNext()) {
            b next2 = it3.next();
            if (next2.m.size() > 0) {
                Iterator it4 = next2.m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).a(motionLayout);
                }
            }
        }
        Iterator<b> it5 = this.e.iterator();
        while (it5.hasNext()) {
            b next3 = it5.next();
            if (next3.m.size() > 0) {
                Iterator it6 = next3.m.iterator();
                while (it6.hasNext()) {
                    ((b.a) it6.next()).a(motionLayout, i, next3);
                }
            }
        }
        Iterator<b> it7 = this.g.iterator();
        while (it7.hasNext()) {
            b next4 = it7.next();
            if (next4.m.size() > 0) {
                Iterator it8 = next4.m.iterator();
                while (it8.hasNext()) {
                    ((b.a) it8.next()).a(motionLayout, i, next4);
                }
            }
        }
    }

    public b a(int i, float f, float f2, MotionEvent motionEvent) {
        if (i == -1) {
            return this.f402c;
        }
        List<b> d2 = d(i);
        float f3 = 0.0f;
        b bVar = null;
        RectF rectF = new RectF();
        for (b bVar2 : d2) {
            if (!bVar2.o && bVar2.l != null) {
                bVar2.l.a(this.r);
                RectF b2 = bVar2.l.b(this.f400a, rectF);
                if (b2 == null || motionEvent == null || b2.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF b3 = bVar2.l.b(this.f400a, rectF);
                    if (b3 == null || motionEvent == null || b3.contains(motionEvent.getX(), motionEvent.getY())) {
                        float a2 = bVar2.l.a(f, f2) * (bVar2.f408c == i ? -1.0f : 1.1f);
                        if (a2 > f3) {
                            bVar = bVar2;
                            f3 = a2;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    public void b(boolean z2) {
        this.r = z2;
        b bVar = this.f402c;
        if (bVar != null && bVar.l != null) {
            this.f402c.l.a(this.r);
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.MotionScene);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == R.styleable.MotionScene_defaultDuration) {
                this.l = obtainStyledAttributes.getInt(index, this.l);
            } else if (index == R.styleable.MotionScene_layoutDuringTransition) {
                this.m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        b bVar = null;
        try {
            int eventType = xml.getEventType();
            while (true) {
                char c2 = 1;
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        String name = xml.getName();
                        if (this.k) {
                            PrintStream printStream = System.out;
                            printStream.println("parsing = " + name);
                        }
                        switch (name.hashCode()) {
                            case -1349929691:
                                if (name.equals("ConstraintSet")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1239391468:
                                if (name.equals("KeyFrameSet")) {
                                    c2 = 6;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 269306229:
                                if (name.equals("Transition")) {
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 312750793:
                                if (name.equals("OnClick")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 327855227:
                                if (name.equals("OnSwipe")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 793277014:
                                if (name.equals(u)) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1382829617:
                                if (name.equals("StateSet")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                                b(context, xml);
                                continue;
                            case 1:
                                ArrayList<b> arrayList = this.e;
                                b bVar2 = new b(this, context, xml);
                                arrayList.add(bVar2);
                                if (this.f402c == null && !bVar2.f407b) {
                                    this.f402c = bVar2;
                                    if (!(this.f402c == null || this.f402c.l == null)) {
                                        this.f402c.l.a(this.r);
                                    }
                                }
                                if (bVar2.f407b) {
                                    if (bVar2.f408c == -1) {
                                        this.f = bVar2;
                                    } else {
                                        this.g.add(bVar2);
                                    }
                                    this.e.remove(bVar2);
                                }
                                bVar = bVar2;
                                continue;
                            case 2:
                                if (bVar == null) {
                                    String resourceEntryName = context.getResources().getResourceEntryName(i);
                                    int lineNumber = xml.getLineNumber();
                                    Log.v(u, " OnSwipe (" + resourceEntryName + ".xml:" + lineNumber + ")");
                                }
                                bVar.l = new w(context, this.f400a, xml);
                                continue;
                            case 3:
                                bVar.a(context, xml);
                                continue;
                            case 4:
                                this.f401b = new e(context, xml);
                                continue;
                            case 5:
                                a(context, xml);
                                continue;
                            case 6:
                                bVar.k.add(new j(context, xml));
                                continue;
                            default:
                                Log.v(u, "WARNING UNKNOWN ATTRIBUTE " + name);
                                continue;
                        }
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

    private int b(Context context, String str) {
        int i;
        if (str.contains("/")) {
            i = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.k) {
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
        Log.e(u, "error in parsing id");
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(View view, int i) {
        b bVar = this.f402c;
        if (bVar == null) {
            return false;
        }
        Iterator it = bVar.k.iterator();
        while (it.hasNext()) {
            Iterator<e> it2 = ((j) it.next()).a(view.getId()).iterator();
            while (it2.hasNext()) {
                if (it2.next().f355a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(float f, float f2) {
        b bVar = this.f402c;
        if (bVar != null && bVar.l != null) {
            this.f402c.l.c(f, f2);
        }
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.content.Context r14, org.xmlpull.v1.XmlPullParser r15) {
        /*
            r13 = this;
            androidx.constraintlayout.widget.c r0 = new androidx.constraintlayout.widget.c
            r0.<init>()
            r1 = 0
            r0.a(r1)
            int r2 = r15.getAttributeCount()
            r3 = -1
            r4 = 0
            r5 = -1
            r6 = -1
        L_0x0011:
            r7 = 1
            if (r4 >= r2) goto L_0x0077
            java.lang.String r8 = r15.getAttributeName(r4)
            java.lang.String r9 = r15.getAttributeValue(r4)
            boolean r10 = r13.k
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
            r11 = 3355(0xd1b, float:4.701E-42)
            if (r10 == r11) goto L_0x0044
            goto L_0x0058
        L_0x0044:
            java.lang.String r10 = "id"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L_0x0058
            r8 = 0
            goto L_0x0059
        L_0x004e:
            java.lang.String r10 = "deriveConstraintsFrom"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L_0x0058
            r8 = 1
            goto L_0x0059
        L_0x0058:
            r8 = -1
        L_0x0059:
            if (r8 == 0) goto L_0x0063
            if (r8 == r7) goto L_0x005e
            goto L_0x0074
        L_0x005e:
            int r6 = r13.b(r14, r9)
            goto L_0x0074
        L_0x0063:
            int r5 = r13.b(r14, r9)
            java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r13.i
            java.lang.String r8 = b(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r7.put(r8, r9)
        L_0x0074:
            int r4 = r4 + 1
            goto L_0x0011
        L_0x0077:
            if (r5 == r3) goto L_0x0091
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r13.f400a
            int r1 = r1.q1
            if (r1 == 0) goto L_0x0082
            r0.b(r7)
        L_0x0082:
            r0.a(r14, r15)
            if (r6 == r3) goto L_0x008c
            android.util.SparseIntArray r14 = r13.j
            r14.put(r5, r6)
        L_0x008c:
            android.util.SparseArray<androidx.constraintlayout.widget.c> r14 = r13.h
            r14.put(r5, r0)
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.s.a(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public c a(Context context, String str) {
        if (this.k) {
            PrintStream printStream = System.out;
            printStream.println("id " + str);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.h.size());
        }
        for (int i = 0; i < this.h.size(); i++) {
            int keyAt = this.h.keyAt(i);
            String resourceName = context.getResources().getResourceName(keyAt);
            if (this.k) {
                PrintStream printStream3 = System.out;
                printStream3.println("Id for <" + i + "> is <" + resourceName + "> looking for <" + str + ">");
            }
            if (str.equals(resourceName)) {
                return this.h.get(keyAt);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a(int i) {
        return a(i, -1, -1);
    }

    c a(int i, int i2, int i3) {
        int a2;
        if (this.k) {
            PrintStream printStream = System.out;
            printStream.println("id " + i);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.h.size());
        }
        e eVar = this.f401b;
        if (!(eVar == null || (a2 = eVar.a(i, i2, i3)) == -1)) {
            i = a2;
        }
        if (this.h.get(i) != null) {
            return this.h.get(i);
        }
        Log.e(u, "Warning could not find ConstraintSet id/" + c.a(this.f400a.getContext(), i) + " In MotionScene");
        SparseArray<c> sparseArray = this.h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public void a(int i, c cVar) {
        this.h.put(i, cVar);
    }

    public void a(p pVar) {
        b bVar = this.f402c;
        if (bVar == null) {
            b bVar2 = this.f;
            if (bVar2 != null) {
                Iterator it = bVar2.k.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).a(pVar);
                }
                return;
            }
            return;
        }
        Iterator it2 = bVar.k.iterator();
        while (it2.hasNext()) {
            ((j) it2.next()).a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e a(Context context, int i, int i2, int i3) {
        b bVar = this.f402c;
        if (bVar == null) {
            return null;
        }
        Iterator it = bVar.k.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            for (Integer num : jVar.a()) {
                if (i2 == num.intValue()) {
                    Iterator<e> it2 = jVar.a(num.intValue()).iterator();
                    while (it2.hasNext()) {
                        e next = it2.next();
                        if (next.f355a == i3 && next.f358d == i) {
                            return next;
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }

    public void a(View view, int i, String str, Object obj) {
        b bVar = this.f402c;
        if (bVar != null) {
            Iterator it = bVar.k.iterator();
            while (it.hasNext()) {
                Iterator<e> it2 = ((j) it.next()).a(view.getId()).iterator();
                while (it2.hasNext()) {
                    if (it2.next().f355a == i) {
                        int i2 = ((obj != null ? ((Float) obj).floatValue() : 0.0f) > 0.0f ? 1 : ((obj != null ? ((Float) obj).floatValue() : 0.0f) == 0.0f ? 0 : -1));
                        str.equalsIgnoreCase("app:PerpendicularPath_percent");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.f fVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.q == null) {
            this.q = this.f400a.d();
        }
        this.q.a(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z2 = false;
            if (action == 0) {
                this.s = motionEvent.getRawX();
                this.t = motionEvent.getRawY();
                this.n = motionEvent;
                this.o = false;
                if (this.f402c.l != null) {
                    RectF a2 = this.f402c.l.a(this.f400a, rectF);
                    if (a2 == null || a2.contains(this.n.getX(), this.n.getY())) {
                        RectF b2 = this.f402c.l.b(this.f400a, rectF);
                        if (b2 == null || b2.contains(this.n.getX(), this.n.getY())) {
                            this.p = false;
                        } else {
                            this.p = true;
                        }
                        this.f402c.l.e(this.s, this.t);
                        return;
                    }
                    this.n = null;
                    this.o = true;
                    return;
                }
                return;
            } else if (action == 2 && !this.o) {
                float rawY = motionEvent.getRawY() - this.t;
                float rawX = motionEvent.getRawX() - this.s;
                if ((rawX != 0.0d || rawY != 0.0d) && (motionEvent2 = this.n) != null) {
                    b a3 = a(i, rawX, rawY, motionEvent2);
                    if (a3 != null) {
                        motionLayout.setTransition(a3);
                        RectF b3 = this.f402c.l.b(this.f400a, rectF);
                        if (b3 != null && !b3.contains(this.n.getX(), this.n.getY())) {
                            z2 = true;
                        }
                        this.p = z2;
                        this.f402c.l.g(this.s, this.t);
                    }
                } else {
                    return;
                }
            }
        }
        if (!this.o) {
            b bVar = this.f402c;
            if (!(bVar == null || bVar.l == null || this.p)) {
                this.f402c.l.a(motionEvent, this.q, i, this);
            }
            this.s = motionEvent.getRawX();
            this.t = motionEvent.getRawY();
            if (motionEvent.getAction() == 1 && (fVar = this.q) != null) {
                fVar.recycle();
                this.q = null;
                int i2 = motionLayout.Y0;
                if (i2 != -1) {
                    b(motionLayout, i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float a(float f, float f2) {
        b bVar = this.f402c;
        if (bVar == null || bVar.l == null) {
            return 0.0f;
        }
        return this.f402c.l.b(f, f2);
    }

    public int a() {
        b bVar = this.f402c;
        if (bVar != null) {
            return bVar.p;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(MotionLayout motionLayout) {
        for (int i = 0; i < this.h.size(); i++) {
            int keyAt = this.h.keyAt(i);
            if (h(keyAt)) {
                Log.e(u, "Cannot be derived from yourself");
                return;
            } else {
                i(keyAt);
            }
        }
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            this.h.valueAt(i2).e(motionLayout);
        }
    }

    public int a(String str) {
        return this.i.get(str).intValue();
    }

    public void a(boolean z2) {
        this.f403d = z2;
    }
}
