package p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i;

import android.support.p001v4.graphics.drawable.IconCompat;
import com.slzhibo.library.p018ui.view.widget.svga.entities.SVGAVideoShapeEntity;
import com.slzhibo.library.p018ui.view.widget.svga.proto.FrameEntity;
import com.slzhibo.library.p018ui.view.widget.svga.proto.SpriteEntity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p509g.p510f.Collections;
import p509g.p510f.Iterables;
import p509g.p510f._Collections;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.i.f */
/* loaded from: classes2.dex */
public final class SVGAVideoSpriteEntity {

    /* renamed from: a */
    public final String f19126a;

    /* renamed from: b */
    public final String f19127b;

    /* renamed from: c */
    public final List<SVGAVideoSpriteFrameEntity> f19128c;

    public SVGAVideoSpriteEntity(JSONObject jSONObject) {
        Intrinsics.m373b(jSONObject, IconCompat.EXTRA_OBJ);
        this.f19126a = jSONObject.optString("imageKey");
        this.f19127b = jSONObject.optString("matteKey");
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("frames");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    SVGAVideoSpriteFrameEntity gVar = new SVGAVideoSpriteFrameEntity(optJSONObject);
                    if ((!gVar.m2756d().isEmpty()) && ((SVGAVideoShapeEntity) _Collections.m400c((List<? extends Object>) gVar.m2756d())).m13300e() && arrayList.size() > 0) {
                        gVar.m2759a(((SVGAVideoSpriteFrameEntity) _Collections.m399d(arrayList)).m2756d());
                    }
                    arrayList.add(gVar);
                }
            }
        }
        this.f19128c = _Collections.m402b((Iterable) arrayList);
    }

    /* renamed from: a */
    public final List<SVGAVideoSpriteFrameEntity> m2763a() {
        return this.f19128c;
    }

    /* renamed from: b */
    public final String m2762b() {
        return this.f19126a;
    }

    /* renamed from: c */
    public final String m2761c() {
        return this.f19127b;
    }

    public SVGAVideoSpriteEntity(SpriteEntity spriteEntity) {
        List<SVGAVideoSpriteFrameEntity> list;
        Intrinsics.m373b(spriteEntity, IconCompat.EXTRA_OBJ);
        this.f19126a = spriteEntity.imageKey;
        this.f19127b = spriteEntity.matteKey;
        List<FrameEntity> list2 = spriteEntity.frames;
        if (list2 != null) {
            list = new ArrayList<>(Iterables.m409a(list2, 10));
            SVGAVideoSpriteFrameEntity gVar = null;
            for (FrameEntity frameEntity : list2) {
                Intrinsics.m377a((Object) frameEntity, "it");
                SVGAVideoSpriteFrameEntity gVar2 = new SVGAVideoSpriteFrameEntity(frameEntity);
                if ((!gVar2.m2756d().isEmpty()) && ((SVGAVideoShapeEntity) _Collections.m400c((List<? extends Object>) gVar2.m2756d())).m13300e() && gVar != null) {
                    gVar2.m2759a(gVar.m2756d());
                }
                list.add(gVar2);
                gVar = gVar2;
            }
        } else {
            list = Collections.m413a();
        }
        this.f19128c = list;
    }
}
