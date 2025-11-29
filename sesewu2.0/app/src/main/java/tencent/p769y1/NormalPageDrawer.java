package tencent.p769y1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.widget.Scroller;
import com.bifan.txtreaderlib.main.TxtReaderView;
import tencent.p738x1.IReaderViewDrawer;

/* renamed from: tencent.y1.g */
/* loaded from: classes.dex */
public class NormalPageDrawer extends PageDrawerBase implements IReaderViewDrawer {

    /* renamed from: e */
    public Boolean f26183e = Boolean.FALSE;

    /* renamed from: f */
    public GradientDrawable f26184f;

    /* renamed from: g */
    public GradientDrawable f26185g;

    public NormalPageDrawer(TxtReaderView txtReaderView, TxtReaderContext sVar, Scroller scroller) {
        super(txtReaderView, sVar, scroller);
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: a */
    public void mo783a(Canvas canvas) {
        this.f26192d.reset();
        int o = ((int) m789o()) - 20;
        int o2 = (int) m789o();
        int n = m790n();
        if (o2 < m787q() - 20) {
            m799s().setBounds(o, 0, o2, n);
            m799s().draw(canvas);
        }
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: b */
    public void mo782b() {
        if (this.f26191c.computeScrollOffset()) {
            this.f26190b.f1302e.x = this.f26191c.getCurrX();
            this.f26190b.invalidate();
            synchronized (this) {
                if (!this.f26183e.booleanValue()) {
                    TxtReaderView txtReaderView = this.f26190b;
                    float f = txtReaderView.f1302e.x;
                    if (f == 0.0f) {
                        txtReaderView.m12088f();
                        this.f26191c.abortAnimation();
                    } else if (f == m787q()) {
                        this.f26190b.m12087g();
                        this.f26191c.abortAnimation();
                    }
                } else if ((m789o() > 0.0f && m789o() <= 3.0f) || (m789o() < 0.0f && m789o() >= -3.0f)) {
                    this.f26191c.abortAnimation();
                    this.f26190b.m12077w();
                    this.f26190b.invalidate();
                    this.f26183e = Boolean.FALSE;
                }
            }
        }
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: c */
    public void mo781c() {
        this.f26191c.startScroll((int) m789o(), 0, m787q() - ((int) m789o()), 0, this.f26189a);
        TxtReaderView txtReaderView = this.f26190b;
        txtReaderView.f1303f.x = 0.0f;
        txtReaderView.postInvalidate();
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: d */
    public void mo780d(Canvas canvas) {
        float o = m789o();
        float q = m787q();
        this.f26192d.reset();
        this.f26192d.moveTo(0.0f, 0.0f);
        this.f26192d.lineTo(q, 0.0f);
        this.f26192d.lineTo(q, m790n());
        this.f26192d.lineTo(0.0f, m790n());
        this.f26192d.lineTo(0.0f, 0.0f);
        canvas.clipPath(this.f26192d, Region.Op.INTERSECT);
        canvas.drawBitmap(m788p(), o, 0.0f, (Paint) null);
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: e */
    public void mo779e() {
        if (this.f26190b.m12081o().booleanValue() || this.f26190b.m12082n().booleanValue()) {
            this.f26183e = Boolean.TRUE;
            this.f26191c.startScroll((int) this.f26190b.f1302e.x, 0, -((int) m789o()), 0, this.f26189a);
            this.f26190b.postInvalidate();
        }
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: f */
    public void mo778f(MotionEvent motionEvent) {
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: g */
    public void mo777g() {
        this.f26191c.startScroll(m787q() + ((int) m789o()), 0, -(m787q() + ((int) m789o())), 0, this.f26189a);
        this.f26190b.f1303f.x = m787q();
        this.f26190b.postInvalidate();
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: h */
    public void mo776h(Canvas canvas) {
        float o = m789o() + m787q();
        this.f26192d.reset();
        this.f26192d.moveTo(o, 0.0f);
        this.f26192d.lineTo(m787q(), 0.0f);
        this.f26192d.lineTo(m787q(), m790n());
        this.f26192d.lineTo(o, m790n());
        this.f26192d.lineTo(o, 0.0f);
        canvas.clipPath(this.f26192d, Region.Op.INTERSECT);
        canvas.drawBitmap(m791m(), 0.0f, 0.0f, (Paint) null);
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: i */
    public void mo775i(Canvas canvas) {
        this.f26192d.reset();
        this.f26192d.moveTo(0.0f, 0.0f);
        this.f26192d.lineTo(m787q(), 0.0f);
        this.f26192d.lineTo(m787q(), m790n());
        this.f26192d.lineTo(0.0f, m790n());
        this.f26192d.lineTo(0.0f, 0.0f);
        canvas.clipPath(this.f26192d, Region.Op.INTERSECT);
        canvas.drawBitmap(m788p(), m789o() + 1.0f, 0.0f, (Paint) null);
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: j */
    public void mo774j(MotionEvent motionEvent) {
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: k */
    public void mo773k(Canvas canvas) {
        float o = m789o();
        this.f26192d.reset();
        this.f26192d.moveTo(0.0f, 0.0f);
        this.f26192d.lineTo(o, 0.0f);
        this.f26192d.lineTo(o, m790n());
        this.f26192d.lineTo(0.0f, m790n());
        this.f26192d.lineTo(0.0f, 0.0f);
        canvas.clipPath(this.f26192d, Region.Op.INTERSECT);
        canvas.drawBitmap(m791m(), 0.0f, 0.0f, (Paint) null);
    }

    @Override // tencent.p738x1.IReaderViewDrawer
    /* renamed from: l */
    public void mo772l(Canvas canvas) {
        this.f26192d.reset();
        int q = m787q() + ((int) m789o());
        int i = q + 20;
        int n = m790n();
        if (q > 20) {
            m800r().setBounds(q, 0, i, n);
            m800r().draw(canvas);
        }
    }

    /* renamed from: r */
    public final GradientDrawable m800r() {
        if (this.f26185g == null) {
            this.f26185g = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-1436129690, 6710886});
        }
        return this.f26185g;
    }

    /* renamed from: s */
    public final GradientDrawable m799s() {
        if (this.f26184f == null) {
            this.f26184f = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{-1436129690, 6710886});
        }
        return this.f26184f;
    }
}
