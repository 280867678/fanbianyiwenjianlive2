package tencent.p559r8;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import java.util.Objects;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.r8.l */
/* loaded from: classes.dex */
public class ShapeAppearanceModel {

    /* renamed from: m */
    public static final CornerSize f19662m = new RelativeCornerSize(0.5f);

    /* renamed from: a */
    public CornerTreatment f19663a;

    /* renamed from: b */
    public CornerTreatment f19664b;

    /* renamed from: c */
    public CornerTreatment f19665c;

    /* renamed from: d */
    public CornerTreatment f19666d;

    /* renamed from: e */
    public CornerSize f19667e;

    /* renamed from: f */
    public CornerSize f19668f;

    /* renamed from: g */
    public CornerSize f19669g;

    /* renamed from: h */
    public CornerSize f19670h;

    /* renamed from: i */
    public EdgeTreatment f19671i;

    /* renamed from: j */
    public EdgeTreatment f19672j;

    /* renamed from: k */
    public EdgeTreatment f19673k;

    /* renamed from: l */
    public EdgeTreatment f19674l;

    public ShapeAppearanceModel(C5079b bVar, C5078a aVar) {
        this.f19663a = bVar.f19675a;
        this.f19664b = bVar.f19676b;
        this.f19665c = bVar.f19677c;
        this.f19666d = bVar.f19678d;
        this.f19667e = bVar.f19679e;
        this.f19668f = bVar.f19680f;
        this.f19669g = bVar.f19681g;
        this.f19670h = bVar.f19682h;
        this.f19671i = bVar.f19683i;
        this.f19672j = bVar.f19684j;
        this.f19673k = bVar.f19685k;
        this.f19674l = bVar.f19686l;
    }

    /* renamed from: a */
    public static C5079b m3849a(Context context, int i, int i2, CornerSize cVar) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C5582a.f21227Q);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            CornerSize c = m3847c(obtainStyledAttributes, 5, cVar);
            CornerSize c2 = m3847c(obtainStyledAttributes, 8, c);
            CornerSize c3 = m3847c(obtainStyledAttributes, 9, c);
            CornerSize c4 = m3847c(obtainStyledAttributes, 7, c);
            CornerSize c5 = m3847c(obtainStyledAttributes, 6, c);
            C5079b bVar = new C5079b();
            CornerTreatment t = AnimatorSetCompat.m2316t(i4);
            bVar.f19675a = t;
            C5079b.m3843b(t);
            bVar.f19679e = c2;
            CornerTreatment t2 = AnimatorSetCompat.m2316t(i5);
            bVar.f19676b = t2;
            C5079b.m3843b(t2);
            bVar.f19680f = c3;
            CornerTreatment t3 = AnimatorSetCompat.m2316t(i6);
            bVar.f19677c = t3;
            C5079b.m3843b(t3);
            bVar.f19681g = c4;
            CornerTreatment t4 = AnimatorSetCompat.m2316t(i7);
            bVar.f19678d = t4;
            C5079b.m3843b(t4);
            bVar.f19682h = c5;
            return bVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static C5079b m3848b(Context context, AttributeSet attributeSet, int i, int i2, CornerSize cVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21216F, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return m3849a(context, resourceId, resourceId2, cVar);
    }

    /* renamed from: c */
    public static CornerSize m3847c(TypedArray typedArray, int i, CornerSize cVar) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return cVar;
        }
        int i2 = peekValue.type;
        if (i2 == 5) {
            return new AbsoluteCornerSize(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new RelativeCornerSize(peekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    /* renamed from: d */
    public boolean m3846d(RectF rectF) {
        boolean z = this.f19674l.getClass().equals(EdgeTreatment.class) && this.f19672j.getClass().equals(EdgeTreatment.class) && this.f19671i.getClass().equals(EdgeTreatment.class) && this.f19673k.getClass().equals(EdgeTreatment.class);
        float a = this.f19667e.mo3851a(rectF);
        return z && ((this.f19668f.mo3851a(rectF) > a ? 1 : (this.f19668f.mo3851a(rectF) == a ? 0 : -1)) == 0 && (this.f19670h.mo3851a(rectF) > a ? 1 : (this.f19670h.mo3851a(rectF) == a ? 0 : -1)) == 0 && (this.f19669g.mo3851a(rectF) > a ? 1 : (this.f19669g.mo3851a(rectF) == a ? 0 : -1)) == 0) && ((this.f19664b instanceof RoundedCornerTreatment) && (this.f19663a instanceof RoundedCornerTreatment) && (this.f19665c instanceof RoundedCornerTreatment) && (this.f19666d instanceof RoundedCornerTreatment));
    }

    /* renamed from: e */
    public ShapeAppearanceModel m3845e(float f) {
        C5079b bVar = new C5079b(this);
        bVar.m3842c(f);
        return bVar.m3844a();
    }

    /* compiled from: ShapeAppearanceModel.java */
    /* renamed from: tencent.r8.l$b */
    /* loaded from: classes.dex */
    public static final class C5079b {

        /* renamed from: a */
        public CornerTreatment f19675a;

        /* renamed from: b */
        public CornerTreatment f19676b;

        /* renamed from: c */
        public CornerTreatment f19677c;

        /* renamed from: d */
        public CornerTreatment f19678d;

        /* renamed from: e */
        public CornerSize f19679e;

        /* renamed from: f */
        public CornerSize f19680f;

        /* renamed from: g */
        public CornerSize f19681g;

        /* renamed from: h */
        public CornerSize f19682h;

        /* renamed from: i */
        public EdgeTreatment f19683i;

        /* renamed from: j */
        public EdgeTreatment f19684j;

        /* renamed from: k */
        public EdgeTreatment f19685k;

        /* renamed from: l */
        public EdgeTreatment f19686l;

        public C5079b() {
            this.f19675a = new RoundedCornerTreatment();
            this.f19676b = new RoundedCornerTreatment();
            this.f19677c = new RoundedCornerTreatment();
            this.f19678d = new RoundedCornerTreatment();
            this.f19679e = new AbsoluteCornerSize(0.0f);
            this.f19680f = new AbsoluteCornerSize(0.0f);
            this.f19681g = new AbsoluteCornerSize(0.0f);
            this.f19682h = new AbsoluteCornerSize(0.0f);
            this.f19683i = new EdgeTreatment();
            this.f19684j = new EdgeTreatment();
            this.f19685k = new EdgeTreatment();
            this.f19686l = new EdgeTreatment();
        }

        /* renamed from: b */
        public static float m3843b(CornerTreatment dVar) {
            if (dVar instanceof RoundedCornerTreatment) {
                Objects.requireNonNull((RoundedCornerTreatment) dVar);
                return -1.0f;
            }
            if (dVar instanceof CutCornerTreatment) {
                Objects.requireNonNull((CutCornerTreatment) dVar);
            }
            return -1.0f;
        }

        /* renamed from: a */
        public ShapeAppearanceModel m3844a() {
            return new ShapeAppearanceModel(this, null);
        }

        /* renamed from: c */
        public C5079b m3842c(float f) {
            this.f19679e = new AbsoluteCornerSize(f);
            this.f19680f = new AbsoluteCornerSize(f);
            this.f19681g = new AbsoluteCornerSize(f);
            this.f19682h = new AbsoluteCornerSize(f);
            return this;
        }

        /* renamed from: d */
        public C5079b m3841d(float f) {
            this.f19682h = new AbsoluteCornerSize(f);
            return this;
        }

        /* renamed from: e */
        public C5079b m3840e(float f) {
            this.f19681g = new AbsoluteCornerSize(f);
            return this;
        }

        /* renamed from: f */
        public C5079b m3839f(float f) {
            this.f19679e = new AbsoluteCornerSize(f);
            return this;
        }

        /* renamed from: g */
        public C5079b m3838g(float f) {
            this.f19680f = new AbsoluteCornerSize(f);
            return this;
        }

        public C5079b(ShapeAppearanceModel lVar) {
            this.f19675a = new RoundedCornerTreatment();
            this.f19676b = new RoundedCornerTreatment();
            this.f19677c = new RoundedCornerTreatment();
            this.f19678d = new RoundedCornerTreatment();
            this.f19679e = new AbsoluteCornerSize(0.0f);
            this.f19680f = new AbsoluteCornerSize(0.0f);
            this.f19681g = new AbsoluteCornerSize(0.0f);
            this.f19682h = new AbsoluteCornerSize(0.0f);
            this.f19683i = new EdgeTreatment();
            this.f19684j = new EdgeTreatment();
            this.f19685k = new EdgeTreatment();
            this.f19686l = new EdgeTreatment();
            this.f19675a = lVar.f19663a;
            this.f19676b = lVar.f19664b;
            this.f19677c = lVar.f19665c;
            this.f19678d = lVar.f19666d;
            this.f19679e = lVar.f19667e;
            this.f19680f = lVar.f19668f;
            this.f19681g = lVar.f19669g;
            this.f19682h = lVar.f19670h;
            this.f19683i = lVar.f19671i;
            this.f19684j = lVar.f19672j;
            this.f19685k = lVar.f19673k;
            this.f19686l = lVar.f19674l;
        }
    }

    public ShapeAppearanceModel() {
        this.f19663a = new RoundedCornerTreatment();
        this.f19664b = new RoundedCornerTreatment();
        this.f19665c = new RoundedCornerTreatment();
        this.f19666d = new RoundedCornerTreatment();
        this.f19667e = new AbsoluteCornerSize(0.0f);
        this.f19668f = new AbsoluteCornerSize(0.0f);
        this.f19669g = new AbsoluteCornerSize(0.0f);
        this.f19670h = new AbsoluteCornerSize(0.0f);
        this.f19671i = new EdgeTreatment();
        this.f19672j = new EdgeTreatment();
        this.f19673k = new EdgeTreatment();
        this.f19674l = new EdgeTreatment();
    }
}
