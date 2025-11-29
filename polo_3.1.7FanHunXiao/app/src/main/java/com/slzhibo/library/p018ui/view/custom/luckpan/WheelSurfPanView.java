package com.slzhibo.library.p018ui.view.custom.luckpan;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.p018ui.view.custom.luckpan.WheelSurfPanView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.p304t.p305a.p316h.p328f.p329a.p330y1.RotateListener;
import p067e.p304t.p305a.p432i.SystemUtils;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.luckpan.WheelSurfPanView */
/* loaded from: classes2.dex */
public class WheelSurfPanView extends View {

    /* renamed from: A */
    public boolean f6553A;

    /* renamed from: C */
    public int f6555C;

    /* renamed from: D */
    public PaintFlagsDrawFilter f6556D;

    /* renamed from: E */
    public Rect f6557E;

    /* renamed from: F */
    public RectF f6558F;

    /* renamed from: G */
    public StringBuilder f6559G;

    /* renamed from: H */
    public RectF f6560H;

    /* renamed from: I */
    public RectF f6561I;

    /* renamed from: J */
    public RectF f6562J;

    /* renamed from: K */
    public Path f6563K;

    /* renamed from: b */
    public Context f6564b;

    /* renamed from: d */
    public Integer f6566d;

    /* renamed from: e */
    public float f6567e;

    /* renamed from: f */
    public int f6568f;

    /* renamed from: g */
    public int f6569g;

    /* renamed from: h */
    public Paint f6570h;

    /* renamed from: i */
    public Paint f6571i;

    /* renamed from: j */
    public Bitmap f6572j;

    /* renamed from: k */
    public int f6573k;

    /* renamed from: l */
    public int f6574l;

    /* renamed from: m */
    public float f6575m;

    /* renamed from: n */
    public String[] f6576n;

    /* renamed from: o */
    public String[] f6577o;

    /* renamed from: p */
    public Integer[] f6578p;

    /* renamed from: q */
    public List<Bitmap> f6579q;

    /* renamed from: r */
    public RotateListener f6580r;

    /* renamed from: s */
    public Paint f6581s;

    /* renamed from: t */
    public Paint.FontMetrics f6582t;

    /* renamed from: u */
    public Disposable f6583u;

    /* renamed from: v */
    public Bitmap f6584v;

    /* renamed from: w */
    public Bitmap f6585w;

    /* renamed from: x */
    public Bitmap f6586x;

    /* renamed from: y */
    public Bitmap f6587y;

    /* renamed from: z */
    public boolean f6588z;

    /* renamed from: c */
    public int f6565c = 6;

    /* renamed from: B */
    public int f6554B = -1;

    /* renamed from: com.slzhibo.library.ui.view.custom.luckpan.WheelSurfPanView$a */
    /* loaded from: classes2.dex */
    public class C2408a implements Observer<Boolean> {
        public C2408a() {
        }

        /* renamed from: a */
        public void onNext(Boolean bool) {
            WheelSurfPanView wheelSurfPanView = WheelSurfPanView.this;
            wheelSurfPanView.f6553A = !wheelSurfPanView.f6553A;
            if (WheelSurfPanView.this.f6572j != null) {
                WheelSurfPanView.this.invalidate();
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            WheelSurfPanView.this.f6583u = bVar;
        }
    }

    public WheelSurfPanView(Context context) {
        super(context);
        m15932a(context);
    }

    /* renamed from: c */
    public void m15923c() {
        Observable.m530a(0L, 200L, TimeUnit.MILLISECONDS).m484c(new Function() { // from class: e.t.a.h.f.a.y1.b
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return WheelSurfPanView.this.m15927a((Long) obj);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2408a());
    }

    /* renamed from: d */
    public void m15922d() {
        Disposable bVar = this.f6583u;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6583u.dispose();
        }
    }

    public RotateListener getRotateListener() {
        return this.f6580r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.graphics.Rect, android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r19) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.custom.luckpan.WheelSurfPanView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.f6569g = min;
        int i3 = this.f6569g;
        this.f6573k = i3 / 2;
        this.f6574l = (((i3 - getPaddingLeft()) - getPaddingRight()) / 2) - (this.f6569g / 10);
        setMeasuredDimension(min, min);
    }

    public void setBoomMultiple(int i) {
        this.f6555C = i;
    }

    public void setBoomStatus(int i) {
        this.f6554B = i;
    }

    public void setName(String[] strArr) {
        this.f6577o = strArr;
    }

    public void setNum(String[] strArr) {
        this.f6576n = strArr;
    }

    public void setRotateListener(RotateListener cVar) {
        this.f6580r = cVar;
    }

    public void setmColors(Integer[] numArr) {
        this.f6578p = numArr;
    }

    public void setmHuanImgRes(Integer num) {
        this.f6566d = num;
    }

    public void setmIcons(List<Bitmap> list) {
        this.f6579q = list;
    }

    public void setmTypeNum(int i) {
        this.f6565c = i;
    }

    /* renamed from: b */
    public void m15925b() {
        Integer num = this.f6566d;
        if (num == null || num.intValue() == 0) {
            this.f6572j = BitmapFactory.decodeResource(this.f6564b.getResources(), R$drawable.fq_ic_lottery_turntable_bg_yellow);
        } else {
            this.f6572j = BitmapFactory.decodeResource(this.f6564b.getResources(), this.f6566d.intValue());
        }
        if (this.f6567e == 0.0f) {
            this.f6567e = SystemUtils.m1595b(8.0f);
        }
        if (this.f6568f == 0) {
            this.f6568f = Color.parseColor("#521F77");
        }
        if (this.f6571i == null) {
            this.f6571i = new Paint();
            this.f6571i.setStyle(Paint.Style.FILL);
            this.f6571i.setAntiAlias(true);
            this.f6571i.setDither(true);
            this.f6571i.setColor(this.f6568f);
            this.f6571i.setTextSize(this.f6567e);
            this.f6571i.setFakeBoldText(true);
            if (Build.VERSION.SDK_INT >= 21) {
                this.f6571i.setLetterSpacing(0.1f);
            }
        }
        int i = this.f6565c;
        if (i != 0) {
            double d = i;
            Double.isNaN(d);
            this.f6575m = (float) (360.0d / d);
        }
        invalidate();
    }

    /* renamed from: a */
    public final void m15932a(Context context) {
        this.f6564b = context;
        setBackgroundColor(0);
        this.f6582t = new Paint.FontMetrics();
        this.f6581s = new Paint(1);
        this.f6581s.setColor(-1);
        this.f6581s.setTextSize(SystemUtils.m1595b(6.0f));
        this.f6581s.setStyle(Paint.Style.FILL);
        this.f6581s.setTextAlign(Paint.Align.CENTER);
        this.f6584v = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_bg_full_white);
        this.f6585w = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_bg_full_yellow);
        this.f6586x = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_bg_white);
        this.f6587y = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_bg_yellow);
        this.f6570h = new Paint();
        this.f6570h.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f6570h.setAntiAlias(true);
        this.f6570h.setDither(true);
        this.f6556D = new PaintFlagsDrawFilter(0, 3);
        this.f6557E = new Rect();
        this.f6558F = new RectF();
        this.f6560H = new RectF();
        this.f6561I = new RectF();
        this.f6562J = new RectF();
        this.f6563K = new Path();
        this.f6559G = new StringBuilder();
    }

    public WheelSurfPanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m15932a(context);
    }

    /* renamed from: a */
    public void m15926a(boolean z) {
        this.f6588z = z;
        if (z) {
            this.f6572j = this.f6553A ? this.f6584v : this.f6585w;
        } else {
            this.f6572j = this.f6553A ? this.f6586x : this.f6587y;
        }
        if (this.f6572j != null) {
            invalidate();
        }
    }

    /* renamed from: a */
    public /* synthetic */ Boolean m15927a(Long l) throws Exception {
        if (this.f6588z) {
            this.f6572j = this.f6553A ? this.f6584v : this.f6585w;
        } else {
            this.f6572j = this.f6553A ? this.f6586x : this.f6587y;
        }
        return true;
    }

    /* renamed from: a */
    public final void m15933a(float f, String str, int i, Paint paint, Canvas canvas) {
        RectF rectF = this.f6562J;
        int i2 = this.f6573k;
        rectF.set(i2 - i, i2 - i, i2 + i, i2 + i);
        this.f6563K.reset();
        this.f6563K.addArc(this.f6562J, f, this.f6575m);
        float measureText = paint.measureText(str);
        double d = i;
        Double.isNaN(d);
        double d2 = this.f6575m;
        Double.isNaN(d2);
        canvas.drawTextOnPath(str, this.f6563K, (((float) (((d * 3.141592653589793d) * d2) / 180.0d)) / 2.0f) - (measureText / 2.0f), i / 6, paint);
    }

    /* renamed from: a */
    public void m15934a() {
        m15931a(this.f6584v);
        m15931a(this.f6585w);
        m15931a(this.f6586x);
        m15931a(this.f6587y);
    }

    /* renamed from: a */
    public void m15931a(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }
}
