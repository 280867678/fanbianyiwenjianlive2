package e.t.a.h.f.k.b0.i;

import android.support.v4.graphics.drawable.IconCompat;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity;
import g.f.i;
import g.f.j;
import g.f.q;
import g.i.b.d;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoSpriteEntity.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final String f13201a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13202b;

    /* renamed from: c  reason: collision with root package name */
    public final List<g> f13203c;

    public f(JSONObject jSONObject) {
        d.b(jSONObject, IconCompat.EXTRA_OBJ);
        this.f13201a = jSONObject.optString("imageKey");
        this.f13202b = jSONObject.optString("matteKey");
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("frames");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    g gVar = new g(optJSONObject);
                    if ((!gVar.d().isEmpty()) && ((SVGAVideoShapeEntity) q.c((List<? extends Object>) gVar.d())).e() && arrayList.size() > 0) {
                        gVar.a(((g) q.d(arrayList)).d());
                    }
                    arrayList.add(gVar);
                }
            }
        }
        this.f13203c = q.b((Iterable) arrayList);
    }

    public final List<g> a() {
        return this.f13203c;
    }

    public final String b() {
        return this.f13201a;
    }

    public final String c() {
        return this.f13202b;
    }

    public f(SpriteEntity spriteEntity) {
        List<g> list;
        d.b(spriteEntity, IconCompat.EXTRA_OBJ);
        this.f13201a = spriteEntity.imageKey;
        this.f13202b = spriteEntity.matteKey;
        List<FrameEntity> list2 = spriteEntity.frames;
        if (list2 != null) {
            list = new ArrayList<>(j.a(list2, 10));
            g gVar = null;
            for (FrameEntity frameEntity : list2) {
                d.a((Object) frameEntity, "it");
                g gVar2 = new g(frameEntity);
                if ((!gVar2.d().isEmpty()) && ((SVGAVideoShapeEntity) q.c((List<? extends Object>) gVar2.d())).e() && gVar != null) {
                    gVar2.a(gVar.d());
                }
                list.add(gVar2);
                gVar = gVar2;
            }
        } else {
            list = i.a();
        }
        this.f13203c = list;
    }
}
