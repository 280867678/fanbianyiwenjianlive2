package tencent.p744x7;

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
import android.widget.FrameLayout;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p342k8.TextDrawableHelper;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.ViewCompat;
import tencent.p466o8.TextAppearance;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.x7.a */
/* loaded from: classes.dex */
public class BadgeDrawable extends Drawable implements TextDrawableHelper.AbstractC2868b {

    /* renamed from: a */
    public final WeakReference<Context> f25320a;

    /* renamed from: c */
    public final TextDrawableHelper f25322c;

    /* renamed from: e */
    public final float f25324e;

    /* renamed from: f */
    public final float f25325f;

    /* renamed from: g */
    public final float f25326g;

    /* renamed from: h */
    public final C6746a f25327h;

    /* renamed from: i */
    public float f25328i;

    /* renamed from: j */
    public float f25329j;

    /* renamed from: k */
    public int f25330k;

    /* renamed from: l */
    public float f25331l;

    /* renamed from: m */
    public float f25332m;

    /* renamed from: n */
    public float f25333n;

    /* renamed from: o */
    public WeakReference<View> f25334o;

    /* renamed from: p */
    public WeakReference<FrameLayout> f25335p;

    /* renamed from: d */
    public final Rect f25323d = new Rect();

    /* renamed from: b */
    public final MaterialShapeDrawable f25321b = new MaterialShapeDrawable();

    public BadgeDrawable(Context context) {
        TextAppearance bVar;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f25320a = weakReference;
        ThemeEnforcement.m7402c(context, ThemeEnforcement.f12722b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.f25324e = resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius);
        this.f25326g = resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.f25325f = resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius);
        TextDrawableHelper iVar = new TextDrawableHelper(this);
        this.f25322c = iVar;
        iVar.f12714a.setTextAlign(Paint.Align.CENTER);
        this.f25327h = new C6746a(context);
        Context context3 = weakReference.get();
        if (context3 != null && iVar.f12719f != (bVar = new TextAppearance(context3, 2131755492)) && (context2 = weakReference.get()) != null) {
            iVar.m7406b(bVar, context2);
            m1264m();
        }
    }

    @Override // tencent.p342k8.TextDrawableHelper.AbstractC2868b
    /* renamed from: a */
    public void mo112a() {
        invalidateSelf();
    }

    /* renamed from: b */
    public final String m1275b() {
        if (m1272e() <= this.f25330k) {
            return NumberFormat.getInstance().format(m1272e());
        }
        Context context = this.f25320a.get();
        return context == null ? "" : context.getString(R.string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.f25330k), "+");
    }

    /* renamed from: c */
    public CharSequence m1274c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!m1271f()) {
            return this.f25327h.f25341f;
        }
        if (this.f25327h.f25342g <= 0 || (context = this.f25320a.get()) == null) {
            return null;
        }
        int e = m1272e();
        int i = this.f25330k;
        if (e <= i) {
            return context.getResources().getQuantityString(this.f25327h.f25342g, m1272e(), Integer.valueOf(m1272e()));
        }
        return context.getString(this.f25327h.f25343h, Integer.valueOf(i));
    }

    /* renamed from: d */
    public FrameLayout m1273d() {
        WeakReference<FrameLayout> weakReference = this.f25335p;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && this.f25327h.f25338c != 0 && isVisible()) {
            this.f25321b.draw(canvas);
            if (m1271f()) {
                Rect rect = new Rect();
                String b = m1275b();
                this.f25322c.f12714a.getTextBounds(b, 0, b.length(), rect);
                canvas.drawText(b, this.f25328i, this.f25329j + (rect.height() / 2), this.f25322c.f12714a);
            }
        }
    }

    /* renamed from: e */
    public int m1272e() {
        if (!m1271f()) {
            return 0;
        }
        return this.f25327h.f25339d;
    }

    /* renamed from: f */
    public boolean m1271f() {
        return this.f25327h.f25339d != -1;
    }

    /* renamed from: g */
    public void m1270g(int i) {
        this.f25327h.f25336a = i;
        ColorStateList valueOf = ColorStateList.valueOf(i);
        MaterialShapeDrawable hVar = this.f25321b;
        if (hVar.f19615a.f19640d != valueOf) {
            hVar.m3862q(valueOf);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f25327h.f25338c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f25323d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f25323d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public void m1269h(int i) {
        C6746a aVar = this.f25327h;
        if (aVar.f25344i != i) {
            aVar.f25344i = i;
            WeakReference<View> weakReference = this.f25334o;
            if (weakReference != null && weakReference.get() != null) {
                View view = this.f25334o.get();
                WeakReference<FrameLayout> weakReference2 = this.f25335p;
                m1265l(view, weakReference2 != null ? weakReference2.get() : null);
            }
        }
    }

    /* renamed from: i */
    public void m1268i(int i) {
        this.f25327h.f25337b = i;
        if (this.f25322c.f12714a.getColor() != i) {
            this.f25322c.f12714a.setColor(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    /* renamed from: j */
    public void m1267j(int i) {
        C6746a aVar = this.f25327h;
        if (aVar.f25340e != i) {
            aVar.f25340e = i;
            this.f25330k = ((int) Math.pow(10.0d, i - 1.0d)) - 1;
            this.f25322c.f12717d = true;
            m1264m();
            invalidateSelf();
        }
    }

    /* renamed from: k */
    public void m1266k(int i) {
        int max = Math.max(0, i);
        C6746a aVar = this.f25327h;
        if (aVar.f25339d != max) {
            aVar.f25339d = max;
            this.f25322c.f12717d = true;
            m1264m();
            invalidateSelf();
        }
    }

    /* renamed from: l */
    public void m1265l(View view, FrameLayout frameLayout) {
        this.f25334o = new WeakReference<>(view);
        this.f25335p = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        m1264m();
        invalidateSelf();
    }

    /* renamed from: m */
    public final void m1264m() {
        Context context = this.f25320a.get();
        WeakReference<View> weakReference = this.f25334o;
        FrameLayout frameLayout = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context != null && view != null) {
            Rect rect = new Rect();
            rect.set(this.f25323d);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference<FrameLayout> weakReference2 = this.f25335p;
            if (weakReference2 != null) {
                frameLayout = weakReference2.get();
            }
            if (frameLayout != null) {
                if (frameLayout == null) {
                    frameLayout = (ViewGroup) view.getParent();
                }
                frameLayout.offsetDescendantRectToMyCoords(view, rect2);
            }
            C6746a aVar = this.f25327h;
            int i = aVar.f25347l + aVar.f25349n;
            int i2 = aVar.f25344i;
            if (i2 == 8388691 || i2 == 8388693) {
                this.f25329j = rect2.bottom - i;
            } else {
                this.f25329j = rect2.top + i;
            }
            if (m1272e() <= 9) {
                float f = !m1271f() ? this.f25324e : this.f25325f;
                this.f25331l = f;
                this.f25333n = f;
                this.f25332m = f;
            } else {
                float f2 = this.f25325f;
                this.f25331l = f2;
                this.f25333n = f2;
                this.f25332m = (this.f25322c.m7407a(m1275b()) / 2.0f) + this.f25326g;
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(m1271f() ? R.dimen.mtrl_badge_text_horizontal_edge_offset : R.dimen.mtrl_badge_horizontal_edge_offset);
            C6746a aVar2 = this.f25327h;
            int i3 = aVar2.f25346k + aVar2.f25348m;
            int i4 = aVar2.f25344i;
            if (i4 == 8388659 || i4 == 8388691) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                this.f25328i = view.getLayoutDirection() == 0 ? (rect2.left - this.f25332m) + dimensionPixelSize + i3 : ((rect2.right + this.f25332m) - dimensionPixelSize) - i3;
            } else {
                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                this.f25328i = view.getLayoutDirection() == 0 ? ((rect2.right + this.f25332m) - dimensionPixelSize) - i3 : (rect2.left - this.f25332m) + dimensionPixelSize + i3;
            }
            Rect rect3 = this.f25323d;
            float f3 = this.f25328i;
            float f4 = this.f25329j;
            float f5 = this.f25332m;
            float f6 = this.f25333n;
            rect3.set((int) (f3 - f5), (int) (f4 - f6), (int) (f3 + f5), (int) (f4 + f6));
            MaterialShapeDrawable hVar = this.f25321b;
            hVar.f19615a.f19637a = hVar.f19615a.f19637a.m3845e(this.f25331l);
            hVar.invalidateSelf();
            if (!rect.equals(this.f25323d)) {
                this.f25321b.setBounds(this.f25323d);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable, tencent.p342k8.TextDrawableHelper.AbstractC2868b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f25327h.f25338c = i;
        this.f25322c.f12714a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* compiled from: BadgeDrawable.java */
    /* renamed from: tencent.x7.a$a */
    /* loaded from: classes.dex */
    public static final class C6746a implements Parcelable {
        public static final Parcelable.Creator<C6746a> CREATOR = new C6747a();

        /* renamed from: a */
        public int f25336a;

        /* renamed from: b */
        public int f25337b;

        /* renamed from: c */
        public int f25338c;

        /* renamed from: d */
        public int f25339d;

        /* renamed from: e */
        public int f25340e;

        /* renamed from: f */
        public CharSequence f25341f;

        /* renamed from: g */
        public int f25342g;

        /* renamed from: h */
        public int f25343h;

        /* renamed from: i */
        public int f25344i;

        /* renamed from: j */
        public boolean f25345j;

        /* renamed from: k */
        public int f25346k;

        /* renamed from: l */
        public int f25347l;

        /* renamed from: m */
        public int f25348m;

        /* renamed from: n */
        public int f25349n;

        /* compiled from: BadgeDrawable.java */
        /* renamed from: tencent.x7.a$a$a */
        /* loaded from: classes.dex */
        public static class C6747a implements Parcelable.Creator<C6746a> {
            @Override // android.os.Parcelable.Creator
            public C6746a createFromParcel(Parcel parcel) {
                return new C6746a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C6746a[] newArray(int i) {
                return new C6746a[i];
            }
        }

        public C6746a(Context context) {
            this.f25338c = NeuQuant.maxnetpos;
            this.f25339d = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(2131755492, C5582a.f21234X);
            obtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList M = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 3);
            AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 4);
            AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 5);
            obtainStyledAttributes.getInt(2, 0);
            obtainStyledAttributes.getInt(1, 1);
            int i = !obtainStyledAttributes.hasValue(12) ? 10 : 12;
            obtainStyledAttributes.getResourceId(i, 0);
            obtainStyledAttributes.getString(i);
            obtainStyledAttributes.getBoolean(14, false);
            AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 6);
            obtainStyledAttributes.getFloat(7, 0.0f);
            obtainStyledAttributes.getFloat(8, 0.0f);
            obtainStyledAttributes.getFloat(9, 0.0f);
            obtainStyledAttributes.recycle();
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(2131755492, C5582a.f21217G);
            obtainStyledAttributes2.hasValue(0);
            obtainStyledAttributes2.getFloat(0, 0.0f);
            obtainStyledAttributes2.recycle();
            this.f25337b = M.getDefaultColor();
            this.f25341f = context.getString(R.string.mtrl_badge_numberless_content_description);
            this.f25342g = R.plurals.mtrl_badge_content_description;
            this.f25343h = R.string.mtrl_exceed_max_badge_number_content_description;
            this.f25345j = true;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f25336a);
            parcel.writeInt(this.f25337b);
            parcel.writeInt(this.f25338c);
            parcel.writeInt(this.f25339d);
            parcel.writeInt(this.f25340e);
            parcel.writeString(this.f25341f.toString());
            parcel.writeInt(this.f25342g);
            parcel.writeInt(this.f25344i);
            parcel.writeInt(this.f25346k);
            parcel.writeInt(this.f25347l);
            parcel.writeInt(this.f25348m);
            parcel.writeInt(this.f25349n);
            parcel.writeInt(this.f25345j ? 1 : 0);
        }

        public C6746a(Parcel parcel) {
            this.f25338c = NeuQuant.maxnetpos;
            this.f25339d = -1;
            this.f25336a = parcel.readInt();
            this.f25337b = parcel.readInt();
            this.f25338c = parcel.readInt();
            this.f25339d = parcel.readInt();
            this.f25340e = parcel.readInt();
            this.f25341f = parcel.readString();
            this.f25342g = parcel.readInt();
            this.f25344i = parcel.readInt();
            this.f25346k = parcel.readInt();
            this.f25347l = parcel.readInt();
            this.f25348m = parcel.readInt();
            this.f25349n = parcel.readInt();
            this.f25345j = parcel.readInt() != 0;
        }
    }
}
