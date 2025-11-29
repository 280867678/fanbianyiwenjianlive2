package com.gg.ssp.ui.widget.skip;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.gg.ssp.R;
import com.gg.ssp.a.g;
import com.gg.ssp.a.l;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.listener.OnSspSplashListener;
import java.util.Random;

public class SspSkipView extends FrameLayout {
    private TextView a;
    private TextView b;
    private TextView c;
    private long d;
    private long e;
    private OnSspSplashListener f;
    private boolean g;
    private boolean h;
    private float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;

    public SspSkipView(@NonNull Context context) {
        this(context, null);
    }

    public SspSkipView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0.0f;
        d();
    }

    private void d() {
        LayoutInflater.from(getContext()).inflate(R.layout.ssp_view_skip_layout, this);
        this.a = (TextView) findViewById(R.id.ssp_ad_show_skipview);
        this.b = (TextView) findViewById(R.id.ssp_ad_miss_skipview);
        this.c = (TextView) findViewById(R.id.ssp_ad_ckick_skipview);
    }

    public void setTimerTick(String str) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(l.a(R.string.ssp_skip_txt, str));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    public void a(SspEntity.BidsBean.ExtinfoBean extinfoBean, OnSspSplashListener onSspSplashListener) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Exception e2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        this.f = onSspSplashListener;
        SspEntity.BidsBean.ExtinfoBean.ClickareaBean clickarea = extinfoBean.getClickarea();
        SspEntity.BidsBean.ExtinfoBean.ClickmissBean clickmiss = extinfoBean.getClickmiss();
        boolean z = false;
        if (clickmiss != null) {
            try {
                i12 = Integer.parseInt(clickmiss.getMissclickw());
                try {
                    i11 = Integer.parseInt(clickmiss.getMissclickh());
                } catch (Exception e3) {
                    e2 = e3;
                }
            } catch (Exception e4) {
                e2 = e4;
                i12 = 0;
                i11 = 0;
                i10 = 0;
                i9 = 0;
                i8 = 0;
                e2.printStackTrace();
                i7 = i12;
                i6 = i11;
                i5 = i10;
                i4 = i9;
                i3 = i8;
                i2 = 0;
                a(i7, i6, i5, i4, i3, i2);
                if (clickmiss != null) {
                }
            }
        } else {
            i12 = 0;
            i11 = 0;
        }
        if (clickarea != null) {
            try {
                i10 = Integer.parseInt(clickarea.getShoww());
            } catch (Exception e5) {
                e2 = e5;
                i10 = 0;
                i9 = 0;
                i8 = 0;
                e2.printStackTrace();
                i7 = i12;
                i6 = i11;
                i5 = i10;
                i4 = i9;
                i3 = i8;
                i2 = 0;
                a(i7, i6, i5, i4, i3, i2);
                if (clickmiss != null) {
                }
            }
            try {
                i9 = Integer.parseInt(clickarea.getShowh());
                try {
                    i8 = Integer.parseInt(clickarea.getClickw());
                    try {
                        i13 = Integer.parseInt(clickarea.getClickh());
                    } catch (Exception e6) {
                        e2 = e6;
                    }
                } catch (Exception e7) {
                    e2 = e7;
                    i8 = 0;
                    e2.printStackTrace();
                    i7 = i12;
                    i6 = i11;
                    i5 = i10;
                    i4 = i9;
                    i3 = i8;
                    i2 = 0;
                    a(i7, i6, i5, i4, i3, i2);
                    if (clickmiss != null) {
                    }
                }
            } catch (Exception e8) {
                e2 = e8;
                i9 = 0;
                i8 = 0;
                e2.printStackTrace();
                i7 = i12;
                i6 = i11;
                i5 = i10;
                i4 = i9;
                i3 = i8;
                i2 = 0;
                a(i7, i6, i5, i4, i3, i2);
                if (clickmiss != null) {
                }
            }
        } else {
            i13 = 0;
            i10 = 0;
            i9 = 0;
            i8 = 0;
        }
        i2 = i13;
        i7 = i12;
        i6 = i11;
        i5 = i10;
        i4 = i9;
        i3 = i8;
        a(i7, i6, i5, i4, i3, i2);
        if (clickmiss != null) {
            if (new Random().nextInt(100) <= clickmiss.getReplaceratio()) {
                z = true;
            }
            this.g = z;
            if (this.g) {
                try {
                    this.i = Float.parseFloat(clickmiss.getDownx());
                    this.j = Float.parseFloat(clickmiss.getDowny());
                    this.k = Float.parseFloat(clickmiss.getUpx());
                    this.l = Float.parseFloat(clickmiss.getUpy());
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
            }
        }
    }

    public void a(int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i2 == 0) {
            i2 = g.a(85.0f);
        }
        if (i3 == 0) {
            i3 = g.a(50.0f);
        }
        if (i4 == 0) {
            i4 = g.a(65.0f);
        }
        if (i5 == 0) {
            i5 = g.a(33.0f);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3);
        layoutParams.gravity = 17;
        this.b.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i4, i5);
        layoutParams2.gravity = 17;
        this.a.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i6, i7);
        layoutParams3.gravity = 17;
        this.c.setLayoutParams(layoutParams3);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.h = true;
        this.m = motionEvent.getRawX();
        this.n = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.m = motionEvent.getRawX();
            this.n = motionEvent.getRawY();
            this.e = System.currentTimeMillis();
        } else if (action == 1 && !e() && System.currentTimeMillis() - this.e <= 500) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.d > 500) {
                this.d = currentTimeMillis;
                OnSspSplashListener onSspSplashListener = this.f;
                if (onSspSplashListener != null) {
                    onSspSplashListener.onDismissed();
                }
            }
        }
        if (a(this.c, this.m, this.n)) {
            return true;
        }
        if (this.g && !a(this.b, this.m, this.n)) {
            this.g = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean a() {
        return this.g && this.i > 0.0f;
    }

    public boolean b() {
        return this.h;
    }

    public void c() {
        this.h = false;
    }

    public String getDownX() {
        return String.valueOf(this.i);
    }

    public String getDownY() {
        return String.valueOf(this.j);
    }

    public String getUpX() {
        return String.valueOf(this.k);
    }

    public String getUpY() {
        return String.valueOf(this.l);
    }

    private static boolean a(View view, float f2, float f3) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i2;
        int measuredHeight = view.getMeasuredHeight() + i3;
        if (f3 < ((float) i3) || f3 > ((float) measuredHeight) || f2 < ((float) i2) || f2 > ((float) measuredWidth)) {
            return false;
        }
        return true;
    }

    private boolean e() {
        float f2 = this.m;
        if (Math.abs(f2 - f2) > 10.0f) {
            return true;
        }
        float f3 = this.n;
        return Math.abs(f3 - f3) > 10.0f;
    }
}
