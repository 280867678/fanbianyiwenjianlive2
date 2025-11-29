package tencent.p646u2;

import android.graphics.Bitmap;
import tencent.p305j2.Initializable;
import tencent.p584s2.DrawableResource;
import tencent.p646u2.GifFrameLoader;

/* renamed from: tencent.u2.e */
/* loaded from: classes.dex */
public class GifDrawableResource extends DrawableResource<GifDrawable> implements Initializable {
    public GifDrawableResource(GifDrawable cVar) {
        super(cVar);
    }

    @Override // tencent.p584s2.DrawableResource, tencent.p305j2.Initializable
    /* renamed from: a */
    public void mo3145a() {
        ((GifDrawable) this.f20106a).m3151b().prepareToDraw();
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: b */
    public Class<GifDrawable> mo3144b() {
        return GifDrawable.class;
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: c */
    public void mo3143c() {
        ((GifDrawable) this.f20106a).stop();
        GifDrawable cVar = (GifDrawable) this.f20106a;
        cVar.f20991d = true;
        GifFrameLoader gVar = cVar.f20988a.f20998a;
        gVar.f21002c.clear();
        Bitmap bitmap = gVar.f21011l;
        if (bitmap != null) {
            gVar.f21004e.mo4750e(bitmap);
            gVar.f21011l = null;
        }
        gVar.f21005f = false;
        GifFrameLoader.C5556a aVar = gVar.f21008i;
        if (aVar != null) {
            gVar.f21003d.m9532o(aVar);
            gVar.f21008i = null;
        }
        GifFrameLoader.C5556a aVar2 = gVar.f21010k;
        if (aVar2 != null) {
            gVar.f21003d.m9532o(aVar2);
            gVar.f21010k = null;
        }
        GifFrameLoader.C5556a aVar3 = gVar.f21013n;
        if (aVar3 != null) {
            gVar.f21003d.m9532o(aVar3);
            gVar.f21013n = null;
        }
        gVar.f21000a.clear();
        gVar.f21009j = true;
    }

    @Override // tencent.p305j2.Resource
    public int getSize() {
        GifFrameLoader gVar = ((GifDrawable) this.f20106a).f20988a.f20998a;
        return gVar.f21000a.mo8957f() + gVar.f21014o;
    }
}
