package com.comod.baselib.view.floatball.menu;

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
import p067e.p130f.p131a.p136e.p138c.FloatBallManager;
import p067e.p130f.p131a.p136e.p138c.FloatBallUtil;
import p067e.p130f.p131a.p136e.p138c.p139d.FloatMenuCfg;
import p067e.p130f.p131a.p136e.p138c.p139d.MenuItem;

/* loaded from: classes.dex */
public class FloatMenu extends FrameLayout {

    /* renamed from: b */
    public MenuLayout f1698b;

    /* renamed from: c */
    public ImageView f1699c;

    /* renamed from: d */
    public int f1700d;

    /* renamed from: e */
    public int f1701e;

    /* renamed from: f */
    public int f1702f;

    /* renamed from: h */
    public FloatBallManager f1704h;

    /* renamed from: i */
    public WindowManager.LayoutParams f1705i;

    /* renamed from: k */
    public int f1707k;

    /* renamed from: l */
    public FloatMenuCfg f1708l;

    /* renamed from: g */
    public int f1703g = 250;

    /* renamed from: j */
    public boolean f1706j = false;

    /* renamed from: m */
    public boolean f1709m = true;

    /* renamed from: com.comod.baselib.view.floatball.menu.FloatMenu$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0906a implements View.OnClickListener {
        public View$OnClickListenerC0906a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FloatMenu.this.m20052a();
        }
    }

    /* renamed from: com.comod.baselib.view.floatball.menu.FloatMenu$b */
    /* loaded from: classes.dex */
    public class View$OnKeyListenerC0907b implements View.OnKeyListener {
        public View$OnKeyListenerC0907b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || i != 4) {
                return false;
            }
            FloatMenu.this.f1704h.m9056b();
            return true;
        }
    }

    /* renamed from: com.comod.baselib.view.floatball.menu.FloatMenu$c */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC0908c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        public final /* synthetic */ int f1712b;

        public ViewTreeObserver$OnGlobalLayoutListenerC0908c(int i) {
            this.f1712b = i;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FloatMenu.this.f1698b.m20034a(FloatMenu.this.f1700d, this.f1712b);
            FloatMenu.this.removeViewTreeObserver(this);
        }
    }

    /* renamed from: com.comod.baselib.view.floatball.menu.FloatMenu$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0909d implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ MenuItem f1714b;

        public View$OnClickListenerC0909d(MenuItem bVar) {
            this.f1714b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!FloatMenu.this.f1698b.m20029d()) {
                this.f1714b.mo9038a();
            }
        }
    }

    public FloatMenu(Context context, FloatBallManager aVar, FloatMenuCfg aVar2) {
        super(context);
        this.f1704h = aVar;
        if (aVar2 != null) {
            this.f1708l = aVar2;
            FloatMenuCfg aVar3 = this.f1708l;
            this.f1701e = aVar3.f13231b;
            this.f1702f = aVar3.f13230a;
            m20039c(context);
            this.f1698b.setChildSize(this.f1701e);
        }
    }

    /* renamed from: d */
    public final void m20037d(Context context) {
        this.f1705i = FloatBallUtil.m9042a(context, this.f1709m);
    }

    public int getSize() {
        return this.f1702f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getRawX();
        motionEvent.getRawY();
        if (action != 0 && ((action == 1 || (action != 2 && (action == 3 || action == 4))) && this.f1698b.m20032b())) {
            m20044b(this.f1703g);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeViewTreeObserver(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* renamed from: a */
    public void m20048a(WindowManager windowManager) {
        if (!this.f1706j) {
            this.f1707k = this.f1704h.m9054d();
            WindowManager.LayoutParams layoutParams = this.f1705i;
            FloatBallManager aVar = this.f1704h;
            layoutParams.x = aVar.f13225j;
            layoutParams.y = aVar.f13226k - (this.f1702f / 2);
            this.f1700d = m20049a(layoutParams);
            m20051a(this.f1700d);
            m20044b(this.f1703g);
            windowManager.addView(this, this.f1705i);
            this.f1706j = true;
        }
    }

    /* renamed from: b */
    public void m20042b(WindowManager windowManager) {
        if (this.f1706j) {
            m20044b(0);
            this.f1698b.setVisibility(8);
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
            this.f1706j = false;
        }
    }

    /* renamed from: c */
    public final void m20039c(Context context) {
        m20037d(context);
        WindowManager.LayoutParams layoutParams = this.f1705i;
        int i = this.f1702f;
        layoutParams.height = i;
        layoutParams.width = i;
        m20043b(context);
        m20050a(context);
        this.f1699c.setOnClickListener(new View$OnClickListenerC0906a());
        if (this.f1709m) {
            setOnKeyListener(new View$OnKeyListenerC0907b());
            setFocusableInTouchMode(true);
        }
    }

    /* renamed from: b */
    public final void m20043b(Context context) {
        this.f1698b = new MenuLayout(context);
        int i = this.f1702f;
        addView(this.f1698b, new ViewGroup.LayoutParams(i, i));
        this.f1698b.setVisibility(4);
    }

    /* renamed from: a */
    public final void m20050a(Context context) {
        this.f1699c = new ImageView(context);
        int i = this.f1707k;
        addView(this.f1699c, new FrameLayout.LayoutParams(i, i));
    }

    /* renamed from: c */
    public void m20040c() {
        this.f1698b.removeAllViews();
    }

    /* renamed from: b */
    public void m20045b() {
        this.f1704h.m9048j();
        this.f1698b.setExpand(false);
    }

    /* renamed from: a */
    public void m20052a() {
        if (this.f1698b.m20032b()) {
            m20044b(this.f1703g);
        }
    }

    /* renamed from: b */
    public final void m20044b(int i) {
        if (this.f1698b.m20032b() || i > 0) {
            this.f1698b.setVisibility(0);
            if (getWidth() == 0) {
                getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC0908c(i));
            } else {
                this.f1698b.m20034a(this.f1700d, i);
            }
        }
    }

    /* renamed from: a */
    public void m20046a(MenuItem bVar) {
        if (this.f1708l != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setBackgroundDrawable(bVar.f13232a);
            this.f1698b.addView(imageView);
            imageView.setOnClickListener(new View$OnClickListenerC0909d(bVar));
        }
    }

    /* renamed from: a */
    public void m20051a(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f1698b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f1699c.getLayoutParams();
        switch (i) {
            case 1:
                layoutParams2.gravity = 51;
                layoutParams.gravity = 51;
                this.f1698b.setArc(0.0f, 90.0f, i);
                break;
            case 2:
                layoutParams2.gravity = 49;
                layoutParams.gravity = 49;
                this.f1698b.setArc(0.0f, 180.0f, i);
                break;
            case 3:
                layoutParams2.gravity = 53;
                layoutParams.gravity = 53;
                this.f1698b.setArc(90.0f, 180.0f, i);
                break;
            case 4:
                layoutParams2.gravity = 19;
                layoutParams.gravity = 19;
                this.f1698b.setArc(270.0f, 450.0f, i);
                break;
            case 5:
                layoutParams2.gravity = 17;
                layoutParams.gravity = 17;
                this.f1698b.setArc(0.0f, 360.0f, i);
                break;
            case 6:
                layoutParams2.gravity = 21;
                layoutParams.gravity = 21;
                this.f1698b.setArc(90.0f, 270.0f, i);
                break;
            case 7:
                layoutParams2.gravity = 83;
                layoutParams.gravity = 83;
                this.f1698b.setArc(270.0f, 360.0f, i);
                break;
            case 8:
                layoutParams2.gravity = 81;
                layoutParams.gravity = 81;
                this.f1698b.setArc(180.0f, 360.0f, i);
                break;
            case 9:
                layoutParams2.gravity = 85;
                layoutParams.gravity = 85;
                this.f1698b.setArc(180.0f, 270.0f, i);
                break;
        }
        this.f1699c.setLayoutParams(layoutParams2);
        this.f1698b.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public int m20049a(WindowManager.LayoutParams layoutParams) {
        int i = this.f1707k / 2;
        FloatBallManager aVar = this.f1704h;
        int i2 = aVar.f13216a;
        int i3 = aVar.f13217b;
        int i4 = aVar.f13226k + i;
        int i5 = aVar.f13225j;
        int i6 = 6;
        if (i5 <= i2 / 3) {
            i5 = 0;
            int i7 = this.f1702f;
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
            int i8 = this.f1702f;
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
