package p067e.slzhibo.library.ui.view.widget.p357b0.p359h;

import android.graphics.Canvas;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.p357b0.p360i.SVGAVideoSpriteEntity;
import p067e.slzhibo.library.ui.view.widget.p357b0.p360i.SVGAVideoSpriteFrameEntity;
import p067e.slzhibo.library.ui.view.widget.p357b0.p361j.SVGAScaleInfo;
import p509g.p514i.p516b.Intrinsics;
import p509g.p521m.StringsJVM;

/* renamed from: e.t.a.h.f.k.b0.h.a */
/* loaded from: classes2.dex */
public class SGVADrawer {

    /* renamed from: a */
    public final SVGAScaleInfo f19092a = new SVGAScaleInfo();

    /* renamed from: b */
    public final SVGAVideoEntity f19093b;

    /* compiled from: SGVADrawer.kt */
    /* renamed from: e.t.a.h.f.k.b0.h.a$a */
    /* loaded from: classes2.dex */
    public final class C5796a {

        /* renamed from: a */
        public final String f19094a;

        /* renamed from: b */
        public final String f19095b;

        /* renamed from: c */
        public final SVGAVideoSpriteFrameEntity f19096c;

        public C5796a(SGVADrawer aVar, String str, String str2, SVGAVideoSpriteFrameEntity gVar) {
            Intrinsics.m373b(gVar, "frameEntity");
            this.f19094a = str;
            this.f19095b = str2;
            this.f19096c = gVar;
        }

        /* renamed from: a */
        public final SVGAVideoSpriteFrameEntity m2797a() {
            return this.f19096c;
        }

        /* renamed from: b */
        public final String m2796b() {
            return this.f19095b;
        }

        /* renamed from: c */
        public final String m2795c() {
            return this.f19094a;
        }
    }

    public SGVADrawer(SVGAVideoEntity sVGAVideoEntity) {
        Intrinsics.m373b(sVGAVideoEntity, "videoItem");
        this.f19093b = sVGAVideoEntity;
    }

    /* renamed from: a */
    public final SVGAScaleInfo m2800a() {
        return this.f19092a;
    }

    /* renamed from: b */
    public final SVGAVideoEntity m2798b() {
        return this.f19093b;
    }

    /* renamed from: a */
    public final List<C5796a> m2799a(int i) {
        String b;
        List<SVGAVideoSpriteEntity> h = this.f19093b.m13314h();
        ArrayList arrayList = new ArrayList();
        for (SVGAVideoSpriteEntity fVar : h) {
            C5796a aVar = null;
            if (i >= 0 && i < fVar.m2763a().size() && (b = fVar.m2762b()) != null && (StringsJVM.m330a(b, ".matte", false, 2, null) || fVar.m2763a().get(i).m2760a() > 0.0d)) {
                aVar = new C5796a(this, fVar.m2761c(), fVar.m2762b(), fVar.m2763a().get(i));
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void mo2793a(Canvas canvas, int i, ImageView.ScaleType scaleType) {
        Intrinsics.m373b(canvas, "canvas");
        Intrinsics.m373b(scaleType, "scaleType");
        this.f19092a.m2747a(canvas.getWidth(), canvas.getHeight(), (float) this.f19093b.m13313i().m2749b(), (float) this.f19093b.m13313i().m2750a(), scaleType);
    }
}
