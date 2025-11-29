package p063c.p118i.p119a.p166b.p169n;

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
import com.google.android.material.internal.C4853k;
import com.google.android.material.internal.C4859n;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2538i;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p177v.C2570d;
import p063c.p118i.p119a.p166b.p180y.C2588h;

/* renamed from: c.i.a.b.n.a */
/* loaded from: classes.dex */
public class C2553a extends Drawable implements C4853k.AbstractC4855b {

    /* renamed from: a */
    private static final int f11747a = C2540k.f11164r;

    /* renamed from: b */
    private static final int f11748b = C2531b.f10891c;

    /* renamed from: c */
    private final WeakReference<Context> f11749c;

    /* renamed from: e */
    private final C4853k f11751e;

    /* renamed from: g */
    private final float f11753g;

    /* renamed from: h */
    private final float f11754h;

    /* renamed from: i */
    private final float f11755i;

    /* renamed from: j */
    private final C2555b f11756j;

    /* renamed from: k */
    private float f11757k;

    /* renamed from: l */
    private float f11758l;

    /* renamed from: m */
    private int f11759m;

    /* renamed from: n */
    private float f11760n;

    /* renamed from: o */
    private float f11761o;

    /* renamed from: p */
    private float f11762p;

    /* renamed from: q */
    private WeakReference<View> f11763q;

    /* renamed from: r */
    private WeakReference<FrameLayout> f11764r;

    /* renamed from: f */
    private final Rect f11752f = new Rect();

    /* renamed from: d */
    private final C2588h f11750d = new C2588h();

    /* renamed from: c.i.a.b.n.a$a */
    /* loaded from: classes.dex */
    public class RunnableC2554a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f11765a;

        /* renamed from: b */
        final /* synthetic */ FrameLayout f11766b;

        RunnableC2554a(View view, FrameLayout frameLayout) {
            C2553a.this = r1;
            this.f11765a = view;
            this.f11766b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2553a.this.mo9203C(this.f11765a, this.f11766b);
        }
    }

    /* renamed from: c.i.a.b.n.a$b */
    /* loaded from: classes.dex */
    public static final class C2555b implements Parcelable {
        public static final Parcelable.Creator<C2555b> CREATOR = new C2556a();

        /* renamed from: a */
        private int f11768a;

        /* renamed from: b */
        private int f11769b;

        /* renamed from: c */
        private int f11770c;

        /* renamed from: d */
        private int f11771d;

        /* renamed from: e */
        private int f11772e;

        /* renamed from: f */
        private CharSequence f11773f;

        /* renamed from: g */
        private int f11774g;

        /* renamed from: h */
        private int f11775h;

        /* renamed from: i */
        private int f11776i;

        /* renamed from: j */
        private boolean f11777j;

        /* renamed from: k */
        private int f11778k;

        /* renamed from: l */
        private int f11779l;

        /* renamed from: c.i.a.b.n.a$b$a */
        /* loaded from: classes.dex */
        static class C2556a implements Parcelable.Creator<C2555b> {
            C2556a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2555b createFromParcel(Parcel parcel) {
                return new C2555b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2555b[] newArray(int i) {
                return new C2555b[i];
            }
        }

        public C2555b(Context context) {
            this.f11770c = 255;
            this.f11771d = -1;
            this.f11769b = new C2570d(context, C2540k.f11151e).f11795a.getDefaultColor();
            this.f11773f = context.getString(C2539j.f11127s);
            this.f11774g = C2538i.f11104a;
            this.f11775h = C2539j.f11129u;
            this.f11777j = true;
        }

        protected C2555b(Parcel parcel) {
            this.f11770c = 255;
            this.f11771d = -1;
            this.f11768a = parcel.readInt();
            this.f11769b = parcel.readInt();
            this.f11770c = parcel.readInt();
            this.f11771d = parcel.readInt();
            this.f11772e = parcel.readInt();
            this.f11773f = parcel.readString();
            this.f11774g = parcel.readInt();
            this.f11776i = parcel.readInt();
            this.f11778k = parcel.readInt();
            this.f11779l = parcel.readInt();
            this.f11777j = parcel.readInt() != 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f11768a);
            parcel.writeInt(this.f11769b);
            parcel.writeInt(this.f11770c);
            parcel.writeInt(this.f11771d);
            parcel.writeInt(this.f11772e);
            parcel.writeString(this.f11773f.toString());
            parcel.writeInt(this.f11774g);
            parcel.writeInt(this.f11776i);
            parcel.writeInt(this.f11778k);
            parcel.writeInt(this.f11779l);
            parcel.writeInt(this.f11777j ? 1 : 0);
        }
    }

    private C2553a(Context context) {
        this.f11749c = new WeakReference<>(context);
        C4859n.m21712c(context);
        Resources resources = context.getResources();
        this.f11753g = resources.getDimensionPixelSize(C2533d.f10939I);
        this.f11755i = resources.getDimensionPixelSize(C2533d.f10938H);
        this.f11754h = resources.getDimensionPixelSize(C2533d.f10941K);
        C4853k c4853k = new C4853k(this);
        this.f11751e = c4853k;
        c4853k.mo17571e().setTextAlign(Paint.Align.CENTER);
        this.f11756j = new C2555b(context);
        m12691x(C2540k.f11151e);
    }

    /* renamed from: A */
    private void m12677A(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != C2535f.f11017H) {
            WeakReference<FrameLayout> weakReference = this.f11764r;
            if (weakReference != null && weakReference.get() == viewGroup) {
                return;
            }
            m12678B(view);
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            frameLayout.setId(C2535f.f11017H);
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
            this.f11764r = new WeakReference<>(frameLayout);
            frameLayout.post(new RunnableC2554a(view, frameLayout));
        }
    }

    /* renamed from: B */
    private static void m12678B(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* renamed from: D */
    private void m12679D() {
        Context context = this.f11749c.get();
        WeakReference<View> weakReference = this.f11763q;
        FrameLayout frameLayout = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f11752f);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f11764r;
        if (weakReference2 != null) {
            frameLayout = weakReference2.get();
        }
        if (frameLayout != null || C2557b.f11780a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        m12681b(context, rect2, view);
        C2557b.m12736f(this.f11752f, this.f11757k, this.f11758l, this.f11761o, this.f11762p);
        this.f11750d.mo9300X(this.f11760n);
        if (rect.equals(this.f11752f)) {
            return;
        }
        this.f11750d.setBounds(this.f11752f);
    }

    /* renamed from: E */
    private void m12680E() {
        this.f11759m = ((int) Math.pow(10.0d, mo9212j() - 1.0d)) - 1;
    }

    /* renamed from: b */
    private void m12681b(Context context, Rect rect, View view) {
        float mo17572f;
        int i = this.f11756j.f11776i;
        this.f11758l = (i == 8388691 || i == 8388693) ? rect.bottom - this.f11756j.f11779l : rect.top + this.f11756j.f11779l;
        if (mo9213k() <= 9) {
            mo17572f = !mo9215m() ? this.f11753g : this.f11754h;
            this.f11760n = mo17572f;
            this.f11762p = mo17572f;
        } else {
            float f = this.f11754h;
            this.f11760n = f;
            this.f11762p = f;
            mo17572f = (this.f11751e.mo17572f(m12686g()) / 2.0f) + this.f11755i;
        }
        this.f11761o = mo17572f;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(mo9215m() ? C2533d.f10940J : C2533d.f10937G);
        int i2 = this.f11756j.f11776i;
        this.f11757k = (i2 == 8388659 || i2 == 8388691 ? C1132w.m6249B(view) != 0 : C1132w.m6249B(view) == 0) ? ((rect.right + this.f11761o) - dimensionPixelSize) - this.f11756j.f11778k : (rect.left - this.f11761o) + dimensionPixelSize + this.f11756j.f11778k;
    }

    /* renamed from: c */
    public static C2553a m12682c(Context context) {
        return m12683d(context, null, f11748b, f11747a);
    }

    /* renamed from: d */
    private static C2553a m12683d(Context context, AttributeSet attributeSet, int i, int i2) {
        C2553a c2553a = new C2553a(context);
        c2553a.m12687n(context, attributeSet, i, i2);
        return c2553a;
    }

    /* renamed from: e */
    public static C2553a m12684e(Context context, C2555b c2555b) {
        C2553a c2553a = new C2553a(context);
        c2553a.m12689p(c2555b);
        return c2553a;
    }

    /* renamed from: f */
    private void m12685f(Canvas canvas) {
        Rect rect = new Rect();
        String m12686g = m12686g();
        this.f11751e.mo17571e().getTextBounds(m12686g, 0, m12686g.length(), rect);
        canvas.drawText(m12686g, this.f11757k, this.f11758l + (rect.height() / 2), this.f11751e.mo17571e());
    }

    /* renamed from: g */
    private String m12686g() {
        if (mo9213k() <= this.f11759m) {
            return NumberFormat.getInstance().format(mo9213k());
        }
        Context context = this.f11749c.get();
        return context == null ? "" : context.getString(C2539j.f11130v, Integer.valueOf(this.f11759m), "+");
    }

    /* renamed from: n */
    private void m12687n(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray m21717h = C4859n.m21717h(context, attributeSet, C2541l.f11195C, i, i2, new int[0]);
        mo9222u(m21717h.getInt(C2541l.f11248H, 4));
        int i3 = C2541l.f11258I;
        if (m21717h.hasValue(i3)) {
            mo9223v(m21717h.getInt(i3, 0));
        }
        mo9216q(m12688o(context, m21717h, C2541l.f11206D));
        int i4 = C2541l.f11228F;
        if (m21717h.hasValue(i4)) {
            mo9218s(m12688o(context, m21717h, i4));
        }
        mo9217r(m21717h.getInt(C2541l.f11217E, 8388661));
        mo9221t(m21717h.getDimensionPixelOffset(C2541l.f11238G, 0));
        mo9224y(m21717h.getDimensionPixelOffset(C2541l.f11268J, 0));
        m21717h.recycle();
    }

    /* renamed from: o */
    private static int m12688o(Context context, TypedArray typedArray, int i) {
        return C2569c.m12773a(context, typedArray, i).getDefaultColor();
    }

    /* renamed from: p */
    private void m12689p(C2555b c2555b) {
        mo9222u(c2555b.f11772e);
        if (c2555b.f11771d != -1) {
            mo9223v(c2555b.f11771d);
        }
        mo9216q(c2555b.f11768a);
        mo9218s(c2555b.f11769b);
        mo9217r(c2555b.f11776i);
        mo9221t(c2555b.f11778k);
        mo9224y(c2555b.f11779l);
        mo9225z(c2555b.f11777j);
    }

    /* renamed from: w */
    private void m12690w(C2570d c2570d) {
        Context context;
        if (this.f11751e.mo17570d() == c2570d || (context = this.f11749c.get()) == null) {
            return;
        }
        this.f11751e.mo17574h(c2570d, context);
        m12679D();
    }

    /* renamed from: x */
    private void m12691x(int i) {
        Context context = this.f11749c.get();
        if (context == null) {
            return;
        }
        m12690w(new C2570d(context, i));
    }

    /* renamed from: C */
    public void mo9203C(View view, FrameLayout frameLayout) {
        this.f11763q = new WeakReference<>(view);
        boolean z = C2557b.f11780a;
        if (!z || frameLayout != null) {
            this.f11764r = new WeakReference<>(frameLayout);
        } else {
            m12677A(view);
        }
        if (!z) {
            m12678B(view);
        }
        m12679D();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.C4853k.AbstractC4855b
    /* renamed from: a */
    public void mo9158a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f11750d.draw(canvas);
        if (!mo9215m()) {
            return;
        }
        m12685f(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11756j.f11770c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f11752f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f11752f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public CharSequence mo9209h() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!mo9215m()) {
            return this.f11756j.f11773f;
        }
        if (this.f11756j.f11774g <= 0 || (context = this.f11749c.get()) == null) {
            return null;
        }
        return mo9213k() <= this.f11759m ? context.getResources().getQuantityString(this.f11756j.f11774g, mo9213k(), Integer.valueOf(mo9213k())) : context.getString(this.f11756j.f11775h, Integer.valueOf(this.f11759m));
    }

    /* renamed from: i */
    public FrameLayout mo9210i() {
        WeakReference<FrameLayout> weakReference = this.f11764r;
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
    public int mo9212j() {
        return this.f11756j.f11772e;
    }

    /* renamed from: k */
    public int mo9213k() {
        if (!mo9215m()) {
            return 0;
        }
        return this.f11756j.f11771d;
    }

    /* renamed from: l */
    public C2555b mo9214l() {
        return this.f11756j;
    }

    /* renamed from: m */
    public boolean mo9215m() {
        return this.f11756j.f11771d != -1;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C4853k.AbstractC4855b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: q */
    public void mo9216q(int i) {
        this.f11756j.f11768a = i;
        ColorStateList valueOf = ColorStateList.valueOf(i);
        if (this.f11750d.mo9333x() != valueOf) {
            this.f11750d.mo9303a0(valueOf);
            invalidateSelf();
        }
    }

    /* renamed from: r */
    public void mo9217r(int i) {
        if (this.f11756j.f11776i != i) {
            this.f11756j.f11776i = i;
            WeakReference<View> weakReference = this.f11763q;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.f11763q.get();
            WeakReference<FrameLayout> weakReference2 = this.f11764r;
            mo9203C(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    /* renamed from: s */
    public void mo9218s(int i) {
        this.f11756j.f11769b = i;
        if (this.f11751e.mo17571e().getColor() != i) {
            this.f11751e.mo17571e().setColor(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11756j.f11770c = i;
        this.f11751e.mo17571e().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* renamed from: t */
    public void mo9221t(int i) {
        this.f11756j.f11778k = i;
        m12679D();
    }

    /* renamed from: u */
    public void mo9222u(int i) {
        if (this.f11756j.f11772e != i) {
            this.f11756j.f11772e = i;
            m12680E();
            this.f11751e.mo17575i(true);
            m12679D();
            invalidateSelf();
        }
    }

    /* renamed from: v */
    public void mo9223v(int i) {
        int max = Math.max(0, i);
        if (this.f11756j.f11771d != max) {
            this.f11756j.f11771d = max;
            this.f11751e.mo17575i(true);
            m12679D();
            invalidateSelf();
        }
    }

    /* renamed from: y */
    public void mo9224y(int i) {
        this.f11756j.f11779l = i;
        m12679D();
    }

    /* renamed from: z */
    public void mo9225z(boolean z) {
        setVisible(z, false);
        this.f11756j.f11777j = z;
        if (!C2557b.f11780a || mo9210i() == null || z) {
            return;
        }
        ((ViewGroup) mo9210i().getParent()).invalidate();
    }
}
