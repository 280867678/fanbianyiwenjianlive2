package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.C4628d;
import com.p381uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1132w;

/* loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements AbstractC4625a {

    /* renamed from: a */
    private int f17816a;

    /* renamed from: b */
    private int f17817b;

    /* renamed from: c */
    private int f17818c;

    /* renamed from: d */
    private int f17819d;

    /* renamed from: e */
    private int f17820e;

    /* renamed from: f */
    private int f17821f;

    /* renamed from: g */
    private Drawable f17822g;

    /* renamed from: h */
    private Drawable f17823h;

    /* renamed from: i */
    private int f17824i;

    /* renamed from: j */
    private int f17825j;

    /* renamed from: k */
    private int f17826k;

    /* renamed from: l */
    private int f17827l;

    /* renamed from: m */
    private int[] f17828m;

    /* renamed from: n */
    private SparseIntArray f17829n;

    /* renamed from: o */
    private C4628d f17830o;

    /* renamed from: p */
    private List<C4627c> f17831p;

    /* renamed from: q */
    private C4628d.C4630b f17832q;

    /* renamed from: com.google.android.flexbox.FlexboxLayout$a */
    /* loaded from: classes.dex */
    public static class C4616a extends ViewGroup.MarginLayoutParams implements AbstractC4626b {
        public static final Parcelable.Creator<C4616a> CREATOR = new C4617a();

        /* renamed from: a */
        private int f17833a;

        /* renamed from: b */
        private float f17834b;

        /* renamed from: c */
        private float f17835c;

        /* renamed from: d */
        private int f17836d;

        /* renamed from: e */
        private float f17837e;

        /* renamed from: f */
        private int f17838f;

        /* renamed from: g */
        private int f17839g;

        /* renamed from: h */
        private int f17840h;

        /* renamed from: i */
        private int f17841i;

        /* renamed from: j */
        private boolean f17842j;

        /* renamed from: com.google.android.flexbox.FlexboxLayout$a$a */
        /* loaded from: classes.dex */
        static class C4617a implements Parcelable.Creator<C4616a> {
            C4617a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4616a createFromParcel(Parcel parcel) {
                return new C4616a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4616a[] newArray(int i) {
                return new C4616a[i];
            }
        }

        public C4616a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17833a = 1;
            this.f17834b = 0.0f;
            this.f17835c = 1.0f;
            this.f17836d = -1;
            this.f17837e = -1.0f;
            this.f17838f = -1;
            this.f17839g = -1;
            this.f17840h = 16777215;
            this.f17841i = 16777215;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4632e.f17939n);
            this.f17833a = obtainStyledAttributes.getInt(C4632e.f17948w, 1);
            this.f17834b = obtainStyledAttributes.getFloat(C4632e.f17942q, 0.0f);
            this.f17835c = obtainStyledAttributes.getFloat(C4632e.f17943r, 1.0f);
            this.f17836d = obtainStyledAttributes.getInt(C4632e.f17940o, -1);
            this.f17837e = obtainStyledAttributes.getFraction(C4632e.f17941p, 1, 1, -1.0f);
            this.f17838f = obtainStyledAttributes.getDimensionPixelSize(C4632e.f17947v, -1);
            this.f17839g = obtainStyledAttributes.getDimensionPixelSize(C4632e.f17946u, -1);
            this.f17840h = obtainStyledAttributes.getDimensionPixelSize(C4632e.f17945t, 16777215);
            this.f17841i = obtainStyledAttributes.getDimensionPixelSize(C4632e.f17944s, 16777215);
            this.f17842j = obtainStyledAttributes.getBoolean(C4632e.f17949x, false);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        protected C4616a(Parcel parcel) {
            super(0, 0);
            boolean z = false;
            this.f17833a = 1;
            this.f17834b = 0.0f;
            this.f17835c = 1.0f;
            this.f17836d = -1;
            this.f17837e = -1.0f;
            this.f17838f = -1;
            this.f17839g = -1;
            this.f17840h = 16777215;
            this.f17841i = 16777215;
            this.f17833a = parcel.readInt();
            this.f17834b = parcel.readFloat();
            this.f17835c = parcel.readFloat();
            this.f17836d = parcel.readInt();
            this.f17837e = parcel.readFloat();
            this.f17838f = parcel.readInt();
            this.f17839g = parcel.readInt();
            this.f17840h = parcel.readInt();
            this.f17841i = parcel.readInt();
            this.f17842j = parcel.readByte() != 0 ? true : z;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public C4616a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f17833a = 1;
            this.f17834b = 0.0f;
            this.f17835c = 1.0f;
            this.f17836d = -1;
            this.f17837e = -1.0f;
            this.f17838f = -1;
            this.f17839g = -1;
            this.f17840h = 16777215;
            this.f17841i = 16777215;
        }

        public C4616a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f17833a = 1;
            this.f17834b = 0.0f;
            this.f17835c = 1.0f;
            this.f17836d = -1;
            this.f17837e = -1.0f;
            this.f17838f = -1;
            this.f17839g = -1;
            this.f17840h = 16777215;
            this.f17841i = 16777215;
        }

        public C4616a(C4616a c4616a) {
            super((ViewGroup.MarginLayoutParams) c4616a);
            this.f17833a = 1;
            this.f17834b = 0.0f;
            this.f17835c = 1.0f;
            this.f17836d = -1;
            this.f17837e = -1.0f;
            this.f17838f = -1;
            this.f17839g = -1;
            this.f17840h = 16777215;
            this.f17841i = 16777215;
            this.f17833a = c4616a.f17833a;
            this.f17834b = c4616a.f17834b;
            this.f17835c = c4616a.f17835c;
            this.f17836d = c4616a.f17836d;
            this.f17837e = c4616a.f17837e;
            this.f17838f = c4616a.f17838f;
            this.f17839g = c4616a.f17839g;
            this.f17840h = c4616a.f17840h;
            this.f17841i = c4616a.f17841i;
            this.f17842j = c4616a.f17842j;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: B */
        public int mo16036B() {
            return this.f17840h;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: a */
        public int mo16037a() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: d */
        public int mo16038d() {
            return this.f17836d;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: e */
        public float mo16040e() {
            return this.f17835c;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: g */
        public int mo16041g() {
            return this.f17838f;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        public int getOrder() {
            return this.f17833a;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: h */
        public void mo16044h(int i) {
            this.f17838f = i;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: i */
        public int mo16045i() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: j */
        public int mo16046j() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: m */
        public int mo16047m() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: n */
        public void mo16048n(int i) {
            this.f17839g = i;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: o */
        public float mo16049o() {
            return this.f17834b;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: r */
        public float mo16050r() {
            return this.f17837e;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: u */
        public int mo16051u() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: w */
        public int mo16052w() {
            return this.f17839g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f17833a);
            parcel.writeFloat(this.f17834b);
            parcel.writeFloat(this.f17835c);
            parcel.writeInt(this.f17836d);
            parcel.writeFloat(this.f17837e);
            parcel.writeInt(this.f17838f);
            parcel.writeInt(this.f17839g);
            parcel.writeInt(this.f17840h);
            parcel.writeInt(this.f17841i);
            parcel.writeByte(this.f17842j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: x */
        public boolean mo16054x() {
            return this.f17842j;
        }

        @Override // com.google.android.flexbox.AbstractC4626b
        /* renamed from: y */
        public int mo16055y() {
            return this.f17841i;
        }
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f17821f = -1;
        this.f17830o = new C4628d(this);
        this.f17831p = new ArrayList();
        this.f17832q = new C4628d.C4630b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4632e.f17926a, i, 0);
        this.f17816a = obtainStyledAttributes.getInt(C4632e.f17932g, 0);
        this.f17817b = obtainStyledAttributes.getInt(C4632e.f17933h, 0);
        this.f17818c = obtainStyledAttributes.getInt(C4632e.f17934i, 0);
        this.f17819d = obtainStyledAttributes.getInt(C4632e.f17928c, 0);
        this.f17820e = obtainStyledAttributes.getInt(C4632e.f17927b, 0);
        this.f17821f = obtainStyledAttributes.getInt(C4632e.f17935j, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(C4632e.f17929d);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(C4632e.f17930e);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(C4632e.f17931f);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = obtainStyledAttributes.getInt(C4632e.f17936k, 0);
        if (i2 != 0) {
            this.f17825j = i2;
            this.f17824i = i2;
        }
        int i3 = obtainStyledAttributes.getInt(C4632e.f17938m, 0);
        if (i3 != 0) {
            this.f17825j = i3;
        }
        int i4 = obtainStyledAttributes.getInt(C4632e.f17937l, 0);
        if (i4 != 0) {
            this.f17824i = i4;
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    private void m20023A() {
        setWillNotDraw(this.f17822g == null && this.f17823h == null);
    }

    /* renamed from: a */
    private boolean m20024a(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f17831p.get(i2).mo16088c() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private boolean m20025g(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View mo16022r = mo16022r(i - i3);
            if (mo16022r != null && mo16022r.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    private void m20026m(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f17831p.size();
        for (int i = 0; i < size; i++) {
            C4627c c4627c = this.f17831p.get(i);
            for (int i2 = 0; i2 < c4627c.f17906h; i2++) {
                int i3 = c4627c.f17913o + i2;
                View mo16022r = mo16022r(i3);
                if (mo16022r != null && mo16022r.getVisibility() != 8) {
                    C4616a c4616a = (C4616a) mo16022r.getLayoutParams();
                    if (m20030s(i3, i2)) {
                        m20029p(canvas, z ? mo16022r.getRight() + ((ViewGroup.MarginLayoutParams) c4616a).rightMargin : (mo16022r.getLeft() - ((ViewGroup.MarginLayoutParams) c4616a).leftMargin) - this.f17827l, c4627c.f17900b, c4627c.f17905g);
                    }
                    if (i2 == c4627c.f17906h - 1 && (this.f17825j & 4) > 0) {
                        m20029p(canvas, z ? (mo16022r.getLeft() - ((ViewGroup.MarginLayoutParams) c4616a).leftMargin) - this.f17827l : mo16022r.getRight() + ((ViewGroup.MarginLayoutParams) c4616a).rightMargin, c4627c.f17900b, c4627c.f17905g);
                    }
                }
            }
            if (m20031t(i)) {
                m20028o(canvas, paddingLeft, z2 ? c4627c.f17902d : c4627c.f17900b - this.f17826k, max);
            }
            if (m20032u(i) && (this.f17824i & 4) > 0) {
                m20028o(canvas, paddingLeft, z2 ? c4627c.f17900b - this.f17826k : c4627c.f17902d, max);
            }
        }
    }

    /* renamed from: n */
    private void m20027n(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f17831p.size();
        for (int i = 0; i < size; i++) {
            C4627c c4627c = this.f17831p.get(i);
            for (int i2 = 0; i2 < c4627c.f17906h; i2++) {
                int i3 = c4627c.f17913o + i2;
                View mo16022r = mo16022r(i3);
                if (mo16022r != null && mo16022r.getVisibility() != 8) {
                    C4616a c4616a = (C4616a) mo16022r.getLayoutParams();
                    if (m20030s(i3, i2)) {
                        m20028o(canvas, c4627c.f17899a, z2 ? mo16022r.getBottom() + ((ViewGroup.MarginLayoutParams) c4616a).bottomMargin : (mo16022r.getTop() - ((ViewGroup.MarginLayoutParams) c4616a).topMargin) - this.f17826k, c4627c.f17905g);
                    }
                    if (i2 == c4627c.f17906h - 1 && (this.f17824i & 4) > 0) {
                        m20028o(canvas, c4627c.f17899a, z2 ? (mo16022r.getTop() - ((ViewGroup.MarginLayoutParams) c4616a).topMargin) - this.f17826k : mo16022r.getBottom() + ((ViewGroup.MarginLayoutParams) c4616a).bottomMargin, c4627c.f17905g);
                    }
                }
            }
            if (m20031t(i)) {
                m20029p(canvas, z ? c4627c.f17901c : c4627c.f17899a - this.f17827l, paddingTop, max);
            }
            if (m20032u(i) && (this.f17825j & 4) > 0) {
                m20029p(canvas, z ? c4627c.f17899a - this.f17827l : c4627c.f17901c, paddingTop, max);
            }
        }
    }

    /* renamed from: o */
    private void m20028o(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f17822g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.f17826k + i2);
        this.f17822g.draw(canvas);
    }

    /* renamed from: p */
    private void m20029p(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f17823h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.f17827l + i, i3 + i2);
        this.f17823h.draw(canvas);
    }

    /* renamed from: s */
    private boolean m20030s(int i, int i2) {
        return m20025g(i, i2) ? mo16016k() ? (this.f17825j & 1) != 0 : (this.f17824i & 1) != 0 : mo16016k() ? (this.f17825j & 2) != 0 : (this.f17824i & 2) != 0;
    }

    /* renamed from: t */
    private boolean m20031t(int i) {
        if (i < 0 || i >= this.f17831p.size()) {
            return false;
        }
        return m20024a(i) ? mo16016k() ? (this.f17824i & 1) != 0 : (this.f17825j & 1) != 0 : mo16016k() ? (this.f17824i & 2) != 0 : (this.f17825j & 2) != 0;
    }

    /* renamed from: u */
    private boolean m20032u(int i) {
        if (i < 0 || i >= this.f17831p.size()) {
            return false;
        }
        for (int i2 = i + 1; i2 < this.f17831p.size(); i2++) {
            if (this.f17831p.get(i2).mo16088c() > 0) {
                return false;
            }
        }
        return mo16016k() ? (this.f17824i & 4) != 0 : (this.f17825j & 4) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0179  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20033v(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        int i5;
        int i6;
        int i7;
        float f4;
        int i8;
        int i9;
        C4616a c4616a;
        C4628d c4628d;
        int round;
        int round2;
        int measuredHeight;
        View view;
        C4627c c4627c;
        int i10;
        int i11;
        int i12;
        int mo16088c;
        int mo16088c2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i13 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f17831p.size();
        int i14 = 0;
        while (i14 < size) {
            C4627c c4627c2 = this.f17831p.get(i14);
            if (m20031t(i14)) {
                int i15 = this.f17826k;
                paddingBottom -= i15;
                paddingTop += i15;
            }
            int i16 = this.f17818c;
            int i17 = 1;
            if (i16 == 0) {
                f = paddingLeft;
                f2 = i13 - paddingRight;
            } else if (i16 == 1) {
                int i18 = c4627c2.f17903e;
                f2 = i18 - paddingLeft;
                f = (i13 - i18) + paddingRight;
            } else if (i16 != 2) {
                if (i16 == 3) {
                    f = paddingLeft;
                    f3 = (i13 - c4627c2.f17903e) / (c4627c2.mo16088c() != 1 ? mo16088c - 1 : 1.0f);
                    f2 = i13 - paddingRight;
                } else if (i16 == 4) {
                    int mo16088c3 = c4627c2.mo16088c();
                    f3 = mo16088c3 != 0 ? (i13 - c4627c2.f17903e) / mo16088c3 : 0.0f;
                    float f5 = f3 / 2.0f;
                    f = paddingLeft + f5;
                    f2 = (i13 - paddingRight) - f5;
                } else if (i16 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f17818c);
                } else {
                    f3 = c4627c2.mo16088c() != 0 ? (i13 - c4627c2.f17903e) / (mo16088c2 + 1) : 0.0f;
                    f = paddingLeft + f3;
                    f2 = (i13 - paddingRight) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i5 = 0;
                while (i5 < c4627c2.f17906h) {
                    int i19 = c4627c2.f17913o + i5;
                    View mo16022r = mo16022r(i19);
                    if (mo16022r == null || mo16022r.getVisibility() == 8) {
                        i6 = paddingLeft;
                        i7 = i5;
                    } else {
                        C4616a c4616a2 = (C4616a) mo16022r.getLayoutParams();
                        float f6 = f + ((ViewGroup.MarginLayoutParams) c4616a2).leftMargin;
                        float f7 = f2 - ((ViewGroup.MarginLayoutParams) c4616a2).rightMargin;
                        if (m20030s(i19, i5)) {
                            int i20 = this.f17827l;
                            float f8 = i20;
                            f6 += f8;
                            i8 = i20;
                            f4 = f7 - f8;
                        } else {
                            f4 = f7;
                            i8 = 0;
                        }
                        if (i5 == c4627c2.f17906h - i17 && (this.f17825j & 4) > 0) {
                            i9 = this.f17827l;
                            if (this.f17817b != 2) {
                                if (z) {
                                    c4628d = this.f17830o;
                                    view = mo16022r;
                                    c4627c = c4627c2;
                                    round = Math.round(f4) - mo16022r.getMeasuredWidth();
                                    i7 = i5;
                                    i10 = paddingBottom - mo16022r.getMeasuredHeight();
                                    i6 = paddingLeft;
                                    c4616a = c4616a2;
                                    round2 = Math.round(f4);
                                } else {
                                    i6 = paddingLeft;
                                    i7 = i5;
                                    c4616a = c4616a2;
                                    c4628d = this.f17830o;
                                    round = Math.round(f6);
                                    i10 = paddingBottom - mo16022r.getMeasuredHeight();
                                    round2 = Math.round(f6) + mo16022r.getMeasuredWidth();
                                    view = mo16022r;
                                    c4627c = c4627c2;
                                }
                                measuredHeight = paddingBottom;
                            } else {
                                i6 = paddingLeft;
                                i7 = i5;
                                c4616a = c4616a2;
                                c4628d = this.f17830o;
                                if (z) {
                                    round = Math.round(f4) - mo16022r.getMeasuredWidth();
                                    round2 = Math.round(f4);
                                } else {
                                    round = Math.round(f6);
                                    round2 = Math.round(f6) + mo16022r.getMeasuredWidth();
                                }
                                measuredHeight = paddingTop + mo16022r.getMeasuredHeight();
                                view = mo16022r;
                                c4627c = c4627c2;
                                i10 = paddingTop;
                            }
                            c4628d.mo16091Q(view, c4627c, round, i10, round2, measuredHeight);
                            f = f6 + mo16022r.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) c4616a).rightMargin;
                            float measuredWidth = f4 - ((mo16022r.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) c4616a).leftMargin);
                            if (!z) {
                                i11 = i9;
                                i12 = i8;
                            } else {
                                i11 = i8;
                                i12 = i9;
                            }
                            c4627c2.mo16089d(mo16022r, i11, 0, i12, 0);
                            f2 = measuredWidth;
                        }
                        i9 = 0;
                        if (this.f17817b != 2) {
                        }
                        c4628d.mo16091Q(view, c4627c, round, i10, round2, measuredHeight);
                        f = f6 + mo16022r.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) c4616a).rightMargin;
                        float measuredWidth2 = f4 - ((mo16022r.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) c4616a).leftMargin);
                        if (!z) {
                        }
                        c4627c2.mo16089d(mo16022r, i11, 0, i12, 0);
                        f2 = measuredWidth2;
                    }
                    i5 = i7 + 1;
                    paddingLeft = i6;
                    i17 = 1;
                }
                int i21 = paddingLeft;
                int i22 = c4627c2.f17905g;
                paddingTop += i22;
                paddingBottom -= i22;
                i14++;
                paddingLeft = i21;
            } else {
                int i23 = c4627c2.f17903e;
                f = paddingLeft + ((i13 - i23) / 2.0f);
                f2 = (i13 - paddingRight) - ((i13 - i23) / 2.0f);
            }
            f3 = 0.0f;
            float max2 = Math.max(f3, 0.0f);
            i5 = 0;
            while (i5 < c4627c2.f17906h) {
            }
            int i212 = paddingLeft;
            int i222 = c4627c2.f17905g;
            paddingTop += i222;
            paddingBottom -= i222;
            i14++;
            paddingLeft = i212;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0177  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20034w(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float f3;
        int i6;
        int i7;
        float f4;
        float f5;
        int i8;
        int i9;
        C4616a c4616a;
        C4628d c4628d;
        boolean z3;
        int round;
        int measuredWidth;
        int round2;
        View view;
        C4627c c4627c;
        int i10;
        int i11;
        int i12;
        int mo16088c;
        int mo16088c2;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i13 = i4 - i2;
        int i14 = (i3 - i) - paddingRight;
        int size = this.f17831p.size();
        for (int i15 = 0; i15 < size; i15++) {
            C4627c c4627c2 = this.f17831p.get(i15);
            if (m20031t(i15)) {
                int i16 = this.f17827l;
                paddingLeft += i16;
                i14 -= i16;
            }
            int i17 = this.f17818c;
            if (i17 == 0) {
                f = paddingTop;
                i5 = i13 - paddingBottom;
            } else if (i17 == 1) {
                int i18 = c4627c2.f17903e;
                f = (i13 - i18) + paddingBottom;
                i5 = i18 - paddingTop;
            } else if (i17 != 2) {
                if (i17 == 3) {
                    f = paddingTop;
                    f3 = (i13 - c4627c2.f17903e) / (c4627c2.mo16088c() != 1 ? mo16088c - 1 : 1.0f);
                    f2 = i13 - paddingBottom;
                } else if (i17 == 4) {
                    int mo16088c3 = c4627c2.mo16088c();
                    f3 = mo16088c3 != 0 ? (i13 - c4627c2.f17903e) / mo16088c3 : 0.0f;
                    float f6 = f3 / 2.0f;
                    f = paddingTop + f6;
                    f2 = (i13 - paddingBottom) - f6;
                } else if (i17 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f17818c);
                } else {
                    f3 = c4627c2.mo16088c() != 0 ? (i13 - c4627c2.f17903e) / (mo16088c2 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i13 - paddingBottom) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < c4627c2.f17906h) {
                    int i19 = c4627c2.f17913o + i6;
                    View mo16022r = mo16022r(i19);
                    if (mo16022r == null || mo16022r.getVisibility() == 8) {
                        i7 = i6;
                    } else {
                        C4616a c4616a2 = (C4616a) mo16022r.getLayoutParams();
                        float f7 = f + ((ViewGroup.MarginLayoutParams) c4616a2).topMargin;
                        float f8 = f2 - ((ViewGroup.MarginLayoutParams) c4616a2).bottomMargin;
                        if (m20030s(i19, i6)) {
                            int i20 = this.f17826k;
                            float f9 = i20;
                            f4 = f7 + f9;
                            i8 = i20;
                            f5 = f8 - f9;
                        } else {
                            f4 = f7;
                            f5 = f8;
                            i8 = 0;
                        }
                        if (i6 == c4627c2.f17906h - 1 && (this.f17824i & 4) > 0) {
                            i9 = this.f17826k;
                            if (z) {
                                i7 = i6;
                                c4616a = c4616a2;
                                c4628d = this.f17830o;
                                z3 = false;
                                if (z2) {
                                    round = Math.round(f5) - mo16022r.getMeasuredHeight();
                                    measuredWidth = paddingLeft + mo16022r.getMeasuredWidth();
                                    round2 = Math.round(f5);
                                } else {
                                    round = Math.round(f4);
                                    measuredWidth = paddingLeft + mo16022r.getMeasuredWidth();
                                    round2 = Math.round(f4) + mo16022r.getMeasuredHeight();
                                }
                                view = mo16022r;
                                c4627c = c4627c2;
                                i10 = paddingLeft;
                            } else if (z2) {
                                c4628d = this.f17830o;
                                z3 = true;
                                view = mo16022r;
                                i7 = i6;
                                c4627c = c4627c2;
                                i10 = i14 - mo16022r.getMeasuredWidth();
                                c4616a = c4616a2;
                                round = Math.round(f5) - mo16022r.getMeasuredHeight();
                                measuredWidth = i14;
                                round2 = Math.round(f5);
                            } else {
                                i7 = i6;
                                c4616a = c4616a2;
                                c4628d = this.f17830o;
                                z3 = true;
                                i10 = i14 - mo16022r.getMeasuredWidth();
                                round = Math.round(f4);
                                round2 = Math.round(f4) + mo16022r.getMeasuredHeight();
                                view = mo16022r;
                                c4627c = c4627c2;
                                measuredWidth = i14;
                            }
                            c4628d.mo16092R(view, c4627c, z3, i10, round, measuredWidth, round2);
                            C4616a c4616a3 = c4616a;
                            float measuredHeight = f4 + mo16022r.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) c4616a3).bottomMargin;
                            float measuredHeight2 = f5 - ((mo16022r.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) c4616a3).topMargin);
                            if (!z2) {
                                i11 = i9;
                                i12 = i8;
                            } else {
                                i11 = i8;
                                i12 = i9;
                            }
                            c4627c2.mo16089d(mo16022r, 0, i11, 0, i12);
                            f = measuredHeight;
                            f2 = measuredHeight2;
                        }
                        i9 = 0;
                        if (z) {
                        }
                        c4628d.mo16092R(view, c4627c, z3, i10, round, measuredWidth, round2);
                        C4616a c4616a32 = c4616a;
                        float measuredHeight3 = f4 + mo16022r.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) c4616a32).bottomMargin;
                        float measuredHeight22 = f5 - ((mo16022r.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) c4616a32).topMargin);
                        if (!z2) {
                        }
                        c4627c2.mo16089d(mo16022r, 0, i11, 0, i12);
                        f = measuredHeight3;
                        f2 = measuredHeight22;
                    }
                    i6 = i7 + 1;
                }
                int i21 = c4627c2.f17905g;
                paddingLeft += i21;
                i14 -= i21;
            } else {
                int i22 = c4627c2.f17903e;
                f2 = (i13 - paddingBottom) - ((i13 - i22) / 2.0f);
                f = paddingTop + ((i13 - i22) / 2.0f);
                f3 = 0.0f;
                float max2 = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < c4627c2.f17906h) {
                }
                int i212 = c4627c2.f17905g;
                paddingLeft += i212;
                i14 -= i212;
            }
            f2 = i5;
            f3 = 0.0f;
            float max22 = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < c4627c2.f17906h) {
            }
            int i2122 = c4627c2.f17905g;
            paddingLeft += i2122;
            i14 -= i2122;
        }
    }

    /* renamed from: x */
    private void m20035x(int i, int i2) {
        this.f17831p.clear();
        this.f17832q.mo16114a();
        this.f17830o.mo16097c(this.f17832q, i, i2);
        this.f17831p = this.f17832q.f17922a;
        this.f17830o.mo16107p(i, i2);
        if (this.f17819d == 3) {
            for (C4627c c4627c : this.f17831p) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < c4627c.f17906h; i4++) {
                    View mo16022r = mo16022r(c4627c.f17913o + i4);
                    if (mo16022r != null && mo16022r.getVisibility() != 8) {
                        C4616a c4616a = (C4616a) mo16022r.getLayoutParams();
                        i3 = Math.max(i3, this.f17817b != 2 ? mo16022r.getMeasuredHeight() + Math.max(c4627c.f17910l - mo16022r.getBaseline(), ((ViewGroup.MarginLayoutParams) c4616a).topMargin) + ((ViewGroup.MarginLayoutParams) c4616a).bottomMargin : mo16022r.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4616a).topMargin + Math.max((c4627c.f17910l - mo16022r.getMeasuredHeight()) + mo16022r.getBaseline(), ((ViewGroup.MarginLayoutParams) c4616a).bottomMargin));
                    }
                }
                c4627c.f17905g = i3;
            }
        }
        this.f17830o.mo16106o(i, i2, getPaddingTop() + getPaddingBottom());
        this.f17830o.mo16094X();
        m20037z(this.f17816a, i, i2, this.f17832q.f17923b);
    }

    /* renamed from: y */
    private void m20036y(int i, int i2) {
        this.f17831p.clear();
        this.f17832q.mo16114a();
        this.f17830o.mo16100f(this.f17832q, i, i2);
        this.f17831p = this.f17832q.f17922a;
        this.f17830o.mo16107p(i, i2);
        this.f17830o.mo16106o(i, i2, getPaddingLeft() + getPaddingRight());
        this.f17830o.mo16094X();
        m20037z(this.f17816a, i, i2, this.f17832q.f17923b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
        if (r1 < r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
        if (r3 < r9) goto L25;
     */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20037z(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int i5;
        int i6;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else if (i != 2 && i != 3) {
            throw new IllegalArgumentException("Invalid flex direction: " + i);
        } else {
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size >= largestMainSize) {
                size = largestMainSize;
                i5 = View.resolveSizeAndState(size, i2, i4);
            }
            i4 = View.combineMeasuredStates(i4, 16777216);
            i5 = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            i5 = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode != 1073741824) {
            throw new IllegalStateException("Unknown width mode is set: " + mode);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 >= sumOfCrossSize) {
                size2 = sumOfCrossSize;
                i6 = View.resolveSizeAndState(size2, i3, i4);
            }
            i4 = View.combineMeasuredStates(i4, LogType.UNEXP);
            i6 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            i6 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 != 1073741824) {
            throw new IllegalStateException("Unknown height mode is set: " + mode2);
        }
        setMeasuredDimension(i5, i6);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.f17829n == null) {
            this.f17829n = new SparseIntArray(getChildCount());
        }
        this.f17828m = this.f17830o.mo16105n(view, i, layoutParams, this.f17829n);
        super.addView(view, i, layoutParams);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: b */
    public void mo15990b(View view, int i, int i2, C4627c c4627c) {
        int i3;
        int i4;
        if (m20030s(i, i2)) {
            if (mo16016k()) {
                i3 = c4627c.f17903e;
                i4 = this.f17827l;
            } else {
                i3 = c4627c.f17903e;
                i4 = this.f17826k;
            }
            c4627c.f17903e = i3 + i4;
            c4627c.f17904f += i4;
        }
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: c */
    public void mo15991c(C4627c c4627c) {
        int i;
        int i2;
        if (mo16016k()) {
            if ((this.f17825j & 4) <= 0) {
                return;
            }
            i = c4627c.f17903e;
            i2 = this.f17827l;
        } else if ((this.f17824i & 4) <= 0) {
            return;
        } else {
            i = c4627c.f17903e;
            i2 = this.f17826k;
        }
        c4627c.f17903e = i + i2;
        c4627c.f17904f += i2;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4616a;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: d */
    public View mo15993d(int i) {
        return mo16022r(i);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: e */
    public int mo15994e(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: f */
    public void mo15995f(int i, View view) {
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4616a ? new C4616a((C4616a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4616a((ViewGroup.MarginLayoutParams) layoutParams) : new C4616a(layoutParams);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getAlignContent() {
        return this.f17820e;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getAlignItems() {
        return this.f17819d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f17822g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f17823h;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getFlexDirection() {
        return this.f17816a;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<C4627c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f17831p.size());
        for (C4627c c4627c : this.f17831p) {
            if (c4627c.mo16088c() != 0) {
                arrayList.add(c4627c);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public List<C4627c> getFlexLinesInternal() {
        return this.f17831p;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getFlexWrap() {
        return this.f17817b;
    }

    public int getJustifyContent() {
        return this.f17818c;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getLargestMainSize() {
        int i = Integer.MIN_VALUE;
        for (C4627c c4627c : this.f17831p) {
            i = Math.max(i, c4627c.f17903e);
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getMaxLine() {
        return this.f17821f;
    }

    public int getShowDividerHorizontal() {
        return this.f17824i;
    }

    public int getShowDividerVertical() {
        return this.f17825j;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public int getSumOfCrossSize() {
        int size = this.f17831p.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C4627c c4627c = this.f17831p.get(i2);
            if (m20031t(i2)) {
                i += mo16016k() ? this.f17826k : this.f17827l;
            }
            if (m20032u(i2)) {
                i += mo16016k() ? this.f17826k : this.f17827l;
            }
            i += c4627c.f17905g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: h */
    public View mo16013h(int i) {
        return getChildAt(i);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: i */
    public int mo16014i(View view, int i, int i2) {
        int i3;
        int i4 = 0;
        if (mo16016k()) {
            if (m20030s(i, i2)) {
                i4 = 0 + this.f17827l;
            }
            if ((this.f17825j & 4) <= 0) {
                return i4;
            }
            i3 = this.f17827l;
        } else {
            if (m20030s(i, i2)) {
                i4 = 0 + this.f17826k;
            }
            if ((this.f17824i & 4) <= 0) {
                return i4;
            }
            i3 = this.f17826k;
        }
        return i4 + i3;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: j */
    public int mo16015j(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: k */
    public boolean mo16016k() {
        int i = this.f17816a;
        return i == 0 || i == 1;
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    /* renamed from: l */
    public int mo16017l(View view) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0047, code lost:
        if (r6.f17817b == 2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0053, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0051, code lost:
        if (r6.f17817b == 2) goto L39;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDraw(Canvas canvas) {
        boolean z;
        if (this.f17823h == null && this.f17822g == null) {
            return;
        }
        if (this.f17824i == 0 && this.f17825j == 0) {
            return;
        }
        int m6249B = C1132w.m6249B(this);
        int i = this.f17816a;
        boolean z2 = false;
        boolean z3 = true;
        if (i == 0) {
            z = m6249B == 1;
        } else if (i != 1) {
            if (i == 2) {
                if (m6249B != 1) {
                    z3 = false;
                }
                if (this.f17817b == 2) {
                    z3 = !z3;
                }
                m20027n(canvas, z3, false);
                return;
            } else if (i != 3) {
                return;
            } else {
                if (m6249B == 1) {
                    z2 = true;
                }
                if (this.f17817b == 2) {
                    z2 = !z2;
                }
                m20027n(canvas, z2, true);
                return;
            }
        } else {
            z = m6249B != 1;
        }
        m20026m(canvas, z, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
        if (r0 != 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0052, code lost:
        if (r0 == 1) goto L31;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        boolean z4;
        int m6249B = C1132w.m6249B(this);
        int i5 = this.f17816a;
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    if (m6249B == 1) {
                        z5 = true;
                    }
                    z3 = this.f17817b == 2 ? !z5 : z5;
                    z4 = false;
                } else if (i5 != 3) {
                    throw new IllegalStateException("Invalid flex direction is set: " + this.f17816a);
                } else {
                    if (m6249B == 1) {
                        z5 = true;
                    }
                    z3 = this.f17817b == 2 ? !z5 : z5;
                    z4 = true;
                }
                m20034w(z3, z4, i, i2, i3, i4);
                return;
            }
        }
        m20033v(z2, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f17829n == null) {
            this.f17829n = new SparseIntArray(getChildCount());
        }
        if (this.f17830o.mo16090O(this.f17829n)) {
            this.f17828m = this.f17830o.mo16104m(this.f17829n);
        }
        int i3 = this.f17816a;
        if (i3 == 0 || i3 == 1) {
            m20035x(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            m20036y(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f17816a);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: q */
    public C4616a generateLayoutParams(AttributeSet attributeSet) {
        return new C4616a(getContext(), attributeSet);
    }

    /* renamed from: r */
    public View mo16022r(int i) {
        if (i >= 0) {
            int[] iArr = this.f17828m;
            if (i < iArr.length) {
                return getChildAt(iArr[i]);
            }
            return null;
        }
        return null;
    }

    public void setAlignContent(int i) {
        if (this.f17820e != i) {
            this.f17820e = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.f17819d != i) {
            this.f17819d = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f17822g) {
            return;
        }
        this.f17822g = drawable;
        this.f17826k = drawable != null ? drawable.getIntrinsicHeight() : 0;
        m20023A();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f17823h) {
            return;
        }
        this.f17823h = drawable;
        this.f17827l = drawable != null ? drawable.getIntrinsicWidth() : 0;
        m20023A();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.f17816a != i) {
            this.f17816a = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC4625a
    public void setFlexLines(List<C4627c> list) {
        this.f17831p = list;
    }

    public void setFlexWrap(int i) {
        if (this.f17817b != i) {
            this.f17817b = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.f17818c != i) {
            this.f17818c = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.f17821f != i) {
            this.f17821f = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.f17824i) {
            this.f17824i = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.f17825j) {
            this.f17825j = i;
            requestLayout();
        }
    }
}
