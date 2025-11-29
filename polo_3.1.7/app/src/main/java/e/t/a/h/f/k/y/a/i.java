package e.t.a.h.f.k.y.a;

import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper;
import com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView;
import e.t.a.h.f.k.y.a.a;
import e.t.a.h.f.k.y.c.c;

/* compiled from: PopupMaskLayout.java */
/* loaded from: classes2.dex */
public class i extends FrameLayout implements a.AbstractC0158a, f {

    /* renamed from: b  reason: collision with root package name */
    public BlurImageView f13760b;

    /* renamed from: c  reason: collision with root package name */
    public b f13761c;

    /* renamed from: d  reason: collision with root package name */
    public BasePopupHelper f13762d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f13763e;

    /* compiled from: PopupMaskLayout.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (i.this.f13762d.D()) {
                i.this.f13762d.N();
            }
        }
    }

    public i(Context context) {
        super(context);
        this.f13763e = null;
    }

    public void b() {
        BlurImageView blurImageView = this.f13760b;
        if (blurImageView != null) {
            blurImageView.d();
        }
        b bVar = this.f13761c;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.f13762d;
        if (basePopupHelper != null && basePopupHelper.E()) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (!this.f13762d.G()) {
                obtain.offsetLocation(0.0f, e.t.a.h.f.k.y.c.b.c());
            }
            this.f13762d.a(obtain);
            obtain.recycle();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
        b bVar = this.f13761c;
        if (bVar != null) {
            bVar.b();
            this.f13761c = null;
        }
        BlurImageView blurImageView = this.f13760b;
        if (blurImageView != null) {
            blurImageView.a();
            this.f13760b = null;
        }
        BasePopupHelper basePopupHelper = this.f13762d;
        if (basePopupHelper != null) {
            basePopupHelper.a((Object) this);
            this.f13762d = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        BasePopupHelper basePopupHelper;
        if (this.f13763e == null && (basePopupHelper = this.f13762d) != null && basePopupHelper.x() && this.f13760b != null) {
            this.f13763e = new int[2];
            getLocationOnScreen(this.f13763e);
            this.f13760b.a(this.f13763e[0]);
            this.f13760b.b(this.f13763e[1]);
            this.f13760b.a(this.f13762d.f());
        }
        super.onLayout(z, i2, i3, i4, i5);
    }

    /* compiled from: PopupMaskLayout.java */
    /* loaded from: classes2.dex */
    public final class b implements f {

        /* renamed from: b  reason: collision with root package name */
        public View f13765b;

        /* renamed from: c  reason: collision with root package name */
        public BasePopupHelper f13766c;

        public b(View view, BasePopupHelper basePopupHelper) {
            this.f13765b = view;
            this.f13766c = basePopupHelper;
        }

        public void a() {
            View view = this.f13765b;
            if (view != null) {
                i iVar = i.this;
                iVar.addViewInLayout(view, -1, iVar.generateDefaultLayoutParams());
            }
        }

        public void b() {
            View view = this.f13765b;
            if (view instanceof g) {
                ((g) view).a();
                this.f13765b = null;
                return;
            }
            this.f13765b = null;
        }

        public void c() {
            View view;
            Animation animation;
            BasePopupHelper basePopupHelper = this.f13766c;
            if (basePopupHelper != null && basePopupHelper.H() && (view = this.f13765b) != null) {
                if ((view instanceof g) || view.getAnimation() == null) {
                    BasePopupHelper basePopupHelper2 = this.f13766c;
                    if (basePopupHelper2.m != null) {
                        if (basePopupHelper2.I()) {
                            BasePopupHelper basePopupHelper3 = this.f13766c;
                            long j = basePopupHelper3.o;
                            if (j > 0 && (animation = basePopupHelper3.m) == basePopupHelper3.f5446e) {
                                animation.setDuration(j + 50);
                            }
                        }
                        this.f13765b.startAnimation(this.f13766c.m);
                    }
                }
            }
        }

        public void d() {
            View view;
            Animation animation;
            BasePopupHelper basePopupHelper = this.f13766c;
            if (basePopupHelper != null && basePopupHelper.H() && (view = this.f13765b) != null) {
                if ((view instanceof g) || view.getAnimation() == null) {
                    BasePopupHelper basePopupHelper2 = this.f13766c;
                    if (basePopupHelper2.l != null) {
                        if (basePopupHelper2.I()) {
                            BasePopupHelper basePopupHelper3 = this.f13766c;
                            long j = basePopupHelper3.n;
                            if (j > 0 && (animation = basePopupHelper3.l) == basePopupHelper3.f5445d) {
                                animation.setDuration(j + 50);
                            }
                        }
                        this.f13765b.startAnimation(this.f13766c.l);
                    }
                }
            }
        }

        public void e() {
            View view = this.f13765b;
            if (view instanceof g) {
                ((g) view).b();
            }
        }

        public void a(int i2, int i3, int i4, int i5) {
            View view = this.f13765b;
            if (view != null) {
                view.layout(i2, i3, i4, i5);
            }
        }

        public void a(boolean z) {
            if (z) {
                this.f13765b = null;
                this.f13766c = null;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public i(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        a(context, basePopupHelper);
        setOnClickListener(new a());
    }

    public final void a(Context context, BasePopupHelper basePopupHelper) {
        this.f13762d = basePopupHelper;
        this.f13763e = null;
        setLayoutAnimation(null);
        if (basePopupHelper == null) {
            setBackgroundColor(0);
            return;
        }
        basePopupHelper.a(this, this);
        if (basePopupHelper.x()) {
            this.f13760b = new BlurImageView(context);
            addViewInLayout(this.f13760b, -1, generateDefaultLayoutParams());
        }
        if (basePopupHelper.e() != null) {
            this.f13761c = new b(basePopupHelper.e(), basePopupHelper);
        } else if (!c.a(basePopupHelper.q())) {
            this.f13761c = new b(g.b(context, basePopupHelper), basePopupHelper);
        }
        b bVar = this.f13761c;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void b(long j) {
        BlurImageView blurImageView = this.f13760b;
        if (blurImageView != null) {
            blurImageView.b(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r4 != 8388613) goto L_0x0026;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r7, int r8, int r9, int r10, int r11) {
        /*
            r6 = this;
            int r0 = r6.getLeft()
            int r1 = r6.getTop()
            int r2 = r6.getRight()
            int r3 = r6.getBottom()
            r4 = r7 & 7
            r5 = 3
            if (r4 == r5) goto L_0x0025
            r5 = 5
            if (r4 == r5) goto L_0x0023
            r5 = 8388611(0x800003, float:1.1754948E-38)
            if (r4 == r5) goto L_0x0025
            r8 = 8388613(0x800005, float:1.175495E-38)
            if (r4 == r8) goto L_0x0023
            goto L_0x0026
        L_0x0023:
            r2 = r10
            goto L_0x0026
        L_0x0025:
            r0 = r8
        L_0x0026:
            r7 = r7 & 112(0x70, float:1.57E-43)
            r8 = 48
            if (r7 == r8) goto L_0x0033
            r8 = 80
            if (r7 == r8) goto L_0x0031
            goto L_0x0034
        L_0x0031:
            r3 = r11
            goto L_0x0034
        L_0x0033:
            r1 = r9
        L_0x0034:
            e.t.a.h.f.k.y.a.i$b r7 = r6.f13761c
            if (r7 == 0) goto L_0x003b
            r7.a(r0, r1, r2, r3)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.k.y.a.i.a(int, int, int, int, int):void");
    }

    public void a(long j) {
        BlurImageView blurImageView = this.f13760b;
        if (blurImageView != null) {
            blurImageView.a(j);
        }
        b bVar = this.f13761c;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // e.t.a.h.f.k.y.a.a.AbstractC0158a
    public void a(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            a();
        } else if (i2 == 2) {
            a(message.arg1 == 1 ? -2L : 0L);
        }
    }

    public void a(boolean z) {
        BlurImageView blurImageView = this.f13760b;
        if (blurImageView != null) {
            blurImageView.a();
        }
        b bVar = this.f13761c;
        if (bVar != null) {
            bVar.a(z);
        }
        if (z) {
            this.f13762d = null;
            this.f13761c = null;
            this.f13760b = null;
        }
    }

    public void a() {
        b bVar = this.f13761c;
        if (bVar != null) {
            bVar.d();
        }
    }
}
