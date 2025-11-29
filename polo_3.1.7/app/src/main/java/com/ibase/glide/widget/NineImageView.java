package com.ibase.glide.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.ibase.glide.R$color;
import com.ibase.glide.R$mipmap;
import e.n.a.j.b;
import java.util.List;

/* loaded from: classes.dex */
public class NineImageView extends ViewGroup {

    /* renamed from: b  reason: collision with root package name */
    public List<ImageData> f2785b;

    /* renamed from: c  reason: collision with root package name */
    public int f2786c;

    /* renamed from: d  reason: collision with root package name */
    public int f2787d;

    /* renamed from: e  reason: collision with root package name */
    public int f2788e;

    /* renamed from: f  reason: collision with root package name */
    public int f2789f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2790g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2791h;

    /* renamed from: i  reason: collision with root package name */
    public int f2792i;
    public final Xfermode j;
    public final Paint k;
    public final Path l;
    public RectF m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public Rect s;
    public int t;
    public boolean u;
    public boolean v;
    public a w;

    /* loaded from: classes.dex */
    public interface a {
        void onItemClick(int i2);
    }

    public NineImageView(Context context) {
        this(context, null);
    }

    public final void a(Context context) {
        int a2 = b.a(context, 60.0f);
        this.f2789f = a2;
        this.f2788e = a2;
        b(3);
        c(5);
        this.o = R$color.nine_image_text_color;
        this.p = 20;
        this.q = R$mipmap.image_loading;
        this.r = R$mipmap.image_load_err;
    }

    public NineImageView b(int i2) {
        this.f2787d = b.a(getContext(), i2);
        return this;
    }

    public NineImageView c(int i2) {
        this.f2792i = b.a(getContext(), i2);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f2791h) {
            canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.k, 31);
            super.dispatchDraw(canvas);
            if (this.f2786c == 1) {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(getResources().getColor(17170445));
                canvas.drawPath(this.l, paint);
            }
            this.k.setXfermode(this.j);
            canvas.drawPath(this.l, this.k);
            this.k.setXfermode(null);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    public List<ImageData> getData() {
        return this.f2785b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        for (int i6 = 0; i6 < this.f2786c; i6++) {
            ImageCell imageCell = (ImageCell) getChildAt(i6);
            if (!(imageCell == null || imageCell.getVisibility() == 8)) {
                ImageData imageData = this.f2785b.get(i6);
                int i7 = imageData.startX;
                imageCell.layout(i7, imageData.startY, imageCell.getMeasuredWidth() + i7, imageData.startY + imageCell.getMeasuredHeight());
                if (this.f2790g) {
                    this.f2790g = false;
                    imageCell.setData(imageData);
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f2786c; i6++) {
            ImageData imageData = this.f2785b.get(i6);
            int i7 = imageData.startX + imageData.width;
            int i8 = imageData.startY + imageData.height;
            if (i7 > i4) {
                i4 = i7;
            }
            if (i8 > i5) {
                i5 = i8;
            }
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        float min = Math.min(((mode == Integer.MIN_VALUE || mode == 1073741824) && i4 > size) ? (size * 1.0f) / i4 : 1.0f, ((mode2 == Integer.MIN_VALUE || mode2 == 1073741824) && i5 > size2) ? (size2 * 1.0f) / i5 : 1.0f);
        if (min < 1.0f) {
            i4 = 0;
            i5 = 0;
            for (int i9 = 0; i9 < this.f2786c; i9++) {
                ImageData imageData2 = this.f2785b.get(i9);
                imageData2.startX = (int) (imageData2.startX * min);
                imageData2.startY = (int) (imageData2.startY * min);
                imageData2.width = (int) (imageData2.width * min);
                imageData2.height = (int) (imageData2.height * min);
                int i10 = imageData2.startX + imageData2.width;
                int i11 = imageData2.startY + imageData2.height;
                if (i10 > i4) {
                    i4 = i10;
                }
                if (i11 > i5) {
                    i5 = i11;
                }
            }
        }
        if (this.f2791h) {
            RectF rectF = this.m;
            rectF.right = i4;
            rectF.bottom = i5;
            this.l.reset();
            Path path = this.l;
            RectF rectF2 = this.m;
            int i12 = this.f2792i;
            path.addRoundRect(rectF2, i12, i12, Path.Direction.CW);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(i5, AntiCollisionHashMap.MAXIMUM_CAPACITY));
        for (int i13 = 0; i13 < this.f2785b.size(); i13++) {
            ImageCell imageCell = (ImageCell) getChildAt(i13);
            if (!(imageCell == null || imageCell.getVisibility() == 8)) {
                ImageData imageData3 = this.f2785b.get(i13);
                imageCell.measure(View.MeasureSpec.makeMeasureSpec(imageData3.width, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(imageData3.height, AntiCollisionHashMap.MAXIMUM_CAPACITY));
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i2;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.u = false;
            this.v = false;
            this.t = a(x, y);
        } else if (action == 1 && this.w != null && !this.u && this.t == a(x, y) && (i2 = this.t) >= 0) {
            this.v = true;
            this.w.onItemClick(i2);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        return !this.v && super.performClick();
    }

    @Override // android.view.View
    public boolean performLongClick() {
        this.u = true;
        return super.performLongClick();
    }

    public void setData(List<ImageData> list) {
        setData(list, a(list));
    }

    public void setOnItemClickListener(a aVar) {
        this.w = aVar;
    }

    public void setText(int i2, String str) {
        ImageCell a2 = a(i2);
        if (a2 != null) {
            a2.b(str);
        }
    }

    public NineImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setData(List<ImageData> list, e.n.a.k.b bVar) {
        this.f2785b = list;
        this.f2790g = true;
        if (bVar == null) {
            bVar = a(list);
        }
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        this.f2786c = b.a(list);
        if (this.f2786c > 9) {
            this.f2786c = 9;
            list.get(8).text = "+" + String.valueOf(b.a(list) - 9);
        }
        if (this.f2786c > 0) {
            int i2 = 0;
            while (i2 < this.f2786c) {
                ImageData imageData = list.get(i2);
                imageData.from(imageData, bVar, i2);
                ImageCell imageCell = (ImageCell) getChildAt(i2);
                if (imageCell == null) {
                    imageCell = new ImageCell(getContext()).a(this.n).d(this.o).e(this.p).b(this.q).a(this.r).c(this.f2791h ? this.f2792i : 0);
                    addView(imageCell);
                }
                imageCell.setData(imageData);
                imageCell.setVisibility(0);
                i2++;
            }
            while (i2 < getChildCount()) {
                getChildAt(i2).setVisibility(8);
                i2++;
            }
        }
        requestLayout();
        Log.d("--->", "MultiImageView setData() consume time:" + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis));
    }

    public NineImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.j = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.k = new Paint(1);
        this.l = new Path();
        this.m = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.s = new Rect();
        a(context);
    }

    public final e.n.a.k.a a(List<ImageData> list) {
        int size = list != null ? list.size() : 0;
        if (size > 3) {
            size = (int) Math.ceil(Math.sqrt(size));
        }
        if (size > 3) {
            size = 3;
        }
        return new e.n.a.k.a(size, this.f2788e, this.f2789f, this.f2787d);
    }

    public ImageCell a(int i2) {
        View childAt = getChildAt(i2);
        if (childAt == null || childAt.getVisibility() != 0) {
            return null;
        }
        return (ImageCell) childAt;
    }

    public final int a(int i2, int i3) {
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            getChildAt(i4).getHitRect(this.s);
            if (this.s.contains(i2, i3)) {
                return i4;
            }
        }
        return -1;
    }
}
