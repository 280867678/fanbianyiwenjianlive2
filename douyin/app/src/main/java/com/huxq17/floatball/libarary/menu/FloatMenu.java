package com.huxq17.floatball.libarary.menu;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.m;

/* loaded from: classes2.dex */
public class FloatMenu extends FrameLayout {
    public static final int A0 = 1;
    public static final int B0 = 2;
    public static final int C0 = 3;
    public static final int D0 = 4;
    public static final int E0 = 5;
    public static final int F0 = 6;
    public static final int G0 = 7;
    public static final int H0 = 8;
    public static final int I0 = 9;
    private MenuLayout o0;
    private ImageView p0;
    private int q0;
    private int r0;
    private int s0;
    private c.d.a.a.c u0;
    private WindowManager.LayoutParams v0;
    private int x0;
    private com.huxq17.floatball.libarary.menu.a y0;
    private int t0 = m.f.f1745c;
    private boolean w0 = false;
    private boolean z0 = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FloatMenu.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || i != 4) {
                return false;
            }
            FloatMenu.this.u0.b();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int o0;

        c(int i) {
            this.o0 = i;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FloatMenu.this.o0.a(FloatMenu.this.q0, this.o0);
            FloatMenu.this.a(this);
        }
    }

    /* loaded from: classes2.dex */
    class d implements View.OnClickListener {
        final /* synthetic */ com.huxq17.floatball.libarary.menu.b o0;

        d(com.huxq17.floatball.libarary.menu.b bVar) {
            this.o0 = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!FloatMenu.this.o0.c()) {
                this.o0.a();
            }
        }
    }

    public FloatMenu(Context context, c.d.a.a.c cVar, com.huxq17.floatball.libarary.menu.a aVar) {
        super(context);
        this.u0 = cVar;
        if (aVar != null) {
            this.y0 = aVar;
            com.huxq17.floatball.libarary.menu.a aVar2 = this.y0;
            this.r0 = aVar2.f7744b;
            this.s0 = aVar2.f7743a;
            c(context);
            this.o0.setChildSize(this.r0);
        }
    }

    private void d(Context context) {
        this.v0 = c.d.a.a.d.a(context, this.z0);
    }

    public int getSize() {
        return this.s0;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getRawX();
        motionEvent.getRawY();
        if (action != 0 && ((action == 1 || (action != 2 && (action == 3 || action == 4))) && this.o0.b())) {
            b(this.t0);
        }
        return super.onTouchEvent(motionEvent);
    }

    private void c(Context context) {
        d(context);
        WindowManager.LayoutParams layoutParams = this.v0;
        int i = this.s0;
        layoutParams.height = i;
        layoutParams.width = i;
        b(context);
        a(context);
        this.p0.setOnClickListener(new a());
        if (this.z0) {
            setOnKeyListener(new b());
            setFocusableInTouchMode(true);
        }
    }

    public void a(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    public void b(WindowManager windowManager) {
        if (this.w0) {
            b(0);
            this.o0.setVisibility(8);
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
            this.w0 = false;
        }
    }

    public void d() {
        this.o0.removeAllViews();
    }

    public void a(WindowManager windowManager) {
        if (!this.w0) {
            this.x0 = this.u0.d();
            WindowManager.LayoutParams layoutParams = this.v0;
            c.d.a.a.c cVar = this.u0;
            layoutParams.x = cVar.j;
            layoutParams.y = cVar.k - (this.s0 / 2);
            this.q0 = a(layoutParams);
            a(this.q0);
            b(this.t0);
            windowManager.addView(this, this.v0);
            this.w0 = true;
        }
    }

    private void b(Context context) {
        this.o0 = new MenuLayout(context);
        int i = this.s0;
        addView(this.o0, new ViewGroup.LayoutParams(i, i));
        this.o0.setVisibility(4);
    }

    public void c() {
        this.u0.j();
        this.o0.setExpand(false);
    }

    private void b(int i) {
        if (this.o0.b() || i > 0) {
            this.o0.setVisibility(0);
            if (getWidth() == 0) {
                getViewTreeObserver().addOnGlobalLayoutListener(new c(i));
            } else {
                this.o0.a(this.q0, i);
            }
        }
    }

    private void a(Context context) {
        this.p0 = new ImageView(context);
        int i = this.x0;
        addView(this.p0, new FrameLayout.LayoutParams(i, i));
    }

    public void a() {
        if (this.o0.b()) {
            b(this.t0);
        }
    }

    public boolean b() {
        return this.o0.c();
    }

    public void a(com.huxq17.floatball.libarary.menu.b bVar) {
        if (this.y0 != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setBackgroundDrawable(bVar.f7745a);
            this.o0.addView(imageView);
            imageView.setOnClickListener(new d(bVar));
        }
    }

    public void a(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.o0.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.p0.getLayoutParams();
        switch (i) {
            case 1:
                layoutParams2.gravity = 51;
                layoutParams.gravity = 51;
                this.o0.a(0.0f, 90.0f, i);
                break;
            case 2:
                layoutParams2.gravity = 49;
                layoutParams.gravity = 49;
                this.o0.a(0.0f, 180.0f, i);
                break;
            case 3:
                layoutParams2.gravity = 53;
                layoutParams.gravity = 53;
                this.o0.a(90.0f, 180.0f, i);
                break;
            case 4:
                layoutParams2.gravity = 19;
                layoutParams.gravity = 19;
                this.o0.a(270.0f, 450.0f, i);
                break;
            case 5:
                layoutParams2.gravity = 17;
                layoutParams.gravity = 17;
                this.o0.a(0.0f, 360.0f, i);
                break;
            case 6:
                layoutParams2.gravity = 21;
                layoutParams.gravity = 21;
                this.o0.a(90.0f, 270.0f, i);
                break;
            case 7:
                layoutParams2.gravity = 83;
                layoutParams.gravity = 83;
                this.o0.a(270.0f, 360.0f, i);
                break;
            case 8:
                layoutParams2.gravity = 81;
                layoutParams.gravity = 81;
                this.o0.a(180.0f, 360.0f, i);
                break;
            case 9:
                layoutParams2.gravity = 85;
                layoutParams.gravity = 85;
                this.o0.a(180.0f, 270.0f, i);
                break;
        }
        this.p0.setLayoutParams(layoutParams2);
        this.o0.setLayoutParams(layoutParams);
    }

    public int a(WindowManager.LayoutParams layoutParams) {
        int i = this.x0 / 2;
        c.d.a.a.c cVar = this.u0;
        int i2 = cVar.f2738a;
        int i3 = cVar.f2739b;
        int i4 = cVar.k + i;
        int i5 = cVar.j;
        int i6 = 6;
        if (i5 <= i2 / 3) {
            i5 = 0;
            int i7 = this.s0;
            if (i4 <= i7 / 2) {
                i6 = 1;
                i4 -= i;
            } else if (i4 > i3 - (i7 / 2)) {
                i6 = 7;
                i4 = (i4 - i7) + i;
            } else {
                i6 = 4;
                i4 -= i7 / 2;
            }
        } else if (i5 >= (i2 * 2) / 3) {
            int i8 = this.s0;
            int i9 = i2 - i8;
            if (i4 <= i8 / 2) {
                i4 -= i;
                i5 = i9;
                i6 = 3;
            } else {
                if (i4 > i3 - (i8 / 2)) {
                    i6 = 9;
                    i4 = (i4 - i8) + i;
                } else {
                    i4 -= i8 / 2;
                }
                i5 = i9;
            }
        }
        layoutParams.x = i5;
        layoutParams.y = i4;
        return i6;
    }
}
