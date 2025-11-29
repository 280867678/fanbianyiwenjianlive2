package com.faceunity.beautycontrolview.seekbar.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.faceunity.beautycontrolview.seekbar.internal.p160a.C4716b;
import com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b;

/* loaded from: classes4.dex */
public class PopupIndicator {

    /* renamed from: b */
    private final WindowManager f13795b;

    /* renamed from: c */
    private boolean f13796c;

    /* renamed from: d */
    private Floater f13797d;

    /* renamed from: e */
    private C4721b.AbstractC4723a f13798e;

    /* renamed from: f */
    private int[] f13799f = new int[2];

    /* renamed from: a */
    Point f13794a = new Point();

    /* renamed from: c */
    private int m54985c(int i) {
        return (i & (-426521)) | 32768 | 8 | 16 | 512;
    }

    public PopupIndicator(Context context, AttributeSet attributeSet, int i, String str, int i2, int i3) {
        this.f13795b = (WindowManager) context.getSystemService("window");
        this.f13797d = new Floater(context, attributeSet, i, str, i2, i3);
    }

    /* renamed from: a */
    public void m54989a(String str) {
        m54986c();
        Floater floater = this.f13797d;
        if (floater != null) {
            floater.f13801b.m55002a(str);
        }
    }

    /* renamed from: a */
    public void m54991a(C4721b.AbstractC4723a aVar) {
        this.f13798e = aVar;
    }

    /* renamed from: d */
    private void m54984d() {
        this.f13797d.measure(View.MeasureSpec.makeMeasureSpec(this.f13794a.x, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f13794a.y, Integer.MIN_VALUE));
    }

    /* renamed from: a */
    public void m54990a(CharSequence charSequence) {
        this.f13797d.f13801b.setValue(charSequence);
    }

    /* renamed from: a */
    public boolean m54999a() {
        return this.f13796c;
    }

    /* renamed from: a */
    public void m54995a(View view, Rect rect) {
        if (m54999a()) {
            this.f13797d.f13801b.m55001c();
            return;
        }
        IBinder windowToken = view.getWindowToken();
        if (windowToken != null) {
            WindowManager.LayoutParams a = m54996a(windowToken);
            a.gravity = 8388659;
            m54994a(view, a, rect.bottom);
            this.f13796c = true;
            m54987b(rect.centerX());
            m54993a(a);
        }
    }

    /* renamed from: a */
    public void m54998a(int i) {
        if (m54999a()) {
            m54987b(i);
        }
    }

    /* renamed from: a */
    public void m54997a(int i, int i2) {
        this.f13797d.m54982a(i, i2);
    }

    /* renamed from: b */
    public void m54988b() {
        this.f13797d.f13801b.m55000d();
    }

    /* renamed from: c */
    public void m54986c() {
        if (m54999a()) {
            this.f13796c = false;
            this.f13795b.removeViewImmediate(this.f13797d);
        }
    }

    /* renamed from: a */
    private void m54994a(View view, WindowManager.LayoutParams layoutParams, int i) {
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        this.f13794a.set(displayMetrics.widthPixels, displayMetrics.heightPixels);
        m54984d();
        int measuredHeight = this.f13797d.getMeasuredHeight();
        int paddingBottom = this.f13797d.f13801b.getPaddingBottom();
        view.getLocationInWindow(this.f13799f);
        layoutParams.x = 0;
        layoutParams.y = (this.f13799f[1] - measuredHeight) + i + paddingBottom;
        layoutParams.width = this.f13794a.x;
        layoutParams.height = measuredHeight;
    }

    /* renamed from: b */
    private void m54987b(int i) {
        this.f13797d.m54983a(i + this.f13799f[0]);
    }

    /* renamed from: a */
    private void m54993a(WindowManager.LayoutParams layoutParams) {
        this.f13795b.addView(this.f13797d, layoutParams);
        this.f13797d.f13801b.m55001c();
    }

    /* renamed from: a */
    private WindowManager.LayoutParams m54996a(IBinder iBinder) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.flags = m54985c(layoutParams.flags);
        layoutParams.type = 1000;
        layoutParams.token = iBinder;
        layoutParams.softInputMode = 3;
        layoutParams.setTitle("DiscreteSeekBar Indicator:" + Integer.toHexString(hashCode()));
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class Floater extends FrameLayout implements C4721b.AbstractC4723a {

        /* renamed from: b */
        private Marker f13801b;

        /* renamed from: c */
        private int f13802c;

        public Floater(Context context, AttributeSet attributeSet, int i, String str, int i2, int i3) {
            super(context);
            this.f13801b = new Marker(context, attributeSet, i, str, i2, i3);
            addView(this.f13801b, new FrameLayout.LayoutParams(-2, -2, 51));
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            measureChildren(i, i2);
            setMeasuredDimension(View.MeasureSpec.getSize(i), this.f13801b.getMeasuredHeight());
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            int measuredWidth = this.f13802c - (this.f13801b.getMeasuredWidth() / 2);
            Marker marker = this.f13801b;
            marker.layout(measuredWidth, 0, marker.getMeasuredWidth() + measuredWidth, this.f13801b.getMeasuredHeight());
        }

        /* renamed from: a */
        public void m54983a(int i) {
            this.f13802c = i;
            int measuredWidth = i - (this.f13801b.getMeasuredWidth() / 2);
            Marker marker = this.f13801b;
            marker.offsetLeftAndRight(measuredWidth - marker.getLeft());
            if (!C4716b.m54971a((View) this)) {
                invalidate();
            }
        }

        @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b.AbstractC4723a
        /* renamed from: a */
        public void mo54931a() {
            if (PopupIndicator.this.f13798e != null) {
                PopupIndicator.this.f13798e.mo54931a();
            }
            PopupIndicator.this.m54986c();
        }

        @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.C4721b.AbstractC4723a
        /* renamed from: b */
        public void mo54930b() {
            if (PopupIndicator.this.f13798e != null) {
                PopupIndicator.this.f13798e.mo54930b();
            }
        }

        /* renamed from: a */
        public void m54982a(int i, int i2) {
            this.f13801b.setColors(i, i2);
        }
    }
}
