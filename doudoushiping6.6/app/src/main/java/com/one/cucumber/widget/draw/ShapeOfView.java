package com.one.cucumber.widget.draw;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.content.res.AppCompatResources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.widget.draw.p305a.AbstractC11032a;
import com.one.cucumber.widget.draw.p305a.C11033b;

/* loaded from: classes4.dex */
public class ShapeOfView extends FrameLayout {

    /* renamed from: h */
    private Bitmap f37780h;

    /* renamed from: d */
    private final Paint f37776d = new Paint(1);

    /* renamed from: e */
    private final Path f37777e = new Path();

    /* renamed from: a */
    protected PorterDuffXfermode f37773a = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    @AbstractC0209ag

    /* renamed from: b */
    protected Drawable f37774b = null;

    /* renamed from: f */
    private AbstractC11032a f37778f = new C11033b();

    /* renamed from: g */
    private boolean f37779g = true;

    /* renamed from: c */
    final Path f37775c = new Path();

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
    }

    public ShapeOfView(@AbstractC0208af Context context) {
        super(context);
        m34917a(context, (AttributeSet) null);
    }

    public ShapeOfView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34917a(context, attributeSet);
    }

    public ShapeOfView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m34917a(context, attributeSet);
    }

    /* renamed from: a */
    private void m34917a(Context context, AttributeSet attributeSet) {
        int resourceId;
        this.f37776d.setAntiAlias(true);
        setDrawingCacheEnabled(true);
        setWillNotDraw(false);
        this.f37776d.setColor(-16776961);
        this.f37776d.setStyle(Paint.Style.FILL);
        this.f37776d.setStrokeWidth(1.0f);
        if (Build.VERSION.SDK_INT <= 27) {
            this.f37776d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            setLayerType(1, this.f37776d);
        } else {
            this.f37776d.setXfermode(this.f37773a);
            setLayerType(1, null);
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.ShapeOfView);
            if (obtainStyledAttributes.hasValue(C8607R.styleable.ShapeOfView_shape_clip_drawable) && -1 != (resourceId = obtainStyledAttributes.getResourceId(C8607R.styleable.ShapeOfView_shape_clip_drawable, -1))) {
                setDrawable(resourceId);
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public float m34919a(float f) {
        return f * getContext().getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public float m34914b(float f) {
        return f / getContext().getResources().getDisplayMetrics().density;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m34920a();
        }
    }

    /* renamed from: b */
    private boolean m34915b() {
        AbstractC11032a aVar;
        return isInEditMode() || ((aVar = this.f37778f) != null && aVar.mo34908c()) || this.f37774b != null;
    }

    public void setDrawable(Drawable drawable) {
        this.f37774b = drawable;
        m34920a();
    }

    public void setDrawable(int i) {
        setDrawable(AppCompatResources.getDrawable(getContext(), i));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f37779g) {
            m34918a(canvas.getWidth(), canvas.getHeight());
            this.f37779g = false;
        }
        if (m34915b()) {
            this.f37776d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.f37780h, 0.0f, 0.0f, this.f37776d);
        } else if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.f37777e, this.f37776d);
        } else {
            canvas.drawPath(this.f37775c, this.f37776d);
        }
        if (Build.VERSION.SDK_INT <= 27) {
            setLayerType(2, null);
        }
    }

    /* renamed from: a */
    private void m34918a(int i, int i2) {
        this.f37775c.reset();
        this.f37775c.addRect(0.0f, 0.0f, getWidth() * 1.0f, getHeight() * 1.0f, Path.Direction.CW);
        AbstractC11032a aVar = this.f37778f;
        if (aVar != null && i > 0 && i2 > 0) {
            aVar.mo34909b(i, i2);
            this.f37777e.reset();
            this.f37777e.set(this.f37778f.mo34912a(i, i2));
            if (m34915b()) {
                Bitmap bitmap = this.f37780h;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.f37780h = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.f37780h);
                Drawable drawable = this.f37774b;
                if (drawable != null) {
                    drawable.setBounds(0, 0, i, i2);
                    this.f37774b.draw(canvas);
                } else {
                    canvas.drawPath(this.f37777e, this.f37778f.mo34910b());
                }
            }
            if (Build.VERSION.SDK_INT > 27) {
                this.f37775c.op(this.f37777e, Path.Op.DIFFERENCE);
            }
            if (Build.VERSION.SDK_INT >= 21 && ViewCompat.getElevation(this) > 0.0f) {
                try {
                    setOutlineProvider(getOutlineProvider());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        postInvalidate();
    }

    @Override // android.view.View
    @TargetApi(21)
    public ViewOutlineProvider getOutlineProvider() {
        return new ViewOutlineProvider() { // from class: com.one.cucumber.widget.draw.ShapeOfView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Path a;
                if (ShapeOfView.this.f37778f != null && !ShapeOfView.this.isInEditMode() && (a = ShapeOfView.this.f37778f.mo34913a()) != null) {
                    try {
                        outline.setConvexPath(a);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        };
    }

    public void setClipPathCreator(C11033b.AbstractC11034a aVar) {
        ((C11033b) this.f37778f).m34911a(aVar);
        m34920a();
    }

    /* renamed from: a */
    public void m34920a() {
        this.f37779g = true;
        postInvalidate();
    }
}
