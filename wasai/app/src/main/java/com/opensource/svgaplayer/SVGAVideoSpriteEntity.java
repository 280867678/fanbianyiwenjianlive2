package com.opensource.svgaplayer;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p044b.Unit;
import p044b.p045a.C0805f;
import p044b.p047c.p049b.Intrinsics;
import p044b.p050d.C0815d;
import p044b.p050d.Ranges;

/* renamed from: com.opensource.svgaplayer.r */
/* loaded from: classes.dex */
public final class SVGAVideoSpriteEntity {

    /* renamed from: a */
    private final String f17271a;

    /* renamed from: b */
    private final List<SVGAVideoSpriteFrameEntity> f17272b;

    /* renamed from: a */
    public final String m6804a() {
        return this.f17271a;
    }

    /* renamed from: b */
    public final List<SVGAVideoSpriteFrameEntity> m6803b() {
        return this.f17272b;
    }

    public SVGAVideoSpriteEntity(JSONObject jSONObject) {
        SVGAVideoShapeEntity oVar;
        Intrinsics.m21617b(jSONObject, "obj");
        this.f17271a = jSONObject.optString("imageKey");
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("frames");
        if (optJSONArray != null) {
            JSONArray jSONArray = optJSONArray;
            Ranges b = C0815d.m21604b(0, jSONArray.length());
            int a = b.m21614a();
            int b2 = b.m21613b();
            if (a <= b2) {
                while (true) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(a);
                    if (optJSONObject != null) {
                        SVGAVideoSpriteFrameEntity sVar = new SVGAVideoSpriteFrameEntity(optJSONObject);
                        if ((!sVar.m6797e().isEmpty()) && (oVar = (SVGAVideoShapeEntity) C0805f.m21638c((List<? extends Object>) sVar.m6797e())) != null) {
                            if (oVar.m6826c() && arrayList.size() > 0) {
                                sVar.m6801a(((SVGAVideoSpriteFrameEntity) C0805f.m21637d(arrayList)).m6797e());
                            }
                            Unit cVar = Unit.f4363a;
                        }
                        arrayList.add(sVar);
                    }
                    if (a == b2) {
                        break;
                    }
                    a++;
                }
            }
            Unit cVar2 = Unit.f4363a;
        }
        this.f17272b = C0805f.m21641b((Iterable) arrayList);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.opensource.svgaplayer.s] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object, com.opensource.svgaplayer.s] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SVGAVideoSpriteEntity(com.opensource.svgaplayer.p391a.SpriteEntity r6) {
        /*
            r5 = this;
            java.lang.String r0 = "obj"
            p044b.p047c.p049b.Intrinsics.m21617b(r6, r0)
            r5.<init>()
            java.lang.String r0 = r6.f17161b
            r5.f17271a = r0
            b.c.b.f$c r0 = new b.c.b.f$c
            r0.<init>()
            r1 = 0
            com.opensource.svgaplayer.s r1 = (com.opensource.svgaplayer.SVGAVideoSpriteFrameEntity) r1
            r0.f4368a = r1
            java.util.List<com.opensource.svgaplayer.a.a> r6 = r6.f17162c
            if (r6 == 0) goto L_0x0085
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p044b.p045a.C0805f.m21647a(r6, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r6 = r6.iterator()
        L_0x002d:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L_0x0082
            java.lang.Object r2 = r6.next()
            com.opensource.svgaplayer.a.a r2 = (com.opensource.svgaplayer.p391a.FrameEntity) r2
            com.opensource.svgaplayer.s r3 = new com.opensource.svgaplayer.s
            java.lang.String r4 = "it"
            p044b.p047c.p049b.Intrinsics.m21621a(r2, r4)
            r3.<init>(r2)
            java.util.List r2 = r3.m6797e()
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ 1
            if (r2 == 0) goto L_0x007c
            java.util.List r2 = r3.m6797e()
            java.lang.Object r2 = p044b.p045a.C0805f.m21638c(r2)
            com.opensource.svgaplayer.o r2 = (com.opensource.svgaplayer.SVGAVideoShapeEntity) r2
            if (r2 == 0) goto L_0x007c
            com.opensource.svgaplayer.o r2 = (com.opensource.svgaplayer.SVGAVideoShapeEntity) r2
            boolean r2 = r2.m6826c()
            if (r2 == 0) goto L_0x0078
            T r2 = r0.f4368a
            com.opensource.svgaplayer.s r2 = (com.opensource.svgaplayer.SVGAVideoSpriteFrameEntity) r2
            if (r2 == 0) goto L_0x0078
            com.opensource.svgaplayer.s r2 = (com.opensource.svgaplayer.SVGAVideoSpriteFrameEntity) r2
            java.util.List r2 = r2.m6797e()
            r3.m6801a(r2)
            b.c r2 = p044b.Unit.f4363a
            b.c r2 = (p044b.Unit) r2
        L_0x0078:
            b.c r2 = p044b.Unit.f4363a
            b.c r2 = (p044b.Unit) r2
        L_0x007c:
            r0.f4368a = r3
            r1.add(r3)
            goto L_0x002d
        L_0x0082:
            java.util.List r1 = (java.util.List) r1
            goto L_0x0089
        L_0x0085:
            java.util.List r1 = p044b.p045a.C0805f.m21652a()
        L_0x0089:
            r5.f17272b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opensource.svgaplayer.SVGAVideoSpriteEntity.<init>(com.opensource.svgaplayer.a.f):void");
    }
}
