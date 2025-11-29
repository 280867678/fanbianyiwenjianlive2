package com.airbnb.lottie.model.layer;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0235i;
import android.support.annotation.AbstractC0243q;
import android.util.Log;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.C2537g;
import com.airbnb.lottie.model.AbstractC2592f;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.C2585h;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.p048a.p049a.AbstractC2431b;
import com.airbnb.lottie.p048a.p049a.AbstractC2433d;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import com.airbnb.lottie.p048a.p050b.C2455c;
import com.airbnb.lottie.p048a.p050b.C2459g;
import com.airbnb.lottie.p048a.p050b.C2467o;
import com.airbnb.lottie.p054e.C2532j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.layer.a */
/* loaded from: classes2.dex */
public abstract class AbstractC2594a implements AbstractC2433d, AbstractC2452a.AbstractC2453a, AbstractC2592f {

    /* renamed from: e */
    private static final int f5074e = 19;

    /* renamed from: f */
    private static boolean f5075f;

    /* renamed from: b */
    final C2537g f5077b;

    /* renamed from: c */
    final Layer f5078c;

    /* renamed from: d */
    final C2467o f5079d;

    /* renamed from: r */
    private final String f5091r;
    @AbstractC0209ag

    /* renamed from: s */
    private C2459g f5092s;
    @AbstractC0209ag

    /* renamed from: t */
    private AbstractC2594a f5093t;
    @AbstractC0209ag

    /* renamed from: u */
    private AbstractC2594a f5094u;

    /* renamed from: v */
    private List<AbstractC2594a> f5095v;

    /* renamed from: g */
    private final Path f5080g = new Path();

    /* renamed from: h */
    private final Matrix f5081h = new Matrix();

    /* renamed from: i */
    private final Paint f5082i = new Paint(1);

    /* renamed from: j */
    private final Paint f5083j = new Paint(1);

    /* renamed from: k */
    private final Paint f5084k = new Paint(1);

    /* renamed from: l */
    private final Paint f5085l = new Paint(1);

    /* renamed from: m */
    private final Paint f5086m = new Paint();

    /* renamed from: n */
    private final RectF f5087n = new RectF();

    /* renamed from: o */
    private final RectF f5088o = new RectF();

    /* renamed from: p */
    private final RectF f5089p = new RectF();

    /* renamed from: q */
    private final RectF f5090q = new RectF();

    /* renamed from: a */
    final Matrix f5076a = new Matrix();

    /* renamed from: w */
    private final List<AbstractC2452a<?, ?>> f5096w = new ArrayList();

    /* renamed from: x */
    private boolean f5097x = true;

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
    }

    /* renamed from: b */
    abstract void mo67200b(Canvas canvas, Matrix matrix, int i);

    /* renamed from: b */
    void mo67210b(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: a */
    public static AbstractC2594a m67231a(Layer layer, C2537g gVar, C2535f fVar) {
        switch (layer.m67248k()) {
            case Shape:
                return new C2601e(gVar, layer);
            case PreComp:
                return new C2597b(gVar, layer, fVar.m67487b(layer.m67252g()), fVar);
            case Solid:
                return new C2602f(gVar, layer);
            case Image:
                return new C2599c(gVar, layer);
            case Null:
                return new C2600d(gVar, layer);
            case Text:
                return new C2603g(gVar, layer);
            default:
                C2522e.m67525a("Unknown layer type " + layer.m67248k());
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2594a(C2537g gVar, Layer layer) {
        this.f5077b = gVar;
        this.f5078c = layer;
        this.f5091r = layer.m67253f() + "#draw";
        this.f5086m.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f5083j.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f5084k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        if (layer.m67247l() == Layer.MatteType.Invert) {
            this.f5085l.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            this.f5085l.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        this.f5079d = layer.m67244o().m67359h();
        this.f5079d.m67672a((AbstractC2452a.AbstractC2453a) this);
        if (layer.m67249j() != null && !layer.m67249j().isEmpty()) {
            this.f5092s = new C2459g(layer.m67249j());
            for (AbstractC2452a<C2585h, Path> aVar : this.f5092s.m67685b()) {
                m67233a(aVar);
                aVar.m67697a(this);
            }
            for (AbstractC2452a<Integer, Integer> aVar2 : this.f5092s.m67684c()) {
                m67233a(aVar2);
                aVar2.m67697a(this);
            }
        }
        m67218f();
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        m67217g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Layer m67222c() {
        return this.f5078c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m67230a(@AbstractC0209ag AbstractC2594a aVar) {
        this.f5093t = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m67220d() {
        return this.f5093t != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m67223b(@AbstractC0209ag AbstractC2594a aVar) {
        this.f5094u = aVar;
    }

    /* renamed from: f */
    private void m67218f() {
        boolean z = true;
        if (!this.f5078c.m67255d().isEmpty()) {
            final C2455c cVar = new C2455c(this.f5078c.m67255d());
            cVar.m67698a();
            cVar.m67697a(new AbstractC2452a.AbstractC2453a() { // from class: com.airbnb.lottie.model.layer.a.1
                @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
                /* renamed from: a */
                public void mo67215a() {
                    AbstractC2594a.this.m67227a(cVar.mo67662e().floatValue() == 1.0f);
                }
            });
            if (cVar.mo67662e().floatValue() != 1.0f) {
                z = false;
            }
            m67227a(z);
            m67233a(cVar);
            return;
        }
        m67227a(true);
    }

    /* renamed from: g */
    private void m67217g() {
        this.f5077b.invalidateSelf();
    }

    /* renamed from: a */
    public void m67233a(AbstractC2452a<?, ?> aVar) {
        this.f5096w.add(aVar);
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    @AbstractC0235i
    /* renamed from: a */
    public void mo67209a(RectF rectF, Matrix matrix) {
        this.f5076a.set(matrix);
        this.f5076a.preConcat(this.f5079d.m67666d());
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2433d
    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public void mo67235a(Canvas canvas, Matrix matrix, int i) {
        C2522e.m67523b(this.f5091r);
        if (!this.f5097x) {
            C2522e.m67522c(this.f5091r);
            return;
        }
        m67216h();
        C2522e.m67523b("Layer#parentMatrix");
        this.f5081h.reset();
        this.f5081h.set(matrix);
        for (int size = this.f5095v.size() - 1; size >= 0; size--) {
            this.f5081h.preConcat(this.f5095v.get(size).f5079d.m67666d());
        }
        C2522e.m67522c("Layer#parentMatrix");
        int intValue = (int) ((((i / 255.0f) * this.f5079d.m67674a().mo67662e().intValue()) / 100.0f) * 255.0f);
        if (m67220d() || m67219e()) {
            C2522e.m67523b("Layer#computeBounds");
            this.f5087n.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo67209a(this.f5087n, this.f5081h);
            m67221c(this.f5087n, this.f5081h);
            this.f5081h.preConcat(this.f5079d.m67666d());
            m67224b(this.f5087n, this.f5081h);
            this.f5087n.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            C2522e.m67522c("Layer#computeBounds");
            C2522e.m67523b("Layer#saveLayer");
            canvas.saveLayer(this.f5087n, this.f5082i, 31);
            C2522e.m67522c("Layer#saveLayer");
            m67237a(canvas);
            C2522e.m67523b("Layer#drawLayer");
            mo67200b(canvas, this.f5081h, intValue);
            C2522e.m67522c("Layer#drawLayer");
            if (m67219e()) {
                m67236a(canvas, this.f5081h);
            }
            if (m67220d()) {
                C2522e.m67523b("Layer#drawMatte");
                C2522e.m67523b("Layer#saveLayer");
                canvas.saveLayer(this.f5087n, this.f5085l, 19);
                C2522e.m67522c("Layer#saveLayer");
                m67237a(canvas);
                this.f5093t.mo67235a(canvas, matrix, intValue);
                C2522e.m67523b("Layer#restoreLayer");
                canvas.restore();
                C2522e.m67522c("Layer#restoreLayer");
                C2522e.m67522c("Layer#drawMatte");
            }
            C2522e.m67523b("Layer#restoreLayer");
            canvas.restore();
            C2522e.m67522c("Layer#restoreLayer");
            m67225b(C2522e.m67522c(this.f5091r));
            return;
        }
        this.f5081h.preConcat(this.f5079d.m67666d());
        C2522e.m67523b("Layer#drawLayer");
        mo67200b(canvas, this.f5081h, intValue);
        C2522e.m67522c("Layer#drawLayer");
        m67225b(C2522e.m67522c(this.f5091r));
    }

    /* renamed from: b */
    private void m67225b(float f) {
        this.f5077b.m67398z().m67488b().m67387a(this.f5078c.m67253f(), f);
    }

    /* renamed from: a */
    private void m67237a(Canvas canvas) {
        C2522e.m67523b("Layer#clearLayer");
        canvas.drawRect(this.f5087n.left - 1.0f, this.f5087n.top - 1.0f, this.f5087n.right + 1.0f, this.f5087n.bottom + 1.0f, this.f5086m);
        C2522e.m67522c("Layer#clearLayer");
    }

    /* renamed from: b */
    private void m67224b(RectF rectF, Matrix matrix) {
        this.f5088o.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m67219e()) {
            int size = this.f5092s.m67686a().size();
            for (int i = 0; i < size; i++) {
                this.f5080g.set(this.f5092s.m67685b().get(i).mo67662e());
                this.f5080g.transform(matrix);
                int i2 = C25962.f5101b[this.f5092s.m67686a().get(i).m67353a().ordinal()];
                if (i2 != 1 && i2 != 2) {
                    this.f5080g.computeBounds(this.f5090q, false);
                    if (i == 0) {
                        this.f5088o.set(this.f5090q);
                    } else {
                        RectF rectF2 = this.f5088o;
                        rectF2.set(Math.min(rectF2.left, this.f5090q.left), Math.min(this.f5088o.top, this.f5090q.top), Math.max(this.f5088o.right, this.f5090q.right), Math.max(this.f5088o.bottom, this.f5090q.bottom));
                    }
                } else {
                    return;
                }
            }
            rectF.set(Math.max(rectF.left, this.f5088o.left), Math.max(rectF.top, this.f5088o.top), Math.min(rectF.right, this.f5088o.right), Math.min(rectF.bottom, this.f5088o.bottom));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.airbnb.lottie.model.layer.a$2 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C25962 {

        /* renamed from: b */
        static final /* synthetic */ int[] f5101b = new int[Mask.MaskMode.values().length];

        static {
            try {
                f5101b[Mask.MaskMode.MaskModeSubtract.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5101b[Mask.MaskMode.MaskModeIntersect.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5101b[Mask.MaskMode.MaskModeAdd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5100a = new int[Layer.LayerType.values().length];
            try {
                f5100a[Layer.LayerType.Shape.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5100a[Layer.LayerType.PreComp.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5100a[Layer.LayerType.Solid.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5100a[Layer.LayerType.Image.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5100a[Layer.LayerType.Null.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5100a[Layer.LayerType.Text.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5100a[Layer.LayerType.Unknown.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: c */
    private void m67221c(RectF rectF, Matrix matrix) {
        if (m67220d() && this.f5078c.m67247l() != Layer.MatteType.Invert) {
            this.f5093t.mo67209a(this.f5089p, matrix);
            rectF.set(Math.max(rectF.left, this.f5089p.left), Math.max(rectF.top, this.f5089p.top), Math.min(rectF.right, this.f5089p.right), Math.min(rectF.bottom, this.f5089p.bottom));
        }
    }

    /* renamed from: a */
    private void m67236a(Canvas canvas, Matrix matrix) {
        m67234a(canvas, matrix, Mask.MaskMode.MaskModeAdd);
        m67234a(canvas, matrix, Mask.MaskMode.MaskModeIntersect);
        m67234a(canvas, matrix, Mask.MaskMode.MaskModeSubtract);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    private void m67234a(Canvas canvas, Matrix matrix, Mask.MaskMode maskMode) {
        Paint paint;
        int i = C25962.f5101b[maskMode.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i == 2 && !f5075f) {
                Log.w(C2522e.f4797a, "Animation contains intersect masks. They are not supported but will be treated like add masks.");
                f5075f = true;
            }
            paint = this.f5083j;
        } else {
            paint = this.f5084k;
        }
        int size = this.f5092s.m67686a().size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            } else if (this.f5092s.m67686a().get(i2).m67353a() == maskMode) {
                break;
            } else {
                i2++;
            }
        }
        if (z) {
            C2522e.m67523b("Layer#drawMask");
            C2522e.m67523b("Layer#saveLayer");
            canvas.saveLayer(this.f5087n, paint, 19);
            C2522e.m67522c("Layer#saveLayer");
            m67237a(canvas);
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f5092s.m67686a().get(i3).m67353a() == maskMode) {
                    this.f5080g.set(this.f5092s.m67685b().get(i3).mo67662e());
                    this.f5080g.transform(matrix);
                    int alpha = this.f5082i.getAlpha();
                    this.f5082i.setAlpha((int) (this.f5092s.m67684c().get(i3).mo67662e().intValue() * 2.55f));
                    canvas.drawPath(this.f5080g, this.f5082i);
                    this.f5082i.setAlpha(alpha);
                }
            }
            C2522e.m67523b("Layer#restoreLayer");
            canvas.restore();
            C2522e.m67522c("Layer#restoreLayer");
            C2522e.m67522c("Layer#drawMask");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m67219e() {
        C2459g gVar = this.f5092s;
        return gVar != null && !gVar.m67685b().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m67227a(boolean z) {
        if (z != this.f5097x) {
            this.f5097x = z;
            m67217g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo67214a(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f5079d.m67673a(f);
        if (this.f5078c.m67257b() != 0.0f) {
            f /= this.f5078c.m67257b();
        }
        AbstractC2594a aVar = this.f5093t;
        if (aVar != null) {
            this.f5093t.mo67214a(aVar.f5078c.m67257b() * f);
        }
        for (int i = 0; i < this.f5096w.size(); i++) {
            this.f5096w.get(i).mo67678a(f);
        }
    }

    /* renamed from: h */
    private void m67216h() {
        if (this.f5095v == null) {
            if (this.f5094u == null) {
                this.f5095v = Collections.emptyList();
                return;
            }
            this.f5095v = new ArrayList();
            for (AbstractC2594a aVar = this.f5094u; aVar != null; aVar = aVar.f5094u) {
                this.f5095v.add(aVar);
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f5078c.m67253f();
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    /* renamed from: a */
    public void mo67232a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2) {
        if (eVar.m67268a(mo67226b(), i)) {
            if (!"__container".equals(mo67226b())) {
                eVar2 = eVar2.m67269a(mo67226b());
                if (eVar.m67263c(mo67226b(), i)) {
                    list.add(eVar2.m67270a(this));
                }
            }
            if (eVar.m67262d(mo67226b(), i)) {
                mo67210b(eVar, i + eVar.m67265b(mo67226b(), i), list, eVar2);
            }
        }
    }

    @Override // com.airbnb.lottie.model.AbstractC2592f
    @AbstractC0235i
    /* renamed from: a */
    public <T> void mo67202a(T t, @AbstractC0209ag C2532j<T> jVar) {
        this.f5079d.m67670a(t, jVar);
    }
}
