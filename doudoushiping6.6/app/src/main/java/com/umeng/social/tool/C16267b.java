package com.umeng.social.tool;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Log;

/* renamed from: com.umeng.social.tool.b */
/* loaded from: classes5.dex */
class C16267b {

    /* renamed from: a */
    static final int f50656a = 1;

    /* renamed from: b */
    static final int f50657b = 2;

    /* renamed from: c */
    static final int f50658c = 3;

    /* renamed from: d */
    static final int f50659d = 4;

    /* renamed from: e */
    private static final String f50660e = "b";

    /* renamed from: g */
    private int f50662g;

    /* renamed from: h */
    private int f50663h;

    /* renamed from: i */
    private int f50664i;

    /* renamed from: j */
    private int f50665j;

    /* renamed from: s */
    private Context f50674s;

    /* renamed from: f */
    private float f50661f = 0.3f;

    /* renamed from: k */
    private Rect f50666k = new Rect();

    /* renamed from: l */
    private int f50667l = -1;

    /* renamed from: m */
    private int f50668m = -1;

    /* renamed from: n */
    private int f50669n = 51;

    /* renamed from: o */
    private boolean f50670o = false;

    /* renamed from: p */
    private boolean f50671p = false;

    /* renamed from: q */
    private float f50672q = -1.0f;

    /* renamed from: r */
    private int f50673r = -1;

    /* renamed from: t */
    private Rect f50675t = new Rect();

    /* renamed from: a */
    Bitmap mo23406a() {
        return null;
    }

    /* renamed from: h */
    void m23382h() {
    }

    /* renamed from: a */
    public void mo23402a(int i, int i2, int i3, int i4) {
        this.f50663h = i;
        this.f50664i = i2;
        this.f50662g = i3;
        this.f50665j = i4;
    }

    /* renamed from: a */
    public void mo23401a(Context context) {
        this.f50674s = context;
    }

    /* renamed from: b */
    public void mo23396b(int i) {
        if (i > 0 && this.f50669n != i) {
            this.f50669n = i;
        }
    }

    /* renamed from: b */
    public void mo23397b(float f) {
        if (f >= 0.0f && f <= 1.0f) {
            this.f50661f = f;
        }
    }

    /* renamed from: a */
    public void mo23404a(int i) {
        if (i >= 0 && i <= 360) {
            this.f50673r = i;
        }
    }

    /* renamed from: c */
    public void mo23393c() {
        this.f50671p = true;
    }

    /* renamed from: a */
    public void mo23405a(float f) {
        if (f >= 0.0f && f <= 1.0f) {
            this.f50672q = f;
        }
    }

    /* renamed from: b */
    public void mo23398b() {
        this.f50670o = true;
    }

    /* renamed from: b */
    public Bitmap mo23395b(Bitmap bitmap) {
        Canvas canvas;
        Bitmap bitmap2;
        try {
            if (bitmap == null) {
                Log.e(f50660e, "scr bitmap is null");
                return null;
            }
            Bitmap a = mo23406a();
            if (a == null) {
                Log.e(f50660e, "mark bitmap is null");
                return bitmap;
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                String str = f50660e;
                Log.e(str, "mark bitmap is error, markWidth:" + width + ", markHeight:" + height);
                return bitmap;
            }
            int i = m23380i();
            int j = m23378j();
            if (i > 0 && j > 0) {
                if (this.f50670o) {
                    bitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    canvas = new Canvas(bitmap2);
                    canvas.drawColor(0);
                } else {
                    bitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
                    canvas = new Canvas(bitmap2);
                }
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                Matrix matrix = new Matrix();
                float min = (this.f50661f * Math.min(bitmap.getWidth(), bitmap.getHeight())) / Math.max(i, j);
                matrix.postScale(min, min, m23385f(i), m23387e(j));
                if (this.f50673r != -1) {
                    matrix.postRotate(this.f50673r, i / 2, j / 2);
                }
                matrix.postTranslate(m23386f() ? m23381h(width) : m23377j(width), m23388e() ? m23383g(height) : m23379i(height));
                if (this.f50672q != -1.0f) {
                    Paint paint = new Paint();
                    paint.setAlpha((int) (this.f50672q * 255.0f));
                    canvas.drawBitmap(a, matrix, paint);
                } else {
                    canvas.drawBitmap(a, matrix, null);
                }
                canvas.save(31);
                canvas.restore();
                m23400a(bitmap);
                m23400a(a);
                m23382h();
                return bitmap2;
            }
            String str2 = f50660e;
            Log.e(str2, "mark bitmap is error, markWidth:" + i + ", markHeight:" + j);
            return bitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    private float m23387e(int i) {
        int i2 = this.f50669n & 112;
        if (i2 == 16) {
            i /= 2;
        } else if (i2 != 80) {
            return 0.0f;
        }
        return i;
    }

    /* renamed from: f */
    private float m23385f(int i) {
        int i2 = this.f50669n & 7;
        if (i2 == 1) {
            i /= 2;
        } else if (i2 != 5) {
            return 0.0f;
        }
        return i;
    }

    /* renamed from: a */
    private void m23400a(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    private float m23383g(int i) {
        float f = this.f50666k.top;
        float f2 = this.f50666k.bottom;
        int i2 = this.f50667l;
        if (i2 == 1) {
            return m23392c(this.f50664i) + f2;
        }
        if (i2 != 2) {
            return m23379i(i);
        }
        return (-m23392c(this.f50665j)) + (f - m23378j());
    }

    /* renamed from: h */
    private float m23381h(int i) {
        float f = this.f50666k.left;
        float f2 = this.f50666k.right;
        int i2 = this.f50668m;
        if (i2 == 3) {
            return m23392c(this.f50663h) + f2;
        }
        if (i2 != 4) {
            return m23377j(i);
        }
        return (-m23392c(this.f50662g)) + (f - m23380i());
    }

    /* renamed from: i */
    private float m23379i(int i) {
        int i2 = -m23392c(this.f50665j);
        int c = m23392c(this.f50664i);
        int i3 = this.f50669n & 112;
        if (i3 != 16) {
            return i3 != 80 ? c : (i - m23378j()) + i2;
        }
        if (c != 0) {
            i2 = c;
        }
        return (((i - m23378j()) * 1.0f) / 2.0f) + i2;
    }

    /* renamed from: j */
    private float m23377j(int i) {
        int c = m23392c(this.f50663h);
        int i2 = -m23392c(this.f50662g);
        int i3 = this.f50669n & 7;
        if (i3 != 1) {
            return i3 != 5 ? c : (i - m23380i()) + i2;
        }
        if (c == 0) {
            c = i2;
        }
        return (((i - m23380i()) * 1.0f) / 2.0f) + c;
    }

    /* renamed from: i */
    private int m23380i() {
        if (mo23406a() == null) {
            return -1;
        }
        return mo23406a().getWidth();
    }

    /* renamed from: j */
    private int m23378j() {
        if (mo23406a() == null) {
            return -1;
        }
        return mo23406a().getHeight();
    }

    /* renamed from: a */
    void m23399a(Rect rect) {
        this.f50666k.set(rect.left, this.f50666k.top, rect.right, this.f50666k.bottom);
    }

    /* renamed from: b */
    void m23394b(Rect rect) {
        this.f50666k = rect;
        this.f50666k.set(this.f50666k.left, rect.top, this.f50666k.right, rect.bottom);
    }

    /* renamed from: a */
    Rect m23403a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (!m23386f()) {
            i3 = (int) m23377j(i);
            i4 = m23380i() + i3;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (!m23388e()) {
            i6 = (int) m23379i(i2);
            i5 = m23378j() + i6;
        } else {
            i5 = 0;
        }
        this.f50675t.set(i3, i6, i4, i5);
        return this.f50675t;
    }

    /* renamed from: c */
    void m23391c(int i) {
        this.f50668m = i;
    }

    /* renamed from: d */
    void m23389d(int i) {
        this.f50667l = i;
    }

    /* renamed from: d */
    void m23390d() {
        this.f50668m = -1;
        this.f50667l = -1;
    }

    /* renamed from: e */
    boolean m23388e() {
        return this.f50667l != -1;
    }

    /* renamed from: f */
    boolean m23386f() {
        return this.f50668m != -1;
    }

    /* renamed from: g */
    boolean m23384g() {
        return this.f50671p;
    }

    /* renamed from: c */
    int m23392c(float f) {
        return (int) ((f * this.f50674s.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
