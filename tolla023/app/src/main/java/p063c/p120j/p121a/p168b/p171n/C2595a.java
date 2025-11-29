package p063c.p120j.p121a.p168b.p171n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.internal.C4950k;
import com.google.android.material.internal.C4956n;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2580i;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p179v.C2612d;
import p063c.p120j.p121a.p168b.p182y.C2630h;

/* renamed from: c.j.a.b.n.a */
/* loaded from: classes.dex */
public class C2595a extends Drawable implements C4950k.AbstractC4952b {

    /* renamed from: a */
    private static final int f11781a = C2582k.f11198r;

    /* renamed from: b */
    private static final int f11782b = C2573b.f10925c;

    /* renamed from: c */
    private final WeakReference<Context> f11783c;

    /* renamed from: e */
    private final C4950k f11785e;

    /* renamed from: g */
    private final float f11787g;

    /* renamed from: h */
    private final float f11788h;

    /* renamed from: i */
    private final float f11789i;

    /* renamed from: j */
    private final C2597b f11790j;

    /* renamed from: k */
    private float f11791k;

    /* renamed from: l */
    private float f11792l;

    /* renamed from: m */
    private int f11793m;

    /* renamed from: n */
    private float f11794n;

    /* renamed from: o */
    private float f11795o;

    /* renamed from: p */
    private float f11796p;

    /* renamed from: q */
    private WeakReference<View> f11797q;

    /* renamed from: r */
    private WeakReference<FrameLayout> f11798r;

    /* renamed from: f */
    private final Rect f11786f = new Rect();

    /* renamed from: d */
    private final C2630h f11784d = new C2630h();

    /* renamed from: c.j.a.b.n.a$a */
    /* loaded from: classes.dex */
    public class RunnableC2596a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f11799a;

        /* renamed from: b */
        final /* synthetic */ FrameLayout f11800b;

        RunnableC2596a(View view, FrameLayout frameLayout) {
            C2595a.this = r1;
            this.f11799a = view;
            this.f11800b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2595a.this.m17743C(this.f11799a, this.f11800b);
        }
    }

    /* renamed from: c.j.a.b.n.a$b */
    /* loaded from: classes.dex */
    public static final class C2597b implements Parcelable {
        public static final Parcelable.Creator<C2597b> CREATOR = new C2598a();

        /* renamed from: a */
        private int f11802a;

        /* renamed from: b */
        private int f11803b;

        /* renamed from: c */
        private int f11804c;

        /* renamed from: d */
        private int f11805d;

        /* renamed from: e */
        private int f11806e;

        /* renamed from: f */
        private CharSequence f11807f;

        /* renamed from: g */
        private int f11808g;

        /* renamed from: h */
        private int f11809h;

        /* renamed from: i */
        private int f11810i;

        /* renamed from: j */
        private boolean f11811j;

        /* renamed from: k */
        private int f11812k;

        /* renamed from: l */
        private int f11813l;

        /* renamed from: c.j.a.b.n.a$b$a */
        /* loaded from: classes.dex */
        static class C2598a implements Parcelable.Creator<C2597b> {
            C2598a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2597b createFromParcel(Parcel parcel) {
                return new C2597b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2597b[] newArray(int i) {
                return new C2597b[i];
            }
        }

        public C2597b(Context context) {
            this.f11804c = 255;
            this.f11805d = -1;
            this.f11803b = new C2612d(context, C2582k.f11185e).f11829a.getDefaultColor();
            this.f11807f = context.getString(C2581j.f11161s);
            this.f11808g = C2580i.f11138a;
            this.f11809h = C2581j.f11163u;
            this.f11811j = true;
        }

        protected C2597b(Parcel parcel) {
            this.f11804c = 255;
            this.f11805d = -1;
            this.f11802a = parcel.readInt();
            this.f11803b = parcel.readInt();
            this.f11804c = parcel.readInt();
            this.f11805d = parcel.readInt();
            this.f11806e = parcel.readInt();
            this.f11807f = parcel.readString();
            this.f11808g = parcel.readInt();
            this.f11810i = parcel.readInt();
            this.f11812k = parcel.readInt();
            this.f11813l = parcel.readInt();
            this.f11811j = parcel.readInt() != 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f11802a);
            parcel.writeInt(this.f11803b);
            parcel.writeInt(this.f11804c);
            parcel.writeInt(this.f11805d);
            parcel.writeInt(this.f11806e);
            parcel.writeString(this.f11807f.toString());
            parcel.writeInt(this.f11808g);
            parcel.writeInt(this.f11810i);
            parcel.writeInt(this.f11812k);
            parcel.writeInt(this.f11813l);
            parcel.writeInt(this.f11811j ? 1 : 0);
        }
    }

    private C2595a(Context context) {
        this.f11783c = new WeakReference<>(context);
        C4956n.m10219c(context);
        Resources resources = context.getResources();
        this.f11787g = resources.getDimensionPixelSize(C2575d.f10973I);
        this.f11789i = resources.getDimensionPixelSize(C2575d.f10972H);
        this.f11788h = resources.getDimensionPixelSize(C2575d.f10975K);
        C4950k c4950k = new C4950k(this);
        this.f11785e = c4950k;
        c4950k.m10234e().setTextAlign(Paint.Align.CENTER);
        this.f11790j = new C2597b(context);
        m17718x(C2582k.f11185e);
    }

    /* renamed from: A */
    private void m17745A(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != C2577f.f11051H) {
            WeakReference<FrameLayout> weakReference = this.f11798r;
            if (weakReference != null && weakReference.get() == viewGroup) {
                return;
            }
            m17744B(view);
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            frameLayout.setId(C2577f.f11051H);
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            frameLayout.setLayoutParams(view.getLayoutParams());
            frameLayout.setMinimumWidth(view.getWidth());
            frameLayout.setMinimumHeight(view.getHeight());
            int indexOfChild = viewGroup.indexOfChild(view);
            viewGroup.removeViewAt(indexOfChild);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(view);
            viewGroup.addView(frameLayout, indexOfChild);
            this.f11798r = new WeakReference<>(frameLayout);
            frameLayout.post(new RunnableC2596a(view, frameLayout));
        }
    }

    /* renamed from: B */
    private static void m17744B(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* renamed from: D */
    private void m17742D() {
        Context context = this.f11783c.get();
        WeakReference<View> weakReference = this.f11797q;
        FrameLayout frameLayout = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f11786f);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f11798r;
        if (weakReference2 != null) {
            frameLayout = weakReference2.get();
        }
        if (frameLayout != null || C2599b.f11814a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        m17740b(context, rect2, view);
        C2599b.m17687f(this.f11786f, this.f11791k, this.f11792l, this.f11795o, this.f11796p);
        this.f11784d.m17595X(this.f11794n);
        if (rect.equals(this.f11786f)) {
            return;
        }
        this.f11784d.setBounds(this.f11786f);
    }

    /* renamed from: E */
    private void m17741E() {
        this.f11793m = ((int) Math.pow(10.0d, m17732j() - 1.0d)) - 1;
    }

    /* renamed from: b */
    private void m17740b(Context context, Rect rect, View view) {
        float m10233f;
        int i = this.f11790j.f11810i;
        this.f11792l = (i == 8388691 || i == 8388693) ? rect.bottom - this.f11790j.f11813l : rect.top + this.f11790j.f11813l;
        if (m17731k() <= 9) {
            m10233f = !m17729m() ? this.f11787g : this.f11788h;
            this.f11794n = m10233f;
            this.f11796p = m10233f;
        } else {
            float f = this.f11788h;
            this.f11794n = f;
            this.f11796p = f;
            m10233f = (this.f11785e.m10233f(m17735g()) / 2.0f) + this.f11789i;
        }
        this.f11795o = m10233f;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(m17729m() ? C2575d.f10974J : C2575d.f10971G);
        int i2 = this.f11790j.f11810i;
        this.f11791k = (i2 == 8388659 || i2 == 8388691 ? C1158w.m22644B(view) != 0 : C1158w.m22644B(view) == 0) ? ((rect.right + this.f11795o) - dimensionPixelSize) - this.f11790j.f11812k : (rect.left - this.f11795o) + dimensionPixelSize + this.f11790j.f11812k;
    }

    /* renamed from: c */
    public static C2595a m17739c(Context context) {
        return m17738d(context, null, f11782b, f11781a);
    }

    /* renamed from: d */
    private static C2595a m17738d(Context context, AttributeSet attributeSet, int i, int i2) {
        C2595a c2595a = new C2595a(context);
        c2595a.m17728n(context, attributeSet, i, i2);
        return c2595a;
    }

    /* renamed from: e */
    public static C2595a m17737e(Context context, C2597b c2597b) {
        C2595a c2595a = new C2595a(context);
        c2595a.m17726p(c2597b);
        return c2595a;
    }

    /* renamed from: f */
    private void m17736f(Canvas canvas) {
        Rect rect = new Rect();
        String m17735g = m17735g();
        this.f11785e.m10234e().getTextBounds(m17735g, 0, m17735g.length(), rect);
        canvas.drawText(m17735g, this.f11791k, this.f11792l + (rect.height() / 2), this.f11785e.m10234e());
    }

    /* renamed from: g */
    private String m17735g() {
        if (m17731k() <= this.f11793m) {
            return NumberFormat.getInstance().format(m17731k());
        }
        Context context = this.f11783c.get();
        return context == null ? "" : context.getString(C2581j.f11164v, Integer.valueOf(this.f11793m), "+");
    }

    /* renamed from: n */
    private void m17728n(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray m10214h = C4956n.m10214h(context, attributeSet, C2583l.f11229C, i, i2, new int[0]);
        m17721u(m10214h.getInt(C2583l.f11282H, 4));
        int i3 = C2583l.f11292I;
        if (m10214h.hasValue(i3)) {
            m17720v(m10214h.getInt(i3, 0));
        }
        m17725q(m17727o(context, m10214h, C2583l.f11240D));
        int i4 = C2583l.f11262F;
        if (m10214h.hasValue(i4)) {
            m17723s(m17727o(context, m10214h, i4));
        }
        m17724r(m10214h.getInt(C2583l.f11251E, 8388661));
        m17722t(m10214h.getDimensionPixelOffset(C2583l.f11272G, 0));
        m17717y(m10214h.getDimensionPixelOffset(C2583l.f11302J, 0));
        m10214h.recycle();
    }

    /* renamed from: o */
    private static int m17727o(Context context, TypedArray typedArray, int i) {
        return C2611c.m17653a(context, typedArray, i).getDefaultColor();
    }

    /* renamed from: p */
    private void m17726p(C2597b c2597b) {
        m17721u(c2597b.f11806e);
        if (c2597b.f11805d != -1) {
            m17720v(c2597b.f11805d);
        }
        m17725q(c2597b.f11802a);
        m17723s(c2597b.f11803b);
        m17724r(c2597b.f11810i);
        m17722t(c2597b.f11812k);
        m17717y(c2597b.f11813l);
        m17716z(c2597b.f11811j);
    }

    /* renamed from: w */
    private void m17719w(C2612d c2612d) {
        Context context;
        if (this.f11785e.m10235d() == c2612d || (context = this.f11783c.get()) == null) {
            return;
        }
        this.f11785e.m10231h(c2612d, context);
        m17742D();
    }

    /* renamed from: x */
    private void m17718x(int i) {
        Context context = this.f11783c.get();
        if (context == null) {
            return;
        }
        m17719w(new C2612d(context, i));
    }

    /* renamed from: C */
    public void m17743C(View view, FrameLayout frameLayout) {
        this.f11797q = new WeakReference<>(view);
        boolean z = C2599b.f11814a;
        if (!z || frameLayout != null) {
            this.f11798r = new WeakReference<>(frameLayout);
        } else {
            m17745A(view);
        }
        if (!z) {
            m17744B(view);
        }
        m17742D();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.C4950k.AbstractC4952b
    /* renamed from: a */
    public void mo10226a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f11784d.draw(canvas);
        if (!m17729m()) {
            return;
        }
        m17736f(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11790j.f11804c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f11786f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f11786f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public CharSequence m17734h() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!m17729m()) {
            return this.f11790j.f11807f;
        }
        if (this.f11790j.f11808g <= 0 || (context = this.f11783c.get()) == null) {
            return null;
        }
        return m17731k() <= this.f11793m ? context.getResources().getQuantityString(this.f11790j.f11808g, m17731k(), Integer.valueOf(m17731k())) : context.getString(this.f11790j.f11809h, Integer.valueOf(this.f11793m));
    }

    /* renamed from: i */
    public FrameLayout m17733i() {
        WeakReference<FrameLayout> weakReference = this.f11798r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    /* renamed from: j */
    public int m17732j() {
        return this.f11790j.f11806e;
    }

    /* renamed from: k */
    public int m17731k() {
        if (!m17729m()) {
            return 0;
        }
        return this.f11790j.f11805d;
    }

    /* renamed from: l */
    public C2597b m17730l() {
        return this.f11790j;
    }

    /* renamed from: m */
    public boolean m17729m() {
        return this.f11790j.f11805d != -1;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C4950k.AbstractC4952b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: q */
    public void m17725q(int i) {
        this.f11790j.f11802a = i;
        ColorStateList valueOf = ColorStateList.valueOf(i);
        if (this.f11784d.m17554x() != valueOf) {
            this.f11784d.m17592a0(valueOf);
            invalidateSelf();
        }
    }

    /* renamed from: r */
    public void m17724r(int i) {
        if (this.f11790j.f11810i != i) {
            this.f11790j.f11810i = i;
            WeakReference<View> weakReference = this.f11797q;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.f11797q.get();
            WeakReference<FrameLayout> weakReference2 = this.f11798r;
            m17743C(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    /* renamed from: s */
    public void m17723s(int i) {
        this.f11790j.f11803b = i;
        if (this.f11785e.m10234e().getColor() != i) {
            this.f11785e.m10234e().setColor(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11790j.f11804c = i;
        this.f11785e.m10234e().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* renamed from: t */
    public void m17722t(int i) {
        this.f11790j.f11812k = i;
        m17742D();
    }

    /* renamed from: u */
    public void m17721u(int i) {
        if (this.f11790j.f11806e != i) {
            this.f11790j.f11806e = i;
            m17741E();
            this.f11785e.m10230i(true);
            m17742D();
            invalidateSelf();
        }
    }

    /* renamed from: v */
    public void m17720v(int i) {
        int max = Math.max(0, i);
        if (this.f11790j.f11805d != max) {
            this.f11790j.f11805d = max;
            this.f11785e.m10230i(true);
            m17742D();
            invalidateSelf();
        }
    }

    /* renamed from: y */
    public void m17717y(int i) {
        this.f11790j.f11813l = i;
        m17742D();
    }

    /* renamed from: z */
    public void m17716z(boolean z) {
        setVisible(z, false);
        this.f11790j.f11811j = z;
        if (!C2599b.f11814a || m17733i() == null || z) {
            return;
        }
        ((ViewGroup) m17733i().getParent()).invalidate();
    }
}
