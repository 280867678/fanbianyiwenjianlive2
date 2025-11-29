package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.p001v4.graphics.drawable.IconCompat;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Transform;
import com.slzhibo.library.utils.litepal.util.Const;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONObject;
import p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4277b;
import p067e.slzhibo.library.ui.view.widget.svga.entities.C5800d;
import p067e.slzhibo.library.ui.view.widget.svga.entities.SVGAPathEntity;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;
import p509g.p514i.p516b.Intrinsics;
import p509g.p521m.StringsJVM;

/* compiled from: SVGAVideoShapeEntity.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity */
/* loaded from: classes2.dex */
public final class SVGAVideoShapeEntity {

    /* renamed from: a */
    public Type f9412a = Type.shape;

    /* renamed from: b */
    public Map<String, ? extends Object> f9413b;

    /* renamed from: c */
    public C3045a f9414c;

    /* renamed from: d */
    public Matrix f9415d;

    /* renamed from: e */
    public Path f9416e;

    /* compiled from: SVGAVideoShapeEntity.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity$Type */
    /* loaded from: classes2.dex */
    public enum Type {
        shape,
        rect,
        ellipse,
        keep
    }

    /* compiled from: SVGAVideoShapeEntity.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity$a */
    /* loaded from: classes2.dex */
    public static final class C3045a {

        /* renamed from: a */
        public int f9417a;

        /* renamed from: b */
        public int f9418b;

        /* renamed from: c */
        public float f9419c;

        /* renamed from: f */
        public int f9422f;

        /* renamed from: d */
        public String f9420d = "butt";

        /* renamed from: e */
        public String f9421e = "miter";

        /* renamed from: g */
        public float[] f9423g = new float[0];

        /* renamed from: a */
        public final int m13299a() {
            return this.f9417a;
        }

        /* renamed from: b */
        public final String m13294b() {
            return this.f9420d;
        }

        /* renamed from: c */
        public final void m13290c(int i) {
            this.f9418b = i;
        }

        /* renamed from: d */
        public final String m13289d() {
            return this.f9421e;
        }

        /* renamed from: e */
        public final int m13288e() {
            return this.f9422f;
        }

        /* renamed from: f */
        public final int m13287f() {
            return this.f9418b;
        }

        /* renamed from: g */
        public final float m13286g() {
            return this.f9419c;
        }

        /* renamed from: a */
        public final void m13297a(int i) {
            this.f9417a = i;
        }

        /* renamed from: b */
        public final void m13292b(String str) {
            Intrinsics.m373b(str, "<set-?>");
            this.f9421e = str;
        }

        /* renamed from: c */
        public final float[] m13291c() {
            return this.f9423g;
        }

        /* renamed from: a */
        public final void m13298a(float f) {
            this.f9419c = f;
        }

        /* renamed from: b */
        public final void m13293b(int i) {
            this.f9422f = i;
        }

        /* renamed from: a */
        public final void m13296a(String str) {
            Intrinsics.m373b(str, "<set-?>");
            this.f9420d = str;
        }

        /* renamed from: a */
        public final void m13295a(float[] fArr) {
            Intrinsics.m373b(fArr, "<set-?>");
            this.f9423g = fArr;
        }
    }

    public SVGAVideoShapeEntity(JSONObject jSONObject) {
        Intrinsics.m373b(jSONObject, IconCompat.EXTRA_OBJ);
        m13301d(jSONObject);
        m13310a(jSONObject);
        m13307b(jSONObject);
        m13304c(jSONObject);
    }

    /* renamed from: a */
    public final void m13310a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            Intrinsics.m377a((Object) keys, "values.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = optJSONObject.get(next);
                if (obj != null) {
                    hashMap.put(next, obj);
                }
            }
            this.f9413b = hashMap;
        }
    }

    /* renamed from: b */
    public final Path m13309b() {
        return this.f9416e;
    }

    /* renamed from: c */
    public final C3045a m13306c() {
        return this.f9414c;
    }

    /* renamed from: d */
    public final Matrix m13303d() {
        return this.f9415d;
    }

    /* renamed from: e */
    public final boolean m13300e() {
        return this.f9412a == Type.keep;
    }

    /* renamed from: b */
    public final void m13307b(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("styles");
        if (optJSONObject != null) {
            C3045a aVar = new C3045a();
            JSONArray optJSONArray = optJSONObject.optJSONArray("fill");
            if (optJSONArray != null && optJSONArray.length() == 4) {
                double optDouble = optJSONArray.optDouble(3);
                double d = 255;
                Double.isNaN(d);
                double optDouble2 = optJSONArray.optDouble(0);
                Double.isNaN(d);
                int i = (int) (optDouble2 * d);
                double optDouble3 = optJSONArray.optDouble(1);
                Double.isNaN(d);
                double optDouble4 = optJSONArray.optDouble(2);
                Double.isNaN(d);
                aVar.m13297a(Color.argb((int) (optDouble * d), i, (int) (optDouble3 * d), (int) (optDouble4 * d)));
            }
            JSONArray optJSONArray2 = optJSONObject.optJSONArray("stroke");
            if (optJSONArray2 != null && optJSONArray2.length() == 4) {
                double optDouble5 = optJSONArray2.optDouble(3);
                double d2 = 255;
                Double.isNaN(d2);
                int i2 = (int) (optDouble5 * d2);
                double optDouble6 = optJSONArray2.optDouble(0);
                Double.isNaN(d2);
                double optDouble7 = optJSONArray2.optDouble(1);
                Double.isNaN(d2);
                double optDouble8 = optJSONArray2.optDouble(2);
                Double.isNaN(d2);
                aVar.m13290c(Color.argb(i2, (int) (optDouble6 * d2), (int) (optDouble7 * d2), (int) (optDouble8 * d2)));
            }
            aVar.m13298a((float) optJSONObject.optDouble("strokeWidth", 0.0d));
            String optString = optJSONObject.optString("lineCap", "butt");
            Intrinsics.m377a((Object) optString, "it.optString(\"lineCap\", \"butt\")");
            aVar.m13296a(optString);
            String optString2 = optJSONObject.optString("lineJoin", "miter");
            Intrinsics.m377a((Object) optString2, "it.optString(\"lineJoin\", \"miter\")");
            aVar.m13292b(optString2);
            aVar.m13293b(optJSONObject.optInt("miterLimit", 0));
            JSONArray optJSONArray3 = optJSONObject.optJSONArray("lineDash");
            if (optJSONArray3 != null) {
                aVar.m13295a(new float[optJSONArray3.length()]);
                int length = optJSONArray3.length();
                for (int i3 = 0; i3 < length; i3++) {
                    aVar.m13291c()[i3] = (float) optJSONArray3.optDouble(i3, 0.0d);
                }
            }
            this.f9414c = aVar;
        }
    }

    /* renamed from: c */
    public final void m13304c(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("transform");
        if (optJSONObject != null) {
            Matrix matrix = new Matrix();
            double optDouble = optJSONObject.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject.optDouble(AbstractC4277b.f13091n, 0.0d);
            float f = (float) 0.0d;
            matrix.setValues(new float[]{(float) optDouble, (float) optJSONObject.optDouble("c", 0.0d), (float) optJSONObject.optDouble("tx", 0.0d), (float) optDouble2, (float) optJSONObject.optDouble(PhotoMetadataUtils.f19744a, 1.0d), (float) optJSONObject.optDouble("ty", 0.0d), f, f, (float) 1.0d});
            this.f9415d = matrix;
        }
    }

    /* renamed from: d */
    public final void m13301d(JSONObject jSONObject) {
        String optString = jSONObject.optString("type");
        if (optString == null) {
            return;
        }
        if (StringsJVM.m329b(optString, "shape", true)) {
            this.f9412a = Type.shape;
        } else if (StringsJVM.m329b(optString, "rect", true)) {
            this.f9412a = Type.rect;
        } else if (StringsJVM.m329b(optString, "ellipse", true)) {
            this.f9412a = Type.ellipse;
        } else if (StringsJVM.m329b(optString, Const.Config.CASES_KEEP, true)) {
            this.f9412a = Type.keep;
        }
    }

    public SVGAVideoShapeEntity(ShapeEntity shapeEntity) {
        Intrinsics.m373b(shapeEntity, IconCompat.EXTRA_OBJ);
        m13302d(shapeEntity);
        m13311a(shapeEntity);
        m13308b(shapeEntity);
        m13305c(shapeEntity);
    }

    /* renamed from: d */
    public final void m13302d(ShapeEntity shapeEntity) {
        Type type;
        ShapeEntity.ShapeType shapeType = shapeEntity.type;
        if (shapeType != null) {
            int i = C5800d.f19122a[shapeType.ordinal()];
            if (i == 1) {
                type = Type.shape;
            } else if (i == 2) {
                type = Type.rect;
            } else if (i == 3) {
                type = Type.ellipse;
            } else if (i == 4) {
                type = Type.keep;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.f9412a = type;
        }
    }

    /* renamed from: a */
    public final void m13311a(ShapeEntity shapeEntity) {
        String str;
        HashMap hashMap = new HashMap();
        ShapeEntity.ShapeArgs shapeArgs = shapeEntity.shape;
        if (!(shapeArgs == null || (str = shapeArgs.f9436d) == null)) {
            hashMap.put(PhotoMetadataUtils.f19744a, str);
        }
        ShapeEntity.EllipseArgs ellipseArgs = shapeEntity.ellipse;
        if (ellipseArgs != null) {
            Float f = ellipseArgs.f9428x;
            if (f == null) {
                f = Float.valueOf(0.0f);
            }
            hashMap.put("x", f);
            Float f2 = ellipseArgs.f9429y;
            if (f2 == null) {
                f2 = Float.valueOf(0.0f);
            }
            hashMap.put("y", f2);
            Float f3 = ellipseArgs.radiusX;
            if (f3 == null) {
                f3 = Float.valueOf(0.0f);
            }
            hashMap.put("radiusX", f3);
            Float f4 = ellipseArgs.radiusY;
            if (f4 == null) {
                f4 = Float.valueOf(0.0f);
            }
            hashMap.put("radiusY", f4);
        }
        ShapeEntity.RectArgs rectArgs = shapeEntity.rect;
        if (rectArgs != null) {
            Float f5 = rectArgs.f9432x;
            if (f5 == null) {
                f5 = Float.valueOf(0.0f);
            }
            hashMap.put("x", f5);
            Float f6 = rectArgs.f9433y;
            if (f6 == null) {
                f6 = Float.valueOf(0.0f);
            }
            hashMap.put("y", f6);
            Float f7 = rectArgs.width;
            if (f7 == null) {
                f7 = Float.valueOf(0.0f);
            }
            hashMap.put("width", f7);
            Float f8 = rectArgs.height;
            if (f8 == null) {
                f8 = Float.valueOf(0.0f);
            }
            hashMap.put("height", f8);
            Float f9 = rectArgs.cornerRadius;
            if (f9 == null) {
                f9 = Float.valueOf(0.0f);
            }
            hashMap.put("cornerRadius", f9);
        }
        this.f9413b = hashMap;
    }

    /* renamed from: c */
    public final void m13305c(ShapeEntity shapeEntity) {
        Transform transform = shapeEntity.transform;
        if (transform != null) {
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            Float f = transform.f9446a;
            float floatValue = f != null ? f.floatValue() : 1.0f;
            Float f2 = transform.f9447b;
            float floatValue2 = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = transform.f9448c;
            float floatValue3 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = transform.f9449d;
            float floatValue4 = f4 != null ? f4.floatValue() : 1.0f;
            Float f5 = transform.f9450tx;
            float floatValue5 = f5 != null ? f5.floatValue() : 0.0f;
            Float f6 = transform.f9451ty;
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
            this.f9415d = matrix;
        }
    }

    /* renamed from: b */
    public final void m13308b(ShapeEntity shapeEntity) {
        ShapeEntity.ShapeStyle shapeStyle = shapeEntity.styles;
        if (shapeStyle != null) {
            C3045a aVar = new C3045a();
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor = shapeStyle.fill;
            float f = 0.0f;
            if (rGBAColor != null) {
                Float f2 = rGBAColor.f9438a;
                float f3 = 255;
                int floatValue = (int) ((f2 != null ? f2.floatValue() : 0.0f) * f3);
                Float f4 = rGBAColor.f9441r;
                int floatValue2 = (int) ((f4 != null ? f4.floatValue() : 0.0f) * f3);
                Float f5 = rGBAColor.f9440g;
                int floatValue3 = (int) ((f5 != null ? f5.floatValue() : 0.0f) * f3);
                Float f6 = rGBAColor.f9439b;
                aVar.m13297a(Color.argb(floatValue, floatValue2, floatValue3, (int) ((f6 != null ? f6.floatValue() : 0.0f) * f3)));
            }
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor2 = shapeStyle.stroke;
            if (rGBAColor2 != null) {
                Float f7 = rGBAColor2.f9438a;
                float f8 = 255;
                int floatValue4 = (int) ((f7 != null ? f7.floatValue() : 0.0f) * f8);
                Float f9 = rGBAColor2.f9441r;
                int floatValue5 = (int) ((f9 != null ? f9.floatValue() : 0.0f) * f8);
                Float f10 = rGBAColor2.f9440g;
                int floatValue6 = (int) ((f10 != null ? f10.floatValue() : 0.0f) * f8);
                Float f11 = rGBAColor2.f9439b;
                aVar.m13290c(Color.argb(floatValue4, floatValue5, floatValue6, (int) ((f11 != null ? f11.floatValue() : 0.0f) * f8)));
            }
            Float f12 = shapeStyle.strokeWidth;
            aVar.m13298a(f12 != null ? f12.floatValue() : 0.0f);
            ShapeEntity.ShapeStyle.LineCap lineCap = shapeStyle.lineCap;
            if (lineCap != null) {
                int i = C5800d.f19123b[lineCap.ordinal()];
                if (i == 1) {
                    aVar.m13296a("butt");
                } else if (i == 2) {
                    aVar.m13296a("round");
                } else if (i == 3) {
                    aVar.m13296a("square");
                }
            }
            ShapeEntity.ShapeStyle.LineJoin lineJoin = shapeStyle.lineJoin;
            if (lineJoin != null) {
                int i2 = C5800d.f19124c[lineJoin.ordinal()];
                if (i2 == 1) {
                    aVar.m13292b("bevel");
                } else if (i2 == 2) {
                    aVar.m13292b("miter");
                } else if (i2 == 3) {
                    aVar.m13292b("round");
                }
            }
            Float f13 = shapeStyle.miterLimit;
            if (f13 != null) {
                f = f13.floatValue();
            }
            aVar.m13293b((int) f);
            aVar.m13295a(new float[3]);
            Float f14 = shapeStyle.lineDashI;
            if (f14 != null) {
                aVar.m13291c()[0] = f14.floatValue();
            }
            Float f15 = shapeStyle.lineDashII;
            if (f15 != null) {
                aVar.m13291c()[1] = f15.floatValue();
            }
            Float f16 = shapeStyle.lineDashIII;
            if (f16 != null) {
                aVar.m13291c()[2] = f16.floatValue();
            }
            this.f9414c = aVar;
        }
    }

    /* renamed from: a */
    public final void m13312a() {
        if (this.f9416e == null) {
            p067e.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity.m2764a().reset();
            Type type = this.f9412a;
            Object obj = null;
            if (type == Type.shape) {
                Map<String, ? extends Object> map = this.f9413b;
                Object obj2 = map != null ? map.get(PhotoMetadataUtils.f19744a) : null;
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str != null) {
                    new SVGAPathEntity(str).m2767a(p067e.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity.m2764a());
                }
            } else if (type == Type.ellipse) {
                Map<String, ? extends Object> map2 = this.f9413b;
                Object obj3 = map2 != null ? map2.get("x") : null;
                if (!(obj3 instanceof Number)) {
                    obj3 = null;
                }
                Number number = (Number) obj3;
                if (number != null) {
                    Map<String, ? extends Object> map3 = this.f9413b;
                    Object obj4 = map3 != null ? map3.get("y") : null;
                    if (!(obj4 instanceof Number)) {
                        obj4 = null;
                    }
                    Number number2 = (Number) obj4;
                    if (number2 != null) {
                        Map<String, ? extends Object> map4 = this.f9413b;
                        Object obj5 = map4 != null ? map4.get("radiusX") : null;
                        if (!(obj5 instanceof Number)) {
                            obj5 = null;
                        }
                        Number number3 = (Number) obj5;
                        if (number3 != null) {
                            Map<String, ? extends Object> map5 = this.f9413b;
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
                                p067e.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity.m2764a().addOval(new RectF(floatValue - floatValue3, floatValue2 - floatValue4, floatValue + floatValue3, floatValue2 + floatValue4), Path.Direction.CW);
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
            } else if (type == Type.rect) {
                Map<String, ? extends Object> map6 = this.f9413b;
                Object obj7 = map6 != null ? map6.get("x") : null;
                if (!(obj7 instanceof Number)) {
                    obj7 = null;
                }
                Number number5 = (Number) obj7;
                if (number5 != null) {
                    Map<String, ? extends Object> map7 = this.f9413b;
                    Object obj8 = map7 != null ? map7.get("y") : null;
                    if (!(obj8 instanceof Number)) {
                        obj8 = null;
                    }
                    Number number6 = (Number) obj8;
                    if (number6 != null) {
                        Map<String, ? extends Object> map8 = this.f9413b;
                        Object obj9 = map8 != null ? map8.get("width") : null;
                        if (!(obj9 instanceof Number)) {
                            obj9 = null;
                        }
                        Number number7 = (Number) obj9;
                        if (number7 != null) {
                            Map<String, ? extends Object> map9 = this.f9413b;
                            Object obj10 = map9 != null ? map9.get("height") : null;
                            if (!(obj10 instanceof Number)) {
                                obj10 = null;
                            }
                            Number number8 = (Number) obj10;
                            if (number8 != null) {
                                Map<String, ? extends Object> map10 = this.f9413b;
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
                                    p067e.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity.m2764a().addRoundRect(new RectF(floatValue5, floatValue6, floatValue7 + floatValue5, floatValue8 + floatValue6), floatValue9, floatValue9, Path.Direction.CW);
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
            this.f9416e = new Path();
            Path path = this.f9416e;
            if (path != null) {
                path.set(p067e.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity.m2764a());
            }
        }
    }
}
