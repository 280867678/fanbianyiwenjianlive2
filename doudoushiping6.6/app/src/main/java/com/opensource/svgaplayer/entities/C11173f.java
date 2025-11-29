package com.opensource.svgaplayer.entities;

import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.SpriteEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;
import org.json.JSONArray;
import org.json.JSONObject;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m10020e = {"Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/opensource/svgaplayer/proto/SpriteEntity;", "(Lcom/opensource/svgaplayer/proto/SpriteEntity;)V", "frames", "", "Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;", "getFrames", "()Ljava/util/List;", "imageKey", "", "getImageKey", "()Ljava/lang/String;", "matteKey", "getMatteKey", "library_release"})
/* renamed from: com.opensource.svgaplayer.entities.f */
/* loaded from: classes4.dex */
public final class C11173f {
    @AbstractC21187e

    /* renamed from: a */
    private final String f38197a;
    @AbstractC21187e

    /* renamed from: b */
    private final String f38198b;
    @AbstractC21186d

    /* renamed from: c */
    private final List<C11174g> f38199c;

    @AbstractC21187e
    /* renamed from: a */
    public final String m34419a() {
        return this.f38197a;
    }

    @AbstractC21187e
    /* renamed from: b */
    public final String m34418b() {
        return this.f38198b;
    }

    @AbstractC21186d
    /* renamed from: c */
    public final List<C11174g> m34417c() {
        return this.f38199c;
    }

    public C11173f(@AbstractC21186d JSONObject obj) {
        C19563ae.m10736f(obj, "obj");
        this.f38197a = obj.optString("imageKey");
        this.f38198b = obj.optString("matteKey");
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = obj.optJSONArray("frames");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    C11174g gVar = new C11174g(optJSONObject);
                    if ((!gVar.m34407e().isEmpty()) && ((SVGAVideoShapeEntity) C19309u.m13873g((List<? extends Object>) gVar.m34407e())).m34449e() && arrayList.size() > 0) {
                        gVar.m34411a(((C11174g) C19309u.m13862i((List<? extends Object>) arrayList)).m34407e());
                    }
                    arrayList.add(gVar);
                }
            }
        }
        this.f38199c = C19309u.m13828s((Iterable) arrayList);
    }

    public C11173f(@AbstractC21186d SpriteEntity obj) {
        ArrayList arrayList;
        C19563ae.m10736f(obj, "obj");
        this.f38197a = obj.imageKey;
        this.f38198b = obj.matteKey;
        C11174g gVar = null;
        List<FrameEntity> list = obj.frames;
        if (list != null) {
            List<FrameEntity> list2 = list;
            ArrayList arrayList2 = new ArrayList(C19309u.m11516a((Iterable) list2, 10));
            for (FrameEntity it2 : list2) {
                C19563ae.m10749b(it2, "it");
                C11174g gVar2 = new C11174g(it2);
                if ((!gVar2.m34407e().isEmpty()) && ((SVGAVideoShapeEntity) C19309u.m13873g((List<? extends Object>) gVar2.m34407e())).m34449e() && gVar != null) {
                    gVar2.m34411a(gVar.m34407e());
                }
                arrayList2.add(gVar2);
                gVar = gVar2;
            }
            arrayList = arrayList2;
        } else {
            arrayList = C19309u.m11549a();
        }
        this.f38199c = arrayList;
    }
}
