package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.AttrRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public class ShapeAppearanceModel {

    /* renamed from: a */
    public static final CornerSize f23420a = new RelativeCornerSize(0.5f);

    /* renamed from: b */
    public CornerTreatment f23421b;

    /* renamed from: c */
    public CornerTreatment f23422c;

    /* renamed from: d */
    public CornerTreatment f23423d;

    /* renamed from: e */
    public CornerTreatment f23424e;

    /* renamed from: f */
    public CornerSize f23425f;

    /* renamed from: g */
    public CornerSize f23426g;

    /* renamed from: h */
    public CornerSize f23427h;

    /* renamed from: i */
    public CornerSize f23428i;

    /* renamed from: j */
    public EdgeTreatment f23429j;

    /* renamed from: k */
    public EdgeTreatment f23430k;

    /* renamed from: l */
    public EdgeTreatment f23431l;

    /* renamed from: m */
    public EdgeTreatment f23432m;

    /* loaded from: classes.dex */
    public static final class Builder {
        @NonNull

        /* renamed from: a */
        public CornerTreatment f23433a;
        @NonNull

        /* renamed from: b */
        public CornerTreatment f23434b;
        @NonNull

        /* renamed from: c */
        public CornerTreatment f23435c;
        @NonNull

        /* renamed from: d */
        public CornerTreatment f23436d;
        @NonNull

        /* renamed from: e */
        public CornerSize f23437e;
        @NonNull

        /* renamed from: f */
        public CornerSize f23438f;
        @NonNull

        /* renamed from: g */
        public CornerSize f23439g;
        @NonNull

        /* renamed from: h */
        public CornerSize f23440h;
        @NonNull

        /* renamed from: i */
        public EdgeTreatment f23441i;
        @NonNull

        /* renamed from: j */
        public EdgeTreatment f23442j;
        @NonNull

        /* renamed from: k */
        public EdgeTreatment f23443k;
        @NonNull

        /* renamed from: l */
        public EdgeTreatment f23444l;

        public Builder() {
            this.f23433a = MaterialShapeUtils.m20145a();
            this.f23434b = MaterialShapeUtils.m20145a();
            this.f23435c = MaterialShapeUtils.m20145a();
            this.f23436d = MaterialShapeUtils.m20145a();
            this.f23437e = new AbsoluteCornerSize(0.0f);
            this.f23438f = new AbsoluteCornerSize(0.0f);
            this.f23439g = new AbsoluteCornerSize(0.0f);
            this.f23440h = new AbsoluteCornerSize(0.0f);
            this.f23441i = MaterialShapeUtils.m20140b();
            this.f23442j = MaterialShapeUtils.m20140b();
            this.f23443k = MaterialShapeUtils.m20140b();
            this.f23444l = MaterialShapeUtils.m20140b();
        }

        @NonNull
        /* renamed from: a */
        public Builder m20109a(int i, @Dimension float f) {
            return m20100b(MaterialShapeUtils.m20144a(i)).m20110a(f);
        }

        @NonNull
        /* renamed from: b */
        public Builder m20100b(@NonNull CornerTreatment cornerTreatment) {
            return m20085e(cornerTreatment).m20083f(cornerTreatment).m20089d(cornerTreatment).m20094c(cornerTreatment);
        }

        @NonNull
        /* renamed from: c */
        public Builder m20097c(@Dimension float f) {
            this.f23439g = new AbsoluteCornerSize(f);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public Builder m20092d(@Dimension float f) {
            this.f23437e = new AbsoluteCornerSize(f);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public Builder m20087e(@Dimension float f) {
            this.f23438f = new AbsoluteCornerSize(f);
            return this;
        }

        @NonNull
        /* renamed from: f */
        public Builder m20083f(@NonNull CornerTreatment cornerTreatment) {
            this.f23434b = cornerTreatment;
            float a = m20106a(cornerTreatment);
            if (a != -1.0f) {
                m20087e(a);
            }
            return this;
        }

        @NonNull
        /* renamed from: c */
        public Builder m20095c(@NonNull CornerSize cornerSize) {
            this.f23439g = cornerSize;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public Builder m20090d(@NonNull CornerSize cornerSize) {
            this.f23437e = cornerSize;
            return this;
        }

        @NonNull
        /* renamed from: e */
        public Builder m20086e(@NonNull CornerSize cornerSize) {
            this.f23438f = cornerSize;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Builder m20107a(@NonNull CornerSize cornerSize) {
            return m20090d(cornerSize).m20086e(cornerSize).m20095c(cornerSize).m20101b(cornerSize);
        }

        @NonNull
        /* renamed from: c */
        public Builder m20096c(int i, @NonNull CornerSize cornerSize) {
            return m20085e(MaterialShapeUtils.m20144a(i)).m20090d(cornerSize);
        }

        @NonNull
        /* renamed from: d */
        public Builder m20091d(int i, @NonNull CornerSize cornerSize) {
            return m20083f(MaterialShapeUtils.m20144a(i)).m20086e(cornerSize);
        }

        @NonNull
        /* renamed from: e */
        public Builder m20085e(@NonNull CornerTreatment cornerTreatment) {
            this.f23433a = cornerTreatment;
            float a = m20106a(cornerTreatment);
            if (a != -1.0f) {
                m20092d(a);
            }
            return this;
        }

        @NonNull
        /* renamed from: b */
        public Builder m20103b(@Dimension float f) {
            this.f23440h = new AbsoluteCornerSize(f);
            return this;
        }

        @NonNull
        /* renamed from: c */
        public Builder m20094c(@NonNull CornerTreatment cornerTreatment) {
            this.f23436d = cornerTreatment;
            float a = m20106a(cornerTreatment);
            if (a != -1.0f) {
                m20103b(a);
            }
            return this;
        }

        @NonNull
        /* renamed from: d */
        public Builder m20089d(@NonNull CornerTreatment cornerTreatment) {
            this.f23435c = cornerTreatment;
            float a = m20106a(cornerTreatment);
            if (a != -1.0f) {
                m20097c(a);
            }
            return this;
        }

        @NonNull
        /* renamed from: b */
        public Builder m20101b(@NonNull CornerSize cornerSize) {
            this.f23440h = cornerSize;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Builder m20110a(@Dimension float f) {
            return m20092d(f).m20087e(f).m20097c(f).m20103b(f);
        }

        @NonNull
        /* renamed from: b */
        public Builder m20102b(int i, @NonNull CornerSize cornerSize) {
            return m20089d(MaterialShapeUtils.m20144a(i)).m20095c(cornerSize);
        }

        @NonNull
        /* renamed from: b */
        public Builder m20099b(@NonNull EdgeTreatment edgeTreatment) {
            this.f23441i = edgeTreatment;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public Builder m20108a(int i, @NonNull CornerSize cornerSize) {
            return m20094c(MaterialShapeUtils.m20144a(i)).m20101b(cornerSize);
        }

        public Builder(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
            this.f23433a = MaterialShapeUtils.m20145a();
            this.f23434b = MaterialShapeUtils.m20145a();
            this.f23435c = MaterialShapeUtils.m20145a();
            this.f23436d = MaterialShapeUtils.m20145a();
            this.f23437e = new AbsoluteCornerSize(0.0f);
            this.f23438f = new AbsoluteCornerSize(0.0f);
            this.f23439g = new AbsoluteCornerSize(0.0f);
            this.f23440h = new AbsoluteCornerSize(0.0f);
            this.f23441i = MaterialShapeUtils.m20140b();
            this.f23442j = MaterialShapeUtils.m20140b();
            this.f23443k = MaterialShapeUtils.m20140b();
            this.f23444l = MaterialShapeUtils.m20140b();
            this.f23433a = shapeAppearanceModel.f23421b;
            this.f23434b = shapeAppearanceModel.f23422c;
            this.f23435c = shapeAppearanceModel.f23423d;
            this.f23436d = shapeAppearanceModel.f23424e;
            this.f23437e = shapeAppearanceModel.f23425f;
            this.f23438f = shapeAppearanceModel.f23426g;
            this.f23439g = shapeAppearanceModel.f23427h;
            this.f23440h = shapeAppearanceModel.f23428i;
            this.f23441i = shapeAppearanceModel.f23429j;
            this.f23442j = shapeAppearanceModel.f23430k;
            this.f23443k = shapeAppearanceModel.f23431l;
            this.f23444l = shapeAppearanceModel.f23432m;
        }

        @NonNull
        /* renamed from: a */
        public Builder m20105a(@NonNull EdgeTreatment edgeTreatment) {
            this.f23443k = edgeTreatment;
            return this;
        }

        /* renamed from: a */
        public static float m20106a(CornerTreatment cornerTreatment) {
            if (cornerTreatment instanceof RoundedCornerTreatment) {
                return ((RoundedCornerTreatment) cornerTreatment).f23419a;
            }
            if (cornerTreatment instanceof CutCornerTreatment) {
                return ((CutCornerTreatment) cornerTreatment).f23362a;
            }
            return -1.0f;
        }

        @NonNull
        /* renamed from: a */
        public ShapeAppearanceModel m20111a() {
            return new ShapeAppearanceModel(this);
        }
    }

    /* loaded from: classes.dex */
    public interface CornerSizeUnaryOperator {
        @NonNull
        /* renamed from: a */
        CornerSize mo19151a(@NonNull CornerSize cornerSize);
    }

    @NonNull
    /* renamed from: a */
    public static Builder m20136a() {
        return new Builder();
    }

    @NonNull
    /* renamed from: b */
    public EdgeTreatment m20124b() {
        return this.f23431l;
    }

    @NonNull
    /* renamed from: c */
    public CornerTreatment m20123c() {
        return this.f23424e;
    }

    @NonNull
    /* renamed from: d */
    public CornerSize m20122d() {
        return this.f23428i;
    }

    @NonNull
    /* renamed from: e */
    public CornerTreatment m20121e() {
        return this.f23423d;
    }

    @NonNull
    /* renamed from: f */
    public CornerSize m20120f() {
        return this.f23427h;
    }

    @NonNull
    /* renamed from: g */
    public EdgeTreatment m20119g() {
        return this.f23432m;
    }

    @NonNull
    /* renamed from: h */
    public EdgeTreatment m20118h() {
        return this.f23430k;
    }

    @NonNull
    /* renamed from: i */
    public EdgeTreatment m20117i() {
        return this.f23429j;
    }

    @NonNull
    /* renamed from: j */
    public CornerTreatment m20116j() {
        return this.f23421b;
    }

    @NonNull
    /* renamed from: k */
    public CornerSize m20115k() {
        return this.f23425f;
    }

    @NonNull
    /* renamed from: l */
    public CornerTreatment m20114l() {
        return this.f23422c;
    }

    @NonNull
    /* renamed from: m */
    public CornerSize m20113m() {
        return this.f23426g;
    }

    @NonNull
    /* renamed from: n */
    public Builder m20112n() {
        return new Builder(this);
    }

    public ShapeAppearanceModel(@NonNull Builder builder) {
        this.f23421b = builder.f23433a;
        this.f23422c = builder.f23434b;
        this.f23423d = builder.f23435c;
        this.f23424e = builder.f23436d;
        this.f23425f = builder.f23437e;
        this.f23426g = builder.f23438f;
        this.f23427h = builder.f23439g;
        this.f23428i = builder.f23440h;
        this.f23429j = builder.f23441i;
        this.f23430k = builder.f23442j;
        this.f23431l = builder.f23443k;
        this.f23432m = builder.f23444l;
    }

    @NonNull
    /* renamed from: a */
    public static Builder m20131a(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        return m20130a(context, attributeSet, i, i2, 0);
    }

    @NonNull
    /* renamed from: a */
    public static Builder m20130a(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2, int i3) {
        return m20129a(context, attributeSet, i, i2, new AbsoluteCornerSize(i3));
    }

    @NonNull
    /* renamed from: a */
    public static Builder m20129a(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2, @NonNull CornerSize cornerSize) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.MaterialShape, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialShape_shapeAppearanceOverlay, 0);
        obtainStyledAttributes.recycle();
        return m20132a(context, resourceId, resourceId2, cornerSize);
    }

    @NonNull
    /* renamed from: a */
    public static Builder m20134a(Context context, @StyleRes int i, @StyleRes int i2) {
        return m20133a(context, i, i2, 0);
    }

    @NonNull
    /* renamed from: a */
    public static Builder m20133a(Context context, @StyleRes int i, @StyleRes int i2, int i3) {
        return m20132a(context, i, i2, new AbsoluteCornerSize(i3));
    }

    @NonNull
    /* renamed from: a */
    public static Builder m20132a(Context context, @StyleRes int i, @StyleRes int i2, @NonNull CornerSize cornerSize) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C3162R.styleable.ShapeAppearance);
        try {
            int i3 = obtainStyledAttributes.getInt(C3162R.styleable.ShapeAppearance_cornerFamily, 0);
            int i4 = obtainStyledAttributes.getInt(C3162R.styleable.ShapeAppearance_cornerFamilyTopLeft, i3);
            int i5 = obtainStyledAttributes.getInt(C3162R.styleable.ShapeAppearance_cornerFamilyTopRight, i3);
            int i6 = obtainStyledAttributes.getInt(C3162R.styleable.ShapeAppearance_cornerFamilyBottomRight, i3);
            int i7 = obtainStyledAttributes.getInt(C3162R.styleable.ShapeAppearance_cornerFamilyBottomLeft, i3);
            CornerSize a = m20128a(obtainStyledAttributes, C3162R.styleable.ShapeAppearance_cornerSize, cornerSize);
            CornerSize a2 = m20128a(obtainStyledAttributes, C3162R.styleable.ShapeAppearance_cornerSizeTopLeft, a);
            CornerSize a3 = m20128a(obtainStyledAttributes, C3162R.styleable.ShapeAppearance_cornerSizeTopRight, a);
            CornerSize a4 = m20128a(obtainStyledAttributes, C3162R.styleable.ShapeAppearance_cornerSizeBottomRight, a);
            return new Builder().m20096c(i4, a2).m20091d(i5, a3).m20102b(i6, a4).m20108a(i7, m20128a(obtainStyledAttributes, C3162R.styleable.ShapeAppearance_cornerSizeBottomLeft, a));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public ShapeAppearanceModel() {
        this.f23421b = MaterialShapeUtils.m20145a();
        this.f23422c = MaterialShapeUtils.m20145a();
        this.f23423d = MaterialShapeUtils.m20145a();
        this.f23424e = MaterialShapeUtils.m20145a();
        this.f23425f = new AbsoluteCornerSize(0.0f);
        this.f23426g = new AbsoluteCornerSize(0.0f);
        this.f23427h = new AbsoluteCornerSize(0.0f);
        this.f23428i = new AbsoluteCornerSize(0.0f);
        this.f23429j = MaterialShapeUtils.m20140b();
        this.f23430k = MaterialShapeUtils.m20140b();
        this.f23431l = MaterialShapeUtils.m20140b();
        this.f23432m = MaterialShapeUtils.m20140b();
    }

    @NonNull
    /* renamed from: a */
    public static CornerSize m20128a(TypedArray typedArray, int i, @NonNull CornerSize cornerSize) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return cornerSize;
        }
        int i2 = peekValue.type;
        if (i2 == 5) {
            return new AbsoluteCornerSize(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new RelativeCornerSize(peekValue.getFraction(1.0f, 1.0f)) : cornerSize;
    }

    @NonNull
    /* renamed from: a */
    public ShapeAppearanceModel m20135a(float f) {
        return m20112n().m20110a(f).m20111a();
    }

    @NonNull
    /* renamed from: a */
    public ShapeAppearanceModel m20126a(@NonNull CornerSize cornerSize) {
        return m20112n().m20107a(cornerSize).m20111a();
    }

    @NonNull
    /* renamed from: a */
    public ShapeAppearanceModel m20125a(@NonNull CornerSizeUnaryOperator cornerSizeUnaryOperator) {
        return m20112n().m20090d(cornerSizeUnaryOperator.mo19151a(m20115k())).m20086e(cornerSizeUnaryOperator.mo19151a(m20113m())).m20101b(cornerSizeUnaryOperator.mo19151a(m20122d())).m20095c(cornerSizeUnaryOperator.mo19151a(m20120f())).m20111a();
    }

    /* renamed from: a */
    public boolean m20127a(@NonNull RectF rectF) {
        boolean z = this.f23432m.getClass().equals(EdgeTreatment.class) && this.f23430k.getClass().equals(EdgeTreatment.class) && this.f23429j.getClass().equals(EdgeTreatment.class) && this.f23431l.getClass().equals(EdgeTreatment.class);
        float a = this.f23425f.mo20138a(rectF);
        return z && ((this.f23426g.mo20138a(rectF) > a ? 1 : (this.f23426g.mo20138a(rectF) == a ? 0 : -1)) == 0 && (this.f23428i.mo20138a(rectF) > a ? 1 : (this.f23428i.mo20138a(rectF) == a ? 0 : -1)) == 0 && (this.f23427h.mo20138a(rectF) > a ? 1 : (this.f23427h.mo20138a(rectF) == a ? 0 : -1)) == 0) && ((this.f23422c instanceof RoundedCornerTreatment) && (this.f23421b instanceof RoundedCornerTreatment) && (this.f23423d instanceof RoundedCornerTreatment) && (this.f23424e instanceof RoundedCornerTreatment));
    }
}
