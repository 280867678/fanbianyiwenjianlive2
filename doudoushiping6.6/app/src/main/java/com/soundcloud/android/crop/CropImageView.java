package com.soundcloud.android.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.soundcloud.android.crop.HighlightView;
import com.soundcloud.android.crop.ImageViewTouchBase;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class CropImageView extends ImageViewTouchBase {

    /* renamed from: a */
    ArrayList<HighlightView> f39987a = new ArrayList<>();

    /* renamed from: b */
    HighlightView f39988b;

    /* renamed from: c */
    Context f39989c;

    /* renamed from: k */
    private float f39990k;

    /* renamed from: l */
    private float f39991l;

    /* renamed from: m */
    private int f39992m;

    /* renamed from: n */
    private int f39993n;

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    /* renamed from: c */
    public /* bridge */ /* synthetic */ void mo32823c() {
        super.mo32823c();
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ Matrix getUnrotatedMatrix() {
        return super.getUnrotatedMatrix();
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i, KeyEvent keyEvent) {
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.widget.ImageView
    public /* bridge */ /* synthetic */ void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageBitmapResetBase(Bitmap bitmap, boolean z) {
        super.setImageBitmapResetBase(bitmap, z);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setImageRotateBitmapResetBase(C11803f fVar, boolean z) {
        super.setImageRotateBitmapResetBase(fVar, z);
    }

    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    public /* bridge */ /* synthetic */ void setRecycler(ImageViewTouchBase.AbstractC11788a aVar) {
        super.setRecycler(aVar);
    }

    public CropImageView(Context context) {
        super(context);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.soundcloud.android.crop.ImageViewTouchBase, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f40028f.m32776b() != null) {
            Iterator<HighlightView> it2 = this.f39987a.iterator();
            while (it2.hasNext()) {
                HighlightView next = it2.next();
                next.f40006i.set(getUnrotatedMatrix());
                next.m32856a();
                if (next.m32847b()) {
                    m32857c(next);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    /* renamed from: a */
    public void mo32834a(float f, float f2, float f3) {
        super.mo32834a(f, f2, f3);
        Iterator<HighlightView> it2 = this.f39987a.iterator();
        while (it2.hasNext()) {
            HighlightView next = it2.next();
            next.f40006i.set(getUnrotatedMatrix());
            next.m32856a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    /* renamed from: a */
    public void mo32837a() {
        super.mo32837a();
        Iterator<HighlightView> it2 = this.f39987a.iterator();
        while (it2.hasNext()) {
            HighlightView next = it2.next();
            next.f40006i.set(getUnrotatedMatrix());
            next.m32856a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    /* renamed from: b */
    public void mo32827b() {
        super.mo32827b();
        Iterator<HighlightView> it2 = this.f39987a.iterator();
        while (it2.hasNext()) {
            HighlightView next = it2.next();
            next.f40006i.set(getUnrotatedMatrix());
            next.m32856a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.soundcloud.android.crop.ImageViewTouchBase
    /* renamed from: a */
    public void mo32835a(float f, float f2) {
        super.mo32835a(f, f2);
        Iterator<HighlightView> it2 = this.f39987a.iterator();
        while (it2.hasNext()) {
            HighlightView next = it2.next();
            next.f40006i.postTranslate(f, f2);
            next.m32856a();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@AbstractC0208af MotionEvent motionEvent) {
        if (((CropImageActivity) this.f39989c).m32886a()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            Iterator<HighlightView> it2 = this.f39987a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                HighlightView next = it2.next();
                int a = next.m32854a(motionEvent.getX(), motionEvent.getY());
                if (a != 1) {
                    this.f39992m = a;
                    this.f39988b = next;
                    this.f39990k = motionEvent.getX();
                    this.f39991l = motionEvent.getY();
                    this.f39993n = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f39988b.m32849a(a == 32 ? HighlightView.ModifyMode.Move : HighlightView.ModifyMode.Grow);
                }
            }
        } else if (action == 1) {
            HighlightView highlightView = this.f39988b;
            if (highlightView != null) {
                m32857c(highlightView);
                this.f39988b.m32849a(HighlightView.ModifyMode.None);
            }
            this.f39988b = null;
            m32821d();
        } else if (action == 2) {
            if (this.f39988b != null && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.f39993n) {
                this.f39988b.m32853a(this.f39992m, motionEvent.getX() - this.f39990k, motionEvent.getY() - this.f39991l);
                this.f39990k = motionEvent.getX();
                this.f39991l = motionEvent.getY();
            }
            if (getScale() == 1.0f) {
                m32821d();
            }
        }
        return true;
    }

    /* renamed from: b */
    private void m32858b(HighlightView highlightView) {
        Rect rect = highlightView.f40005h;
        int max = Math.max(0, getLeft() - rect.left);
        max = Math.min(0, getRight() - rect.right);
        int max2 = Math.max(0, getTop() - rect.top);
        int min = Math.min(0, getBottom() - rect.bottom);
        if (max == 0) {
        }
        if (max2 != 0) {
            min = max2;
        }
        if (max != 0 || min != 0) {
            m32825b(max, min);
        }
    }

    /* renamed from: c */
    private void m32857c(HighlightView highlightView) {
        Rect rect = highlightView.f40005h;
        float max = Math.max(1.0f, Math.min((getWidth() / rect.width()) * 0.6f, (getHeight() / rect.height()) * 0.6f) * getScale());
        if (Math.abs(max - getScale()) / max > 0.1d) {
            float[] fArr = {highlightView.f40004g.centerX(), highlightView.f40004g.centerY()};
            getUnrotatedMatrix().mapPoints(fArr);
            m32833a(max, fArr[0], fArr[1], 300.0f);
        }
        m32858b(highlightView);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(@AbstractC0208af Canvas canvas) {
        super.onDraw(canvas);
        Iterator<HighlightView> it2 = this.f39987a.iterator();
        while (it2.hasNext()) {
            it2.next().m32851a(canvas);
        }
    }

    /* renamed from: a */
    public void m32859a(HighlightView highlightView) {
        this.f39987a.add(highlightView);
        invalidate();
    }
}
