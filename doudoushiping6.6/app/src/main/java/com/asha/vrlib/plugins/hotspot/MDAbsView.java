package com.asha.vrlib.plugins.hotspot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.view.View;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p099b.C3292e;
import com.asha.vrlib.p099b.C3293f;
import com.asha.vrlib.p099b.C3306o;
import com.asha.vrlib.p106e.AbstractC3386c;
import com.asha.vrlib.p106e.C3377a;

/* loaded from: classes2.dex */
public abstract class MDAbsView extends AbstractC3441b {

    /* renamed from: b */
    private boolean f10269b;

    /* renamed from: c */
    private AbstractC3386c f10270c;

    /* renamed from: d */
    private View f10271d;

    /* renamed from: e */
    private C3444c f10272e;

    /* renamed from: f */
    private Canvas f10273f;

    /* renamed from: g */
    private Bitmap f10274g;

    /* renamed from: h */
    private TouchStatus f10275h;

    /* loaded from: classes2.dex */
    private enum TouchStatus {
        NOP,
        DOWN
    }

    public MDAbsView(C3306o oVar) {
        super(oVar.f9885a);
        this.f10271d = oVar.f9886b;
        this.f10272e = oVar.f9887c;
        this.f10271d.setLayoutParams(this.f10272e);
        try {
            this.f10274g = Bitmap.createBitmap(this.f10272e.width, this.f10272e.height, Bitmap.Config.ARGB_8888);
            this.f10273f = new Canvas(this.f10274g);
        } catch (Exception e) {
            e.printStackTrace();
        }
        m60449g();
    }

    /* renamed from: d */
    public void m60450d() {
        if (this.f10274g != null) {
            C3327f.m60861a("invalidate must called in main thread.");
            C3327f.m60862a(this.f10272e, "layout params can't be null");
            C3327f.m60862a(this.f10271d, "attached view can't be null");
            this.f10273f.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f10271d.draw(this.f10273f);
            this.f10269b = true;
        }
    }

    /* renamed from: g */
    public void m60449g() {
        if (this.f10274g != null) {
            C3327f.m60861a("requestLayout must called in main thread.");
            C3327f.m60862a(this.f10272e, "layout params can't be null");
            C3327f.m60862a(this.f10271d, "attached view can't be null");
            this.f10271d.measure(View.MeasureSpec.makeMeasureSpec(this.f10272e.width, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f10272e.height, 1073741824));
            View view = this.f10271d;
            view.layout(0, 0, view.getMeasuredWidth(), this.f10271d.getMeasuredHeight());
            m60450d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3441b, com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: b */
    public void mo60431b(Context context) {
        super.mo60431b(context);
        this.f10270c = new C3377a(new C3408l.AbstractC3417e() { // from class: com.asha.vrlib.plugins.hotspot.MDAbsView.1
            @Override // com.asha.vrlib.C3408l.AbstractC3417e
            /* renamed from: a */
            public void mo60428a(C3377a.AbstractC3380b bVar) {
                if (MDAbsView.this.f10274g != null) {
                    bVar.mo60747a(MDAbsView.this.f10274g);
                }
            }
        });
        this.f10270c.mo60726f();
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3441b, com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60433a(int i, int i2, int i3, C3285b bVar) {
        AbstractC3386c cVar = this.f10270c;
        if (cVar != null && this.f10274g != null) {
            if (this.f10269b) {
                this.f10269b = false;
                cVar.mo60731b();
            }
            this.f10270c.mo60732a(this.f10278a);
            if (this.f10270c.mo60729c()) {
                super.mo60433a(i, i2, i3, bVar);
            }
        }
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3441b, com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: a */
    public void mo60420a(C3292e eVar) {
        super.mo60420a(eVar);
        C3293f d = eVar.m61016d();
        if (d != null && this.f10271d != null) {
            MotionEvent obtain = MotionEvent.obtain(eVar.m61018b(), System.currentTimeMillis(), this.f10275h == TouchStatus.NOP ? 9 : 7, this.f10271d.getLeft() + (this.f10271d.getWidth() * d.mo60435c()), this.f10271d.getTop() + (this.f10271d.getHeight() * d.mo60436d()), 0);
            obtain.setSource(2);
            this.f10271d.dispatchGenericMotionEvent(obtain);
            obtain.recycle();
            this.f10275h = TouchStatus.DOWN;
            m60450d();
        }
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3441b, com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: a */
    public void mo60421a(long j) {
        super.mo60421a(j);
        if (this.f10275h == TouchStatus.DOWN) {
            MotionEvent obtain = MotionEvent.obtain(j, System.currentTimeMillis(), 10, 0.0f, 0.0f, 0);
            obtain.setSource(2);
            this.f10271d.dispatchGenericMotionEvent(obtain);
            obtain.recycle();
        }
        this.f10275h = TouchStatus.NOP;
        m60450d();
    }

    /* renamed from: a */
    public <T extends View> T m60451a(Class<T> cls) {
        C3327f.m60862a(cls, "param clz can't be null.");
        return cls.cast(this.f10271d);
    }

    /* renamed from: h */
    public View m60448h() {
        return this.f10271d;
    }
}
