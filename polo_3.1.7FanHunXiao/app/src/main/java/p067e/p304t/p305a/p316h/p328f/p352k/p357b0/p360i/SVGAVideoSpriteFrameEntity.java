package p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i;

import android.graphics.Matrix;
import android.support.p001v4.graphics.drawable.IconCompat;
import com.slzhibo.library.p018ui.view.widget.svga.entities.SVGAVideoShapeEntity;
import com.slzhibo.library.p018ui.view.widget.svga.proto.FrameEntity;
import com.slzhibo.library.p018ui.view.widget.svga.proto.Layout;
import com.slzhibo.library.p018ui.view.widget.svga.proto.ShapeEntity;
import com.slzhibo.library.p018ui.view.widget.svga.proto.Transform;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4277b;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.C5802c;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p412d.PhotoMetadataUtils;
import p509g.p510f.Collections;
import p509g.p510f.Iterables;
import p509g.p510f._Collections;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.i.g */
/* loaded from: classes2.dex */
public final class SVGAVideoSpriteFrameEntity {

    /* renamed from: a */
    public double f19129a;

    /* renamed from: b */
    public C5802c f19130b;

    /* renamed from: c */
    public Matrix f19131c = new Matrix();

    /* renamed from: d */
    public SVGAPathEntity f19132d;

    /* renamed from: e */
    public List<SVGAVideoShapeEntity> f19133e;

    public SVGAVideoSpriteFrameEntity(JSONObject jSONObject) {
        boolean z;
        int i;
        Intrinsics.m373b(jSONObject, IconCompat.EXTRA_OBJ);
        this.f19130b = new C5802c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f19133e = Collections.m413a();
        this.f19129a = jSONObject.optDouble("alpha", 0.0d);
        JSONObject optJSONObject = jSONObject.optJSONObject("layout");
        if (optJSONObject != null) {
            this.f19130b = new C5802c(optJSONObject.optDouble("x", 0.0d), optJSONObject.optDouble("y", 0.0d), optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("transform");
        if (optJSONObject2 != null) {
            i = 0;
            z = true;
            float f = (float) 0.0d;
            this.f19131c.setValues(new float[]{(float) optJSONObject2.optDouble("a", 1.0d), (float) optJSONObject2.optDouble("c", 0.0d), (float) optJSONObject2.optDouble("tx", 0.0d), (float) optJSONObject2.optDouble(AbstractC4277b.f13091n, 0.0d), (float) optJSONObject2.optDouble(PhotoMetadataUtils.f19744a, 1.0d), (float) optJSONObject2.optDouble("ty", 0.0d), f, f, (float) 1.0d});
        } else {
            i = 0;
            z = true;
        }
        String optString = jSONObject.optString("clipPath");
        if (optString != null) {
            if (optString.length() <= 0 ? false : z) {
                this.f19132d = new SVGAPathEntity(optString);
            }
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("shapes");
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
            this.f19133e = _Collections.m402b((Iterable) arrayList);
        }
    }

    /* renamed from: a */
    public final double m2760a() {
        return this.f19129a;
    }

    /* renamed from: b */
    public final C5802c m2758b() {
        return this.f19130b;
    }

    /* renamed from: c */
    public final SVGAPathEntity m2757c() {
        return this.f19132d;
    }

    /* renamed from: d */
    public final List<SVGAVideoShapeEntity> m2756d() {
        return this.f19133e;
    }

    /* renamed from: e */
    public final Matrix m2755e() {
        return this.f19131c;
    }

    /* renamed from: a */
    public final void m2759a(List<SVGAVideoShapeEntity> list) {
        Intrinsics.m373b(list, "<set-?>");
        this.f19133e = list;
    }

    public SVGAVideoSpriteFrameEntity(FrameEntity frameEntity) {
        Float f;
        Float f2;
        Intrinsics.m373b(frameEntity, IconCompat.EXTRA_OBJ);
        this.f19130b = new C5802c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f19133e = Collections.m413a();
        this.f19129a = frameEntity.alpha != null ? f.floatValue() : 0.0f;
        Layout layout = frameEntity.layout;
        if (layout != null) {
            Float f3 = layout.f9424x;
            double floatValue = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = layout.f9425y;
            double floatValue2 = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = layout.width;
            this.f19130b = new C5802c(floatValue, floatValue2, f5 != null ? f5.floatValue() : 0.0f, layout.height != null ? f2.floatValue() : 0.0f);
        }
        Transform transform = frameEntity.transform;
        boolean z = true;
        if (transform != null) {
            float[] fArr = new float[9];
            Float f6 = transform.f9446a;
            float floatValue3 = f6 != null ? f6.floatValue() : 1.0f;
            Float f7 = transform.f9447b;
            float floatValue4 = f7 != null ? f7.floatValue() : 0.0f;
            Float f8 = transform.f9448c;
            float floatValue5 = f8 != null ? f8.floatValue() : 0.0f;
            Float f9 = transform.f9449d;
            float floatValue6 = f9 != null ? f9.floatValue() : 1.0f;
            Float f10 = transform.f9450tx;
            float floatValue7 = f10 != null ? f10.floatValue() : 0.0f;
            Float f11 = transform.f9451ty;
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
            this.f19131c.setValues(fArr);
        }
        String str = frameEntity.clipPath;
        if (str != null) {
            str = !(str.length() <= 0 ? false : z) ? null : str;
            if (str != null) {
                this.f19132d = new SVGAPathEntity(str);
            }
        }
        List<ShapeEntity> list = frameEntity.shapes;
        Intrinsics.m377a((Object) list, "obj.shapes");
        ArrayList arrayList = new ArrayList(Iterables.m409a(list, 10));
        for (ShapeEntity shapeEntity : list) {
            Intrinsics.m377a((Object) shapeEntity, "it");
            arrayList.add(new SVGAVideoShapeEntity(shapeEntity));
        }
        this.f19133e = arrayList;
    }
}
