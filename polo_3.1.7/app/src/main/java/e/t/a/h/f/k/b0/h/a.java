package e.t.a.h.f.k.b0.h;

import android.graphics.Canvas;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import e.t.a.h.f.k.b0.i.f;
import e.t.a.h.f.k.b0.i.g;
import e.t.a.h.f.k.b0.j.e;
import g.i.b.d;
import g.m.k;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SGVADrawer.kt */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final e f13167a = new e();

    /* renamed from: b  reason: collision with root package name */
    public final SVGAVideoEntity f13168b;

    /* compiled from: SGVADrawer.kt */
    /* renamed from: e.t.a.h.f.k.b0.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class C0136a {

        /* renamed from: a  reason: collision with root package name */
        public final String f13169a;

        /* renamed from: b  reason: collision with root package name */
        public final String f13170b;

        /* renamed from: c  reason: collision with root package name */
        public final g f13171c;

        public C0136a(a aVar, String str, String str2, g gVar) {
            d.b(gVar, "frameEntity");
            this.f13169a = str;
            this.f13170b = str2;
            this.f13171c = gVar;
        }

        public final g a() {
            return this.f13171c;
        }

        public final String b() {
            return this.f13170b;
        }

        public final String c() {
            return this.f13169a;
        }
    }

    public a(SVGAVideoEntity sVGAVideoEntity) {
        d.b(sVGAVideoEntity, "videoItem");
        this.f13168b = sVGAVideoEntity;
    }

    public final e a() {
        return this.f13167a;
    }

    public final SVGAVideoEntity b() {
        return this.f13168b;
    }

    public final List<C0136a> a(int i2) {
        String b2;
        List<f> h2 = this.f13168b.h();
        ArrayList arrayList = new ArrayList();
        for (f fVar : h2) {
            C0136a aVar = null;
            if (i2 >= 0 && i2 < fVar.a().size() && (b2 = fVar.b()) != null && (k.a(b2, ".matte", false, 2, null) || fVar.a().get(i2).a() > 0.0d)) {
                aVar = new C0136a(this, fVar.c(), fVar.b(), fVar.a().get(i2));
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public void a(Canvas canvas, int i2, ImageView.ScaleType scaleType) {
        d.b(canvas, "canvas");
        d.b(scaleType, "scaleType");
        this.f13167a.a(canvas.getWidth(), canvas.getHeight(), (float) this.f13168b.i().b(), (float) this.f13168b.i().a(), scaleType);
    }
}
