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
import androidx.recyclerview.widget.ItemTouchHelper;
import com.huxq17.floatball.libarary.FloatBallManager;
import com.huxq17.floatball.libarary.FloatBallUtil;

/* loaded from: classes2.dex */
public class FloatMenu extends FrameLayout {

    /* renamed from: a */
    public static final int f26654a = 1;

    /* renamed from: b */
    public static final int f26655b = 2;

    /* renamed from: c */
    public static final int f26656c = 3;

    /* renamed from: d */
    public static final int f26657d = 4;

    /* renamed from: e */
    public static final int f26658e = 5;

    /* renamed from: f */
    public static final int f26659f = 6;

    /* renamed from: g */
    public static final int f26660g = 7;

    /* renamed from: h */
    public static final int f26661h = 8;

    /* renamed from: i */
    public static final int f26662i = 9;

    /* renamed from: j */
    private MenuLayout f26663j;

    /* renamed from: k */
    private ImageView f26664k;

    /* renamed from: l */
    private int f26665l;

    /* renamed from: m */
    private int f26666m;

    /* renamed from: n */
    private int f26667n;

    /* renamed from: p */
    private FloatBallManager f26669p;

    /* renamed from: q */
    private WindowManager.LayoutParams f26670q;

    /* renamed from: s */
    private int f26672s;

    /* renamed from: t */
    private FloatMenuCfg f26673t;

    /* renamed from: o */
    private int f26668o = ItemTouchHelper.AbstractC1034a.f7994b;

    /* renamed from: r */
    private boolean f26671r = false;

    /* renamed from: u */
    private boolean f26674u = true;

    public FloatMenu(Context context, FloatBallManager cVar, FloatMenuCfg aVar) {
        super(context);
        this.f26669p = cVar;
        if (aVar != null) {
            this.f26673t = aVar;
            this.f26666m = this.f26673t.f26694b;
            this.f26667n = this.f26673t.f26693a;
            m14671d(context);
            this.f26663j.setChildSize(this.f26666m);
        }
    }

    /* renamed from: a */
    private void m14686a(Context context) {
        this.f26670q = FloatBallUtil.m14740a(context, this.f26674u);
    }

    /* renamed from: a */
    public void m14685a(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    public int getSize() {
        return this.f26667n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getRawX();
        motionEvent.getRawY();
        switch (action) {
            case 1:
            case 3:
            case 4:
                if (this.f26663j.m14660c()) {
                    m14679b(this.f26668o);
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public void m14683a(WindowManager windowManager) {
        if (!this.f26671r) {
            this.f26672s = this.f26669p.m14805c();
            this.f26670q.x = this.f26669p.f26578c;
            this.f26670q.y = this.f26669p.f26579d - (this.f26667n / 2);
            this.f26665l = m14684a(this.f26670q);
            m14687a(this.f26665l);
            m14679b(this.f26668o);
            windowManager.addView(this, this.f26670q);
            this.f26671r = true;
        }
    }

    /* renamed from: b */
    public void m14677b(WindowManager windowManager) {
        if (this.f26671r) {
            m14679b(0);
            this.f26663j.setVisibility(8);
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
            this.f26671r = false;
        }
    }

    /* renamed from: b */
    private void m14678b(Context context) {
        this.f26663j = new MenuLayout(context);
        int i = this.f26667n;
        addView(this.f26663j, new ViewGroup.LayoutParams(i, i));
        this.f26663j.setVisibility(4);
    }

    /* renamed from: c */
    private void m14674c(Context context) {
        this.f26664k = new ImageView(context);
        int i = this.f26672s;
        addView(this.f26664k, new FrameLayout.LayoutParams(i, i));
    }

    /* renamed from: d */
    private void m14671d(Context context) {
        m14686a(context);
        WindowManager.LayoutParams layoutParams = this.f26670q;
        int i = this.f26667n;
        layoutParams.height = i;
        layoutParams.width = i;
        m14678b(context);
        m14674c(context);
        this.f26664k.setOnClickListener(new View.OnClickListener() { // from class: com.huxq17.floatball.libarary.menu.FloatMenu.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FloatMenu.this.m14688a();
            }
        });
        if (this.f26674u) {
            setOnKeyListener(new View.OnKeyListener() { // from class: com.huxq17.floatball.libarary.menu.FloatMenu.2
                @Override // android.view.View.OnKeyListener
                public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    if (keyEvent.getAction() != 0 || i2 != 4) {
                        return false;
                    }
                    FloatMenu.this.f26669p.m14800h();
                    return true;
                }
            });
            setFocusableInTouchMode(true);
        }
    }

    /* renamed from: a */
    public void m14688a() {
        if (this.f26663j.m14660c()) {
            m14679b(this.f26668o);
        }
    }

    /* renamed from: b */
    public void m14680b() {
        this.f26669p.m14799i();
        this.f26663j.setExpand(false);
    }

    /* renamed from: b */
    private void m14679b(final int i) {
        if (this.f26663j.m14660c() || i > 0) {
            this.f26663j.setVisibility(0);
            if (getWidth() == 0) {
                getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.huxq17.floatball.libarary.menu.FloatMenu.3
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        FloatMenu.this.f26663j.m14665a(FloatMenu.this.f26665l, i);
                        FloatMenu.this.m14685a(this);
                    }
                });
            } else {
                this.f26663j.m14665a(this.f26665l, i);
            }
        }
    }

    /* renamed from: c */
    public boolean m14675c() {
        return this.f26663j.m14670a();
    }

    /* renamed from: a */
    public void m14681a(final MenuItem bVar) {
        if (this.f26673t != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setBackgroundDrawable(bVar.f26695b);
            this.f26663j.addView(imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.huxq17.floatball.libarary.menu.FloatMenu.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!FloatMenu.this.f26663j.m14670a()) {
                        bVar.mo6661a();
                    }
                }
            });
        }
    }

    /* renamed from: d */
    public void m14672d() {
        this.f26663j.removeAllViews();
    }

    /* renamed from: a */
    public void m14687a(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f26663j.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f26664k.getLayoutParams();
        switch (i) {
            case 1:
                layoutParams2.gravity = 51;
                layoutParams.gravity = 51;
                this.f26663j.m14668a(0.0f, 90.0f, i);
                break;
            case 2:
                layoutParams2.gravity = 49;
                layoutParams.gravity = 49;
                this.f26663j.m14668a(0.0f, 180.0f, i);
                break;
            case 3:
                layoutParams2.gravity = 53;
                layoutParams.gravity = 53;
                this.f26663j.m14668a(90.0f, 180.0f, i);
                break;
            case 4:
                layoutParams2.gravity = 19;
                layoutParams.gravity = 19;
                this.f26663j.m14668a(270.0f, 450.0f, i);
                break;
            case 5:
                layoutParams2.gravity = 17;
                layoutParams.gravity = 17;
                this.f26663j.m14668a(0.0f, 360.0f, i);
                break;
            case 6:
                layoutParams2.gravity = 21;
                layoutParams.gravity = 21;
                this.f26663j.m14668a(90.0f, 270.0f, i);
                break;
            case 7:
                layoutParams2.gravity = 83;
                layoutParams.gravity = 83;
                this.f26663j.m14668a(270.0f, 360.0f, i);
                break;
            case 8:
                layoutParams2.gravity = 81;
                layoutParams.gravity = 81;
                this.f26663j.m14668a(180.0f, 360.0f, i);
                break;
            case 9:
                layoutParams2.gravity = 85;
                layoutParams.gravity = 85;
                this.f26663j.m14668a(180.0f, 270.0f, i);
                break;
        }
        this.f26664k.setLayoutParams(layoutParams2);
        this.f26663j.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public int m14684a(WindowManager.LayoutParams layoutParams) {
        int i = this.f26672s / 2;
        int i2 = this.f26669p.f26576a;
        int i3 = this.f26669p.f26577b;
        int i4 = this.f26669p.f26579d + i;
        int i5 = this.f26669p.f26578c;
        int i6 = 6;
        if (i5 <= i2 / 3) {
            i5 = 0;
            int i7 = this.f26667n;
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
            int i8 = this.f26667n;
            int i9 = i2 - i8;
            if (i4 <= i8 / 2) {
                i4 -= i;
                i5 = i9;
                i6 = 3;
            } else if (i4 > i3 - (i8 / 2)) {
                i6 = 9;
                i4 = (i4 - i8) + i;
                i5 = i9;
            } else {
                i4 -= i8 / 2;
                i5 = i9;
            }
        }
        layoutParams.x = i5;
        layoutParams.y = i4;
        return i6;
    }
}
