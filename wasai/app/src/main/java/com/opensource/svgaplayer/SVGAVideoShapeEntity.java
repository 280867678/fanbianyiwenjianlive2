package com.opensource.svgaplayer;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.opensource.svgaplayer.p391a.ShapeEntity;
import com.opensource.svgaplayer.p391a.Transform;
import com.tencent.imsdk.TIMImageElem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p044b.NoWhenBranchMatchedException;
import p044b.Unit;
import p044b.p047c.p049b.Intrinsics;
import p044b.p050d.C0815d;
import p044b.p050d.Ranges;
import p044b.p052f.C0823h;

/* renamed from: com.opensource.svgaplayer.o */
/* loaded from: classes.dex */
public final class SVGAVideoShapeEntity {

    /* renamed from: a */
    private EnumC3714b f17250a = EnumC3714b.shape;

    /* renamed from: b */
    private Map<String, ? extends Object> f17251b;

    /* renamed from: c */
    private C3713a f17252c;

    /* renamed from: d */
    private Matrix f17253d;

    /* renamed from: e */
    private Path f17254e;

    /* compiled from: SVGAVideoShapeEntity.kt */
    /* renamed from: com.opensource.svgaplayer.o$b */
    /* loaded from: classes.dex */
    public enum EnumC3714b {
        shape,
        rect,
        ellipse,
        keep
    }

    /* compiled from: SVGAVideoShapeEntity.kt */
    /* renamed from: com.opensource.svgaplayer.o$a */
    /* loaded from: classes.dex */
    public static final class C3713a {

        /* renamed from: a */
        private int f17255a;

        /* renamed from: b */
        private int f17256b;

        /* renamed from: c */
        private float f17257c;

        /* renamed from: f */
        private int f17260f;

        /* renamed from: d */
        private String f17258d = "butt";

        /* renamed from: e */
        private String f17259e = "miter";

        /* renamed from: g */
        private float[] f17261g = new float[0];

        /* renamed from: a */
        public final int m6819a() {
            return this.f17255a;
        }

        /* renamed from: a */
        public final void m6817a(int i) {
            this.f17255a = i;
        }

        /* renamed from: b */
        public final int m6814b() {
            return this.f17256b;
        }

        /* renamed from: b */
        public final void m6813b(int i) {
            this.f17256b = i;
        }

        /* renamed from: a */
        public final void m6818a(float f) {
            this.f17257c = f;
        }

        /* renamed from: c */
        public final float m6811c() {
            return this.f17257c;
        }

        /* renamed from: a */
        public final void m6816a(String str) {
            Intrinsics.m21617b(str, "<set-?>");
            this.f17258d = str;
        }

        /* renamed from: d */
        public final String m6809d() {
            return this.f17258d;
        }

        /* renamed from: b */
        public final void m6812b(String str) {
            Intrinsics.m21617b(str, "<set-?>");
            this.f17259e = str;
        }

        /* renamed from: e */
        public final String m6808e() {
            return this.f17259e;
        }

        /* renamed from: c */
        public final void m6810c(int i) {
            this.f17260f = i;
        }

        /* renamed from: f */
        public final int m6807f() {
            return this.f17260f;
        }

        /* renamed from: a */
        public final void m6815a(float[] fArr) {
            Intrinsics.m21617b(fArr, "<set-?>");
            this.f17261g = fArr;
        }

        /* renamed from: g */
        public final float[] m6806g() {
            return this.f17261g;
        }
    }

    /* renamed from: a */
    public final C3713a m6832a() {
        return this.f17252c;
    }

    /* renamed from: b */
    public final Matrix m6829b() {
        return this.f17253d;
    }

    public SVGAVideoShapeEntity(JSONObject jSONObject) {
        Intrinsics.m21617b(jSONObject, "obj");
        m6830a(jSONObject);
        m6827b(jSONObject);
        m6824c(jSONObject);
        m6821d(jSONObject);
        m6820e();
    }

    public SVGAVideoShapeEntity(ShapeEntity eVar) {
        Intrinsics.m21617b(eVar, "obj");
        m6831a(eVar);
        m6828b(eVar);
        m6825c(eVar);
        m6822d(eVar);
    }

    /* renamed from: c */
    public final boolean m6826c() {
        return Intrinsics.m21622a(this.f17250a, EnumC3714b.keep);
    }

    /* renamed from: d */
    public final Path m6823d() {
        return this.f17254e;
    }

    /* renamed from: a */
    private final void m6830a(JSONObject jSONObject) {
        String optString = jSONObject.optString("type");
        if (optString != null) {
            String str = optString;
            if (C0823h.m21595a(str, "shape", true)) {
                this.f17250a = EnumC3714b.shape;
            } else if (C0823h.m21595a(str, "rect", true)) {
                this.f17250a = EnumC3714b.rect;
            } else if (C0823h.m21595a(str, "ellipse", true)) {
                this.f17250a = EnumC3714b.ellipse;
            } else if (C0823h.m21595a(str, "keep", true)) {
                this.f17250a = EnumC3714b.keep;
            }
            Unit cVar = Unit.f4363a;
        }
    }

    /* renamed from: a */
    private final void m6831a(ShapeEntity eVar) {
        EnumC3714b bVar;
        ShapeEntity.EnumC3688g gVar = eVar.f17058c;
        if (gVar != null) {
            switch (C3715p.f17267a[gVar.ordinal()]) {
                case 1:
                    bVar = EnumC3714b.shape;
                    break;
                case 2:
                    bVar = EnumC3714b.rect;
                    break;
                case 3:
                    bVar = EnumC3714b.ellipse;
                    break;
                case 4:
                    bVar = EnumC3714b.keep;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            this.f17250a = bVar;
            Unit cVar = Unit.f4363a;
        }
    }

    /* renamed from: b */
    private final void m6827b(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        if (optJSONObject != null) {
            JSONObject jSONObject2 = optJSONObject;
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject2.get(next);
                if (obj != null) {
                    hashMap.put(next, obj);
                }
            }
            this.f17251b = hashMap;
            Unit cVar = Unit.f4363a;
        }
    }

    /* renamed from: b */
    private final void m6828b(ShapeEntity eVar) {
        String str;
        HashMap hashMap = new HashMap();
        ShapeEntity.C3675e eVar2 = eVar.f17061f;
        if (!(eVar2 == null || (str = eVar2.f17100b) == null)) {
            hashMap.put("d", str);
        }
        ShapeEntity.C3668b bVar = eVar.f17063h;
        if (bVar != null) {
            ShapeEntity.C3668b bVar2 = bVar;
            Float f = bVar2.f17075f;
            if (f == null) {
                f = Float.valueOf(0.0f);
            }
            hashMap.put("x", f);
            Float f2 = bVar2.f17076g;
            if (f2 == null) {
                f2 = Float.valueOf(0.0f);
            }
            hashMap.put("y", f2);
            Float f3 = bVar2.f17077h;
            if (f3 == null) {
                f3 = Float.valueOf(0.0f);
            }
            hashMap.put("radiusX", f3);
            Float f4 = bVar2.f17078i;
            if (f4 == null) {
                f4 = Float.valueOf(0.0f);
            }
            hashMap.put("radiusY", f4);
        }
        ShapeEntity.C3672d dVar = eVar.f17062g;
        if (dVar != null) {
            ShapeEntity.C3672d dVar2 = dVar;
            Float f5 = dVar2.f17089g;
            if (f5 == null) {
                f5 = Float.valueOf(0.0f);
            }
            hashMap.put("x", f5);
            Float f6 = dVar2.f17090h;
            if (f6 == null) {
                f6 = Float.valueOf(0.0f);
            }
            hashMap.put("y", f6);
            Float f7 = dVar2.f17091i;
            if (f7 == null) {
                f7 = Float.valueOf(0.0f);
            }
            hashMap.put("width", f7);
            Float f8 = dVar2.f17092j;
            if (f8 == null) {
                f8 = Float.valueOf(0.0f);
            }
            hashMap.put("height", f8);
            Float f9 = dVar2.f17093k;
            if (f9 == null) {
                f9 = Float.valueOf(0.0f);
            }
            hashMap.put("cornerRadius", f9);
        }
        this.f17251b = hashMap;
    }

    /* renamed from: c */
    private final void m6824c(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("styles");
        if (optJSONObject != null) {
            JSONObject jSONObject2 = optJSONObject;
            C3713a aVar = new C3713a();
            JSONArray optJSONArray = jSONObject2.optJSONArray("fill");
            if (optJSONArray != null) {
                JSONArray jSONArray = optJSONArray;
                if (jSONArray.length() == 4) {
                    double optDouble = jSONArray.optDouble(3);
                    double d = (double) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                    aVar.m6817a(Color.argb((int) (optDouble * d), (int) (jSONArray.optDouble(0) * d), (int) (jSONArray.optDouble(1) * d), (int) (jSONArray.optDouble(2) * d)));
                }
                Unit cVar = Unit.f4363a;
            }
            JSONArray optJSONArray2 = jSONObject2.optJSONArray("stroke");
            if (optJSONArray2 != null) {
                JSONArray jSONArray2 = optJSONArray2;
                if (jSONArray2.length() == 4) {
                    double optDouble2 = jSONArray2.optDouble(3);
                    double d2 = (double) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                    aVar.m6813b(Color.argb((int) (optDouble2 * d2), (int) (jSONArray2.optDouble(0) * d2), (int) (jSONArray2.optDouble(1) * d2), (int) (jSONArray2.optDouble(2) * d2)));
                }
                Unit cVar2 = Unit.f4363a;
            }
            aVar.m6818a((float) jSONObject2.optDouble("strokeWidth", 0.0d));
            String optString = jSONObject2.optString("lineCap", "butt");
            Intrinsics.m21621a((Object) optString, "it.optString(\"lineCap\", \"butt\")");
            aVar.m6816a(optString);
            String optString2 = jSONObject2.optString("lineJoin", "miter");
            Intrinsics.m21621a((Object) optString2, "it.optString(\"lineJoin\", \"miter\")");
            aVar.m6812b(optString2);
            aVar.m6810c(jSONObject2.optInt("miterLimit", 0));
            JSONArray optJSONArray3 = jSONObject2.optJSONArray("lineDash");
            if (optJSONArray3 != null) {
                JSONArray jSONArray3 = optJSONArray3;
                aVar.m6815a(new float[jSONArray3.length()]);
                Ranges b = C0815d.m21604b(0, jSONArray3.length());
                int a = b.m21614a();
                int b2 = b.m21613b();
                if (a <= b2) {
                    while (true) {
                        aVar.m6806g()[a] = (float) jSONArray3.optDouble(a, 0.0d);
                        if (a == b2) {
                            break;
                        }
                        a++;
                    }
                }
                Unit cVar3 = Unit.f4363a;
            }
            this.f17252c = aVar;
            Unit cVar4 = Unit.f4363a;
        }
    }

    /* renamed from: c */
    private final void m6825c(ShapeEntity eVar) {
        ShapeEntity.C3678f fVar = eVar.f17059d;
        if (fVar != null) {
            ShapeEntity.C3678f fVar2 = fVar;
            C3713a aVar = new C3713a();
            ShapeEntity.C3678f.C3685e eVar2 = fVar2.f17110i;
            float f = 0.0f;
            if (eVar2 != null) {
                ShapeEntity.C3678f.C3685e eVar3 = eVar2;
                Float f2 = eVar3.f17148i;
                float floatValue = f2 != null ? f2.floatValue() : 0.0f;
                float f3 = (float) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                int i = (int) (floatValue * f3);
                Float f4 = eVar3.f17145f;
                int floatValue2 = (int) ((f4 != null ? f4.floatValue() : 0.0f) * f3);
                Float f5 = eVar3.f17146g;
                int floatValue3 = (int) ((f5 != null ? f5.floatValue() : 0.0f) * f3);
                Float f6 = eVar3.f17147h;
                aVar.m6817a(Color.argb(i, floatValue2, floatValue3, (int) ((f6 != null ? f6.floatValue() : 0.0f) * f3)));
                Unit cVar = Unit.f4363a;
            }
            ShapeEntity.C3678f.C3685e eVar4 = fVar2.f17111j;
            if (eVar4 != null) {
                ShapeEntity.C3678f.C3685e eVar5 = eVar4;
                Float f7 = eVar5.f17148i;
                float floatValue4 = f7 != null ? f7.floatValue() : 0.0f;
                float f8 = (float) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                int i2 = (int) (floatValue4 * f8);
                Float f9 = eVar5.f17145f;
                int floatValue5 = (int) ((f9 != null ? f9.floatValue() : 0.0f) * f8);
                Float f10 = eVar5.f17146g;
                int floatValue6 = (int) ((f10 != null ? f10.floatValue() : 0.0f) * f8);
                Float f11 = eVar5.f17147h;
                aVar.m6813b(Color.argb(i2, floatValue5, floatValue6, (int) ((f11 != null ? f11.floatValue() : 0.0f) * f8)));
                Unit cVar2 = Unit.f4363a;
            }
            Float f12 = fVar2.f17112k;
            aVar.m6818a(f12 != null ? f12.floatValue() : 0.0f);
            ShapeEntity.C3678f.EnumC3680b bVar = fVar2.f17113l;
            if (bVar != null) {
                switch (C3715p.f17268b[bVar.ordinal()]) {
                    case 1:
                        aVar.m6816a("butt");
                        break;
                    case 2:
                        aVar.m6816a("round");
                        break;
                    case 3:
                        aVar.m6816a("square");
                        break;
                }
                Unit cVar3 = Unit.f4363a;
            }
            ShapeEntity.C3678f.EnumC3682c cVar4 = fVar2.f17114m;
            if (cVar4 != null) {
                switch (C3715p.f17269c[cVar4.ordinal()]) {
                    case 1:
                        aVar.m6812b("bevel");
                        break;
                    case 2:
                        aVar.m6812b("miter");
                        break;
                    case 3:
                        aVar.m6812b("round");
                        break;
                }
                Unit cVar5 = Unit.f4363a;
            }
            Float f13 = fVar2.f17115n;
            if (f13 != null) {
                f = f13.floatValue();
            }
            aVar.m6810c((int) f);
            aVar.m6815a(new float[3]);
            Float f14 = fVar2.f17116o;
            if (f14 != null) {
                aVar.m6806g()[0] = f14.floatValue();
                Unit cVar6 = Unit.f4363a;
            }
            Float f15 = fVar2.f17117p;
            if (f15 != null) {
                aVar.m6806g()[1] = f15.floatValue();
                Unit cVar7 = Unit.f4363a;
            }
            Float f16 = fVar2.f17118q;
            if (f16 != null) {
                aVar.m6806g()[2] = f16.floatValue();
                Unit cVar8 = Unit.f4363a;
            }
            this.f17252c = aVar;
            Unit cVar9 = Unit.f4363a;
        }
    }

    /* renamed from: d */
    private final void m6821d(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("transform");
        if (optJSONObject != null) {
            JSONObject jSONObject2 = optJSONObject;
            Matrix matrix = new Matrix();
            double optDouble = jSONObject2.optDouble(HmsInstanceId.f15345a, 1.0d);
            double optDouble2 = jSONObject2.optDouble(HmsInstanceIdEx.f15351a, 0.0d);
            float f = (float) 0.0d;
            matrix.setValues(new float[]{(float) optDouble, (float) jSONObject2.optDouble("c", 0.0d), (float) jSONObject2.optDouble("tx", 0.0d), (float) optDouble2, (float) jSONObject2.optDouble("d", 1.0d), (float) jSONObject2.optDouble("ty", 0.0d), f, f, (float) 1.0d});
            this.f17253d = matrix;
            Unit cVar = Unit.f4363a;
        }
    }

    /* renamed from: d */
    private final void m6822d(ShapeEntity eVar) {
        Transform gVar = eVar.f17060e;
        if (gVar != null) {
            Transform gVar2 = gVar;
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            Float f = gVar2.f17172h;
            float floatValue = f != null ? f.floatValue() : 1.0f;
            Float f2 = gVar2.f17173i;
            float floatValue2 = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = gVar2.f17174j;
            float floatValue3 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = gVar2.f17175k;
            float floatValue4 = f4 != null ? f4.floatValue() : 1.0f;
            Float f5 = gVar2.f17176l;
            float floatValue5 = f5 != null ? f5.floatValue() : 0.0f;
            Float f6 = gVar2.f17177m;
            float floatValue6 = f6 != null ? f6.floatValue() : 0.0f;
            fArr[0] = floatValue;
            fArr[1] = floatValue3;
            fArr[2] = floatValue5;
            fArr[3] = floatValue2;
            fArr[4] = floatValue4;
            fArr[5] = floatValue6;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            matrix.setValues(fArr);
            this.f17253d = matrix;
            Unit cVar = Unit.f4363a;
        }
    }

    /* renamed from: e */
    public final void m6820e() {
        if (this.f17254e == null) {
            C3716q.m6805a().reset();
            Object obj = null;
            if (Intrinsics.m21622a(this.f17250a, EnumC3714b.shape)) {
                Map<String, ? extends Object> map = this.f17251b;
                Object obj2 = map != null ? map.get("d") : null;
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str != null) {
                    new SVGAPath(str).m6851a(C3716q.m6805a());
                    Unit cVar = Unit.f4363a;
                }
            } else if (Intrinsics.m21622a(this.f17250a, EnumC3714b.ellipse)) {
                Map<String, ? extends Object> map2 = this.f17251b;
                Object obj3 = map2 != null ? map2.get("x") : null;
                if (!(obj3 instanceof Number)) {
                    obj3 = null;
                }
                Number number = (Number) obj3;
                if (number != null) {
                    Map<String, ? extends Object> map3 = this.f17251b;
                    Object obj4 = map3 != null ? map3.get("y") : null;
                    if (!(obj4 instanceof Number)) {
                        obj4 = null;
                    }
                    Number number2 = (Number) obj4;
                    if (number2 != null) {
                        Map<String, ? extends Object> map4 = this.f17251b;
                        Object obj5 = map4 != null ? map4.get("radiusX") : null;
                        if (!(obj5 instanceof Number)) {
                            obj5 = null;
                        }
                        Number number3 = (Number) obj5;
                        if (number3 != null) {
                            Map<String, ? extends Object> map5 = this.f17251b;
                            Object obj6 = map5 != null ? map5.get("radiusY") : null;
                            if (obj6 instanceof Number) {
                                obj = obj6;
                            }
                            Number number4 = (Number) obj;
                            if (number4 != null) {
                                float floatValue = number.floatValue();
                                float floatValue2 = number2.floatValue();
                                float floatValue3 = number3.floatValue();
                                float floatValue4 = number4.floatValue();
                                C3716q.m6805a().addOval(new RectF(floatValue - floatValue3, floatValue2 - floatValue4, floatValue + floatValue3, floatValue2 + floatValue4), Path.Direction.CW);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (Intrinsics.m21622a(this.f17250a, EnumC3714b.rect)) {
                Map<String, ? extends Object> map6 = this.f17251b;
                Object obj7 = map6 != null ? map6.get("x") : null;
                if (!(obj7 instanceof Number)) {
                    obj7 = null;
                }
                Number number5 = (Number) obj7;
                if (number5 != null) {
                    Map<String, ? extends Object> map7 = this.f17251b;
                    Object obj8 = map7 != null ? map7.get("y") : null;
                    if (!(obj8 instanceof Number)) {
                        obj8 = null;
                    }
                    Number number6 = (Number) obj8;
                    if (number6 != null) {
                        Map<String, ? extends Object> map8 = this.f17251b;
                        Object obj9 = map8 != null ? map8.get("width") : null;
                        if (!(obj9 instanceof Number)) {
                            obj9 = null;
                        }
                        Number number7 = (Number) obj9;
                        if (number7 != null) {
                            Map<String, ? extends Object> map9 = this.f17251b;
                            Object obj10 = map9 != null ? map9.get("height") : null;
                            if (!(obj10 instanceof Number)) {
                                obj10 = null;
                            }
                            Number number8 = (Number) obj10;
                            if (number8 != null) {
                                Map<String, ? extends Object> map10 = this.f17251b;
                                Object obj11 = map10 != null ? map10.get("cornerRadius") : null;
                                if (obj11 instanceof Number) {
                                    obj = obj11;
                                }
                                Number number9 = (Number) obj;
                                if (number9 != null) {
                                    float floatValue5 = number5.floatValue();
                                    float floatValue6 = number6.floatValue();
                                    float floatValue7 = number7.floatValue();
                                    float floatValue8 = number8.floatValue();
                                    float floatValue9 = number9.floatValue();
                                    C3716q.m6805a().addRoundRect(new RectF(floatValue5, floatValue6, floatValue7 + floatValue5, floatValue8 + floatValue6), floatValue9, floatValue9, Path.Direction.CW);
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f17254e = new Path();
            Path path = this.f17254e;
            if (path != null) {
                path.addPath(C3716q.m6805a());
            }
        }
    }
}
