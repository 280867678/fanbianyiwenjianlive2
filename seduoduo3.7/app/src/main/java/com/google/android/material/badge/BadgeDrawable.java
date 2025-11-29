package com.google.android.material.badge;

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
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.PluralsRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* loaded from: classes.dex */
public class BadgeDrawable extends Drawable implements TextDrawableHelper.TextDrawableDelegate {
    @StyleRes

    /* renamed from: a */
    public static final int f22255a = C3162R.C3169style.Widget_MaterialComponents_Badge;
    @AttrRes

    /* renamed from: b */
    public static final int f22256b = C3162R.attr.badgeStyle;
    @NonNull

    /* renamed from: c */
    public final WeakReference<Context> f22257c;

    /* renamed from: g */
    public final float f22261g;

    /* renamed from: h */
    public final float f22262h;

    /* renamed from: i */
    public final float f22263i;
    @NonNull

    /* renamed from: j */
    public final SavedState f22264j;

    /* renamed from: k */
    public float f22265k;

    /* renamed from: l */
    public float f22266l;

    /* renamed from: m */
    public int f22267m;

    /* renamed from: n */
    public float f22268n;

    /* renamed from: o */
    public float f22269o;

    /* renamed from: p */
    public float f22270p;
    @Nullable

    /* renamed from: q */
    public WeakReference<View> f22271q;
    @Nullable

    /* renamed from: r */
    public WeakReference<FrameLayout> f22272r;
    @NonNull

    /* renamed from: f */
    public final Rect f22260f = new Rect();
    @NonNull

    /* renamed from: d */
    public final MaterialShapeDrawable f22258d = new MaterialShapeDrawable();
    @NonNull

    /* renamed from: e */
    public final TextDrawableHelper f22259e = new TextDrawableHelper(this);

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BadgeGravity {
    }

    /* loaded from: classes.dex */
    public static final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.material.badge.BadgeDrawable.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        @ColorInt

        /* renamed from: a */
        public int f22275a;
        @ColorInt

        /* renamed from: b */
        public int f22276b;

        /* renamed from: c */
        public int f22277c;

        /* renamed from: d */
        public int f22278d;

        /* renamed from: e */
        public int f22279e;
        @Nullable

        /* renamed from: f */
        public CharSequence f22280f;
        @PluralsRes

        /* renamed from: g */
        public int f22281g;
        @StringRes

        /* renamed from: h */
        public int f22282h;

        /* renamed from: i */
        public int f22283i;

        /* renamed from: j */
        public boolean f22284j;

        /* renamed from: k */
        public int f22285k;

        /* renamed from: l */
        public int f22286l;

        /* renamed from: m */
        public int f22287m;

        /* renamed from: n */
        public int f22288n;

        public SavedState(@NonNull Context context) {
            this.f22277c = 255;
            this.f22278d = -1;
            this.f22276b = new TextAppearance(context, C3162R.C3169style.TextAppearance_MaterialComponents_Badge).f23296a.getDefaultColor();
            this.f22280f = context.getString(C3162R.string.mtrl_badge_numberless_content_description);
            this.f22281g = C3162R.plurals.mtrl_badge_content_description;
            this.f22282h = C3162R.string.mtrl_exceed_max_badge_number_content_description;
            this.f22284j = true;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeInt(this.f22275a);
            parcel.writeInt(this.f22276b);
            parcel.writeInt(this.f22277c);
            parcel.writeInt(this.f22278d);
            parcel.writeInt(this.f22279e);
            parcel.writeString(this.f22280f.toString());
            parcel.writeInt(this.f22281g);
            parcel.writeInt(this.f22283i);
            parcel.writeInt(this.f22285k);
            parcel.writeInt(this.f22286l);
            parcel.writeInt(this.f22287m);
            parcel.writeInt(this.f22288n);
            parcel.writeInt(this.f22284j ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel) {
            this.f22277c = 255;
            this.f22278d = -1;
            this.f22275a = parcel.readInt();
            this.f22276b = parcel.readInt();
            this.f22277c = parcel.readInt();
            this.f22278d = parcel.readInt();
            this.f22279e = parcel.readInt();
            this.f22280f = parcel.readString();
            this.f22281g = parcel.readInt();
            this.f22283i = parcel.readInt();
            this.f22285k = parcel.readInt();
            this.f22286l = parcel.readInt();
            this.f22287m = parcel.readInt();
            this.f22288n = parcel.readInt();
            this.f22284j = parcel.readInt() != 0;
        }
    }

    public BadgeDrawable(@NonNull Context context) {
        this.f22257c = new WeakReference<>(context);
        ThemeEnforcement.m20499b(context);
        Resources resources = context.getResources();
        this.f22261g = resources.getDimensionPixelSize(C3162R.dimen.mtrl_badge_radius);
        this.f22263i = resources.getDimensionPixelSize(C3162R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.f22262h = resources.getDimensionPixelSize(C3162R.dimen.mtrl_badge_with_text_radius);
        this.f22259e.m20506b().setTextAlign(Paint.Align.CENTER);
        this.f22264j = new SavedState(context);
        m21649i(C3162R.C3169style.TextAppearance_MaterialComponents_Badge);
    }

    @NonNull
    /* renamed from: a */
    public static BadgeDrawable m21673a(@NonNull Context context, @NonNull SavedState savedState) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.m21669a(savedState);
        return badgeDrawable;
    }

    /* renamed from: b */
    public final void m21664b(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TypedArray c = ThemeEnforcement.m20497c(context, attributeSet, C3162R.styleable.Badge, i, i2, new int[0]);
        m21653g(c.getInt(C3162R.styleable.Badge_maxCharacterCount, 4));
        if (c.hasValue(C3162R.styleable.Badge_number)) {
            m21651h(c.getInt(C3162R.styleable.Badge_number, 0));
        }
        m21661c(m21676a(context, c, C3162R.styleable.Badge_backgroundColor));
        if (c.hasValue(C3162R.styleable.Badge_badgeTextColor)) {
            m21657e(m21676a(context, c, C3162R.styleable.Badge_badgeTextColor));
        }
        m21659d(c.getInt(C3162R.styleable.Badge_badgeGravity, 8388661));
        m21655f(c.getDimensionPixelOffset(C3162R.styleable.Badge_horizontalOffset, 0));
        m21647j(c.getDimensionPixelOffset(C3162R.styleable.Badge_verticalOffset, 0));
        c.recycle();
    }

    /* renamed from: c */
    public void m21661c(@ColorInt int i) {
        this.f22264j.f22275a = i;
        ColorStateList valueOf = ColorStateList.valueOf(i);
        if (this.f22258d.m20164h() != valueOf) {
            this.f22258d.m20200a(valueOf);
            invalidateSelf();
        }
    }

    @Nullable
    /* renamed from: d */
    public FrameLayout m21660d() {
        WeakReference<FrameLayout> weakReference = this.f22272r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.f22258d.draw(canvas);
            if (m21650i()) {
                m21672a(canvas);
            }
        }
    }

    /* renamed from: e */
    public void m21657e(@ColorInt int i) {
        this.f22264j.f22276b = i;
        if (this.f22259e.m20506b().getColor() != i) {
            this.f22259e.m20506b().setColor(i);
            invalidateSelf();
        }
    }

    /* renamed from: f */
    public int m21656f() {
        return this.f22264j.f22279e;
    }

    /* renamed from: g */
    public int m21654g() {
        if (!m21650i()) {
            return 0;
        }
        return this.f22264j.f22278d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f22264j.f22277c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f22260f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f22260f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @NonNull
    /* renamed from: h */
    public SavedState m21652h() {
        return this.f22264j;
    }

    /* renamed from: i */
    public boolean m21650i() {
        return this.f22264j.f22278d != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    /* renamed from: j */
    public void m21647j(int i) {
        this.f22264j.f22286l = i;
        m21648j();
    }

    /* renamed from: k */
    public final void m21646k() {
        this.f22267m = ((int) Math.pow(10.0d, m21656f() - 1.0d)) - 1;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f22264j.f22277c = i;
        this.f22259e.m20506b().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* renamed from: d */
    public void m21659d(int i) {
        if (this.f22264j.f22283i != i) {
            this.f22264j.f22283i = i;
            WeakReference<View> weakReference = this.f22271q;
            if (weakReference != null && weakReference.get() != null) {
                View view = this.f22271q.get();
                WeakReference<FrameLayout> weakReference2 = this.f22272r;
                m21670a(view, weakReference2 != null ? weakReference2.get() : null);
            }
        }
    }

    /* renamed from: f */
    public void m21655f(int i) {
        this.f22264j.f22285k = i;
        m21648j();
    }

    /* renamed from: h */
    public void m21651h(int i) {
        int max = Math.max(0, i);
        if (this.f22264j.f22278d != max) {
            this.f22264j.f22278d = max;
            this.f22259e.m20507a(true);
            m21648j();
            invalidateSelf();
        }
    }

    /* renamed from: i */
    public final void m21649i(@StyleRes int i) {
        Context context = this.f22257c.get();
        if (context != null) {
            m21668a(new TextAppearance(context, i));
        }
    }

    @NonNull
    /* renamed from: a */
    public static BadgeDrawable m21677a(@NonNull Context context) {
        return m21674a(context, null, f22256b, f22255a);
    }

    /* renamed from: g */
    public void m21653g(int i) {
        if (this.f22264j.f22279e != i) {
            this.f22264j.f22279e = i;
            m21646k();
            this.f22259e.m20507a(true);
            m21648j();
            invalidateSelf();
        }
    }

    /* renamed from: j */
    public final void m21648j() {
        Context context = this.f22257c.get();
        WeakReference<View> weakReference = this.f22271q;
        FrameLayout frameLayout = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context != null && view != null) {
            Rect rect = new Rect();
            rect.set(this.f22260f);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference<FrameLayout> weakReference2 = this.f22272r;
            if (weakReference2 != null) {
                frameLayout = weakReference2.get();
            }
            if (frameLayout != null || BadgeUtils.f22289a) {
                if (frameLayout == null) {
                    frameLayout = (ViewGroup) view.getParent();
                }
                frameLayout.offsetDescendantRectToMyCoords(view, rect2);
            }
            m21675a(context, rect2, view);
            BadgeUtils.m21619a(this.f22260f, this.f22265k, this.f22266l, this.f22269o, this.f22270p);
            this.f22258d.m20208a(this.f22268n);
            if (!rect.equals(this.f22260f)) {
                this.f22258d.setBounds(this.f22260f);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static BadgeDrawable m21674a(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.m21664b(context, attributeSet, i, i2);
        return badgeDrawable;
    }

    /* renamed from: e */
    public int m21658e() {
        return this.f22264j.f22285k;
    }

    /* renamed from: a */
    public void m21667a(boolean z) {
        setVisible(z, false);
        this.f22264j.f22284j = z;
        if (BadgeUtils.f22289a && m21660d() != null && !z) {
            ((ViewGroup) m21660d().getParent()).invalidate();
        }
    }

    @Nullable
    /* renamed from: c */
    public CharSequence m21662c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!m21650i()) {
            return this.f22264j.f22280f;
        }
        if (this.f22264j.f22281g <= 0 || (context = this.f22257c.get()) == null) {
            return null;
        }
        if (m21654g() <= this.f22267m) {
            return context.getResources().getQuantityString(this.f22264j.f22281g, m21654g(), Integer.valueOf(m21654g()));
        }
        return context.getString(this.f22264j.f22282h, Integer.valueOf(this.f22267m));
    }

    /* renamed from: a */
    public final void m21669a(@NonNull SavedState savedState) {
        m21653g(savedState.f22279e);
        if (savedState.f22278d != -1) {
            m21651h(savedState.f22278d);
        }
        m21661c(savedState.f22275a);
        m21657e(savedState.f22276b);
        m21659d(savedState.f22283i);
        m21655f(savedState.f22285k);
        m21647j(savedState.f22286l);
        m21678a(savedState.f22287m);
        m21665b(savedState.f22288n);
        m21667a(savedState.f22284j);
    }

    /* renamed from: b */
    public static void m21663b(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* renamed from: b */
    public void m21665b(int i) {
        this.f22264j.f22288n = i;
        m21648j();
    }

    @NonNull
    /* renamed from: b */
    public final String m21666b() {
        if (m21654g() <= this.f22267m) {
            return NumberFormat.getInstance().format(m21654g());
        }
        Context context = this.f22257c.get();
        return context == null ? "" : context.getString(C3162R.string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.f22267m), "+");
    }

    /* renamed from: a */
    public static int m21676a(Context context, @NonNull TypedArray typedArray, @StyleableRes int i) {
        return MaterialResources.m20256a(context, typedArray, i).getDefaultColor();
    }

    /* renamed from: a */
    public void m21670a(@NonNull View view, @Nullable FrameLayout frameLayout) {
        this.f22271q = new WeakReference<>(view);
        if (!BadgeUtils.f22289a || frameLayout != null) {
            this.f22272r = new WeakReference<>(frameLayout);
        } else {
            m21671a(view);
        }
        if (!BadgeUtils.f22289a) {
            m21663b(view);
        }
        m21648j();
        invalidateSelf();
    }

    /* renamed from: a */
    public final void m21671a(final View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != C3162R.C3166id.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.f22272r;
            if (weakReference == null || weakReference.get() != viewGroup) {
                m21663b(view);
                final FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(C3162R.C3166id.mtrl_anchor_parent);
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
                this.f22272r = new WeakReference<>(frameLayout);
                frameLayout.post(new Runnable() { // from class: com.google.android.material.badge.BadgeDrawable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BadgeDrawable.this.m21670a(view, frameLayout);
                    }
                });
            }
        }
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    /* renamed from: a */
    public void mo19410a() {
        invalidateSelf();
    }

    /* renamed from: a */
    public void m21678a(int i) {
        this.f22264j.f22287m = i;
        m21648j();
    }

    /* renamed from: a */
    public final void m21668a(@Nullable TextAppearance textAppearance) {
        Context context;
        if (this.f22259e.m20515a() != textAppearance && (context = this.f22257c.get()) != null) {
            this.f22259e.m20510a(textAppearance, context);
            m21648j();
        }
    }

    /* renamed from: a */
    public final void m21675a(@NonNull Context context, @NonNull Rect rect, @NonNull View view) {
        int i = this.f22264j.f22286l + this.f22264j.f22288n;
        int i2 = this.f22264j.f22283i;
        if (i2 == 8388691 || i2 == 8388693) {
            this.f22266l = rect.bottom - i;
        } else {
            this.f22266l = rect.top + i;
        }
        if (m21654g() <= 9) {
            this.f22268n = !m21650i() ? this.f22261g : this.f22262h;
            float f = this.f22268n;
            this.f22270p = f;
            this.f22269o = f;
        } else {
            this.f22268n = this.f22262h;
            this.f22270p = this.f22268n;
            this.f22269o = (this.f22259e.m20508a(m21666b()) / 2.0f) + this.f22263i;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(m21650i() ? C3162R.dimen.mtrl_badge_text_horizontal_edge_offset : C3162R.dimen.mtrl_badge_horizontal_edge_offset);
        int i3 = this.f22264j.f22285k + this.f22264j.f22287m;
        int i4 = this.f22264j.f22283i;
        if (i4 == 8388659 || i4 == 8388691) {
            this.f22265k = ViewCompat.m39591r(view) == 0 ? (rect.left - this.f22269o) + dimensionPixelSize + i3 : ((rect.right + this.f22269o) - dimensionPixelSize) - i3;
        } else {
            this.f22265k = ViewCompat.m39591r(view) == 0 ? ((rect.right + this.f22269o) - dimensionPixelSize) - i3 : (rect.left - this.f22269o) + dimensionPixelSize + i3;
        }
    }

    /* renamed from: a */
    public final void m21672a(Canvas canvas) {
        Rect rect = new Rect();
        String b = m21666b();
        this.f22259e.m20506b().getTextBounds(b, 0, b.length(), rect);
        canvas.drawText(b, this.f22265k, this.f22266l + (rect.height() / 2), this.f22259e.m20506b());
    }
}
