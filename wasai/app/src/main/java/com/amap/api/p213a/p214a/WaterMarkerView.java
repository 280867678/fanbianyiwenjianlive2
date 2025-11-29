package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.View;
import java.io.File;

/* renamed from: com.amap.api.a.a.fc */
/* loaded from: classes.dex */
public class WaterMarkerView extends View {

    /* renamed from: a */
    private Bitmap f9580a;

    /* renamed from: b */
    private Bitmap f9581b;

    /* renamed from: c */
    private Bitmap f9582c;

    /* renamed from: d */
    private Bitmap f9583d;

    /* renamed from: e */
    private Bitmap f9584e;

    /* renamed from: f */
    private Bitmap f9585f;

    /* renamed from: g */
    private Paint f9586g;

    /* renamed from: h */
    private boolean f9587h;

    /* renamed from: i */
    private int f9588i;

    /* renamed from: j */
    private int f9589j;

    /* renamed from: k */
    private int f9590k;

    /* renamed from: l */
    private int f9591l;

    /* renamed from: m */
    private int f9592m;

    /* renamed from: n */
    private int f9593n;

    /* renamed from: o */
    private int f9594o;

    /* renamed from: p */
    private int f9595p;

    /* renamed from: q */
    private boolean f9596q;

    /* renamed from: r */
    private boolean f9597r;

    /* renamed from: s */
    private Context f9598s;

    /* renamed from: t */
    private float f9599t;

    /* renamed from: u */
    private float f9600u;

    /* renamed from: v */
    private boolean f9601v;

    /* renamed from: a */
    public void m15204a() {
        try {
            if (this.f9580a != null) {
                this.f9580a.recycle();
            }
            if (this.f9581b != null) {
                this.f9581b.recycle();
            }
            this.f9580a = null;
            this.f9581b = null;
            if (this.f9584e != null) {
                this.f9584e.recycle();
                this.f9584e = null;
            }
            if (this.f9585f != null) {
                this.f9585f.recycle();
                this.f9585f = null;
            }
            if (this.f9582c != null) {
                this.f9582c.recycle();
            }
            this.f9582c = null;
            if (this.f9583d != null) {
                this.f9583d.recycle();
            }
            this.f9583d = null;
            this.f9586g = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "WaterMarkerView", "destory");
            th.printStackTrace();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:11:0x00db in {1, 6, 8, 10, 13, 15, 18, 20, 22, 24, 25, 29, 31, 33, 35, 36} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public WaterMarkerView(android.content.Context r5, com.amap.api.p213a.p214a.IAMapDelegate r6) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.WaterMarkerView.<init>(android.content.Context, com.amap.api.a.a.lm):void");
    }

    /* renamed from: b */
    public Bitmap m15198b() {
        Bitmap bitmap;
        Bitmap bitmap2;
        return this.f9587h ? (!this.f9597r || (bitmap2 = this.f9583d) == null) ? this.f9581b : bitmap2 : (!this.f9597r || (bitmap = this.f9582c) == null) ? this.f9580a : bitmap;
    }

    /* renamed from: a */
    public void m15199a(boolean z) {
        try {
            this.f9587h = z;
            if (z) {
                this.f9586g.setColor(-1);
            } else {
                this.f9586g.setColor(-16777216);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "WaterMarkerView", "changeBitmap");
            th.printStackTrace();
        }
    }

    /* renamed from: c */
    public Point m15194c() {
        return new Point(this.f9591l, this.f9592m - 2);
    }

    /* renamed from: a */
    public void m15203a(int i) {
        this.f9593n = 0;
        this.f9590k = i;
        m15191d();
    }

    /* renamed from: b */
    public void m15197b(int i) {
        this.f9593n = 1;
        this.f9595p = i;
        m15191d();
    }

    /* renamed from: c */
    public void m15193c(int i) {
        this.f9593n = 1;
        this.f9594o = i;
        m15191d();
    }

    /* renamed from: d */
    public float m15190d(int i) {
        switch (i) {
            case 0:
                return this.f9599t;
            case 1:
                return 1.0f - this.f9599t;
            case 2:
                return 1.0f - this.f9600u;
            default:
                return 0.0f;
        }
    }

    /* renamed from: a */
    public void m15202a(int i, float f) {
        this.f9593n = 2;
        float max = Math.max(0.0f, Math.min(f, 1.0f));
        switch (i) {
            case 0:
                this.f9599t = max;
                this.f9601v = true;
                break;
            case 1:
                this.f9599t = 1.0f - max;
                this.f9601v = false;
                break;
            case 2:
                this.f9600u = 1.0f - max;
                break;
        }
        m15191d();
    }

    /* renamed from: d */
    public void m15191d() {
        if (getWidth() != 0 && getHeight() != 0) {
            m15188f();
            postInvalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        try {
            if (getWidth() != 0 && getHeight() != 0 && this.f9581b != null) {
                if (!this.f9596q) {
                    m15188f();
                    this.f9596q = true;
                }
                canvas.drawBitmap(m15198b(), this.f9591l, this.f9592m, this.f9586g);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "WaterMarkerView", "onDraw");
            th.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m15188f() {
        switch (this.f9593n) {
            case 0:
                m15186h();
                break;
            case 2:
                m15187g();
                break;
        }
        this.f9591l = this.f9594o;
        this.f9592m = (getHeight() - this.f9595p) - this.f9588i;
        if (this.f9591l < 0) {
            this.f9591l = 0;
        }
        if (this.f9592m < 0) {
            this.f9592m = 0;
        }
    }

    /* renamed from: g */
    private void m15187g() {
        if (this.f9601v) {
            this.f9594o = (int) (getWidth() * this.f9599t);
        } else {
            this.f9594o = (int) ((getWidth() * this.f9599t) - this.f9589j);
        }
        this.f9595p = (int) (getHeight() * this.f9600u);
    }

    /* renamed from: h */
    private void m15186h() {
        int i = this.f9590k;
        if (i == 1) {
            this.f9594o = (getWidth() - this.f9589j) / 2;
        } else if (i == 2) {
            this.f9594o = (getWidth() - this.f9589j) - 10;
        } else {
            this.f9594o = 10;
        }
        this.f9595p = 8;
    }

    /* renamed from: a */
    public void m15200a(String str, int i) {
        try {
            if (new File(str).exists()) {
                if (i == 0) {
                    Bitmap bitmap = this.f9582c;
                    this.f9584e = BitmapFactory.decodeFile(str);
                    this.f9582c = C2044en.m15431a(this.f9584e, ConfigableConst.f10685a);
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                } else if (i == 1) {
                    Bitmap bitmap2 = this.f9583d;
                    this.f9584e = BitmapFactory.decodeFile(str);
                    this.f9583d = C2044en.m15431a(this.f9584e, ConfigableConst.f10685a);
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "WaterMarkerView", "create");
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m15195b(boolean z) {
        if (this.f9597r != z) {
            this.f9597r = z;
            if (!z) {
                this.f9589j = this.f9580a.getWidth();
                this.f9588i = this.f9580a.getHeight();
            } else if (this.f9587h) {
                Bitmap bitmap = this.f9583d;
                if (bitmap != null) {
                    this.f9589j = bitmap.getWidth();
                    this.f9588i = this.f9583d.getHeight();
                }
            } else {
                Bitmap bitmap2 = this.f9582c;
                if (bitmap2 != null) {
                    this.f9589j = bitmap2.getWidth();
                    this.f9588i = this.f9582c.getHeight();
                }
            }
        }
    }

    /* renamed from: e */
    public boolean m15189e() {
        return this.f9587h;
    }
}
