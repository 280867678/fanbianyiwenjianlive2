package e.t.a.h.f.k.b0.i;

import android.graphics.Matrix;
import android.support.v4.graphics.drawable.IconCompat;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Layout;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Transform;
import e.e.a.a.d.c.b;
import e.t.a.h.f.k.b0.j.c;
import g.f.i;
import g.f.j;
import g.f.q;
import g.i.b.d;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoSpriteFrameEntity.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public double f13204a;

    /* renamed from: b  reason: collision with root package name */
    public c f13205b;

    /* renamed from: c  reason: collision with root package name */
    public Matrix f13206c = new Matrix();

    /* renamed from: d  reason: collision with root package name */
    public b f13207d;

    /* renamed from: e  reason: collision with root package name */
    public List<SVGAVideoShapeEntity> f13208e;

    public g(JSONObject jSONObject) {
        boolean z;
        int i2;
        d.b(jSONObject, IconCompat.EXTRA_OBJ);
        this.f13205b = new c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f13208e = i.a();
        this.f13204a = jSONObject.optDouble("alpha", 0.0d);
        JSONObject optJSONObject = jSONObject.optJSONObject("layout");
        if (optJSONObject != null) {
            this.f13205b = new c(optJSONObject.optDouble("x", 0.0d), optJSONObject.optDouble("y", 0.0d), optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("transform");
        if (optJSONObject2 != null) {
            i2 = 0;
            z = true;
            float f2 = (float) 0.0d;
            this.f13206c.setValues(new float[]{(float) optJSONObject2.optDouble("a", 1.0d), (float) optJSONObject2.optDouble("c", 0.0d), (float) optJSONObject2.optDouble("tx", 0.0d), (float) optJSONObject2.optDouble(b.n, 0.0d), (float) optJSONObject2.optDouble(e.t.a.h.f.k.w.e.d.d.f13663a, 1.0d), (float) optJSONObject2.optDouble("ty", 0.0d), f2, f2, (float) 1.0d});
        } else {
            i2 = 0;
            z = true;
        }
        String optString = jSONObject.optString("clipPath");
        if (optString != null) {
            if (optString.length() <= 0 ? false : z) {
                this.f13207d = new b(optString);
            }
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("shapes");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray.length();
            while (i2 < length) {
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i2);
                if (optJSONObject3 != null) {
                    arrayList.add(new SVGAVideoShapeEntity(optJSONObject3));
                }
                i2++;
            }
            this.f13208e = q.b((Iterable) arrayList);
        }
    }

    public final double a() {
        return this.f13204a;
    }

    public final c b() {
        return this.f13205b;
    }

    public final b c() {
        return this.f13207d;
    }

    public final List<SVGAVideoShapeEntity> d() {
        return this.f13208e;
    }

    public final Matrix e() {
        return this.f13206c;
    }

    public final void a(List<SVGAVideoShapeEntity> list) {
        d.b(list, "<set-?>");
        this.f13208e = list;
    }

    public g(FrameEntity frameEntity) {
        Float f2;
        Float f3;
        d.b(frameEntity, IconCompat.EXTRA_OBJ);
        this.f13205b = new c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f13208e = i.a();
        this.f13204a = frameEntity.alpha != null ? f2.floatValue() : 0.0f;
        Layout layout = frameEntity.layout;
        if (layout != null) {
            Float f4 = layout.x;
            double floatValue = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = layout.y;
            double floatValue2 = f5 != null ? f5.floatValue() : 0.0f;
            Float f6 = layout.width;
            this.f13205b = new c(floatValue, floatValue2, f6 != null ? f6.floatValue() : 0.0f, layout.height != null ? f3.floatValue() : 0.0f);
        }
        Transform transform = frameEntity.transform;
        boolean z = true;
        if (transform != null) {
            float[] fArr = new float[9];
            Float f7 = transform.f5659a;
            float floatValue3 = f7 != null ? f7.floatValue() : 1.0f;
            Float f8 = transform.f5660b;
            float floatValue4 = f8 != null ? f8.floatValue() : 0.0f;
            Float f9 = transform.f5661c;
            float floatValue5 = f9 != null ? f9.floatValue() : 0.0f;
            Float f10 = transform.f5662d;
            float floatValue6 = f10 != null ? f10.floatValue() : 1.0f;
            Float f11 = transform.tx;
            float floatValue7 = f11 != null ? f11.floatValue() : 0.0f;
            Float f12 = transform.ty;
            float floatValue8 = f12 != null ? f12.floatValue() : 0.0f;
            fArr[0] = floatValue3;
            fArr[1] = floatValue5;
            fArr[2] = floatValue7;
            fArr[3] = floatValue4;
            fArr[4] = floatValue6;
            fArr[5] = floatValue8;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            this.f13206c.setValues(fArr);
        }
        String str = frameEntity.clipPath;
        if (str != null) {
            str = !(str.length() <= 0 ? false : z) ? null : str;
            if (str != null) {
                this.f13207d = new b(str);
            }
        }
        List<ShapeEntity> list = frameEntity.shapes;
        d.a((Object) list, "obj.shapes");
        ArrayList arrayList = new ArrayList(j.a(list, 10));
        for (ShapeEntity shapeEntity : list) {
            d.a((Object) shapeEntity, "it");
            arrayList.add(new SVGAVideoShapeEntity(shapeEntity));
        }
        this.f13208e = arrayList;
    }
}
