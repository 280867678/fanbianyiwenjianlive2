package com.uuzuche.lib_zxing.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.C7108l;
import com.uuzuche.lib_zxing.C16551R;
import com.uuzuche.lib_zxing.C16571b;
import com.uuzuche.lib_zxing.p434a.C16560d;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: classes5.dex */
public final class ViewfinderView extends View {

    /* renamed from: a */
    private static final long f52107a = 100;

    /* renamed from: b */
    private static final int f52108b = 255;

    /* renamed from: c */
    private final Paint f52109c;

    /* renamed from: d */
    private Bitmap f52110d;

    /* renamed from: e */
    private final int f52111e;

    /* renamed from: f */
    private final int f52112f;

    /* renamed from: g */
    private final int f52113g;

    /* renamed from: h */
    private Collection<C7108l> f52114h;

    /* renamed from: i */
    private Collection<C7108l> f52115i;

    /* renamed from: j */
    private int f52116j;

    /* renamed from: k */
    private int f52117k;

    /* renamed from: l */
    private Bitmap f52118l;

    /* renamed from: m */
    private boolean f52119m;

    /* renamed from: n */
    private int f52120n;

    /* renamed from: o */
    private int f52121o;

    /* renamed from: p */
    private int f52122p;

    public ViewfinderView(Context context) {
        this(context, null);
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public ViewfinderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f52109c = new Paint();
        Resources resources = getResources();
        this.f52111e = resources.getColor(C16551R.color.viewfinder_mask);
        this.f52112f = resources.getColor(C16551R.color.result_view);
        this.f52113g = resources.getColor(C16551R.color.possible_result_points);
        this.f52114h = new HashSet(5);
        this.f52118l = BitmapFactory.decodeResource(resources, C16551R.C16553drawable.scan_light);
        m22317a(context, attributeSet);
    }

    /* renamed from: a */
    private void m22317a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C16551R.styleable.ViewfinderView);
        float dimension = obtainStyledAttributes.getDimension(C16551R.styleable.ViewfinderView_inner_margintop, -1.0f);
        if (dimension != -1.0f) {
            C16560d.f51999c = (int) dimension;
        }
        C16560d.f51997a = (int) obtainStyledAttributes.getDimension(C16551R.styleable.ViewfinderView_inner_width, C16571b.f52054a / 2);
        C16560d.f51998b = (int) obtainStyledAttributes.getDimension(C16551R.styleable.ViewfinderView_inner_height, C16571b.f52054a / 2);
        this.f52120n = obtainStyledAttributes.getColor(C16551R.styleable.ViewfinderView_inner_corner_color, Color.parseColor("#45DDDD"));
        this.f52121o = (int) obtainStyledAttributes.getDimension(C16551R.styleable.ViewfinderView_inner_corner_length, 65.0f);
        this.f52122p = (int) obtainStyledAttributes.getDimension(C16551R.styleable.ViewfinderView_inner_corner_width, 15.0f);
        obtainStyledAttributes.getDrawable(C16551R.styleable.ViewfinderView_inner_scan_bitmap);
        this.f52118l = BitmapFactory.decodeResource(getResources(), obtainStyledAttributes.getResourceId(C16551R.styleable.ViewfinderView_inner_scan_bitmap, C16551R.C16553drawable.scan_light));
        this.f52117k = obtainStyledAttributes.getInt(C16551R.styleable.ViewfinderView_inner_scan_speed, 5);
        this.f52119m = obtainStyledAttributes.getBoolean(C16551R.styleable.ViewfinderView_inner_scan_iscircle, true);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect e = C16560d.m22383a().m22373e();
        if (e != null) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            this.f52109c.setColor(this.f52110d != null ? this.f52112f : this.f52111e);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, e.top, this.f52109c);
            canvas.drawRect(0.0f, e.top, e.left, e.bottom + 1, this.f52109c);
            canvas.drawRect(e.right + 1, e.top, f, e.bottom + 1, this.f52109c);
            canvas.drawRect(0.0f, e.bottom + 1, f, height, this.f52109c);
            if (this.f52110d != null) {
                this.f52109c.setAlpha(255);
                canvas.drawBitmap(this.f52110d, e.left, e.top, this.f52109c);
                return;
            }
            m22314b(canvas, e);
            m22316a(canvas, e);
            Collection<C7108l> collection = this.f52114h;
            Collection<C7108l> collection2 = this.f52115i;
            if (collection.isEmpty()) {
                this.f52115i = null;
            } else {
                this.f52114h = new HashSet(5);
                this.f52115i = collection;
                this.f52109c.setAlpha(255);
                this.f52109c.setColor(this.f52113g);
                if (this.f52119m) {
                    for (C7108l lVar : collection) {
                        canvas.drawCircle(e.left + lVar.m46545a(), e.top + lVar.m46541b(), 6.0f, this.f52109c);
                    }
                }
            }
            if (collection2 != null) {
                this.f52109c.setAlpha(127);
                this.f52109c.setColor(this.f52113g);
                if (this.f52119m) {
                    for (C7108l lVar2 : collection2) {
                        canvas.drawCircle(e.left + lVar2.m46545a(), e.top + lVar2.m46541b(), 3.0f, this.f52109c);
                    }
                }
            }
            postInvalidateDelayed(100L, e.left, e.top, e.right, e.bottom);
        }
    }

    /* renamed from: a */
    private void m22316a(Canvas canvas, Rect rect) {
        if (this.f52116j == 0) {
            this.f52116j = rect.top;
        }
        if (this.f52116j >= rect.bottom - 6) {
            this.f52116j = rect.top;
        } else {
            this.f52116j += this.f52117k;
        }
        canvas.drawBitmap(this.f52118l, (Rect) null, new Rect(rect.left, this.f52116j, rect.right, this.f52116j + 6), this.f52109c);
    }

    /* renamed from: b */
    private void m22314b(Canvas canvas, Rect rect) {
        this.f52109c.setColor(this.f52120n);
        this.f52109c.setStyle(Paint.Style.FILL);
        int i = this.f52122p;
        int i2 = this.f52121o;
        canvas.drawRect(rect.left, rect.top, rect.left + i, rect.top + i2, this.f52109c);
        canvas.drawRect(rect.left, rect.top, rect.left + i2, rect.top + i, this.f52109c);
        canvas.drawRect(rect.right - i, rect.top, rect.right, rect.top + i2, this.f52109c);
        canvas.drawRect(rect.right - i2, rect.top, rect.right, rect.top + i, this.f52109c);
        canvas.drawRect(rect.left, rect.bottom - i2, rect.left + i, rect.bottom, this.f52109c);
        canvas.drawRect(rect.left, rect.bottom - i, rect.left + i2, rect.bottom, this.f52109c);
        canvas.drawRect(rect.right - i, rect.bottom - i2, rect.right, rect.bottom, this.f52109c);
        canvas.drawRect(rect.right - i2, rect.bottom - i, rect.right, rect.bottom, this.f52109c);
    }

    /* renamed from: a */
    public void m22319a() {
        this.f52110d = null;
        invalidate();
    }

    /* renamed from: a */
    public void m22315a(C7108l lVar) {
        this.f52114h.add(lVar);
    }

    /* renamed from: a */
    public static int m22318a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
