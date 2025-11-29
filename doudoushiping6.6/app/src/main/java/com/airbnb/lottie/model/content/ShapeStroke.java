package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.model.p055a.C2560a;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2563d;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.C2449r;
import java.util.List;

/* loaded from: classes2.dex */
public class ShapeStroke implements AbstractC2579b {

    /* renamed from: a */
    private final String f4976a;
    @AbstractC0209ag

    /* renamed from: b */
    private final C2561b f4977b;

    /* renamed from: c */
    private final List<C2561b> f4978c;

    /* renamed from: d */
    private final C2560a f4979d;

    /* renamed from: e */
    private final C2563d f4980e;

    /* renamed from: f */
    private final C2561b f4981f;

    /* renamed from: g */
    private final LineCapType f4982g;

    /* renamed from: h */
    private final LineJoinType f4983h;

    /* loaded from: classes2.dex */
    public enum LineCapType {
        Butt,
        Round,
        Unknown;

        public Paint.Cap toPaintCap() {
            int i = C25771.f4984a[ordinal()];
            if (i == 1) {
                return Paint.Cap.BUTT;
            }
            if (i != 2) {
                return Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }
    }

    /* renamed from: com.airbnb.lottie.model.content.ShapeStroke$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C25771 {

        /* renamed from: a */
        static final /* synthetic */ int[] f4984a;

        /* renamed from: b */
        static final /* synthetic */ int[] f4985b = new int[LineJoinType.values().length];

        static {
            try {
                f4985b[LineJoinType.Bevel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4985b[LineJoinType.Miter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4985b[LineJoinType.Round.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4984a = new int[LineCapType.values().length];
            try {
                f4984a[LineCapType.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4984a[LineCapType.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4984a[LineCapType.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public enum LineJoinType {
        Miter,
        Round,
        Bevel;

        public Paint.Join toPaintJoin() {
            int i = C25771.f4985b[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public ShapeStroke(String str, @AbstractC0209ag C2561b bVar, List<C2561b> list, C2560a aVar, C2563d dVar, C2561b bVar2, LineCapType lineCapType, LineJoinType lineJoinType) {
        this.f4976a = str;
        this.f4977b = bVar;
        this.f4978c = list;
        this.f4979d = aVar;
        this.f4980e = dVar;
        this.f4981f = bVar2;
        this.f4982g = lineCapType;
        this.f4983h = lineJoinType;
    }

    @Override // com.airbnb.lottie.model.content.AbstractC2579b
    /* renamed from: a */
    public AbstractC2431b mo67278a(C2537g gVar, AbstractC2594a aVar) {
        return new C2449r(gVar, aVar, this);
    }

    /* renamed from: a */
    public String m67339a() {
        return this.f4976a;
    }

    /* renamed from: b */
    public C2560a m67338b() {
        return this.f4979d;
    }

    /* renamed from: c */
    public C2563d m67337c() {
        return this.f4980e;
    }

    /* renamed from: d */
    public C2561b m67336d() {
        return this.f4981f;
    }

    /* renamed from: e */
    public List<C2561b> m67335e() {
        return this.f4978c;
    }

    /* renamed from: f */
    public C2561b m67334f() {
        return this.f4977b;
    }

    /* renamed from: g */
    public LineCapType m67333g() {
        return this.f4982g;
    }

    /* renamed from: h */
    public LineJoinType m67332h() {
        return this.f4983h;
    }
}
