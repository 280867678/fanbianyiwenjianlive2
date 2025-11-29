package com.opensource.svgaplayer;

import android.graphics.Matrix;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.opensource.svgaplayer.p391a.FrameEntity;
import com.opensource.svgaplayer.p391a.Layout;
import com.opensource.svgaplayer.p391a.ShapeEntity;
import com.opensource.svgaplayer.p391a.Transform;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p044b.Unit;
import p044b.p045a.C0805f;
import p044b.p047c.p049b.Intrinsics;
import p044b.p050d.C0815d;
import p044b.p050d.Ranges;

/* renamed from: com.opensource.svgaplayer.s */
/* loaded from: classes.dex */
public final class SVGAVideoSpriteFrameEntity {

    /* renamed from: a */
    private double f17273a;

    /* renamed from: b */
    private C3712m f17274b;

    /* renamed from: c */
    private Matrix f17275c;

    /* renamed from: d */
    private SVGAPath f17276d;

    /* renamed from: e */
    private List<SVGAVideoShapeEntity> f17277e;

    /* renamed from: a */
    public final double m6802a() {
        return this.f17273a;
    }

    /* renamed from: b */
    public final C3712m m6800b() {
        return this.f17274b;
    }

    /* renamed from: c */
    public final Matrix m6799c() {
        return this.f17275c;
    }

    /* renamed from: d */
    public final SVGAPath m6798d() {
        return this.f17276d;
    }

    /* renamed from: a */
    public final void m6801a(List<SVGAVideoShapeEntity> list) {
        Intrinsics.m21617b(list, "<set-?>");
        this.f17277e = list;
    }

    /* renamed from: e */
    public final List<SVGAVideoShapeEntity> m6797e() {
        return this.f17277e;
    }

    public SVGAVideoSpriteFrameEntity(JSONObject jSONObject) {
        boolean z;
        SVGAVideoSpriteFrameEntity sVar = this;
        Intrinsics.m21617b(jSONObject, "obj");
        sVar.f17274b = new C3712m(0.0d, 0.0d, 0.0d, 0.0d);
        sVar.f17275c = new Matrix();
        sVar.f17277e = C0805f.m21652a();
        sVar.f17273a = jSONObject.optDouble("alpha", 0.0d);
        JSONObject optJSONObject = jSONObject.optJSONObject("layout");
        if (optJSONObject != null) {
            JSONObject jSONObject2 = optJSONObject;
            sVar.f17274b = new C3712m(jSONObject2.optDouble("x", 0.0d), jSONObject2.optDouble("y", 0.0d), jSONObject2.optDouble("width", 0.0d), jSONObject2.optDouble("height", 0.0d));
            Unit cVar = Unit.f4363a;
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("transform");
        if (optJSONObject2 != null) {
            JSONObject jSONObject3 = optJSONObject2;
            double optDouble = jSONObject3.optDouble(HmsInstanceId.f15345a, 1.0d);
            double optDouble2 = jSONObject3.optDouble(HmsInstanceIdEx.f15351a, 0.0d);
            double optDouble3 = jSONObject3.optDouble("c", 0.0d);
            double optDouble4 = jSONObject3.optDouble("d", 1.0d);
            double optDouble5 = jSONObject3.optDouble("tx", 0.0d);
            double optDouble6 = jSONObject3.optDouble("ty", 0.0d);
            float f = (float) optDouble3;
            z = true;
            float f2 = (float) 0.0d;
            float[] fArr = {(float) optDouble, f, (float) optDouble5, (float) optDouble2, (float) optDouble4, (float) optDouble6, f2, f2, (float) 1.0d};
            sVar = this;
            sVar.f17275c.setValues(fArr);
            Unit cVar2 = Unit.f4363a;
        } else {
            z = true;
        }
        String optString = jSONObject.optString("clipPath");
        if (optString != null) {
            String str = optString;
            if (str.length() <= 0 ? false : z) {
                sVar.f17276d = new SVGAPath(str);
            }
            Unit cVar3 = Unit.f4363a;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("shapes");
        if (optJSONArray != null) {
            JSONArray jSONArray = optJSONArray;
            ArrayList arrayList = new ArrayList();
            Ranges b = C0815d.m21604b(0, jSONArray.length());
            int a = b.m21614a();
            int b2 = b.m21613b();
            if (a <= b2) {
                while (true) {
                    JSONObject optJSONObject3 = jSONArray.optJSONObject(a);
                    if (optJSONObject3 != null) {
                        arrayList.add(new SVGAVideoShapeEntity(optJSONObject3));
                    }
                    if (a == b2) {
                        break;
                    }
                    a++;
                }
            }
            sVar.f17277e = C0805f.m21641b((Iterable) arrayList);
            Unit cVar4 = Unit.f4363a;
        }
    }

    public SVGAVideoSpriteFrameEntity(FrameEntity aVar) {
        Float f;
        Float f2;
        Intrinsics.m21617b(aVar, "obj");
        this.f17274b = new C3712m(0.0d, 0.0d, 0.0d, 0.0d);
        this.f17275c = new Matrix();
        this.f17277e = C0805f.m21652a();
        this.f17273a = aVar.f17010c != null ? f.floatValue() : 0.0f;
        Layout bVar = aVar.f17011d;
        if (bVar != null) {
            Layout bVar2 = bVar;
            Float f3 = bVar2.f17025f;
            double floatValue = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = bVar2.f17026g;
            double floatValue2 = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = bVar2.f17027h;
            this.f17274b = new C3712m(floatValue, floatValue2, f5 != null ? f5.floatValue() : 0.0f, bVar2.f17028i != null ? f2.floatValue() : 0.0f);
            Unit cVar = Unit.f4363a;
        }
        Transform gVar = aVar.f17012e;
        boolean z = true;
        if (gVar != null) {
            Transform gVar2 = gVar;
            float[] fArr = new float[9];
            Float f6 = gVar2.f17172h;
            float floatValue3 = f6 != null ? f6.floatValue() : 1.0f;
            Float f7 = gVar2.f17173i;
            float floatValue4 = f7 != null ? f7.floatValue() : 0.0f;
            Float f8 = gVar2.f17174j;
            float floatValue5 = f8 != null ? f8.floatValue() : 0.0f;
            Float f9 = gVar2.f17175k;
            float floatValue6 = f9 != null ? f9.floatValue() : 1.0f;
            Float f10 = gVar2.f17176l;
            float floatValue7 = f10 != null ? f10.floatValue() : 0.0f;
            Float f11 = gVar2.f17177m;
            float floatValue8 = f11 != null ? f11.floatValue() : 0.0f;
            fArr[0] = floatValue3;
            fArr[1] = floatValue5;
            fArr[2] = floatValue7;
            fArr[3] = floatValue4;
            fArr[4] = floatValue6;
            fArr[5] = floatValue8;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            this.f17275c.setValues(fArr);
            Unit cVar2 = Unit.f4363a;
        }
        String str = aVar.f17013f;
        if (str != null) {
            String str2 = !(str.length() <= 0 ? false : z) ? null : str;
            if (str2 != null) {
                this.f17276d = new SVGAPath(str2);
                Unit cVar3 = Unit.f4363a;
            }
        }
        List<ShapeEntity> list = aVar.f17014g;
        ArrayList arrayList = new ArrayList(C0805f.m21647a(list, 10));
        for (ShapeEntity eVar : list) {
            Intrinsics.m21621a((Object) eVar, "it");
            arrayList.add(new SVGAVideoShapeEntity(eVar));
        }
        this.f17277e = arrayList;
    }
}
