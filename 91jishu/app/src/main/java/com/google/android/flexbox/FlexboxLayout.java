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
import com.google.android.flexbox.C4650d;
import com.p380uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1150w;

/* loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements AbstractC4647a {

    /* renamed from: a */
    private int f17829a;

    /* renamed from: b */
    private int f17830b;

    /* renamed from: c */
    private int f17831c;

    /* renamed from: d */
    private int f17832d;

    /* renamed from: e */
    private int f17833e;

    /* renamed from: f */
    private int f17834f;

    /* renamed from: g */
    private Drawable f17835g;

    /* renamed from: h */
    private Drawable f17836h;

    /* renamed from: i */
    private int f17837i;

    /* renamed from: j */
    private int f17838j;

    /* renamed from: k */
    private int f17839k;

    /* renamed from: l */
    private int f17840l;

    /* renamed from: m */
    private int[] f17841m;

    /* renamed from: n */
    private SparseIntArray f17842n;

    /* renamed from: o */
    private C4650d f17843o;

    /* renamed from: p */
    private List<C4649c> f17844p;

    /* renamed from: q */
    private C4650d.C4652b f17845q;

    /* renamed from: com.google.android.flexbox.FlexboxLayout$a */
    /* loaded from: classes.dex */
    public static class C4638a extends ViewGroup.MarginLayoutParams implements AbstractC4648b {
        public static final Parcelable.Creator<C4638a> CREATOR = new C4639a();

        /* renamed from: a */
        private int f17846a;

        /* renamed from: b */
        private float f17847b;

        /* renamed from: c */
        private float f17848c;

        /* renamed from: d */
        private int f17849d;

        /* renamed from: e */
        private float f17850e;

        /* renamed from: f */
        private int f17851f;

        /* renamed from: g */
        private int f17852g;

        /* renamed from: h */
        private int f17853h;

        /* renamed from: i */
        private int f17854i;

        /* renamed from: j */
        private boolean f17855j;

        /* renamed from: com.google.android.flexbox.FlexboxLayout$a$a */
        /* loaded from: classes.dex */
        static class C4639a implements Parcelable.Creator<C4638a> {
            C4639a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4638a createFromParcel(Parcel parcel) {
                return new C4638a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4638a[] newArray(int i) {
                return new C4638a[i];
            }
        }

        public C4638a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17846a = 1;
            this.f17847b = 0.0f;
            this.f17848c = 1.0f;
            this.f17849d = -1;
            this.f17850e = -1.0f;
            this.f17851f = -1;
            this.f17852g = -1;
            this.f17853h = 16777215;
            this.f17854i = 16777215;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4654e.f17952n);
            this.f17846a = obtainStyledAttributes.getInt(C4654e.f17961w, 1);
            this.f17847b = obtainStyledAttributes.getFloat(C4654e.f17955q, 0.0f);
            this.f17848c = obtainStyledAttributes.getFloat(C4654e.f17956r, 1.0f);
            this.f17849d = obtainStyledAttributes.getInt(C4654e.f17953o, -1);
            this.f17850e = obtainStyledAttributes.getFraction(C4654e.f17954p, 1, 1, -1.0f);
            this.f17851f = obtainStyledAttributes.getDimensionPixelSize(C4654e.f17960v, -1);
            this.f17852g = obtainStyledAttributes.getDimensionPixelSize(C4654e.f17959u, -1);
            this.f17853h = obtainStyledAttributes.getDimensionPixelSize(C4654e.f17958t, 16777215);
            this.f17854i = obtainStyledAttributes.getDimensionPixelSize(C4654e.f17957s, 16777215);
            this.f17855j = obtainStyledAttributes.getBoolean(C4654e.f17962x, false);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        protected C4638a(Parcel parcel) {
            super(0, 0);
            boolean z = false;
            this.f17846a = 1;
            this.f17847b = 0.0f;
            this.f17848c = 1.0f;
            this.f17849d = -1;
            this.f17850e = -1.0f;
            this.f17851f = -1;
            this.f17852g = -1;
            this.f17853h = 16777215;
            this.f17854i = 16777215;
            this.f17846a = parcel.readInt();
            this.f17847b = parcel.readFloat();
            this.f17848c = parcel.readFloat();
            this.f17849d = parcel.readInt();
            this.f17850e = parcel.readFloat();
            this.f17851f = parcel.readInt();
            this.f17852g = parcel.readInt();
            this.f17853h = parcel.readInt();
            this.f17854i = parcel.readInt();
            this.f17855j = parcel.readByte() != 0 ? true : z;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public C4638a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f17846a = 1;
            this.f17847b = 0.0f;
            this.f17848c = 1.0f;
            this.f17849d = -1;
            this.f17850e = -1.0f;
            this.f17851f = -1;
            this.f17852g = -1;
            this.f17853h = 16777215;
            this.f17854i = 16777215;
        }

        public C4638a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f17846a = 1;
            this.f17847b = 0.0f;
            this.f17848c = 1.0f;
            this.f17849d = -1;
            this.f17850e = -1.0f;
            this.f17851f = -1;
            this.f17852g = -1;
            this.f17853h = 16777215;
            this.f17854i = 16777215;
        }

        public C4638a(C4638a c4638a) {
            super((ViewGroup.MarginLayoutParams) c4638a);
            this.f17846a = 1;
            this.f17847b = 0.0f;
            this.f17848c = 1.0f;
            this.f17849d = -1;
            this.f17850e = -1.0f;
            this.f17851f = -1;
            this.f17852g = -1;
            this.f17853h = 16777215;
            this.f17854i = 16777215;
            this.f17846a = c4638a.f17846a;
            this.f17847b = c4638a.f17847b;
            this.f17848c = c4638a.f17848c;
            this.f17849d = c4638a.f17849d;
            this.f17850e = c4638a.f17850e;
            this.f17851f = c4638a.f17851f;
            this.f17852g = c4638a.f17852g;
            this.f17853h = c4638a.f17853h;
            this.f17854i = c4638a.f17854i;
            this.f17855j = c4638a.f17855j;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: B */
        public int mo10602B() {
            return this.f17853h;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: a */
        public int mo10601a() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: d */
        public int mo10600d() {
            return this.f17849d;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: e */
        public float mo10599e() {
            return this.f17848c;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: g */
        public int mo10598g() {
            return this.f17851f;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        public int getOrder() {
            return this.f17846a;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: h */
        public void mo10597h(int i) {
            this.f17851f = i;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: i */
        public int mo10596i() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: j */
        public int mo10595j() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: m */
        public int mo10594m() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: n */
        public void mo10593n(int i) {
            this.f17852g = i;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: o */
        public float mo10592o() {
            return this.f17847b;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: r */
        public float mo10591r() {
            return this.f17850e;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: u */
        public int mo10590u() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: w */
        public int mo10589w() {
            return this.f17852g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f17846a);
            parcel.writeFloat(this.f17847b);
            parcel.writeFloat(this.f17848c);
            parcel.writeInt(this.f17849d);
            parcel.writeFloat(this.f17850e);
            parcel.writeInt(this.f17851f);
            parcel.writeInt(this.f17852g);
            parcel.writeInt(this.f17853h);
            parcel.writeInt(this.f17854i);
            parcel.writeByte(this.f17855j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: x */
        public boolean mo10588x() {
            return this.f17855j;
        }

        @Override // com.google.android.flexbox.AbstractC4648b
        /* renamed from: y */
        public int mo10587y() {
            return this.f17854i;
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
        this.f17834f = -1;
        this.f17843o = new C4650d(this);
        this.f17844p = new ArrayList();
        this.f17845q = new C4650d.C4652b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4654e.f17939a, i, 0);
        this.f17829a = obtainStyledAttributes.getInt(C4654e.f17945g, 0);
        this.f17830b = obtainStyledAttributes.getInt(C4654e.f17946h, 0);
        this.f17831c = obtainStyledAttributes.getInt(C4654e.f17947i, 0);
        this.f17832d = obtainStyledAttributes.getInt(C4654e.f17941c, 0);
        this.f17833e = obtainStyledAttributes.getInt(C4654e.f17940b, 0);
        this.f17834f = obtainStyledAttributes.getInt(C4654e.f17948j, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(C4654e.f17942d);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(C4654e.f17943e);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(C4654e.f17944f);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = obtainStyledAttributes.getInt(C4654e.f17949k, 0);
        if (i2 != 0) {
            this.f17838j = i2;
            this.f17837i = i2;
        }
        int i3 = obtainStyledAttributes.getInt(C4654e.f17951m, 0);
        if (i3 != 0) {
            this.f17838j = i3;
        }
        int i4 = obtainStyledAttributes.getInt(C4654e.f17950l, 0);
        if (i4 != 0) {
            this.f17837i = i4;
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    private void m10759A() {
        setWillNotDraw(this.f17835g == null && this.f17836h == null);
    }

    /* renamed from: a */
    private boolean m10758a(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f17844p.get(i2).m10584c() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private boolean m10757g(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View m10751r = m10751r(i - i3);
            if (m10751r != null && m10751r.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    private void m10756m(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f17844p.size();
        for (int i = 0; i < size; i++) {
            C4649c c4649c = this.f17844p.get(i);
            for (int i2 = 0; i2 < c4649c.f17919h; i2++) {
                int i3 = c4649c.f17926o + i2;
                View m10751r = m10751r(i3);
                if (m10751r != null && m10751r.getVisibility() != 8) {
                    C4638a c4638a = (C4638a) m10751r.getLayoutParams();
                    if (m10750s(i3, i2)) {
                        m10753p(canvas, z ? m10751r.getRight() + ((ViewGroup.MarginLayoutParams) c4638a).rightMargin : (m10751r.getLeft() - ((ViewGroup.MarginLayoutParams) c4638a).leftMargin) - this.f17840l, c4649c.f17913b, c4649c.f17918g);
                    }
                    if (i2 == c4649c.f17919h - 1 && (this.f17838j & 4) > 0) {
                        m10753p(canvas, z ? (m10751r.getLeft() - ((ViewGroup.MarginLayoutParams) c4638a).leftMargin) - this.f17840l : m10751r.getRight() + ((ViewGroup.MarginLayoutParams) c4638a).rightMargin, c4649c.f17913b, c4649c.f17918g);
                    }
                }
            }
            if (m10749t(i)) {
                m10754o(canvas, paddingLeft, z2 ? c4649c.f17915d : c4649c.f17913b - this.f17839k, max);
            }
            if (m10748u(i) && (this.f17837i & 4) > 0) {
                m10754o(canvas, paddingLeft, z2 ? c4649c.f17913b - this.f17839k : c4649c.f17915d, max);
            }
        }
    }

    /* renamed from: n */
    private void m10755n(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f17844p.size();
        for (int i = 0; i < size; i++) {
            C4649c c4649c = this.f17844p.get(i);
            for (int i2 = 0; i2 < c4649c.f17919h; i2++) {
                int i3 = c4649c.f17926o + i2;
                View m10751r = m10751r(i3);
                if (m10751r != null && m10751r.getVisibility() != 8) {
                    C4638a c4638a = (C4638a) m10751r.getLayoutParams();
                    if (m10750s(i3, i2)) {
                        m10754o(canvas, c4649c.f17912a, z2 ? m10751r.getBottom() + ((ViewGroup.MarginLayoutParams) c4638a).bottomMargin : (m10751r.getTop() - ((ViewGroup.MarginLayoutParams) c4638a).topMargin) - this.f17839k, c4649c.f17918g);
                    }
                    if (i2 == c4649c.f17919h - 1 && (this.f17837i & 4) > 0) {
                        m10754o(canvas, c4649c.f17912a, z2 ? (m10751r.getTop() - ((ViewGroup.MarginLayoutParams) c4638a).topMargin) - this.f17839k : m10751r.getBottom() + ((ViewGroup.MarginLayoutParams) c4638a).bottomMargin, c4649c.f17918g);
                    }
                }
            }
            if (m10749t(i)) {
                m10753p(canvas, z ? c4649c.f17914c : c4649c.f17912a - this.f17840l, paddingTop, max);
            }
            if (m10748u(i) && (this.f17838j & 4) > 0) {
                m10753p(canvas, z ? c4649c.f17912a - this.f17840l : c4649c.f17914c, paddingTop, max);
            }
        }
    }

    /* renamed from: o */
    private void m10754o(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f17835g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.f17839k + i2);
        this.f17835g.draw(canvas);
    }

    /* renamed from: p */
    private void m10753p(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f17836h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.f17840l + i, i3 + i2);
        this.f17836h.draw(canvas);
    }

    /* renamed from: s */
    private boolean m10750s(int i, int i2) {
        return m10757g(i, i2) ? mo10604k() ? (this.f17838j & 1) != 0 : (this.f17837i & 1) != 0 : mo10604k() ? (this.f17838j & 2) != 0 : (this.f17837i & 2) != 0;
    }

    /* renamed from: t */
    private boolean m10749t(int i) {
        if (i < 0 || i >= this.f17844p.size()) {
            return false;
        }
        return m10758a(i) ? mo10604k() ? (this.f17837i & 1) != 0 : (this.f17838j & 1) != 0 : mo10604k() ? (this.f17837i & 2) != 0 : (this.f17838j & 2) != 0;
    }

    /* renamed from: u */
    private boolean m10748u(int i) {
        if (i < 0 || i >= this.f17844p.size()) {
            return false;
        }
        for (int i2 = i + 1; i2 < this.f17844p.size(); i2++) {
            if (this.f17844p.get(i2).m10584c() > 0) {
                return false;
            }
        }
        return mo10604k() ? (this.f17837i & 4) != 0 : (this.f17838j & 4) != 0;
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
    private void m10747v(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        int i5;
        int i6;
        int i7;
        float f4;
        int i8;
        int i9;
        C4638a c4638a;
        C4650d c4650d;
        int round;
        int round2;
        int measuredHeight;
        View view;
        C4649c c4649c;
        int i10;
        int i11;
        int i12;
        int m10584c;
        int m10584c2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i13 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f17844p.size();
        int i14 = 0;
        while (i14 < size) {
            C4649c c4649c2 = this.f17844p.get(i14);
            if (m10749t(i14)) {
                int i15 = this.f17839k;
                paddingBottom -= i15;
                paddingTop += i15;
            }
            int i16 = this.f17831c;
            int i17 = 1;
            if (i16 == 0) {
                f = paddingLeft;
                f2 = i13 - paddingRight;
            } else if (i16 == 1) {
                int i18 = c4649c2.f17916e;
                f2 = i18 - paddingLeft;
                f = (i13 - i18) + paddingRight;
            } else if (i16 != 2) {
                if (i16 == 3) {
                    f = paddingLeft;
                    f3 = (i13 - c4649c2.f17916e) / (c4649c2.m10584c() != 1 ? m10584c - 1 : 1.0f);
                    f2 = i13 - paddingRight;
                } else if (i16 == 4) {
                    int m10584c3 = c4649c2.m10584c();
                    f3 = m10584c3 != 0 ? (i13 - c4649c2.f17916e) / m10584c3 : 0.0f;
                    float f5 = f3 / 2.0f;
                    f = paddingLeft + f5;
                    f2 = (i13 - paddingRight) - f5;
                } else if (i16 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f17831c);
                } else {
                    f3 = c4649c2.m10584c() != 0 ? (i13 - c4649c2.f17916e) / (m10584c2 + 1) : 0.0f;
                    f = paddingLeft + f3;
                    f2 = (i13 - paddingRight) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i5 = 0;
                while (i5 < c4649c2.f17919h) {
                    int i19 = c4649c2.f17926o + i5;
                    View m10751r = m10751r(i19);
                    if (m10751r == null || m10751r.getVisibility() == 8) {
                        i6 = paddingLeft;
                        i7 = i5;
                    } else {
                        C4638a c4638a2 = (C4638a) m10751r.getLayoutParams();
                        float f6 = f + ((ViewGroup.MarginLayoutParams) c4638a2).leftMargin;
                        float f7 = f2 - ((ViewGroup.MarginLayoutParams) c4638a2).rightMargin;
                        if (m10750s(i19, i5)) {
                            int i20 = this.f17840l;
                            float f8 = i20;
                            f6 += f8;
                            i8 = i20;
                            f4 = f7 - f8;
                        } else {
                            f4 = f7;
                            i8 = 0;
                        }
                        if (i5 == c4649c2.f17919h - i17 && (this.f17838j & 4) > 0) {
                            i9 = this.f17840l;
                            if (this.f17830b != 2) {
                                if (z) {
                                    c4650d = this.f17843o;
                                    view = m10751r;
                                    c4649c = c4649c2;
                                    round = Math.round(f4) - m10751r.getMeasuredWidth();
                                    i7 = i5;
                                    i10 = paddingBottom - m10751r.getMeasuredHeight();
                                    i6 = paddingLeft;
                                    c4638a = c4638a2;
                                    round2 = Math.round(f4);
                                } else {
                                    i6 = paddingLeft;
                                    i7 = i5;
                                    c4638a = c4638a2;
                                    c4650d = this.f17843o;
                                    round = Math.round(f6);
                                    i10 = paddingBottom - m10751r.getMeasuredHeight();
                                    round2 = Math.round(f6) + m10751r.getMeasuredWidth();
                                    view = m10751r;
                                    c4649c = c4649c2;
                                }
                                measuredHeight = paddingBottom;
                            } else {
                                i6 = paddingLeft;
                                i7 = i5;
                                c4638a = c4638a2;
                                c4650d = this.f17843o;
                                if (z) {
                                    round = Math.round(f4) - m10751r.getMeasuredWidth();
                                    round2 = Math.round(f4);
                                } else {
                                    round = Math.round(f6);
                                    round2 = Math.round(f6) + m10751r.getMeasuredWidth();
                                }
                                measuredHeight = paddingTop + m10751r.getMeasuredHeight();
                                view = m10751r;
                                c4649c = c4649c2;
                                i10 = paddingTop;
                            }
                            c4650d.m10566Q(view, c4649c, round, i10, round2, measuredHeight);
                            f = f6 + m10751r.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) c4638a).rightMargin;
                            float measuredWidth = f4 - ((m10751r.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) c4638a).leftMargin);
                            if (!z) {
                                i11 = i9;
                                i12 = i8;
                            } else {
                                i11 = i8;
                                i12 = i9;
                            }
                            c4649c2.m10583d(m10751r, i11, 0, i12, 0);
                            f2 = measuredWidth;
                        }
                        i9 = 0;
                        if (this.f17830b != 2) {
                        }
                        c4650d.m10566Q(view, c4649c, round, i10, round2, measuredHeight);
                        f = f6 + m10751r.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) c4638a).rightMargin;
                        float measuredWidth2 = f4 - ((m10751r.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) c4638a).leftMargin);
                        if (!z) {
                        }
                        c4649c2.m10583d(m10751r, i11, 0, i12, 0);
                        f2 = measuredWidth2;
                    }
                    i5 = i7 + 1;
                    paddingLeft = i6;
                    i17 = 1;
                }
                int i21 = paddingLeft;
                int i22 = c4649c2.f17918g;
                paddingTop += i22;
                paddingBottom -= i22;
                i14++;
                paddingLeft = i21;
            } else {
                int i23 = c4649c2.f17916e;
                f = paddingLeft + ((i13 - i23) / 2.0f);
                f2 = (i13 - paddingRight) - ((i13 - i23) / 2.0f);
            }
            f3 = 0.0f;
            float max2 = Math.max(f3, 0.0f);
            i5 = 0;
            while (i5 < c4649c2.f17919h) {
            }
            int i212 = paddingLeft;
            int i222 = c4649c2.f17918g;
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
    private void m10746w(boolean z, boolean z2, int i, int i2, int i3, int i4) {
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
        C4638a c4638a;
        C4650d c4650d;
        boolean z3;
        int round;
        int measuredWidth;
        int round2;
        View view;
        C4649c c4649c;
        int i10;
        int i11;
        int i12;
        int m10584c;
        int m10584c2;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i13 = i4 - i2;
        int i14 = (i3 - i) - paddingRight;
        int size = this.f17844p.size();
        for (int i15 = 0; i15 < size; i15++) {
            C4649c c4649c2 = this.f17844p.get(i15);
            if (m10749t(i15)) {
                int i16 = this.f17840l;
                paddingLeft += i16;
                i14 -= i16;
            }
            int i17 = this.f17831c;
            if (i17 == 0) {
                f = paddingTop;
                i5 = i13 - paddingBottom;
            } else if (i17 == 1) {
                int i18 = c4649c2.f17916e;
                f = (i13 - i18) + paddingBottom;
                i5 = i18 - paddingTop;
            } else if (i17 != 2) {
                if (i17 == 3) {
                    f = paddingTop;
                    f3 = (i13 - c4649c2.f17916e) / (c4649c2.m10584c() != 1 ? m10584c - 1 : 1.0f);
                    f2 = i13 - paddingBottom;
                } else if (i17 == 4) {
                    int m10584c3 = c4649c2.m10584c();
                    f3 = m10584c3 != 0 ? (i13 - c4649c2.f17916e) / m10584c3 : 0.0f;
                    float f6 = f3 / 2.0f;
                    f = paddingTop + f6;
                    f2 = (i13 - paddingBottom) - f6;
                } else if (i17 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f17831c);
                } else {
                    f3 = c4649c2.m10584c() != 0 ? (i13 - c4649c2.f17916e) / (m10584c2 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i13 - paddingBottom) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < c4649c2.f17919h) {
                    int i19 = c4649c2.f17926o + i6;
                    View m10751r = m10751r(i19);
                    if (m10751r == null || m10751r.getVisibility() == 8) {
                        i7 = i6;
                    } else {
                        C4638a c4638a2 = (C4638a) m10751r.getLayoutParams();
                        float f7 = f + ((ViewGroup.MarginLayoutParams) c4638a2).topMargin;
                        float f8 = f2 - ((ViewGroup.MarginLayoutParams) c4638a2).bottomMargin;
                        if (m10750s(i19, i6)) {
                            int i20 = this.f17839k;
                            float f9 = i20;
                            f4 = f7 + f9;
                            i8 = i20;
                            f5 = f8 - f9;
                        } else {
                            f4 = f7;
                            f5 = f8;
                            i8 = 0;
                        }
                        if (i6 == c4649c2.f17919h - 1 && (this.f17837i & 4) > 0) {
                            i9 = this.f17839k;
                            if (z) {
                                i7 = i6;
                                c4638a = c4638a2;
                                c4650d = this.f17843o;
                                z3 = false;
                                if (z2) {
                                    round = Math.round(f5) - m10751r.getMeasuredHeight();
                                    measuredWidth = paddingLeft + m10751r.getMeasuredWidth();
                                    round2 = Math.round(f5);
                                } else {
                                    round = Math.round(f4);
                                    measuredWidth = paddingLeft + m10751r.getMeasuredWidth();
                                    round2 = Math.round(f4) + m10751r.getMeasuredHeight();
                                }
                                view = m10751r;
                                c4649c = c4649c2;
                                i10 = paddingLeft;
                            } else if (z2) {
                                c4650d = this.f17843o;
                                z3 = true;
                                view = m10751r;
                                i7 = i6;
                                c4649c = c4649c2;
                                i10 = i14 - m10751r.getMeasuredWidth();
                                c4638a = c4638a2;
                                round = Math.round(f5) - m10751r.getMeasuredHeight();
                                measuredWidth = i14;
                                round2 = Math.round(f5);
                            } else {
                                i7 = i6;
                                c4638a = c4638a2;
                                c4650d = this.f17843o;
                                z3 = true;
                                i10 = i14 - m10751r.getMeasuredWidth();
                                round = Math.round(f4);
                                round2 = Math.round(f4) + m10751r.getMeasuredHeight();
                                view = m10751r;
                                c4649c = c4649c2;
                                measuredWidth = i14;
                            }
                            c4650d.m10565R(view, c4649c, z3, i10, round, measuredWidth, round2);
                            C4638a c4638a3 = c4638a;
                            float measuredHeight = f4 + m10751r.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) c4638a3).bottomMargin;
                            float measuredHeight2 = f5 - ((m10751r.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) c4638a3).topMargin);
                            if (!z2) {
                                i11 = i9;
                                i12 = i8;
                            } else {
                                i11 = i8;
                                i12 = i9;
                            }
                            c4649c2.m10583d(m10751r, 0, i11, 0, i12);
                            f = measuredHeight;
                            f2 = measuredHeight2;
                        }
                        i9 = 0;
                        if (z) {
                        }
                        c4650d.m10565R(view, c4649c, z3, i10, round, measuredWidth, round2);
                        C4638a c4638a32 = c4638a;
                        float measuredHeight3 = f4 + m10751r.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) c4638a32).bottomMargin;
                        float measuredHeight22 = f5 - ((m10751r.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) c4638a32).topMargin);
                        if (!z2) {
                        }
                        c4649c2.m10583d(m10751r, 0, i11, 0, i12);
                        f = measuredHeight3;
                        f2 = measuredHeight22;
                    }
                    i6 = i7 + 1;
                }
                int i21 = c4649c2.f17918g;
                paddingLeft += i21;
                i14 -= i21;
            } else {
                int i22 = c4649c2.f17916e;
                f2 = (i13 - paddingBottom) - ((i13 - i22) / 2.0f);
                f = paddingTop + ((i13 - i22) / 2.0f);
                f3 = 0.0f;
                float max2 = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < c4649c2.f17919h) {
                }
                int i212 = c4649c2.f17918g;
                paddingLeft += i212;
                i14 -= i212;
            }
            f2 = i5;
            f3 = 0.0f;
            float max22 = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < c4649c2.f17919h) {
            }
            int i2122 = c4649c2.f17918g;
            paddingLeft += i2122;
            i14 -= i2122;
        }
    }

    /* renamed from: x */
    private void m10745x(int i, int i2) {
        this.f17844p.clear();
        this.f17845q.m10530a();
        this.f17843o.m10554c(this.f17845q, i, i2);
        this.f17844p = this.f17845q.f17935a;
        this.f17843o.m10541p(i, i2);
        if (this.f17832d == 3) {
            for (C4649c c4649c : this.f17844p) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < c4649c.f17919h; i4++) {
                    View m10751r = m10751r(c4649c.f17926o + i4);
                    if (m10751r != null && m10751r.getVisibility() != 8) {
                        C4638a c4638a = (C4638a) m10751r.getLayoutParams();
                        i3 = Math.max(i3, this.f17830b != 2 ? m10751r.getMeasuredHeight() + Math.max(c4649c.f17923l - m10751r.getBaseline(), ((ViewGroup.MarginLayoutParams) c4638a).topMargin) + ((ViewGroup.MarginLayoutParams) c4638a).bottomMargin : m10751r.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4638a).topMargin + Math.max((c4649c.f17923l - m10751r.getMeasuredHeight()) + m10751r.getBaseline(), ((ViewGroup.MarginLayoutParams) c4638a).bottomMargin));
                    }
                }
                c4649c.f17918g = i3;
            }
        }
        this.f17843o.m10542o(i, i2, getPaddingTop() + getPaddingBottom());
        this.f17843o.m10559X();
        m10743z(this.f17829a, i, i2, this.f17845q.f17936b);
    }

    /* renamed from: y */
    private void m10744y(int i, int i2) {
        this.f17844p.clear();
        this.f17845q.m10530a();
        this.f17843o.m10551f(this.f17845q, i, i2);
        this.f17844p = this.f17845q.f17935a;
        this.f17843o.m10541p(i, i2);
        this.f17843o.m10542o(i, i2, getPaddingLeft() + getPaddingRight());
        this.f17843o.m10559X();
        m10743z(this.f17829a, i, i2, this.f17845q.f17936b);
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
    private void m10743z(int i, int i2, int i3, int i4) {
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
        if (this.f17842n == null) {
            this.f17842n = new SparseIntArray(getChildCount());
        }
        this.f17841m = this.f17843o.m10543n(view, i, layoutParams, this.f17842n);
        super.addView(view, i, layoutParams);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: b */
    public void mo10612b(View view, int i, int i2, C4649c c4649c) {
        int i3;
        int i4;
        if (m10750s(i, i2)) {
            if (mo10604k()) {
                i3 = c4649c.f17916e;
                i4 = this.f17840l;
            } else {
                i3 = c4649c.f17916e;
                i4 = this.f17839k;
            }
            c4649c.f17916e = i3 + i4;
            c4649c.f17917f += i4;
        }
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: c */
    public void mo10611c(C4649c c4649c) {
        int i;
        int i2;
        if (mo10604k()) {
            if ((this.f17838j & 4) <= 0) {
                return;
            }
            i = c4649c.f17916e;
            i2 = this.f17840l;
        } else if ((this.f17837i & 4) <= 0) {
            return;
        } else {
            i = c4649c.f17916e;
            i2 = this.f17839k;
        }
        c4649c.f17916e = i + i2;
        c4649c.f17917f += i2;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4638a;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: d */
    public View mo10610d(int i) {
        return m10751r(i);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: e */
    public int mo10609e(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: f */
    public void mo10608f(int i, View view) {
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4638a ? new C4638a((C4638a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4638a((ViewGroup.MarginLayoutParams) layoutParams) : new C4638a(layoutParams);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getAlignContent() {
        return this.f17833e;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getAlignItems() {
        return this.f17832d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f17835g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f17836h;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getFlexDirection() {
        return this.f17829a;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<C4649c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f17844p.size());
        for (C4649c c4649c : this.f17844p) {
            if (c4649c.m10584c() != 0) {
                arrayList.add(c4649c);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public List<C4649c> getFlexLinesInternal() {
        return this.f17844p;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getFlexWrap() {
        return this.f17830b;
    }

    public int getJustifyContent() {
        return this.f17831c;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getLargestMainSize() {
        int i = Integer.MIN_VALUE;
        for (C4649c c4649c : this.f17844p) {
            i = Math.max(i, c4649c.f17916e);
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getMaxLine() {
        return this.f17834f;
    }

    public int getShowDividerHorizontal() {
        return this.f17837i;
    }

    public int getShowDividerVertical() {
        return this.f17838j;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public int getSumOfCrossSize() {
        int size = this.f17844p.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C4649c c4649c = this.f17844p.get(i2);
            if (m10749t(i2)) {
                i += mo10604k() ? this.f17839k : this.f17840l;
            }
            if (m10748u(i2)) {
                i += mo10604k() ? this.f17839k : this.f17840l;
            }
            i += c4649c.f17918g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: h */
    public View mo10607h(int i) {
        return getChildAt(i);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: i */
    public int mo10606i(View view, int i, int i2) {
        int i3;
        int i4 = 0;
        if (mo10604k()) {
            if (m10750s(i, i2)) {
                i4 = 0 + this.f17840l;
            }
            if ((this.f17838j & 4) <= 0) {
                return i4;
            }
            i3 = this.f17840l;
        } else {
            if (m10750s(i, i2)) {
                i4 = 0 + this.f17839k;
            }
            if ((this.f17837i & 4) <= 0) {
                return i4;
            }
            i3 = this.f17839k;
        }
        return i4 + i3;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: j */
    public int mo10605j(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: k */
    public boolean mo10604k() {
        int i = this.f17829a;
        return i == 0 || i == 1;
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    /* renamed from: l */
    public int mo10603l(View view) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0047, code lost:
        if (r6.f17830b == 2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0053, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0051, code lost:
        if (r6.f17830b == 2) goto L39;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDraw(Canvas canvas) {
        boolean z;
        if (this.f17836h == null && this.f17835g == null) {
            return;
        }
        if (this.f17837i == 0 && this.f17838j == 0) {
            return;
        }
        int m21599B = C1150w.m21599B(this);
        int i = this.f17829a;
        boolean z2 = false;
        boolean z3 = true;
        if (i == 0) {
            z = m21599B == 1;
        } else if (i != 1) {
            if (i == 2) {
                if (m21599B != 1) {
                    z3 = false;
                }
                if (this.f17830b == 2) {
                    z3 = !z3;
                }
                m10755n(canvas, z3, false);
                return;
            } else if (i != 3) {
                return;
            } else {
                if (m21599B == 1) {
                    z2 = true;
                }
                if (this.f17830b == 2) {
                    z2 = !z2;
                }
                m10755n(canvas, z2, true);
                return;
            }
        } else {
            z = m21599B != 1;
        }
        m10756m(canvas, z, z2);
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
        int m21599B = C1150w.m21599B(this);
        int i5 = this.f17829a;
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    if (m21599B == 1) {
                        z5 = true;
                    }
                    z3 = this.f17830b == 2 ? !z5 : z5;
                    z4 = false;
                } else if (i5 != 3) {
                    throw new IllegalStateException("Invalid flex direction is set: " + this.f17829a);
                } else {
                    if (m21599B == 1) {
                        z5 = true;
                    }
                    z3 = this.f17830b == 2 ? !z5 : z5;
                    z4 = true;
                }
                m10746w(z3, z4, i, i2, i3, i4);
                return;
            }
        }
        m10747v(z2, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f17842n == null) {
            this.f17842n = new SparseIntArray(getChildCount());
        }
        if (this.f17843o.m10568O(this.f17842n)) {
            this.f17841m = this.f17843o.m10544m(this.f17842n);
        }
        int i3 = this.f17829a;
        if (i3 == 0 || i3 == 1) {
            m10745x(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            m10744y(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f17829a);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: q */
    public C4638a generateLayoutParams(AttributeSet attributeSet) {
        return new C4638a(getContext(), attributeSet);
    }

    /* renamed from: r */
    public View m10751r(int i) {
        if (i >= 0) {
            int[] iArr = this.f17841m;
            if (i < iArr.length) {
                return getChildAt(iArr[i]);
            }
            return null;
        }
        return null;
    }

    public void setAlignContent(int i) {
        if (this.f17833e != i) {
            this.f17833e = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.f17832d != i) {
            this.f17832d = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f17835g) {
            return;
        }
        this.f17835g = drawable;
        this.f17839k = drawable != null ? drawable.getIntrinsicHeight() : 0;
        m10759A();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f17836h) {
            return;
        }
        this.f17836h = drawable;
        this.f17840l = drawable != null ? drawable.getIntrinsicWidth() : 0;
        m10759A();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.f17829a != i) {
            this.f17829a = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC4647a
    public void setFlexLines(List<C4649c> list) {
        this.f17844p = list;
    }

    public void setFlexWrap(int i) {
        if (this.f17830b != i) {
            this.f17830b = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.f17831c != i) {
            this.f17831c = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.f17834f != i) {
            this.f17834f = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.f17837i) {
            this.f17837i = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.f17838j) {
            this.f17838j = i;
            requestLayout();
        }
    }
}
