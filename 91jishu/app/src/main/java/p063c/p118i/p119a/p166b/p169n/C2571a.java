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
import com.google.android.material.internal.C4877k;
import com.google.android.material.internal.C4883n;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2556i;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p177v.C2588d;
import p063c.p118i.p119a.p166b.p180y.C2606h;

/* renamed from: c.i.a.b.n.a */
/* loaded from: classes.dex */
public class C2571a extends Drawable implements C4877k.AbstractC4879b {

    /* renamed from: a */
    private static final int f11753a = C2558k.f11170r;

    /* renamed from: b */
    private static final int f11754b = C2549b.f10897c;

    /* renamed from: c */
    private final WeakReference<Context> f11755c;

    /* renamed from: e */
    private final C4877k f11757e;

    /* renamed from: g */
    private final float f11759g;

    /* renamed from: h */
    private final float f11760h;

    /* renamed from: i */
    private final float f11761i;

    /* renamed from: j */
    private final C2573b f11762j;

    /* renamed from: k */
    private float f11763k;

    /* renamed from: l */
    private float f11764l;

    /* renamed from: m */
    private int f11765m;

    /* renamed from: n */
    private float f11766n;

    /* renamed from: o */
    private float f11767o;

    /* renamed from: p */
    private float f11768p;

    /* renamed from: q */
    private WeakReference<View> f11769q;

    /* renamed from: r */
    private WeakReference<FrameLayout> f11770r;

    /* renamed from: f */
    private final Rect f11758f = new Rect();

    /* renamed from: d */
    private final C2606h f11756d = new C2606h();

    /* renamed from: c.i.a.b.n.a$a */
    /* loaded from: classes.dex */
    public class RunnableC2572a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f11771a;

        /* renamed from: b */
        final /* synthetic */ FrameLayout f11772b;

        RunnableC2572a(View view, FrameLayout frameLayout) {
            C2571a.this = r1;
            this.f11771a = view;
            this.f11772b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2571a.this.m16736C(this.f11771a, this.f11772b);
        }
    }

    /* renamed from: c.i.a.b.n.a$b */
    /* loaded from: classes.dex */
    public static final class C2573b implements Parcelable {
        public static final Parcelable.Creator<C2573b> CREATOR = new C2574a();

        /* renamed from: a */
        private int f11774a;

        /* renamed from: b */
        private int f11775b;

        /* renamed from: c */
        private int f11776c;

        /* renamed from: d */
        private int f11777d;

        /* renamed from: e */
        private int f11778e;

        /* renamed from: f */
        private CharSequence f11779f;

        /* renamed from: g */
        private int f11780g;

        /* renamed from: h */
        private int f11781h;

        /* renamed from: i */
        private int f11782i;

        /* renamed from: j */
        private boolean f11783j;

        /* renamed from: k */
        private int f11784k;

        /* renamed from: l */
        private int f11785l;

        /* renamed from: c.i.a.b.n.a$b$a */
        /* loaded from: classes.dex */
        static class C2574a implements Parcelable.Creator<C2573b> {
            C2574a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C2573b createFromParcel(Parcel parcel) {
                return new C2573b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C2573b[] newArray(int i) {
                return new C2573b[i];
            }
        }

        public C2573b(Context context) {
            this.f11776c = 255;
            this.f11777d = -1;
            this.f11775b = new C2588d(context, C2558k.f11157e).f11801a.getDefaultColor();
            this.f11779f = context.getString(C2557j.f11133s);
            this.f11780g = C2556i.f11110a;
            this.f11781h = C2557j.f11135u;
            this.f11783j = true;
        }

        protected C2573b(Parcel parcel) {
            this.f11776c = 255;
            this.f11777d = -1;
            this.f11774a = parcel.readInt();
            this.f11775b = parcel.readInt();
            this.f11776c = parcel.readInt();
            this.f11777d = parcel.readInt();
            this.f11778e = parcel.readInt();
            this.f11779f = parcel.readString();
            this.f11780g = parcel.readInt();
            this.f11782i = parcel.readInt();
            this.f11784k = parcel.readInt();
            this.f11785l = parcel.readInt();
            this.f11783j = parcel.readInt() != 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f11774a);
            parcel.writeInt(this.f11775b);
            parcel.writeInt(this.f11776c);
            parcel.writeInt(this.f11777d);
            parcel.writeInt(this.f11778e);
            parcel.writeString(this.f11779f.toString());
            parcel.writeInt(this.f11780g);
            parcel.writeInt(this.f11782i);
            parcel.writeInt(this.f11784k);
            parcel.writeInt(this.f11785l);
            parcel.writeInt(this.f11783j ? 1 : 0);
        }
    }

    private C2571a(Context context) {
        this.f11755c = new WeakReference<>(context);
        C4883n.m9309c(context);
        Resources resources = context.getResources();
        this.f11759g = resources.getDimensionPixelSize(C2551d.f10945I);
        this.f11761i = resources.getDimensionPixelSize(C2551d.f10944H);
        this.f11760h = resources.getDimensionPixelSize(C2551d.f10947K);
        C4877k c4877k = new C4877k(this);
        this.f11757e = c4877k;
        c4877k.m9324e().setTextAlign(Paint.Align.CENTER);
        this.f11762j = new C2573b(context);
        m16711x(C2558k.f11157e);
    }

    /* renamed from: A */
    private void m16738A(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != C2553f.f11023H) {
            WeakReference<FrameLayout> weakReference = this.f11770r;
            if (weakReference != null && weakReference.get() == viewGroup) {
                return;
            }
            m16737B(view);
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            frameLayout.setId(C2553f.f11023H);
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
            this.f11770r = new WeakReference<>(frameLayout);
            frameLayout.post(new RunnableC2572a(view, frameLayout));
        }
    }

    /* renamed from: B */
    private static void m16737B(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* renamed from: D */
    private void m16735D() {
        Context context = this.f11755c.get();
        WeakReference<View> weakReference = this.f11769q;
        FrameLayout frameLayout = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f11758f);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f11770r;
        if (weakReference2 != null) {
            frameLayout = weakReference2.get();
        }
        if (frameLayout != null || C2575b.f11786a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        m16733b(context, rect2, view);
        C2575b.m16680f(this.f11758f, this.f11763k, this.f11764l, this.f11767o, this.f11768p);
        this.f11756d.m16588X(this.f11766n);
        if (rect.equals(this.f11758f)) {
            return;
        }
        this.f11756d.setBounds(this.f11758f);
    }

    /* renamed from: E */
    private void m16734E() {
        this.f11765m = ((int) Math.pow(10.0d, m16725j() - 1.0d)) - 1;
    }

    /* renamed from: b */
    private void m16733b(Context context, Rect rect, View view) {
        float m9323f;
        int i = this.f11762j.f11782i;
        this.f11764l = (i == 8388691 || i == 8388693) ? rect.bottom - this.f11762j.f11785l : rect.top + this.f11762j.f11785l;
        if (m16724k() <= 9) {
            m9323f = !m16722m() ? this.f11759g : this.f11760h;
            this.f11766n = m9323f;
            this.f11768p = m9323f;
        } else {
            float f = this.f11760h;
            this.f11766n = f;
            this.f11768p = f;
            m9323f = (this.f11757e.m9323f(m16728g()) / 2.0f) + this.f11761i;
        }
        this.f11767o = m9323f;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(m16722m() ? C2551d.f10946J : C2551d.f10943G);
        int i2 = this.f11762j.f11782i;
        this.f11763k = (i2 == 8388659 || i2 == 8388691 ? C1150w.m21599B(view) != 0 : C1150w.m21599B(view) == 0) ? ((rect.right + this.f11767o) - dimensionPixelSize) - this.f11762j.f11784k : (rect.left - this.f11767o) + dimensionPixelSize + this.f11762j.f11784k;
    }

    /* renamed from: c */
    public static C2571a m16732c(Context context) {
        return m16731d(context, null, f11754b, f11753a);
    }

    /* renamed from: d */
    private static C2571a m16731d(Context context, AttributeSet attributeSet, int i, int i2) {
        C2571a c2571a = new C2571a(context);
        c2571a.m16721n(context, attributeSet, i, i2);
        return c2571a;
    }

    /* renamed from: e */
    public static C2571a m16730e(Context context, C2573b c2573b) {
        C2571a c2571a = new C2571a(context);
        c2571a.m16719p(c2573b);
        return c2571a;
    }

    /* renamed from: f */
    private void m16729f(Canvas canvas) {
        Rect rect = new Rect();
        String m16728g = m16728g();
        this.f11757e.m9324e().getTextBounds(m16728g, 0, m16728g.length(), rect);
        canvas.drawText(m16728g, this.f11763k, this.f11764l + (rect.height() / 2), this.f11757e.m9324e());
    }

    /* renamed from: g */
    private String m16728g() {
        if (m16724k() <= this.f11765m) {
            return NumberFormat.getInstance().format(m16724k());
        }
        Context context = this.f11755c.get();
        return context == null ? "" : context.getString(C2557j.f11136v, Integer.valueOf(this.f11765m), "+");
    }

    /* renamed from: n */
    private void m16721n(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray m9304h = C4883n.m9304h(context, attributeSet, C2559l.f11201C, i, i2, new int[0]);
        m16714u(m9304h.getInt(C2559l.f11254H, 4));
        int i3 = C2559l.f11264I;
        if (m9304h.hasValue(i3)) {
            m16713v(m9304h.getInt(i3, 0));
        }
        m16718q(m16720o(context, m9304h, C2559l.f11212D));
        int i4 = C2559l.f11234F;
        if (m9304h.hasValue(i4)) {
            m16716s(m16720o(context, m9304h, i4));
        }
        m16717r(m9304h.getInt(C2559l.f11223E, 8388661));
        m16715t(m9304h.getDimensionPixelOffset(C2559l.f11244G, 0));
        m16710y(m9304h.getDimensionPixelOffset(C2559l.f11274J, 0));
        m9304h.recycle();
    }

    /* renamed from: o */
    private static int m16720o(Context context, TypedArray typedArray, int i) {
        return C2587c.m16646a(context, typedArray, i).getDefaultColor();
    }

    /* renamed from: p */
    private void m16719p(C2573b c2573b) {
        m16714u(c2573b.f11778e);
        if (c2573b.f11777d != -1) {
            m16713v(c2573b.f11777d);
        }
        m16718q(c2573b.f11774a);
        m16716s(c2573b.f11775b);
        m16717r(c2573b.f11782i);
        m16715t(c2573b.f11784k);
        m16710y(c2573b.f11785l);
        m16709z(c2573b.f11783j);
    }

    /* renamed from: w */
    private void m16712w(C2588d c2588d) {
        Context context;
        if (this.f11757e.m9325d() == c2588d || (context = this.f11755c.get()) == null) {
            return;
        }
        this.f11757e.m9321h(c2588d, context);
        m16735D();
    }

    /* renamed from: x */
    private void m16711x(int i) {
        Context context = this.f11755c.get();
        if (context == null) {
            return;
        }
        m16712w(new C2588d(context, i));
    }

    /* renamed from: C */
    public void m16736C(View view, FrameLayout frameLayout) {
        this.f11769q = new WeakReference<>(view);
        boolean z = C2575b.f11786a;
        if (!z || frameLayout != null) {
            this.f11770r = new WeakReference<>(frameLayout);
        } else {
            m16738A(view);
        }
        if (!z) {
            m16737B(view);
        }
        m16735D();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.C4877k.AbstractC4879b
    /* renamed from: a */
    public void mo9316a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f11756d.draw(canvas);
        if (!m16722m()) {
            return;
        }
        m16729f(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11762j.f11776c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f11758f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f11758f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public CharSequence m16727h() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!m16722m()) {
            return this.f11762j.f11779f;
        }
        if (this.f11762j.f11780g <= 0 || (context = this.f11755c.get()) == null) {
            return null;
        }
        return m16724k() <= this.f11765m ? context.getResources().getQuantityString(this.f11762j.f11780g, m16724k(), Integer.valueOf(m16724k())) : context.getString(this.f11762j.f11781h, Integer.valueOf(this.f11765m));
    }

    /* renamed from: i */
    public FrameLayout m16726i() {
        WeakReference<FrameLayout> weakReference = this.f11770r;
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
    public int m16725j() {
        return this.f11762j.f11778e;
    }

    /* renamed from: k */
    public int m16724k() {
        if (!m16722m()) {
            return 0;
        }
        return this.f11762j.f11777d;
    }

    /* renamed from: l */
    public C2573b m16723l() {
        return this.f11762j;
    }

    /* renamed from: m */
    public boolean m16722m() {
        return this.f11762j.f11777d != -1;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C4877k.AbstractC4879b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: q */
    public void m16718q(int i) {
        this.f11762j.f11774a = i;
        ColorStateList valueOf = ColorStateList.valueOf(i);
        if (this.f11756d.m16547x() != valueOf) {
            this.f11756d.m16585a0(valueOf);
            invalidateSelf();
        }
    }

    /* renamed from: r */
    public void m16717r(int i) {
        if (this.f11762j.f11782i != i) {
            this.f11762j.f11782i = i;
            WeakReference<View> weakReference = this.f11769q;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.f11769q.get();
            WeakReference<FrameLayout> weakReference2 = this.f11770r;
            m16736C(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    /* renamed from: s */
    public void m16716s(int i) {
        this.f11762j.f11775b = i;
        if (this.f11757e.m9324e().getColor() != i) {
            this.f11757e.m9324e().setColor(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11762j.f11776c = i;
        this.f11757e.m9324e().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* renamed from: t */
    public void m16715t(int i) {
        this.f11762j.f11784k = i;
        m16735D();
    }

    /* renamed from: u */
    public void m16714u(int i) {
        if (this.f11762j.f11778e != i) {
            this.f11762j.f11778e = i;
            m16734E();
            this.f11757e.m9320i(true);
            m16735D();
            invalidateSelf();
        }
    }

    /* renamed from: v */
    public void m16713v(int i) {
        int max = Math.max(0, i);
        if (this.f11762j.f11777d != max) {
            this.f11762j.f11777d = max;
            this.f11757e.m9320i(true);
            m16735D();
            invalidateSelf();
        }
    }

    /* renamed from: y */
    public void m16710y(int i) {
        this.f11762j.f11785l = i;
        m16735D();
    }

    /* renamed from: z */
    public void m16709z(boolean z) {
        setVisible(z, false);
        this.f11762j.f11783j = z;
        if (!C2575b.f11786a || m16726i() == null || z) {
            return;
        }
        ((ViewGroup) m16726i().getParent()).invalidate();
    }
}
