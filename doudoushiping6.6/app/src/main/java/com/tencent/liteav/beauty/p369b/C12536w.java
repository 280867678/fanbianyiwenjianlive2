package com.tencent.liteav.beauty.p369b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLUtils;
import android.util.TypedValue;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12445k;
import com.tencent.liteav.basic.p363e.EnumC12444j;
import com.tencent.liteav.beauty.p369b.C12527q;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Queue;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.tencent.liteav.beauty.b.w */
/* loaded from: classes5.dex */
public class C12536w implements Camera.PreviewCallback, GLSurfaceView.Renderer {

    /* renamed from: a */
    static final float[] f43144a = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: b */
    public final Object f43145b;

    /* renamed from: c */
    private C12431g f43146c;

    /* renamed from: d */
    private SurfaceTexture f43147d;

    /* renamed from: e */
    private final FloatBuffer f43148e;

    /* renamed from: f */
    private final FloatBuffer f43149f;

    /* renamed from: g */
    private IntBuffer f43150g;

    /* renamed from: h */
    private int f43151h;

    /* renamed from: i */
    private int f43152i;

    /* renamed from: j */
    private int f43153j;

    /* renamed from: k */
    private int f43154k;

    /* renamed from: l */
    private final Queue<Runnable> f43155l;

    /* renamed from: m */
    private final Queue<Runnable> f43156m;

    /* renamed from: n */
    private EnumC12444j f43157n;

    /* renamed from: o */
    private boolean f43158o;

    /* renamed from: p */
    private boolean f43159p;

    /* renamed from: q */
    private C12527q.EnumC12528a f43160q;

    /* renamed from: r */
    private float f43161r;

    /* renamed from: s */
    private float f43162s;

    /* renamed from: t */
    private float f43163t;

    /* renamed from: u */
    private Context f43164u;

    /* renamed from: v */
    private int f43165v;

    /* renamed from: w */
    private String f43166w;

    /* renamed from: x */
    private FileOutputStream f43167x;

    /* renamed from: y */
    private int f43168y;

    /* renamed from: z */
    private int f43169z;

    /* renamed from: a */
    private float m29653a(float f, float f2) {
        return f == 0.0f ? f2 : 1.0f - f2;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        GLES20.glClearColor(this.f43161r, this.f43162s, this.f43163t, 1.0f);
        GLES20.glDisable(2929);
        this.f43146c.mo29655c();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.f43151h = i;
        this.f43152i = i2;
        GLES20.glViewport(0, 0, i, i2);
        GLES20.glUseProgram(this.f43146c.m30013q());
        this.f43146c.mo28335a(i, i2);
        m29654a();
        synchronized (this.f43145b) {
            this.f43145b.notifyAll();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        GLES20.glClear(16640);
        m29651a(this.f43155l);
        if (this.f43169z == -1) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            this.f43169z = iArr[0];
            GLES20.glBindTexture(3553, this.f43169z);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            TypedValue typedValue = new TypedValue();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inTargetDensity = typedValue.density;
            Bitmap decodeResource = BitmapFactory.decodeResource(this.f43164u.getResources(), this.f43165v, options);
            GLES20.glBindTexture(3553, this.f43169z);
            GLUtils.texImage2D(3553, 0, decodeResource, 0);
        }
        this.f43146c.mo28326a(this.f43169z, this.f43148e, this.f43149f);
        IntBuffer allocate = IntBuffer.allocate(250000);
        GLES20.glReadPixels(0, 0, 500, 500, 6408, 5121, allocate);
        int i = this.f43168y;
        this.f43168y = i + 1;
        if (i == 50) {
            try {
                if (this.f43167x == null) {
                    this.f43167x = new FileOutputStream(new File("/mnt/sdcard/", "rgbBuffer"));
                }
                String byteOrder = allocate.order().toString();
                int[] array = allocate.array();
                byte[] bArr = new byte[1000000];
                if (byteOrder.compareTo("LITTLE_ENDIAN") != 0) {
                    for (int i2 = 0; i2 < 250000; i2++) {
                        int i3 = i2 * 4;
                        bArr[i3 + 3] = (byte) ((array[i2] >> 24) & 255);
                        bArr[i3 + 2] = (byte) ((array[i2] >> 16) & 255);
                        bArr[i3 + 1] = (byte) ((array[i2] >> 8) & 255);
                        bArr[i3] = (byte) (array[i2] & 255);
                    }
                } else {
                    for (int i4 = 0; i4 < 250000; i4++) {
                        int i5 = i4 * 4;
                        bArr[i5] = (byte) ((array[i4] >> 24) & 255);
                        bArr[i5 + 1] = (byte) ((array[i4] >> 16) & 255);
                        bArr[i5 + 2] = (byte) ((array[i4] >> 8) & 255);
                        bArr[i5 + 3] = (byte) (array[i4] & 255);
                    }
                }
                this.f43167x.write(bArr, 0, bArr.length);
                this.f43167x.flush();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            TXCLog.m29916e("check1", "" + this.f43168y);
        }
        m29651a(this.f43156m);
        SurfaceTexture surfaceTexture = this.f43147d;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    /* renamed from: a */
    private void m29651a(Queue<Runnable> queue) {
        if (queue == null) {
            TXCLog.m29916e(this.f43166w, "runAll queue is null!");
            return;
        }
        synchronized (queue) {
            while (!queue.isEmpty()) {
                queue.poll().run();
            }
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Camera.Size previewSize = camera.getParameters().getPreviewSize();
        if (this.f43150g == null && previewSize != null) {
            this.f43150g = IntBuffer.allocate(previewSize.width * previewSize.height);
        }
        if (this.f43155l.isEmpty()) {
            m29652a(new Runnable() { // from class: com.tencent.liteav.beauty.b.w.1
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    /* renamed from: a */
    private void m29654a() {
        float f = this.f43151h;
        float f2 = this.f43152i;
        if (this.f43157n == EnumC12444j.ROTATION_270 || this.f43157n == EnumC12444j.ROTATION_90) {
            f = this.f43152i;
            f2 = this.f43151h;
        }
        float max = Math.max(f / this.f43153j, f2 / this.f43154k);
        float round = Math.round(this.f43153j * max) / f;
        float round2 = Math.round(this.f43154k * max) / f2;
        float[] fArr = f43144a;
        float[] a = C12445k.m29993a(this.f43157n, this.f43158o, this.f43159p);
        if (this.f43160q == C12527q.EnumC12528a.CENTER_CROP) {
            float f3 = (1.0f - (1.0f / round)) / 2.0f;
            float f4 = (1.0f - (1.0f / round2)) / 2.0f;
            a = new float[]{m29653a(a[0], f3), m29653a(a[1], f4), m29653a(a[2], f3), m29653a(a[3], f4), m29653a(a[4], f3), m29653a(a[5], f4), m29653a(a[6], f3), m29653a(a[7], f4)};
        } else {
            float[] fArr2 = f43144a;
            fArr = new float[]{fArr2[0] / round2, fArr2[1] / round, fArr2[2] / round2, fArr2[3] / round, fArr2[4] / round2, fArr2[5] / round, fArr2[6] / round2, fArr2[7] / round};
        }
        a[0] = 0.0f;
        a[1] = 1.0f;
        a[2] = 1.0f;
        a[3] = 1.0f;
        a[4] = 0.0f;
        a[5] = 0.0f;
        a[6] = 1.0f;
        a[7] = 0.0f;
        this.f43148e.clear();
        this.f43148e.put(fArr).position(0);
        this.f43149f.clear();
        this.f43149f.put(a).position(0);
    }

    /* renamed from: a */
    protected void m29652a(Runnable runnable) {
        synchronized (this.f43155l) {
            this.f43155l.add(runnable);
        }
    }
}
