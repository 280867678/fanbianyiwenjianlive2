package com.opensource.svgaplayer;

import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import p044b.p047c.p049b.Intrinsics;

/* renamed from: com.opensource.svgaplayer.b */
/* loaded from: classes.dex */
public class SGVADrawer {

    /* renamed from: a */
    private final SVGAVideoEntity f17184a;

    /* renamed from: a */
    public void mo6887a(int i, ImageView.ScaleType scaleType) {
        Intrinsics.m21617b(scaleType, "scaleType");
    }

    public SGVADrawer(SVGAVideoEntity nVar) {
        Intrinsics.m21617b(nVar, "videoItem");
        this.f17184a = nVar;
    }

    /* renamed from: a */
    public final SVGAVideoEntity m6895a() {
        return this.f17184a;
    }

    /* compiled from: SGVADrawer.kt */
    /* renamed from: com.opensource.svgaplayer.b$a */
    /* loaded from: classes.dex */
    public final class C3694a {

        /* renamed from: a */
        final /* synthetic */ SGVADrawer f17185a;

        /* renamed from: b */
        private final String f17186b;

        /* renamed from: c */
        private final SVGAVideoSpriteFrameEntity f17187c;

        public C3694a(SGVADrawer bVar, String str, SVGAVideoSpriteFrameEntity sVar) {
            Intrinsics.m21617b(sVar, "frameEntity");
            this.f17185a = bVar;
            this.f17186b = str;
            this.f17187c = sVar;
        }

        /* renamed from: a */
        public final String m6893a() {
            return this.f17186b;
        }

        /* renamed from: b */
        public final SVGAVideoSpriteFrameEntity m6892b() {
            return this.f17187c;
        }
    }

    /* renamed from: a */
    public final List<C3694a> m6894a(int i) {
        ArrayList arrayList = new ArrayList();
        for (SVGAVideoSpriteEntity rVar : this.f17184a.m6834e()) {
            C3694a aVar = null;
            if (i < rVar.m6803b().size() && rVar.m6803b().get(i).m6802a() > 0.0d) {
                aVar = new C3694a(this, rVar.m6804a(), rVar.m6803b().get(i));
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }
}
