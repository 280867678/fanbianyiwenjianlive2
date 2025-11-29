package org.opengl.surface;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;

/* loaded from: classes.dex */
public class GLSurface extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    AbstractC21436a f66246a;

    /* renamed from: b */
    GLRender f66247b;

    /* renamed from: c */
    float f66248c;

    /* renamed from: e */
    int f66250e;

    /* renamed from: f */
    int f66251f;

    /* renamed from: g */
    int f66252g;

    /* renamed from: h */
    int f66253h;

    /* renamed from: i */
    int f66254i;

    /* renamed from: j */
    boolean f66255j;

    /* renamed from: d */
    public String f66249d = getClass().getSimpleName();

    /* renamed from: k */
    boolean f66256k = false;

    /* renamed from: org.opengl.surface.GLSurface$a */
    /* loaded from: classes.dex */
    public interface AbstractC21436a {
        void createSuccess();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public GLSurface(Context context) {
        super(context);
        m1526a();
    }

    public GLSurface(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m1526a();
    }

    public GLSurface(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m1526a();
    }

    /* renamed from: a */
    public void m1526a() {
        getHolder().addCallback(this);
        this.f66248c = getContext().getResources().getDisplayMetrics().density;
        this.f66247b = new GLRender();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.f66252g = displayMetrics.widthPixels;
        this.f66253h = displayMetrics.heightPixels;
        this.f66254i = m1523a(getContext());
    }

    /* renamed from: a */
    public static int m1522a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static float m1521a(Context context, int i) {
        return i / context.getResources().getDisplayMetrics().density;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Log.e(this.f66249d, "surfaceCreated");
        this.f66247b.nativeSetSurface(surfaceHolder.getSurface());
    }

    /* renamed from: a */
    public static int m1523a(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Log.e(this.f66249d, "surfaceChanged width:" + i2 + " height:" + i3);
        Log.e("sss", "scale from x" + this.f66252g + ":yy" + this.f66253h);
        if (i3 > this.f66253h || i2 > this.f66252g) {
            float f = i2 / this.f66252g;
            float f2 = i3 / this.f66253h;
            setPivotX(0.0f);
            setPivotY(this.f66254i);
            float f3 = 1.0f;
            setScaleX(f == 0.0f ? 1.0f : 1.0f / f);
            if (f2 != 0.0f) {
                f3 = 1.0f / f2;
            }
            setScaleY(f3);
            this.f66256k = true;
        }
        m1524a(i2, i3, this.f66248c);
        AbstractC21436a aVar = this.f66246a;
        if (aVar != null && !this.f66255j) {
            aVar.createSuccess();
            this.f66255j = true;
        }
    }

    /* renamed from: a */
    public void m1524a(int i, int i2, float f) {
        this.f66250e = i;
        this.f66251f = i2;
        this.f66247b.createCanvas(i, i2, f);
    }

    /* renamed from: b */
    public void m1517b() {
        this.f66247b.nativeOnPause();
    }

    /* renamed from: c */
    public void m1514c() {
        this.f66247b.nativeOnStop();
    }

    public void setInitCallBack(AbstractC21436a aVar) {
        this.f66246a = aVar;
    }

    /* renamed from: d */
    public void m1513d() {
        m1517b();
        m1514c();
    }

    /* renamed from: a */
    public void m1520a(String str) {
        this.f66247b.nativeInput(str);
    }

    /* renamed from: e */
    public Object m1512e() {
        return Boolean.valueOf(this.f66247b.draw());
    }

    /* renamed from: b */
    public Object m1515b(String str) {
        return this.f66247b.nativeGetResult(str);
    }

    /* renamed from: a */
    public byte[] m1518a(float[] fArr) {
        return this.f66247b.getImageData(fArr);
    }

    /* renamed from: a */
    public String m1519a(String str, Object obj, String str2) {
        return this.f66247b.nativeSetup(str, obj, str2);
    }

    /* renamed from: a */
    public void m1525a(int i) {
        this.f66250e = i;
        this.f66247b.nativeSetSize(i, this.f66251f);
    }

    /* renamed from: b */
    public void m1516b(int i) {
        this.f66251f = i;
        this.f66247b.nativeSetSize(this.f66250e, i);
    }
}
