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
import com.google.android.flexbox.C4723d;
import com.p385uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1158w;

/* loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements AbstractC4720a {

    /* renamed from: a */
    private int f18002a;

    /* renamed from: b */
    private int f18003b;

    /* renamed from: c */
    private int f18004c;

    /* renamed from: d */
    private int f18005d;

    /* renamed from: e */
    private int f18006e;

    /* renamed from: f */
    private int f18007f;

    /* renamed from: g */
    private Drawable f18008g;

    /* renamed from: h */
    private Drawable f18009h;

    /* renamed from: i */
    private int f18010i;

    /* renamed from: j */
    private int f18011j;

    /* renamed from: k */
    private int f18012k;

    /* renamed from: l */
    private int f18013l;

    /* renamed from: m */
    private int[] f18014m;

    /* renamed from: n */
    private SparseIntArray f18015n;

    /* renamed from: o */
    private C4723d f18016o;

    /* renamed from: p */
    private List<C4722c> f18017p;

    /* renamed from: q */
    private C4723d.C4725b f18018q;

    /* renamed from: com.google.android.flexbox.FlexboxLayout$a */
    /* loaded from: classes.dex */
    public static class C4711a extends ViewGroup.MarginLayoutParams implements AbstractC4721b {
        public static final Parcelable.Creator<C4711a> CREATOR = new C4712a();

        /* renamed from: a */
        private int f18019a;

        /* renamed from: b */
        private float f18020b;

        /* renamed from: c */
        private float f18021c;

        /* renamed from: d */
        private int f18022d;

        /* renamed from: e */
        private float f18023e;

        /* renamed from: f */
        private int f18024f;

        /* renamed from: g */
        private int f18025g;

        /* renamed from: h */
        private int f18026h;

        /* renamed from: i */
        private int f18027i;

        /* renamed from: j */
        private boolean f18028j;

        /* renamed from: com.google.android.flexbox.FlexboxLayout$a$a */
        /* loaded from: classes.dex */
        static class C4712a implements Parcelable.Creator<C4711a> {
            C4712a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4711a createFromParcel(Parcel parcel) {
                return new C4711a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4711a[] newArray(int i) {
                return new C4711a[i];
            }
        }

        public C4711a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18019a = 1;
            this.f18020b = 0.0f;
            this.f18021c = 1.0f;
            this.f18022d = -1;
            this.f18023e = -1.0f;
            this.f18024f = -1;
            this.f18025g = -1;
            this.f18026h = 16777215;
            this.f18027i = 16777215;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4727e.f18125n);
            this.f18019a = obtainStyledAttributes.getInt(C4727e.f18134w, 1);
            this.f18020b = obtainStyledAttributes.getFloat(C4727e.f18128q, 0.0f);
            this.f18021c = obtainStyledAttributes.getFloat(C4727e.f18129r, 1.0f);
            this.f18022d = obtainStyledAttributes.getInt(C4727e.f18126o, -1);
            this.f18023e = obtainStyledAttributes.getFraction(C4727e.f18127p, 1, 1, -1.0f);
            this.f18024f = obtainStyledAttributes.getDimensionPixelSize(C4727e.f18133v, -1);
            this.f18025g = obtainStyledAttributes.getDimensionPixelSize(C4727e.f18132u, -1);
            this.f18026h = obtainStyledAttributes.getDimensionPixelSize(C4727e.f18131t, 16777215);
            this.f18027i = obtainStyledAttributes.getDimensionPixelSize(C4727e.f18130s, 16777215);
            this.f18028j = obtainStyledAttributes.getBoolean(C4727e.f18135x, false);
            obtainStyledAttributes.recycle();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        protected C4711a(Parcel parcel) {
            super(0, 0);
            boolean z = false;
            this.f18019a = 1;
            this.f18020b = 0.0f;
            this.f18021c = 1.0f;
            this.f18022d = -1;
            this.f18023e = -1.0f;
            this.f18024f = -1;
            this.f18025g = -1;
            this.f18026h = 16777215;
            this.f18027i = 16777215;
            this.f18019a = parcel.readInt();
            this.f18020b = parcel.readFloat();
            this.f18021c = parcel.readFloat();
            this.f18022d = parcel.readInt();
            this.f18023e = parcel.readFloat();
            this.f18024f = parcel.readInt();
            this.f18025g = parcel.readInt();
            this.f18026h = parcel.readInt();
            this.f18027i = parcel.readInt();
            this.f18028j = parcel.readByte() != 0 ? true : z;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public C4711a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18019a = 1;
            this.f18020b = 0.0f;
            this.f18021c = 1.0f;
            this.f18022d = -1;
            this.f18023e = -1.0f;
            this.f18024f = -1;
            this.f18025g = -1;
            this.f18026h = 16777215;
            this.f18027i = 16777215;
        }

        public C4711a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f18019a = 1;
            this.f18020b = 0.0f;
            this.f18021c = 1.0f;
            this.f18022d = -1;
            this.f18023e = -1.0f;
            this.f18024f = -1;
            this.f18025g = -1;
            this.f18026h = 16777215;
            this.f18027i = 16777215;
        }

        public C4711a(C4711a c4711a) {
            super((ViewGroup.MarginLayoutParams) c4711a);
            this.f18019a = 1;
            this.f18020b = 0.0f;
            this.f18021c = 1.0f;
            this.f18022d = -1;
            this.f18023e = -1.0f;
            this.f18024f = -1;
            this.f18025g = -1;
            this.f18026h = 16777215;
            this.f18027i = 16777215;
            this.f18019a = c4711a.f18019a;
            this.f18020b = c4711a.f18020b;
            this.f18021c = c4711a.f18021c;
            this.f18022d = c4711a.f18022d;
            this.f18023e = c4711a.f18023e;
            this.f18024f = c4711a.f18024f;
            this.f18025g = c4711a.f18025g;
            this.f18026h = c4711a.f18026h;
            this.f18027i = c4711a.f18027i;
            this.f18028j = c4711a.f18028j;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: B */
        public int mo11512B() {
            return this.f18026h;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: a */
        public int mo11511a() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: d */
        public int mo11510d() {
            return this.f18022d;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: e */
        public float mo11509e() {
            return this.f18021c;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: g */
        public int mo11508g() {
            return this.f18024f;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        public int getOrder() {
            return this.f18019a;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: h */
        public void mo11507h(int i) {
            this.f18024f = i;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: i */
        public int mo11506i() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: j */
        public int mo11505j() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: l */
        public int mo11504l() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: m */
        public void mo11503m(int i) {
            this.f18025g = i;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: o */
        public float mo11502o() {
            return this.f18020b;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: r */
        public float mo11501r() {
            return this.f18023e;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: u */
        public int mo11500u() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: w */
        public int mo11499w() {
            return this.f18025g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f18019a);
            parcel.writeFloat(this.f18020b);
            parcel.writeFloat(this.f18021c);
            parcel.writeInt(this.f18022d);
            parcel.writeFloat(this.f18023e);
            parcel.writeInt(this.f18024f);
            parcel.writeInt(this.f18025g);
            parcel.writeInt(this.f18026h);
            parcel.writeInt(this.f18027i);
            parcel.writeByte(this.f18028j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: x */
        public boolean mo11498x() {
            return this.f18028j;
        }

        @Override // com.google.android.flexbox.AbstractC4721b
        /* renamed from: y */
        public int mo11497y() {
            return this.f18027i;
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
        this.f18007f = -1;
        this.f18016o = new C4723d(this);
        this.f18017p = new ArrayList();
        this.f18018q = new C4723d.C4725b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4727e.f18112a, i, 0);
        this.f18002a = obtainStyledAttributes.getInt(C4727e.f18118g, 0);
        this.f18003b = obtainStyledAttributes.getInt(C4727e.f18119h, 0);
        this.f18004c = obtainStyledAttributes.getInt(C4727e.f18120i, 0);
        this.f18005d = obtainStyledAttributes.getInt(C4727e.f18114c, 0);
        this.f18006e = obtainStyledAttributes.getInt(C4727e.f18113b, 0);
        this.f18007f = obtainStyledAttributes.getInt(C4727e.f18121j, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(C4727e.f18115d);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(C4727e.f18116e);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(C4727e.f18117f);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = obtainStyledAttributes.getInt(C4727e.f18122k, 0);
        if (i2 != 0) {
            this.f18011j = i2;
            this.f18010i = i2;
        }
        int i3 = obtainStyledAttributes.getInt(C4727e.f18124m, 0);
        if (i3 != 0) {
            this.f18011j = i3;
        }
        int i4 = obtainStyledAttributes.getInt(C4727e.f18123l, 0);
        if (i4 != 0) {
            this.f18010i = i4;
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    private void m11669A() {
        setWillNotDraw(this.f18008g == null && this.f18009h == null);
    }

    /* renamed from: a */
    private boolean m11668a(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f18017p.get(i2).m11494c() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private boolean m11667g(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View m11661r = m11661r(i - i3);
            if (m11661r != null && m11661r.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    private void m11666m(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f18017p.size();
        for (int i = 0; i < size; i++) {
            C4722c c4722c = this.f18017p.get(i);
            for (int i2 = 0; i2 < c4722c.f18092h; i2++) {
                int i3 = c4722c.f18099o + i2;
                View m11661r = m11661r(i3);
                if (m11661r != null && m11661r.getVisibility() != 8) {
                    C4711a c4711a = (C4711a) m11661r.getLayoutParams();
                    if (m11660s(i3, i2)) {
                        m11663p(canvas, z ? m11661r.getRight() + ((ViewGroup.MarginLayoutParams) c4711a).rightMargin : (m11661r.getLeft() - ((ViewGroup.MarginLayoutParams) c4711a).leftMargin) - this.f18013l, c4722c.f18086b, c4722c.f18091g);
                    }
                    if (i2 == c4722c.f18092h - 1 && (this.f18011j & 4) > 0) {
                        m11663p(canvas, z ? (m11661r.getLeft() - ((ViewGroup.MarginLayoutParams) c4711a).leftMargin) - this.f18013l : m11661r.getRight() + ((ViewGroup.MarginLayoutParams) c4711a).rightMargin, c4722c.f18086b, c4722c.f18091g);
                    }
                }
            }
            if (m11659t(i)) {
                m11664o(canvas, paddingLeft, z2 ? c4722c.f18088d : c4722c.f18086b - this.f18012k, max);
            }
            if (m11658u(i) && (this.f18010i & 4) > 0) {
                m11664o(canvas, paddingLeft, z2 ? c4722c.f18086b - this.f18012k : c4722c.f18088d, max);
            }
        }
    }

    /* renamed from: n */
    private void m11665n(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f18017p.size();
        for (int i = 0; i < size; i++) {
            C4722c c4722c = this.f18017p.get(i);
            for (int i2 = 0; i2 < c4722c.f18092h; i2++) {
                int i3 = c4722c.f18099o + i2;
                View m11661r = m11661r(i3);
                if (m11661r != null && m11661r.getVisibility() != 8) {
                    C4711a c4711a = (C4711a) m11661r.getLayoutParams();
                    if (m11660s(i3, i2)) {
                        m11664o(canvas, c4722c.f18085a, z2 ? m11661r.getBottom() + ((ViewGroup.MarginLayoutParams) c4711a).bottomMargin : (m11661r.getTop() - ((ViewGroup.MarginLayoutParams) c4711a).topMargin) - this.f18012k, c4722c.f18091g);
                    }
                    if (i2 == c4722c.f18092h - 1 && (this.f18010i & 4) > 0) {
                        m11664o(canvas, c4722c.f18085a, z2 ? (m11661r.getTop() - ((ViewGroup.MarginLayoutParams) c4711a).topMargin) - this.f18012k : m11661r.getBottom() + ((ViewGroup.MarginLayoutParams) c4711a).bottomMargin, c4722c.f18091g);
                    }
                }
            }
            if (m11659t(i)) {
                m11663p(canvas, z ? c4722c.f18087c : c4722c.f18085a - this.f18013l, paddingTop, max);
            }
            if (m11658u(i) && (this.f18011j & 4) > 0) {
                m11663p(canvas, z ? c4722c.f18085a - this.f18013l : c4722c.f18087c, paddingTop, max);
            }
        }
    }

    /* renamed from: o */
    private void m11664o(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f18008g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.f18012k + i2);
        this.f18008g.draw(canvas);
    }

    /* renamed from: p */
    private void m11663p(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f18009h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.f18013l + i, i3 + i2);
        this.f18009h.draw(canvas);
    }

    /* renamed from: s */
    private boolean m11660s(int i, int i2) {
        return m11667g(i, i2) ? mo11514k() ? (this.f18011j & 1) != 0 : (this.f18010i & 1) != 0 : mo11514k() ? (this.f18011j & 2) != 0 : (this.f18010i & 2) != 0;
    }

    /* renamed from: t */
    private boolean m11659t(int i) {
        if (i < 0 || i >= this.f18017p.size()) {
            return false;
        }
        return m11668a(i) ? mo11514k() ? (this.f18010i & 1) != 0 : (this.f18011j & 1) != 0 : mo11514k() ? (this.f18010i & 2) != 0 : (this.f18011j & 2) != 0;
    }

    /* renamed from: u */
    private boolean m11658u(int i) {
        if (i < 0 || i >= this.f18017p.size()) {
            return false;
        }
        for (int i2 = i + 1; i2 < this.f18017p.size(); i2++) {
            if (this.f18017p.get(i2).m11494c() > 0) {
                return false;
            }
        }
        return mo11514k() ? (this.f18010i & 4) != 0 : (this.f18011j & 4) != 0;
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
    private void m11657v(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        int i5;
        int i6;
        int i7;
        float f4;
        int i8;
        int i9;
        C4711a c4711a;
        C4723d c4723d;
        int round;
        int round2;
        int measuredHeight;
        View view;
        C4722c c4722c;
        int i10;
        int i11;
        int i12;
        int m11494c;
        int m11494c2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i13 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f18017p.size();
        int i14 = 0;
        while (i14 < size) {
            C4722c c4722c2 = this.f18017p.get(i14);
            if (m11659t(i14)) {
                int i15 = this.f18012k;
                paddingBottom -= i15;
                paddingTop += i15;
            }
            int i16 = this.f18004c;
            int i17 = 1;
            if (i16 == 0) {
                f = paddingLeft;
                f2 = i13 - paddingRight;
            } else if (i16 == 1) {
                int i18 = c4722c2.f18089e;
                f2 = i18 - paddingLeft;
                f = (i13 - i18) + paddingRight;
            } else if (i16 != 2) {
                if (i16 == 3) {
                    f = paddingLeft;
                    f3 = (i13 - c4722c2.f18089e) / (c4722c2.m11494c() != 1 ? m11494c - 1 : 1.0f);
                    f2 = i13 - paddingRight;
                } else if (i16 == 4) {
                    int m11494c3 = c4722c2.m11494c();
                    f3 = m11494c3 != 0 ? (i13 - c4722c2.f18089e) / m11494c3 : 0.0f;
                    float f5 = f3 / 2.0f;
                    f = paddingLeft + f5;
                    f2 = (i13 - paddingRight) - f5;
                } else if (i16 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f18004c);
                } else {
                    f3 = c4722c2.m11494c() != 0 ? (i13 - c4722c2.f18089e) / (m11494c2 + 1) : 0.0f;
                    f = paddingLeft + f3;
                    f2 = (i13 - paddingRight) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i5 = 0;
                while (i5 < c4722c2.f18092h) {
                    int i19 = c4722c2.f18099o + i5;
                    View m11661r = m11661r(i19);
                    if (m11661r == null || m11661r.getVisibility() == 8) {
                        i6 = paddingLeft;
                        i7 = i5;
                    } else {
                        C4711a c4711a2 = (C4711a) m11661r.getLayoutParams();
                        float f6 = f + ((ViewGroup.MarginLayoutParams) c4711a2).leftMargin;
                        float f7 = f2 - ((ViewGroup.MarginLayoutParams) c4711a2).rightMargin;
                        if (m11660s(i19, i5)) {
                            int i20 = this.f18013l;
                            float f8 = i20;
                            f6 += f8;
                            i8 = i20;
                            f4 = f7 - f8;
                        } else {
                            f4 = f7;
                            i8 = 0;
                        }
                        if (i5 == c4722c2.f18092h - i17 && (this.f18011j & 4) > 0) {
                            i9 = this.f18013l;
                            if (this.f18003b != 2) {
                                if (z) {
                                    c4723d = this.f18016o;
                                    view = m11661r;
                                    c4722c = c4722c2;
                                    round = Math.round(f4) - m11661r.getMeasuredWidth();
                                    i7 = i5;
                                    i10 = paddingBottom - m11661r.getMeasuredHeight();
                                    i6 = paddingLeft;
                                    c4711a = c4711a2;
                                    round2 = Math.round(f4);
                                } else {
                                    i6 = paddingLeft;
                                    i7 = i5;
                                    c4711a = c4711a2;
                                    c4723d = this.f18016o;
                                    round = Math.round(f6);
                                    i10 = paddingBottom - m11661r.getMeasuredHeight();
                                    round2 = Math.round(f6) + m11661r.getMeasuredWidth();
                                    view = m11661r;
                                    c4722c = c4722c2;
                                }
                                measuredHeight = paddingBottom;
                            } else {
                                i6 = paddingLeft;
                                i7 = i5;
                                c4711a = c4711a2;
                                c4723d = this.f18016o;
                                if (z) {
                                    round = Math.round(f4) - m11661r.getMeasuredWidth();
                                    round2 = Math.round(f4);
                                } else {
                                    round = Math.round(f6);
                                    round2 = Math.round(f6) + m11661r.getMeasuredWidth();
                                }
                                measuredHeight = paddingTop + m11661r.getMeasuredHeight();
                                view = m11661r;
                                c4722c = c4722c2;
                                i10 = paddingTop;
                            }
                            c4723d.m11476Q(view, c4722c, round, i10, round2, measuredHeight);
                            f = f6 + m11661r.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) c4711a).rightMargin;
                            float measuredWidth = f4 - ((m11661r.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) c4711a).leftMargin);
                            if (!z) {
                                i11 = i9;
                                i12 = i8;
                            } else {
                                i11 = i8;
                                i12 = i9;
                            }
                            c4722c2.m11493d(m11661r, i11, 0, i12, 0);
                            f2 = measuredWidth;
                        }
                        i9 = 0;
                        if (this.f18003b != 2) {
                        }
                        c4723d.m11476Q(view, c4722c, round, i10, round2, measuredHeight);
                        f = f6 + m11661r.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) c4711a).rightMargin;
                        float measuredWidth2 = f4 - ((m11661r.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) c4711a).leftMargin);
                        if (!z) {
                        }
                        c4722c2.m11493d(m11661r, i11, 0, i12, 0);
                        f2 = measuredWidth2;
                    }
                    i5 = i7 + 1;
                    paddingLeft = i6;
                    i17 = 1;
                }
                int i21 = paddingLeft;
                int i22 = c4722c2.f18091g;
                paddingTop += i22;
                paddingBottom -= i22;
                i14++;
                paddingLeft = i21;
            } else {
                int i23 = c4722c2.f18089e;
                f = paddingLeft + ((i13 - i23) / 2.0f);
                f2 = (i13 - paddingRight) - ((i13 - i23) / 2.0f);
            }
            f3 = 0.0f;
            float max2 = Math.max(f3, 0.0f);
            i5 = 0;
            while (i5 < c4722c2.f18092h) {
            }
            int i212 = paddingLeft;
            int i222 = c4722c2.f18091g;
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
    private void m11656w(boolean z, boolean z2, int i, int i2, int i3, int i4) {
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
        C4711a c4711a;
        C4723d c4723d;
        boolean z3;
        int round;
        int measuredWidth;
        int round2;
        View view;
        C4722c c4722c;
        int i10;
        int i11;
        int i12;
        int m11494c;
        int m11494c2;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i13 = i4 - i2;
        int i14 = (i3 - i) - paddingRight;
        int size = this.f18017p.size();
        for (int i15 = 0; i15 < size; i15++) {
            C4722c c4722c2 = this.f18017p.get(i15);
            if (m11659t(i15)) {
                int i16 = this.f18013l;
                paddingLeft += i16;
                i14 -= i16;
            }
            int i17 = this.f18004c;
            if (i17 == 0) {
                f = paddingTop;
                i5 = i13 - paddingBottom;
            } else if (i17 == 1) {
                int i18 = c4722c2.f18089e;
                f = (i13 - i18) + paddingBottom;
                i5 = i18 - paddingTop;
            } else if (i17 != 2) {
                if (i17 == 3) {
                    f = paddingTop;
                    f3 = (i13 - c4722c2.f18089e) / (c4722c2.m11494c() != 1 ? m11494c - 1 : 1.0f);
                    f2 = i13 - paddingBottom;
                } else if (i17 == 4) {
                    int m11494c3 = c4722c2.m11494c();
                    f3 = m11494c3 != 0 ? (i13 - c4722c2.f18089e) / m11494c3 : 0.0f;
                    float f6 = f3 / 2.0f;
                    f = paddingTop + f6;
                    f2 = (i13 - paddingBottom) - f6;
                } else if (i17 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f18004c);
                } else {
                    f3 = c4722c2.m11494c() != 0 ? (i13 - c4722c2.f18089e) / (m11494c2 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i13 - paddingBottom) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < c4722c2.f18092h) {
                    int i19 = c4722c2.f18099o + i6;
                    View m11661r = m11661r(i19);
                    if (m11661r == null || m11661r.getVisibility() == 8) {
                        i7 = i6;
                    } else {
                        C4711a c4711a2 = (C4711a) m11661r.getLayoutParams();
                        float f7 = f + ((ViewGroup.MarginLayoutParams) c4711a2).topMargin;
                        float f8 = f2 - ((ViewGroup.MarginLayoutParams) c4711a2).bottomMargin;
                        if (m11660s(i19, i6)) {
                            int i20 = this.f18012k;
                            float f9 = i20;
                            f4 = f7 + f9;
                            i8 = i20;
                            f5 = f8 - f9;
                        } else {
                            f4 = f7;
                            f5 = f8;
                            i8 = 0;
                        }
                        if (i6 == c4722c2.f18092h - 1 && (this.f18010i & 4) > 0) {
                            i9 = this.f18012k;
                            if (z) {
                                i7 = i6;
                                c4711a = c4711a2;
                                c4723d = this.f18016o;
                                z3 = false;
                                if (z2) {
                                    round = Math.round(f5) - m11661r.getMeasuredHeight();
                                    measuredWidth = paddingLeft + m11661r.getMeasuredWidth();
                                    round2 = Math.round(f5);
                                } else {
                                    round = Math.round(f4);
                                    measuredWidth = paddingLeft + m11661r.getMeasuredWidth();
                                    round2 = Math.round(f4) + m11661r.getMeasuredHeight();
                                }
                                view = m11661r;
                                c4722c = c4722c2;
                                i10 = paddingLeft;
                            } else if (z2) {
                                c4723d = this.f18016o;
                                z3 = true;
                                view = m11661r;
                                i7 = i6;
                                c4722c = c4722c2;
                                i10 = i14 - m11661r.getMeasuredWidth();
                                c4711a = c4711a2;
                                round = Math.round(f5) - m11661r.getMeasuredHeight();
                                measuredWidth = i14;
                                round2 = Math.round(f5);
                            } else {
                                i7 = i6;
                                c4711a = c4711a2;
                                c4723d = this.f18016o;
                                z3 = true;
                                i10 = i14 - m11661r.getMeasuredWidth();
                                round = Math.round(f4);
                                round2 = Math.round(f4) + m11661r.getMeasuredHeight();
                                view = m11661r;
                                c4722c = c4722c2;
                                measuredWidth = i14;
                            }
                            c4723d.m11475R(view, c4722c, z3, i10, round, measuredWidth, round2);
                            C4711a c4711a3 = c4711a;
                            float measuredHeight = f4 + m11661r.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) c4711a3).bottomMargin;
                            float measuredHeight2 = f5 - ((m11661r.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) c4711a3).topMargin);
                            if (!z2) {
                                i11 = i9;
                                i12 = i8;
                            } else {
                                i11 = i8;
                                i12 = i9;
                            }
                            c4722c2.m11493d(m11661r, 0, i11, 0, i12);
                            f = measuredHeight;
                            f2 = measuredHeight2;
                        }
                        i9 = 0;
                        if (z) {
                        }
                        c4723d.m11475R(view, c4722c, z3, i10, round, measuredWidth, round2);
                        C4711a c4711a32 = c4711a;
                        float measuredHeight3 = f4 + m11661r.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) c4711a32).bottomMargin;
                        float measuredHeight22 = f5 - ((m11661r.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) c4711a32).topMargin);
                        if (!z2) {
                        }
                        c4722c2.m11493d(m11661r, 0, i11, 0, i12);
                        f = measuredHeight3;
                        f2 = measuredHeight22;
                    }
                    i6 = i7 + 1;
                }
                int i21 = c4722c2.f18091g;
                paddingLeft += i21;
                i14 -= i21;
            } else {
                int i22 = c4722c2.f18089e;
                f2 = (i13 - paddingBottom) - ((i13 - i22) / 2.0f);
                f = paddingTop + ((i13 - i22) / 2.0f);
                f3 = 0.0f;
                float max2 = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < c4722c2.f18092h) {
                }
                int i212 = c4722c2.f18091g;
                paddingLeft += i212;
                i14 -= i212;
            }
            f2 = i5;
            f3 = 0.0f;
            float max22 = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < c4722c2.f18092h) {
            }
            int i2122 = c4722c2.f18091g;
            paddingLeft += i2122;
            i14 -= i2122;
        }
    }

    /* renamed from: x */
    private void m11655x(int i, int i2) {
        this.f18017p.clear();
        this.f18018q.m11440a();
        this.f18016o.m11464c(this.f18018q, i, i2);
        this.f18017p = this.f18018q.f18108a;
        this.f18016o.m11451p(i, i2);
        if (this.f18005d == 3) {
            for (C4722c c4722c : this.f18017p) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < c4722c.f18092h; i4++) {
                    View m11661r = m11661r(c4722c.f18099o + i4);
                    if (m11661r != null && m11661r.getVisibility() != 8) {
                        C4711a c4711a = (C4711a) m11661r.getLayoutParams();
                        i3 = Math.max(i3, this.f18003b != 2 ? m11661r.getMeasuredHeight() + Math.max(c4722c.f18096l - m11661r.getBaseline(), ((ViewGroup.MarginLayoutParams) c4711a).topMargin) + ((ViewGroup.MarginLayoutParams) c4711a).bottomMargin : m11661r.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c4711a).topMargin + Math.max((c4722c.f18096l - m11661r.getMeasuredHeight()) + m11661r.getBaseline(), ((ViewGroup.MarginLayoutParams) c4711a).bottomMargin));
                    }
                }
                c4722c.f18091g = i3;
            }
        }
        this.f18016o.m11452o(i, i2, getPaddingTop() + getPaddingBottom());
        this.f18016o.m11469X();
        m11653z(this.f18002a, i, i2, this.f18018q.f18109b);
    }

    /* renamed from: y */
    private void m11654y(int i, int i2) {
        this.f18017p.clear();
        this.f18018q.m11440a();
        this.f18016o.m11461f(this.f18018q, i, i2);
        this.f18017p = this.f18018q.f18108a;
        this.f18016o.m11451p(i, i2);
        this.f18016o.m11452o(i, i2, getPaddingLeft() + getPaddingRight());
        this.f18016o.m11469X();
        m11653z(this.f18002a, i, i2, this.f18018q.f18109b);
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
    private void m11653z(int i, int i2, int i3, int i4) {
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
        if (this.f18015n == null) {
            this.f18015n = new SparseIntArray(getChildCount());
        }
        this.f18014m = this.f18016o.m11453n(view, i, layoutParams, this.f18015n);
        super.addView(view, i, layoutParams);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: b */
    public void mo11522b(View view, int i, int i2, C4722c c4722c) {
        int i3;
        int i4;
        if (m11660s(i, i2)) {
            if (mo11514k()) {
                i3 = c4722c.f18089e;
                i4 = this.f18013l;
            } else {
                i3 = c4722c.f18089e;
                i4 = this.f18012k;
            }
            c4722c.f18089e = i3 + i4;
            c4722c.f18090f += i4;
        }
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: c */
    public void mo11521c(C4722c c4722c) {
        int i;
        int i2;
        if (mo11514k()) {
            if ((this.f18011j & 4) <= 0) {
                return;
            }
            i = c4722c.f18089e;
            i2 = this.f18013l;
        } else if ((this.f18010i & 4) <= 0) {
            return;
        } else {
            i = c4722c.f18089e;
            i2 = this.f18012k;
        }
        c4722c.f18089e = i + i2;
        c4722c.f18090f += i2;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4711a;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: d */
    public View mo11520d(int i) {
        return m11661r(i);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: e */
    public int mo11519e(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: f */
    public void mo11518f(int i, View view) {
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4711a ? new C4711a((C4711a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4711a((ViewGroup.MarginLayoutParams) layoutParams) : new C4711a(layoutParams);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getAlignContent() {
        return this.f18006e;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getAlignItems() {
        return this.f18005d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f18008g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f18009h;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getFlexDirection() {
        return this.f18002a;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<C4722c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f18017p.size());
        for (C4722c c4722c : this.f18017p) {
            if (c4722c.m11494c() != 0) {
                arrayList.add(c4722c);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public List<C4722c> getFlexLinesInternal() {
        return this.f18017p;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getFlexWrap() {
        return this.f18003b;
    }

    public int getJustifyContent() {
        return this.f18004c;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getLargestMainSize() {
        int i = Integer.MIN_VALUE;
        for (C4722c c4722c : this.f18017p) {
            i = Math.max(i, c4722c.f18089e);
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getMaxLine() {
        return this.f18007f;
    }

    public int getShowDividerHorizontal() {
        return this.f18010i;
    }

    public int getShowDividerVertical() {
        return this.f18011j;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public int getSumOfCrossSize() {
        int size = this.f18017p.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C4722c c4722c = this.f18017p.get(i2);
            if (m11659t(i2)) {
                i += mo11514k() ? this.f18012k : this.f18013l;
            }
            if (m11658u(i2)) {
                i += mo11514k() ? this.f18012k : this.f18013l;
            }
            i += c4722c.f18091g;
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: h */
    public View mo11517h(int i) {
        return getChildAt(i);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: i */
    public int mo11516i(View view, int i, int i2) {
        int i3;
        int i4 = 0;
        if (mo11514k()) {
            if (m11660s(i, i2)) {
                i4 = 0 + this.f18013l;
            }
            if ((this.f18011j & 4) <= 0) {
                return i4;
            }
            i3 = this.f18013l;
        } else {
            if (m11660s(i, i2)) {
                i4 = 0 + this.f18012k;
            }
            if ((this.f18010i & 4) <= 0) {
                return i4;
            }
            i3 = this.f18012k;
        }
        return i4 + i3;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: j */
    public int mo11515j(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: k */
    public boolean mo11514k() {
        int i = this.f18002a;
        return i == 0 || i == 1;
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    /* renamed from: l */
    public int mo11513l(View view) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0047, code lost:
        if (r6.f18003b == 2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0053, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0051, code lost:
        if (r6.f18003b == 2) goto L39;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDraw(Canvas canvas) {
        boolean z;
        if (this.f18009h == null && this.f18008g == null) {
            return;
        }
        if (this.f18010i == 0 && this.f18011j == 0) {
            return;
        }
        int m22644B = C1158w.m22644B(this);
        int i = this.f18002a;
        boolean z2 = false;
        boolean z3 = true;
        if (i == 0) {
            z = m22644B == 1;
        } else if (i != 1) {
            if (i == 2) {
                if (m22644B != 1) {
                    z3 = false;
                }
                if (this.f18003b == 2) {
                    z3 = !z3;
                }
                m11665n(canvas, z3, false);
                return;
            } else if (i != 3) {
                return;
            } else {
                if (m22644B == 1) {
                    z2 = true;
                }
                if (this.f18003b == 2) {
                    z2 = !z2;
                }
                m11665n(canvas, z2, true);
                return;
            }
        } else {
            z = m22644B != 1;
        }
        m11666m(canvas, z, z2);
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
        int m22644B = C1158w.m22644B(this);
        int i5 = this.f18002a;
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    if (m22644B == 1) {
                        z5 = true;
                    }
                    z3 = this.f18003b == 2 ? !z5 : z5;
                    z4 = false;
                } else if (i5 != 3) {
                    throw new IllegalStateException("Invalid flex direction is set: " + this.f18002a);
                } else {
                    if (m22644B == 1) {
                        z5 = true;
                    }
                    z3 = this.f18003b == 2 ? !z5 : z5;
                    z4 = true;
                }
                m11656w(z3, z4, i, i2, i3, i4);
                return;
            }
        }
        m11657v(z2, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f18015n == null) {
            this.f18015n = new SparseIntArray(getChildCount());
        }
        if (this.f18016o.m11478O(this.f18015n)) {
            this.f18014m = this.f18016o.m11454m(this.f18015n);
        }
        int i3 = this.f18002a;
        if (i3 == 0 || i3 == 1) {
            m11655x(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            m11654y(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f18002a);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: q */
    public C4711a generateLayoutParams(AttributeSet attributeSet) {
        return new C4711a(getContext(), attributeSet);
    }

    /* renamed from: r */
    public View m11661r(int i) {
        if (i >= 0) {
            int[] iArr = this.f18014m;
            if (i < iArr.length) {
                return getChildAt(iArr[i]);
            }
            return null;
        }
        return null;
    }

    public void setAlignContent(int i) {
        if (this.f18006e != i) {
            this.f18006e = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.f18005d != i) {
            this.f18005d = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f18008g) {
            return;
        }
        this.f18008g = drawable;
        this.f18012k = drawable != null ? drawable.getIntrinsicHeight() : 0;
        m11669A();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f18009h) {
            return;
        }
        this.f18009h = drawable;
        this.f18013l = drawable != null ? drawable.getIntrinsicWidth() : 0;
        m11669A();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.f18002a != i) {
            this.f18002a = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC4720a
    public void setFlexLines(List<C4722c> list) {
        this.f18017p = list;
    }

    public void setFlexWrap(int i) {
        if (this.f18003b != i) {
            this.f18003b = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.f18004c != i) {
            this.f18004c = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.f18007f != i) {
            this.f18007f = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.f18010i) {
            this.f18010i = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.f18011j) {
            this.f18011j = i;
            requestLayout();
        }
    }
}
