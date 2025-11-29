package android.support.design.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.design.C0101a;
import android.support.design.widget.CoordinatorLayout;
import android.support.p025v4.p028b.C0300a;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.p416ut.device.AidConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0176b<V> {

    /* renamed from: a */
    int f1099a;

    /* renamed from: b */
    int f1100b;

    /* renamed from: c */
    int f1101c;

    /* renamed from: d */
    boolean f1102d;

    /* renamed from: f */
    ViewDragHelper f1104f;

    /* renamed from: g */
    int f1105g;

    /* renamed from: h */
    WeakReference<V> f1106h;

    /* renamed from: i */
    WeakReference<View> f1107i;

    /* renamed from: j */
    int f1108j;

    /* renamed from: k */
    boolean f1109k;

    /* renamed from: m */
    private float f1111m;

    /* renamed from: n */
    private int f1112n;

    /* renamed from: o */
    private boolean f1113o;

    /* renamed from: p */
    private int f1114p;

    /* renamed from: q */
    private int f1115q;

    /* renamed from: r */
    private boolean f1116r;

    /* renamed from: s */
    private boolean f1117s;

    /* renamed from: t */
    private int f1118t;

    /* renamed from: u */
    private boolean f1119u;

    /* renamed from: v */
    private AbstractC0165a f1120v;

    /* renamed from: w */
    private VelocityTracker f1121w;

    /* renamed from: x */
    private int f1122x;

    /* renamed from: y */
    private Map<View, Integer> f1123y;

    /* renamed from: l */
    private boolean f1110l = true;

    /* renamed from: e */
    int f1103e = 4;

    /* renamed from: z */
    private final ViewDragHelper.AbstractC0510a f1124z = new ViewDragHelper.AbstractC0510a() { // from class: android.support.design.widget.BottomSheetBehavior.2
        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public boolean mo23401a(View view, int i) {
            View view2;
            if (BottomSheetBehavior.this.f1103e != 1 && !BottomSheetBehavior.this.f1109k) {
                return (BottomSheetBehavior.this.f1103e != 3 || BottomSheetBehavior.this.f1108j != i || (view2 = BottomSheetBehavior.this.f1107i.get()) == null || !view2.canScrollVertically(-1)) && BottomSheetBehavior.this.f1106h != null && BottomSheetBehavior.this.f1106h.get() == view;
            }
            return false;
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23399a(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.m25339d(i2);
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23405a(int i) {
            if (i == 1) {
                BottomSheetBehavior.this.m25342c(1);
            }
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23402a(View view, float f, float f2) {
            int i;
            int i2 = 4;
            if (f2 < 0.0f) {
                if (BottomSheetBehavior.this.f1110l) {
                    i = BottomSheetBehavior.this.f1099a;
                    i2 = 3;
                } else if (view.getTop() > BottomSheetBehavior.this.f1100b) {
                    i = BottomSheetBehavior.this.f1100b;
                    i2 = 6;
                } else {
                    i = 0;
                    i2 = 3;
                }
            } else if (BottomSheetBehavior.this.f1102d && BottomSheetBehavior.this.m25350a(view, f2) && (view.getTop() > BottomSheetBehavior.this.f1101c || Math.abs(f) < Math.abs(f2))) {
                i = BottomSheetBehavior.this.f1105g;
                i2 = 5;
            } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                int top = view.getTop();
                if (BottomSheetBehavior.this.f1110l) {
                    if (Math.abs(top - BottomSheetBehavior.this.f1099a) < Math.abs(top - BottomSheetBehavior.this.f1101c)) {
                        i = BottomSheetBehavior.this.f1099a;
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.f1101c;
                    }
                } else if (top < BottomSheetBehavior.this.f1100b) {
                    if (top < Math.abs(top - BottomSheetBehavior.this.f1101c)) {
                        i = 0;
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.f1100b;
                        i2 = 6;
                    }
                } else if (Math.abs(top - BottomSheetBehavior.this.f1100b) < Math.abs(top - BottomSheetBehavior.this.f1101c)) {
                    i = BottomSheetBehavior.this.f1100b;
                    i2 = 6;
                } else {
                    i = BottomSheetBehavior.this.f1101c;
                }
            } else {
                i = BottomSheetBehavior.this.f1101c;
            }
            if (BottomSheetBehavior.this.f1104f.m23438a(view.getLeft(), i)) {
                BottomSheetBehavior.this.m25342c(2);
                ViewCompat.m23686a(view, new RunnableC0168c(view, i2));
                return;
            }
            BottomSheetBehavior.this.m25342c(i2);
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public int mo23400a(View view, int i, int i2) {
            return C0300a.m24485a(i, BottomSheetBehavior.this.m25336f(), BottomSheetBehavior.this.f1102d ? BottomSheetBehavior.this.f1105g : BottomSheetBehavior.this.f1101c);
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public int mo23394b(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public int mo23403a(View view) {
            if (BottomSheetBehavior.this.f1102d) {
                return BottomSheetBehavior.this.f1105g;
            }
            return BottomSheetBehavior.this.f1101c;
        }
    };

    /* renamed from: android.support.design.widget.BottomSheetBehavior$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0165a {
        /* renamed from: a */
        public abstract void mo25099a(View view, float f);

        /* renamed from: a */
        public abstract void mo25098a(View view, int i);
    }

    public BottomSheetBehavior() {
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.BottomSheetBehavior_Layout);
        TypedValue peekValue = obtainStyledAttributes.peekValue(C0101a.C0110i.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (peekValue == null || peekValue.data != -1) {
            m25354a(obtainStyledAttributes.getDimensionPixelSize(C0101a.C0110i.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        } else {
            m25354a(peekValue.data);
        }
        m25343b(obtainStyledAttributes.getBoolean(C0101a.C0110i.BottomSheetBehavior_Layout_behavior_hideable, false));
        m25348a(obtainStyledAttributes.getBoolean(C0101a.C0110i.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        m25341c(obtainStyledAttributes.getBoolean(C0101a.C0110i.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        obtainStyledAttributes.recycle();
        this.f1111m = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: b */
    public Parcelable mo25261b(CoordinatorLayout coordinatorLayout, V v) {
        return new C0166b(super.mo25261b(coordinatorLayout, v), this.f1103e);
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public void mo25272a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        C0166b bVar = (C0166b) parcelable;
        super.mo25272a(coordinatorLayout, (CoordinatorLayout) v, bVar.m23825a());
        if (bVar.f1129a == 1 || bVar.f1129a == 2) {
            this.f1103e = 4;
        } else {
            this.f1103e = bVar.f1129a;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo24943a(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (ViewCompat.m23658p(coordinatorLayout) && !ViewCompat.m23658p(v)) {
            v.setFitsSystemWindows(true);
        }
        int top = v.getTop();
        coordinatorLayout.m25307a(v, i);
        this.f1105g = coordinatorLayout.getHeight();
        if (this.f1113o) {
            if (this.f1114p == 0) {
                this.f1114p = coordinatorLayout.getResources().getDimensionPixelSize(C0101a.C0104c.design_bottom_sheet_peek_height_min);
            }
            this.f1115q = Math.max(this.f1114p, this.f1105g - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            this.f1115q = this.f1112n;
        }
        this.f1099a = Math.max(0, this.f1105g - v.getHeight());
        this.f1100b = this.f1105g / 2;
        m25347b();
        int i2 = this.f1103e;
        if (i2 == 3) {
            ViewCompat.m23672e(v, m25336f());
        } else if (i2 == 6) {
            ViewCompat.m23672e(v, this.f1100b);
        } else if (!this.f1102d || i2 != 5) {
            int i3 = this.f1103e;
            if (i3 == 4) {
                ViewCompat.m23672e(v, this.f1101c);
            } else if (i3 == 1 || i3 == 2) {
                ViewCompat.m23672e(v, top - v.getTop());
            }
        } else {
            ViewCompat.m23672e(v, this.f1105g);
        }
        if (this.f1104f == null) {
            this.f1104f = ViewDragHelper.m23429a(coordinatorLayout, this.f1124z);
        }
        this.f1106h = new WeakReference<>(v);
        this.f1107i = new WeakReference<>(m25351a(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo24997b(android.support.design.widget.CoordinatorLayout r9, V r10, android.view.MotionEvent r11) {
        /*
            r8 = this;
            boolean r0 = r10.isShown()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x000b
            r8.f1117s = r2
            return r1
        L_0x000b:
            int r0 = r11.getActionMasked()
            if (r0 != 0) goto L_0x0014
            r8.m25340d()
        L_0x0014:
            android.view.VelocityTracker r3 = r8.f1121w
            if (r3 != 0) goto L_0x001e
            android.view.VelocityTracker r3 = android.view.VelocityTracker.obtain()
            r8.f1121w = r3
        L_0x001e:
            android.view.VelocityTracker r3 = r8.f1121w
            r3.addMovement(r11)
            r3 = 3
            r4 = 0
            r5 = -1
            if (r0 == r3) goto L_0x006c
            switch(r0) {
                case 0: goto L_0x002c;
                case 1: goto L_0x006c;
                default: goto L_0x002b;
            }
        L_0x002b:
            goto L_0x0077
        L_0x002c:
            float r3 = r11.getX()
            int r3 = (int) r3
            float r6 = r11.getY()
            int r6 = (int) r6
            r8.f1122x = r6
            java.lang.ref.WeakReference<android.view.View> r6 = r8.f1107i
            if (r6 == 0) goto L_0x0043
            java.lang.Object r6 = r6.get()
            android.view.View r6 = (android.view.View) r6
            goto L_0x0044
        L_0x0043:
            r6 = r4
        L_0x0044:
            if (r6 == 0) goto L_0x005a
            int r7 = r8.f1122x
            boolean r6 = r9.m25306a(r6, r3, r7)
            if (r6 == 0) goto L_0x005a
            int r6 = r11.getActionIndex()
            int r6 = r11.getPointerId(r6)
            r8.f1108j = r6
            r8.f1109k = r2
        L_0x005a:
            int r6 = r8.f1108j
            if (r6 != r5) goto L_0x0068
            int r5 = r8.f1122x
            boolean r10 = r9.m25306a(r10, r3, r5)
            if (r10 != 0) goto L_0x0068
            r10 = 1
            goto L_0x0069
        L_0x0068:
            r10 = 0
        L_0x0069:
            r8.f1117s = r10
            goto L_0x0077
        L_0x006c:
            r8.f1109k = r1
            r8.f1108j = r5
            boolean r10 = r8.f1117s
            if (r10 == 0) goto L_0x0077
            r8.f1117s = r1
            return r1
        L_0x0077:
            boolean r10 = r8.f1117s
            if (r10 != 0) goto L_0x0086
            android.support.v4.widget.r r10 = r8.f1104f
            if (r10 == 0) goto L_0x0086
            boolean r10 = r10.m23435a(r11)
            if (r10 == 0) goto L_0x0086
            return r2
        L_0x0086:
            java.lang.ref.WeakReference<android.view.View> r10 = r8.f1107i
            if (r10 == 0) goto L_0x0091
            java.lang.Object r10 = r10.get()
            r4 = r10
            android.view.View r4 = (android.view.View) r4
        L_0x0091:
            r10 = 2
            if (r0 != r10) goto L_0x00ca
            if (r4 == 0) goto L_0x00ca
            boolean r10 = r8.f1117s
            if (r10 != 0) goto L_0x00ca
            int r10 = r8.f1103e
            if (r10 == r2) goto L_0x00ca
            float r10 = r11.getX()
            int r10 = (int) r10
            float r0 = r11.getY()
            int r0 = (int) r0
            boolean r9 = r9.m25306a(r4, r10, r0)
            if (r9 != 0) goto L_0x00ca
            android.support.v4.widget.r r9 = r8.f1104f
            if (r9 == 0) goto L_0x00ca
            int r9 = r8.f1122x
            float r9 = (float) r9
            float r10 = r11.getY()
            float r9 = r9 - r10
            float r9 = java.lang.Math.abs(r9)
            android.support.v4.widget.r r10 = r8.f1104f
            int r10 = r10.m23414d()
            float r10 = (float) r10
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L_0x00ca
            r1 = 1
        L_0x00ca:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.BottomSheetBehavior.mo24997b(android.support.design.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo25001a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1103e == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper rVar = this.f1104f;
        if (rVar != null) {
            rVar.m23421b(motionEvent);
        }
        if (actionMasked == 0) {
            m25340d();
        }
        if (this.f1121w == null) {
            this.f1121w = VelocityTracker.obtain();
        }
        this.f1121w.addMovement(motionEvent);
        if (actionMasked == 2 && !this.f1117s && Math.abs(this.f1122x - motionEvent.getY()) > this.f1104f.m23414d()) {
            this.f1104f.m23433a(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f1117s;
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo25262a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.f1118t = 0;
        this.f1119u = false;
        return (i & 2) != 0;
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public void mo25264a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 != 1 && view == this.f1107i.get()) {
            int top = v.getTop();
            int i4 = top - i2;
            if (i2 > 0) {
                if (i4 < m25336f()) {
                    iArr[1] = top - m25336f();
                    ViewCompat.m23672e(v, -iArr[1]);
                    m25342c(3);
                } else {
                    iArr[1] = i2;
                    ViewCompat.m23672e(v, -i2);
                    m25342c(1);
                }
            } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                int i5 = this.f1101c;
                if (i4 <= i5 || this.f1102d) {
                    iArr[1] = i2;
                    ViewCompat.m23672e(v, -i2);
                    m25342c(1);
                } else {
                    iArr[1] = top - i5;
                    ViewCompat.m23672e(v, -iArr[1]);
                    m25342c(4);
                }
            }
            m25339d(v.getTop());
            this.f1118t = i2;
            this.f1119u = true;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public void mo25268a(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == m25336f()) {
            m25342c(3);
        } else if (view == this.f1107i.get() && this.f1119u) {
            if (this.f1118t > 0) {
                i2 = m25336f();
            } else if (this.f1102d && m25350a(v, m25337e())) {
                i2 = this.f1105g;
                i3 = 5;
            } else if (this.f1118t == 0) {
                int top = v.getTop();
                if (!this.f1110l) {
                    int i4 = this.f1100b;
                    if (top < i4) {
                        if (top < Math.abs(top - this.f1101c)) {
                            i2 = 0;
                        } else {
                            i2 = this.f1100b;
                            i3 = 6;
                        }
                    } else if (Math.abs(top - i4) < Math.abs(top - this.f1101c)) {
                        i2 = this.f1100b;
                        i3 = 6;
                    } else {
                        i2 = this.f1101c;
                        i3 = 4;
                    }
                } else if (Math.abs(top - this.f1099a) < Math.abs(top - this.f1101c)) {
                    i2 = this.f1099a;
                } else {
                    i2 = this.f1101c;
                    i3 = 4;
                }
            } else {
                i2 = this.f1101c;
                i3 = 4;
            }
            if (this.f1104f.m23432a((View) v, v.getLeft(), i2)) {
                m25342c(2);
                ViewCompat.m23686a(v, new RunnableC0168c(v, i3));
            } else {
                m25342c(i3);
            }
            this.f1119u = false;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo25270a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        return view == this.f1107i.get() && (this.f1103e != 3 || super.mo25270a(coordinatorLayout, (CoordinatorLayout) v, view, f, f2));
    }

    /* renamed from: a */
    public void m25348a(boolean z) {
        if (this.f1110l != z) {
            this.f1110l = z;
            if (this.f1106h != null) {
                m25347b();
            }
            m25342c((!this.f1110l || this.f1103e != 6) ? this.f1103e : 3);
        }
    }

    /* renamed from: a */
    public final void m25354a(int i) {
        WeakReference<V> weakReference;
        V v;
        boolean z = true;
        if (i == -1) {
            if (!this.f1113o) {
                this.f1113o = true;
            }
            z = false;
        } else {
            if (this.f1113o || this.f1112n != i) {
                this.f1113o = false;
                this.f1112n = Math.max(0, i);
                this.f1101c = this.f1105g - i;
            }
            z = false;
        }
        if (z && this.f1103e == 4 && (weakReference = this.f1106h) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    /* renamed from: b */
    public void m25343b(boolean z) {
        this.f1102d = z;
    }

    /* renamed from: c */
    public void m25341c(boolean z) {
        this.f1116r = z;
    }

    /* renamed from: a */
    public void m25353a(AbstractC0165a aVar) {
        this.f1120v = aVar;
    }

    /* renamed from: b */
    public final void m25346b(final int i) {
        if (i != this.f1103e) {
            WeakReference<V> weakReference = this.f1106h;
            if (weakReference != null) {
                final V v = weakReference.get();
                if (v != null) {
                    ViewParent parent = v.getParent();
                    if (parent == null || !parent.isLayoutRequested() || !ViewCompat.m23648z(v)) {
                        m25349a((View) v, i);
                    } else {
                        v.post(new Runnable() { // from class: android.support.design.widget.BottomSheetBehavior.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BottomSheetBehavior.this.m25349a(v, i);
                            }
                        });
                    }
                }
            } else if (i == 4 || i == 3 || i == 6 || (this.f1102d && i == 5)) {
                this.f1103e = i;
            }
        }
    }

    /* renamed from: a */
    public final int m25355a() {
        return this.f1103e;
    }

    /* renamed from: c */
    void m25342c(int i) {
        AbstractC0165a aVar;
        if (this.f1103e != i) {
            this.f1103e = i;
            if (i == 6 || i == 3) {
                m25338d(true);
            } else if (i == 5 || i == 4) {
                m25338d(false);
            }
            V v = this.f1106h.get();
            if (v != null && (aVar = this.f1120v) != null) {
                aVar.mo25098a((View) v, i);
            }
        }
    }

    /* renamed from: b */
    private void m25347b() {
        if (this.f1110l) {
            this.f1101c = Math.max(this.f1105g - this.f1115q, this.f1099a);
        } else {
            this.f1101c = this.f1105g - this.f1115q;
        }
    }

    /* renamed from: d */
    private void m25340d() {
        this.f1108j = -1;
        VelocityTracker velocityTracker = this.f1121w;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1121w = null;
        }
    }

    /* renamed from: a */
    boolean m25350a(View view, float f) {
        if (this.f1116r) {
            return true;
        }
        return view.getTop() >= this.f1101c && Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.f1101c)) / ((float) this.f1112n) > 0.5f;
    }

    /* renamed from: a */
    View m25351a(View view) {
        if (ViewCompat.m23653u(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View a = m25351a(viewGroup.getChildAt(i));
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: e */
    private float m25337e() {
        VelocityTracker velocityTracker = this.f1121w;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(AidConstants.EVENT_REQUEST_STARTED, this.f1111m);
        return this.f1121w.getYVelocity(this.f1108j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public int m25336f() {
        if (this.f1110l) {
            return this.f1099a;
        }
        return 0;
    }

    /* renamed from: a */
    void m25349a(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.f1101c;
        } else if (i == 6) {
            int i4 = this.f1100b;
            if (!this.f1110l || i4 > (i3 = this.f1099a)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = m25336f();
        } else if (!this.f1102d || i != 5) {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        } else {
            i2 = this.f1105g;
        }
        if (this.f1104f.m23432a(view, view.getLeft(), i2)) {
            m25342c(2);
            ViewCompat.m23686a(view, new RunnableC0168c(view, i));
            return;
        }
        m25342c(i);
    }

    /* renamed from: d */
    void m25339d(int i) {
        AbstractC0165a aVar;
        V v = this.f1106h.get();
        if (v != null && (aVar = this.f1120v) != null) {
            int i2 = this.f1101c;
            if (i > i2) {
                aVar.mo25099a(v, (i2 - i) / (this.f1105g - i2));
            } else {
                aVar.mo25099a(v, (i2 - i) / (i2 - m25336f()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.BottomSheetBehavior$c */
    /* loaded from: classes.dex */
    public class RunnableC0168c implements Runnable {

        /* renamed from: b */
        private final View f1131b;

        /* renamed from: c */
        private final int f1132c;

        RunnableC0168c(View view, int i) {
            this.f1131b = view;
            this.f1132c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BottomSheetBehavior.this.f1104f == null || !BottomSheetBehavior.this.f1104f.m23428a(true)) {
                BottomSheetBehavior.this.m25342c(this.f1132c);
            } else {
                ViewCompat.m23686a(this.f1131b, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: android.support.design.widget.BottomSheetBehavior$b */
    /* loaded from: classes.dex */
    public static class C0166b extends AbsSavedState {
        public static final Parcelable.Creator<C0166b> CREATOR = new Parcelable.ClassLoaderCreator<C0166b>() { // from class: android.support.design.widget.BottomSheetBehavior.b.1
            /* renamed from: a */
            public C0166b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0166b(parcel, classLoader);
            }

            /* renamed from: a */
            public C0166b createFromParcel(Parcel parcel) {
                return new C0166b(parcel, (ClassLoader) null);
            }

            /* renamed from: a */
            public C0166b[] newArray(int i) {
                return new C0166b[i];
            }
        };

        /* renamed from: a */
        final int f1129a;

        public C0166b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1129a = parcel.readInt();
        }

        public C0166b(Parcelable parcelable, int i) {
            super(parcelable);
            this.f1129a = i;
        }

        @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f1129a);
        }
    }

    /* renamed from: b */
    public static <V extends View> BottomSheetBehavior<V> m25344b(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0179e) {
            CoordinatorLayout.AbstractC0176b b = ((CoordinatorLayout.C0179e) layoutParams).m25241b();
            if (b instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) b;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* renamed from: d */
    private void m25338d(boolean z) {
        WeakReference<V> weakReference = this.f1106h;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (Build.VERSION.SDK_INT >= 16 && z) {
                    if (this.f1123y == null) {
                        this.f1123y = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.f1106h.get()) {
                        if (!z) {
                            Map<View, Integer> map = this.f1123y;
                            if (map != null && map.containsKey(childAt)) {
                                ViewCompat.m23676c(childAt, this.f1123y.get(childAt).intValue());
                            }
                        } else {
                            if (Build.VERSION.SDK_INT >= 16) {
                                this.f1123y.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                            ViewCompat.m23676c(childAt, 4);
                        }
                    }
                }
                if (!z) {
                    this.f1123y = null;
                }
            }
        }
    }
}
