package b.b.a.a.e;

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
import android.view.View;
import android.view.ViewGroup;
import b.b.a.a.b;
import b.b.a.a.r.n;
import b.b.a.a.r.o;
import b.b.a.a.x.g;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class a extends Drawable implements n.b {

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference<Context> f2087b;

    /* renamed from: d  reason: collision with root package name */
    public final n f2089d;

    /* renamed from: f  reason: collision with root package name */
    public final float f2091f;

    /* renamed from: g  reason: collision with root package name */
    public final float f2092g;
    public final float h;
    public final C0038a i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public float o;
    public WeakReference<View> p;
    public WeakReference<ViewGroup> q;

    /* renamed from: e  reason: collision with root package name */
    public final Rect f2090e = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public final g f2088c = new g();

    /* renamed from: b.b.a.a.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0038a implements Parcelable {
        public static final Parcelable.Creator<C0038a> CREATOR = new C0039a();

        /* renamed from: b  reason: collision with root package name */
        public int f2093b;

        /* renamed from: c  reason: collision with root package name */
        public int f2094c;

        /* renamed from: d  reason: collision with root package name */
        public int f2095d;

        /* renamed from: e  reason: collision with root package name */
        public int f2096e;

        /* renamed from: f  reason: collision with root package name */
        public int f2097f;

        /* renamed from: g  reason: collision with root package name */
        public CharSequence f2098g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l;

        /* renamed from: b.b.a.a.e.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0039a implements Parcelable.Creator<C0038a> {
            @Override // android.os.Parcelable.Creator
            public C0038a createFromParcel(Parcel parcel) {
                return new C0038a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0038a[] newArray(int i) {
                return new C0038a[i];
            }
        }

        public C0038a(Context context) {
            this.f2095d = 255;
            this.f2096e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(2131820947, b.A);
            obtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList w = b.b.a.a.a.w(context, obtainStyledAttributes, 3);
            b.b.a.a.a.w(context, obtainStyledAttributes, 4);
            b.b.a.a.a.w(context, obtainStyledAttributes, 5);
            obtainStyledAttributes.getInt(2, 0);
            obtainStyledAttributes.getInt(1, 1);
            int i = !obtainStyledAttributes.hasValue(12) ? 10 : 12;
            obtainStyledAttributes.getResourceId(i, 0);
            obtainStyledAttributes.getString(i);
            obtainStyledAttributes.getBoolean(14, false);
            b.b.a.a.a.w(context, obtainStyledAttributes, 6);
            obtainStyledAttributes.getFloat(7, 0.0f);
            obtainStyledAttributes.getFloat(8, 0.0f);
            obtainStyledAttributes.getFloat(9, 0.0f);
            obtainStyledAttributes.recycle();
            this.f2094c = w.getDefaultColor();
            this.f2098g = context.getString(R.string.mtrl_badge_numberless_content_description);
            this.h = R.plurals.mtrl_badge_content_description;
            this.i = R.string.mtrl_exceed_max_badge_number_content_description;
        }

        public C0038a(Parcel parcel) {
            this.f2095d = 255;
            this.f2096e = -1;
            this.f2093b = parcel.readInt();
            this.f2094c = parcel.readInt();
            this.f2095d = parcel.readInt();
            this.f2096e = parcel.readInt();
            this.f2097f = parcel.readInt();
            this.f2098g = parcel.readString();
            this.h = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f2093b);
            parcel.writeInt(this.f2094c);
            parcel.writeInt(this.f2095d);
            parcel.writeInt(this.f2096e);
            parcel.writeInt(this.f2097f);
            parcel.writeString(this.f2098g.toString());
            parcel.writeInt(this.h);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
        }
    }

    public a(Context context) {
        b.b.a.a.u.b bVar;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f2087b = weakReference;
        o.c(context, o.f2294b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.f2091f = resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius);
        this.h = resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.f2092g = resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius);
        n nVar = new n(this);
        this.f2089d = nVar;
        nVar.f2286a.setTextAlign(Paint.Align.CENTER);
        this.i = new C0038a(context);
        Context context3 = weakReference.get();
        if (context3 != null && nVar.f2291f != (bVar = new b.b.a.a.u.b(context3, 2131820947)) && (context2 = weakReference.get()) != null) {
            nVar.b(bVar, context2);
            e();
        }
    }

    @Override // b.b.a.a.r.n.b
    public void a() {
        invalidateSelf();
    }

    public final String b() {
        if (c() <= this.l) {
            return Integer.toString(c());
        }
        Context context = this.f2087b.get();
        return context == null ? "" : context.getString(R.string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.l), "+");
    }

    public int c() {
        if (!d()) {
            return 0;
        }
        return this.i.f2096e;
    }

    public boolean d() {
        return this.i.f2096e != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && this.i.f2095d != 0 && isVisible()) {
            this.f2088c.draw(canvas);
            if (d()) {
                Rect rect = new Rect();
                String b2 = b();
                this.f2089d.f2286a.getTextBounds(b2, 0, b2.length(), rect);
                canvas.drawText(b2, this.j, this.k + (rect.height() / 2), this.f2089d.f2286a);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
        if (r1.getLayoutDirection() == 0) goto L_0x00d4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
        if (r1.getLayoutDirection() == 0) goto L_0x00c5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c5, code lost:
        r1 = ((r4.left - r8.n) + r0) + r8.i.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
        r1 = ((r4.right + r8.n) - r0) - r8.i.k;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.e.a.e():void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.i.f2095d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2090e.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2090e.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, b.b.a.a.r.n.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.i.f2095d = i;
        this.f2089d.f2286a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
