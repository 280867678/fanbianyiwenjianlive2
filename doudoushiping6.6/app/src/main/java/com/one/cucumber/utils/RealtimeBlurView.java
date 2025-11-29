package com.one.cucumber.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class RealtimeBlurView extends View {

    /* renamed from: o */
    private static int f36019o;

    /* renamed from: q */
    private static StopException f36020q = new StopException();

    /* renamed from: a */
    private float f36021a;

    /* renamed from: b */
    private int f36022b;

    /* renamed from: c */
    private float f36023c;

    /* renamed from: d */
    private boolean f36024d;

    /* renamed from: e */
    private Bitmap f36025e;

    /* renamed from: f */
    private Bitmap f36026f;

    /* renamed from: g */
    private Canvas f36027g;

    /* renamed from: h */
    private RenderScript f36028h;

    /* renamed from: i */
    private ScriptIntrinsicBlur f36029i;

    /* renamed from: j */
    private Allocation f36030j;

    /* renamed from: k */
    private Allocation f36031k;

    /* renamed from: l */
    private boolean f36032l;

    /* renamed from: m */
    private final Rect f36033m = new Rect();

    /* renamed from: n */
    private final Rect f36034n = new Rect();

    /* renamed from: p */
    private final ViewTreeObserver.OnPreDrawListener f36035p = new ViewTreeObserver.OnPreDrawListener() { // from class: com.one.cucumber.utils.RealtimeBlurView.1
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int[] iArr = new int[2];
            if (RealtimeBlurView.this.isShown() && RealtimeBlurView.this.m36761b()) {
                Activity activity = null;
                Context context = RealtimeBlurView.this.getContext();
                while (true) {
                    if (!(context instanceof Activity)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        activity = context;
                        break;
                    }
                }
                if (activity == null) {
                    return true;
                }
                View decorView = activity.getWindow().getDecorView();
                decorView.getLocationInWindow(iArr);
                RealtimeBlurView.this.getLocationInWindow(iArr);
                int i = (-iArr[0]) + iArr[0];
                int i2 = (-iArr[1]) + iArr[1];
                if (decorView.getBackground() instanceof ColorDrawable) {
                    RealtimeBlurView.this.f36025e.eraseColor(((ColorDrawable) decorView.getBackground()).getColor());
                } else {
                    RealtimeBlurView.this.f36025e.eraseColor(0);
                }
                int save = RealtimeBlurView.this.f36027g.save();
                RealtimeBlurView.this.f36032l = true;
                RealtimeBlurView.m36757d();
                try {
                    RealtimeBlurView.this.f36027g.scale((RealtimeBlurView.this.f36026f.getWidth() * 1.0f) / RealtimeBlurView.this.getWidth(), (RealtimeBlurView.this.f36026f.getHeight() * 1.0f) / RealtimeBlurView.this.getHeight());
                    RealtimeBlurView.this.f36027g.translate(-i, -i2);
                    decorView.draw(RealtimeBlurView.this.f36027g);
                } catch (StopException unused) {
                } catch (Throwable th) {
                    RealtimeBlurView.this.f36032l = false;
                    RealtimeBlurView.m36756e();
                    RealtimeBlurView.this.f36027g.restoreToCount(save);
                    throw th;
                }
                RealtimeBlurView.this.f36032l = false;
                RealtimeBlurView.m36756e();
                RealtimeBlurView.this.f36027g.restoreToCount(save);
                RealtimeBlurView.this.m36759c();
            }
            return true;
        }
    };

    /* renamed from: d */
    static /* synthetic */ int m36757d() {
        int i = f36019o;
        f36019o = i + 1;
        return i;
    }

    /* renamed from: e */
    static /* synthetic */ int m36756e() {
        int i = f36019o;
        f36019o = i - 1;
        return i;
    }

    public RealtimeBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.RealtimeBlurView);
        this.f36023c = obtainStyledAttributes.getDimension(C8607R.styleable.RealtimeBlurView_realtimeBlurRadius, TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
        this.f36021a = obtainStyledAttributes.getFloat(C8607R.styleable.RealtimeBlurView_realtimeDownsampleFactor, 4.0f);
        this.f36022b = obtainStyledAttributes.getColor(C8607R.styleable.RealtimeBlurView_realtimeOverlayColor, -1426063361);
        obtainStyledAttributes.recycle();
    }

    public void setBlurRadius(float f) {
        if (this.f36023c != f) {
            this.f36023c = f;
            this.f36024d = true;
            invalidate();
        }
    }

    public void setDownsampleFactor(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Downsample factor must be greater than 0.");
        } else if (this.f36021a != f) {
            this.f36021a = f;
            this.f36024d = true;
            m36755f();
            invalidate();
        }
    }

    public void setOverlayColor(int i) {
        if (this.f36022b != i) {
            this.f36022b = i;
            invalidate();
        }
    }

    /* renamed from: f */
    private void m36755f() {
        Allocation allocation = this.f36030j;
        if (allocation != null) {
            allocation.destroy();
            this.f36030j = null;
        }
        Allocation allocation2 = this.f36031k;
        if (allocation2 != null) {
            allocation2.destroy();
            this.f36031k = null;
        }
        Bitmap bitmap = this.f36025e;
        if (bitmap != null) {
            bitmap.recycle();
            this.f36025e = null;
        }
        Bitmap bitmap2 = this.f36026f;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f36026f = null;
        }
    }

    /* renamed from: g */
    private void m36754g() {
        RenderScript renderScript = this.f36028h;
        if (renderScript != null) {
            renderScript.destroy();
            this.f36028h = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f36029i;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f36029i = null;
        }
    }

    /* renamed from: a */
    protected void m36765a() {
        m36755f();
        m36754g();
    }

    /* renamed from: b */
    protected boolean m36761b() {
        Bitmap bitmap;
        if (this.f36023c == 0.0f) {
            m36765a();
            return false;
        }
        float f = this.f36021a;
        if (this.f36024d || this.f36028h == null) {
            if (this.f36028h == null) {
                try {
                    this.f36028h = RenderScript.create(getContext());
                    this.f36029i = ScriptIntrinsicBlur.create(this.f36028h, Element.U8_4(this.f36028h));
                } catch (RSRuntimeException e) {
                    if (e.getMessage() == null || !e.getMessage().startsWith("Error loading RS jni library: java.lang.UnsatisfiedLinkError:")) {
                        throw e;
                    }
                    throw new RuntimeException("Error loading RS jni library, Upgrade buildToolsVersion=\"23.0.3\" or higher may solve this issue");
                }
            }
            this.f36024d = false;
            float f2 = this.f36023c / f;
            if (f2 > 25.0f) {
                f = (f * f2) / 25.0f;
                f2 = 25.0f;
            }
            this.f36029i.setRadius(f2);
        }
        int width = (int) (getWidth() / f);
        int height = (int) (getHeight() / f);
        if (this.f36027g == null || (bitmap = this.f36026f) == null || bitmap.getWidth() != width || this.f36026f.getHeight() != height) {
            m36755f();
            if (width <= 0 || height <= 0) {
                return false;
            }
            this.f36025e = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            if (this.f36025e == null) {
                return false;
            }
            this.f36026f = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            if (this.f36026f == null) {
                return false;
            }
            this.f36027g = new Canvas(this.f36025e);
            this.f36030j = Allocation.createFromBitmap(this.f36028h, this.f36025e, Allocation.MipmapControl.MIPMAP_NONE, 1);
            this.f36031k = Allocation.createTyped(this.f36028h, this.f36030j.getType());
        }
        return true;
    }

    /* renamed from: c */
    protected void m36759c() {
        this.f36030j.copyFrom(this.f36025e);
        this.f36029i.setInput(this.f36030j);
        this.f36029i.forEach(this.f36031k);
        this.f36031k.copyTo(this.f36026f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.f36035p);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.f36035p);
        m36765a();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.f36032l) {
            throw f36020q;
        } else if (f36019o <= 0) {
            super.draw(canvas);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m36764a(canvas, this.f36026f, this.f36022b);
    }

    /* renamed from: a */
    protected void m36764a(Canvas canvas, Bitmap bitmap, int i) {
        if (bitmap != null) {
            this.f36033m.right = bitmap.getWidth();
            this.f36033m.bottom = bitmap.getHeight();
            this.f36034n.right = getWidth();
            this.f36034n.bottom = getHeight();
            canvas.drawBitmap(bitmap, this.f36033m, this.f36034n, (Paint) null);
        }
        canvas.drawColor(i);
    }

    /* loaded from: classes4.dex */
    private static class StopException extends RuntimeException {
        private StopException() {
        }
    }

    static {
        try {
            RealtimeBlurView.class.getClassLoader().loadClass("android.support.v8.renderscript.RenderScript");
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("RenderScript support not enabled. Add \"android { defaultConfig { renderscriptSupportModeEnabled true }}\" in your build.gradle");
        }
    }
}
