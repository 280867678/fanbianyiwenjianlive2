package com.opensource.svgaplayer.entities;

import android.graphics.Matrix;
import com.alipay.sdk.p086g.C2773a;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.constants.C8899c;
import com.opensource.svgaplayer.p307b.C11161c;
import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.Layout;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.opensource.svgaplayer.proto.Transform;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;
import org.json.JSONArray;
import org.json.JSONObject;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, m10020e = {"Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/opensource/svgaplayer/proto/FrameEntity;", "(Lcom/opensource/svgaplayer/proto/FrameEntity;)V", "alpha", "", "getAlpha", "()D", "setAlpha", "(D)V", C6639b.f21514j, "Lcom/opensource/svgaplayer/utils/SVGARect;", "getLayout", "()Lcom/opensource/svgaplayer/utils/SVGARect;", "setLayout", "(Lcom/opensource/svgaplayer/utils/SVGARect;)V", "maskPath", "Lcom/opensource/svgaplayer/entities/SVGAPathEntity;", "getMaskPath", "()Lcom/opensource/svgaplayer/entities/SVGAPathEntity;", "setMaskPath", "(Lcom/opensource/svgaplayer/entities/SVGAPathEntity;)V", "shapes", "", "Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity;", "getShapes", "()Ljava/util/List;", "setShapes", "(Ljava/util/List;)V", "transform", "Landroid/graphics/Matrix;", "getTransform", "()Landroid/graphics/Matrix;", "setTransform", "(Landroid/graphics/Matrix;)V", "library_release"})
/* renamed from: com.opensource.svgaplayer.entities.g */
/* loaded from: classes4.dex */
public final class C11174g {

    /* renamed from: a */
    private double f38200a;
    @AbstractC21186d

    /* renamed from: b */
    private C11161c f38201b;
    @AbstractC21186d

    /* renamed from: c */
    private Matrix f38202c = new Matrix();
    @AbstractC21187e

    /* renamed from: d */
    private C11169b f38203d;
    @AbstractC21186d

    /* renamed from: e */
    private List<SVGAVideoShapeEntity> f38204e;

    /* renamed from: a */
    public final double m34416a() {
        return this.f38200a;
    }

    /* renamed from: a */
    public final void m34415a(double d) {
        this.f38200a = d;
    }

    /* renamed from: a */
    public final void m34413a(@AbstractC21186d C11161c cVar) {
        C19563ae.m10736f(cVar, "<set-?>");
        this.f38201b = cVar;
    }

    @AbstractC21186d
    /* renamed from: b */
    public final C11161c m34410b() {
        return this.f38201b;
    }

    /* renamed from: a */
    public final void m34414a(@AbstractC21186d Matrix matrix) {
        C19563ae.m10736f(matrix, "<set-?>");
        this.f38202c = matrix;
    }

    @AbstractC21186d
    /* renamed from: c */
    public final Matrix m34409c() {
        return this.f38202c;
    }

    /* renamed from: a */
    public final void m34412a(@AbstractC21187e C11169b bVar) {
        this.f38203d = bVar;
    }

    @AbstractC21187e
    /* renamed from: d */
    public final C11169b m34408d() {
        return this.f38203d;
    }

    /* renamed from: a */
    public final void m34411a(@AbstractC21186d List<SVGAVideoShapeEntity> list) {
        C19563ae.m10736f(list, "<set-?>");
        this.f38204e = list;
    }

    @AbstractC21186d
    /* renamed from: e */
    public final List<SVGAVideoShapeEntity> m34407e() {
        return this.f38204e;
    }

    public C11174g(@AbstractC21186d JSONObject obj) {
        boolean z;
        int i;
        C19563ae.m10736f(obj, "obj");
        this.f38201b = new C11161c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f38204e = C19309u.m11549a();
        this.f38200a = obj.optDouble("alpha", 0.0d);
        JSONObject optJSONObject = obj.optJSONObject(C6639b.f21514j);
        if (optJSONObject != null) {
            this.f38201b = new C11161c(optJSONObject.optDouble("x", 0.0d), optJSONObject.optDouble("y", 0.0d), optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        JSONObject optJSONObject2 = obj.optJSONObject("transform");
        if (optJSONObject2 != null) {
            i = 0;
            z = true;
            float f = (float) 0.0d;
            this.f38202c.setValues(new float[]{(float) optJSONObject2.optDouble("a", 1.0d), (float) optJSONObject2.optDouble(C8899c.C8901b.f28958c, 0.0d), (float) optJSONObject2.optDouble("tx", 0.0d), (float) optJSONObject2.optDouble("b", 0.0d), (float) optJSONObject2.optDouble("d", 1.0d), (float) optJSONObject2.optDouble(C2773a.f5669g, 0.0d), f, f, (float) 1.0d});
        } else {
            i = 0;
            z = true;
        }
        String optString = obj.optString("clipPath");
        if (optString != null) {
            if (optString.length() <= 0 ? false : z) {
                this.f38203d = new C11169b(optString);
            }
        }
        JSONArray optJSONArray = obj.optJSONArray("shapes");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray.length();
            while (i < length) {
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
                if (optJSONObject3 != null) {
                    arrayList.add(new SVGAVideoShapeEntity(optJSONObject3));
                }
                i++;
            }
            this.f38204e = C19309u.m13828s((Iterable) arrayList);
        }
    }

    public C11174g(@AbstractC21186d FrameEntity obj) {
        Float f;
        Float f2;
        C19563ae.m10736f(obj, "obj");
        this.f38201b = new C11161c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f38204e = C19309u.m11549a();
        this.f38200a = obj.alpha != null ? f.floatValue() : 0.0f;
        Layout layout = obj.layout;
        if (layout != null) {
            Float f3 = layout.f38263x;
            double floatValue = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = layout.f38264y;
            double floatValue2 = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = layout.width;
            this.f38201b = new C11161c(floatValue, floatValue2, f5 != null ? f5.floatValue() : 0.0f, layout.height != null ? f2.floatValue() : 0.0f);
        }
        Transform transform = obj.transform;
        boolean z = true;
        if (transform != null) {
            float[] fArr = new float[9];
            Float f6 = transform.f38285a;
            float floatValue3 = f6 != null ? f6.floatValue() : 1.0f;
            Float f7 = transform.f38286b;
            float floatValue4 = f7 != null ? f7.floatValue() : 0.0f;
            Float f8 = transform.f38287c;
            float floatValue5 = f8 != null ? f8.floatValue() : 0.0f;
            Float f9 = transform.f38288d;
            float floatValue6 = f9 != null ? f9.floatValue() : 1.0f;
            Float f10 = transform.f38289tx;
            float floatValue7 = f10 != null ? f10.floatValue() : 0.0f;
            Float f11 = transform.f38290ty;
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
            this.f38202c.setValues(fArr);
        }
        String str = obj.clipPath;
        if (str != null) {
            str = !(str.length() <= 0 ? false : z) ? null : str;
            if (str != null) {
                this.f38203d = new C11169b(str);
            }
        }
        List<ShapeEntity> list = obj.shapes;
        C19563ae.m10749b(list, "obj.shapes");
        List<ShapeEntity> list2 = list;
        ArrayList arrayList = new ArrayList(C19309u.m11516a((Iterable) list2, 10));
        for (ShapeEntity it2 : list2) {
            C19563ae.m10749b(it2, "it");
            arrayList.add(new SVGAVideoShapeEntity(it2));
        }
        this.f38204e = arrayList;
    }
}
