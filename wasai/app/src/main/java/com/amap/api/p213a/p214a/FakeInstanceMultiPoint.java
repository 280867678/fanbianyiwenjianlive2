package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.p213a.p214a.GlShaderManager;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.amap.api.a.a.aa */
/* loaded from: classes.dex */
public class FakeInstanceMultiPoint {

    /* renamed from: a */
    public static int f8355a = 200;

    /* renamed from: b */
    float[] f8356b;

    /* renamed from: g */
    private BitmapDescriptor f8361g;

    /* renamed from: h */
    private FloatBuffer f8362h;

    /* renamed from: i */
    private ShortBuffer f8363i;

    /* renamed from: k */
    private GlShaderManager.C2012a f8365k;

    /* renamed from: l */
    private GlShaderManager f8366l;

    /* renamed from: e */
    private boolean f8359e = false;

    /* renamed from: f */
    private boolean f8360f = false;

    /* renamed from: j */
    private int f8364j = 0;

    /* renamed from: c */
    int f8357c = 0;

    /* renamed from: d */
    int f8358d = 0;

    public FakeInstanceMultiPoint(float[] fArr, MultiPointOverlayDelegate adVar) {
        this.f8356b = null;
        this.f8356b = fArr;
    }

    /* renamed from: a */
    private void m16319a(float[] fArr) {
        if (fArr != null) {
            if (this.f8362h == null) {
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * f8355a * 4);
                allocateDirect.order(ByteOrder.nativeOrder());
                this.f8362h = allocateDirect.asFloatBuffer();
            }
            this.f8362h.clear();
            for (int i = 0; i < f8355a; i++) {
                int i2 = 0;
                for (float f : fArr) {
                    if (i2 % 6 == 3) {
                        this.f8362h.put(i);
                    } else {
                        this.f8362h.put(f);
                    }
                    i2++;
                }
            }
            this.f8362h.position(0);
            if (this.f8363i == null) {
                ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(f8355a * 6 * 2);
                allocateDirect2.order(ByteOrder.nativeOrder());
                this.f8363i = allocateDirect2.asShortBuffer();
                short[] sArr = new short[f8355a * 6];
                for (int i3 = 0; i3 < f8355a; i3++) {
                    int i4 = i3 * 6;
                    int i5 = i3 * 4;
                    short s = (short) (i5 + 0);
                    sArr[i4 + 0] = s;
                    sArr[i4 + 1] = (short) (i5 + 1);
                    short s2 = (short) (i5 + 2);
                    sArr[i4 + 2] = s2;
                    sArr[i4 + 3] = s;
                    sArr[i4 + 4] = s2;
                    sArr[i4 + 5] = (short) (i5 + 3);
                }
                this.f8363i.put(sArr);
                this.f8363i.flip();
            }
            this.f8359e = true;
        }
    }

    /* renamed from: a */
    public void m16324a() {
        float[] fArr = this.f8356b;
        if (fArr != null && !this.f8359e) {
            m16319a(fArr);
        }
    }

    /* renamed from: a */
    public void m16321a(BitmapDescriptor bitmapDescriptor) {
        this.f8361g = bitmapDescriptor;
    }

    /* renamed from: a */
    private void m16323a(Bitmap bitmap) {
        if (bitmap != null) {
            if (this.f8364j == 0) {
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                this.f8364j = iArr[0];
            }
            if (this.f8364j != 0) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, this.f8364j);
                GLES20.glTexParameterf(3553, 10241, 9728.0f);
                GLES20.glTexParameterf(3553, 10240, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                if (this.f8364j != 0) {
                    this.f8360f = true;
                }
            }
        }
    }

    /* renamed from: b */
    public boolean m16317b() {
        return this.f8359e;
    }

    /* renamed from: a */
    public void m16318a(float[] fArr, float[] fArr2, float[] fArr3, float f, float f2, float f3, float f4, int i) {
        BitmapDescriptor bitmapDescriptor;
        if (!this.f8360f && (bitmapDescriptor = this.f8361g) != null) {
            m16323a(bitmapDescriptor.getBitmap());
        }
        if (this.f8364j != 0) {
            GlShaderManager.C2012a aVar = this.f8365k;
            if (aVar == null || aVar.m15678c()) {
                m16313f();
            }
            m16314e();
            GLES20.glUseProgram(this.f8365k.f9210d);
            GLES20.glUniform4f(this.f8365k.f9226j, f, f2, f3, f4);
            GLES20.glUniform3fv(this.f8365k.f9225i, i, fArr3, 0);
            GLES20.glDisable(2929);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            GLES20.glBlendColor(1.0f, 1.0f, 1.0f, 1.0f);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f8364j);
            GLES20.glEnableVertexAttribArray(this.f8365k.f9222c);
            GLES20.glBindBuffer(34962, this.f8357c);
            GLES20.glVertexAttribPointer(this.f8365k.f9222c, 4, 5126, false, 24, 0);
            GLES20.glEnableVertexAttribArray(this.f8365k.f9224h);
            GLES20.glVertexAttribPointer(this.f8365k.f9224h, 2, 5126, false, 24, 16);
            GLES20.glUniformMatrix4fv(this.f8365k.f9223g, 1, false, fArr, 0);
            GLES20.glUniformMatrix4fv(this.f8365k.f9227k, 1, false, fArr2, 0);
            GLES20.glBindBuffer(34963, this.f8358d);
            GLES20.glDrawElements(4, i * 6, 5123, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glDisableVertexAttribArray(this.f8365k.f9222c);
            GLES20.glDisableVertexAttribArray(this.f8365k.f9224h);
            GLES20.glUseProgram(0);
        }
    }

    /* renamed from: e */
    private void m16314e() {
        if (this.f8357c == 0) {
            int[] iArr = new int[2];
            GLES20.glGenBuffers(2, iArr, 0);
            this.f8357c = iArr[0];
            this.f8358d = iArr[1];
            GLES20.glBindBuffer(34962, this.f8357c);
            GLES20.glBufferData(34962, this.f8362h.limit() * 4, this.f8362h, 35044);
            GLES20.glBindBuffer(34963, this.f8358d);
            GLES20.glBufferData(34963, f8355a * 6 * 2, this.f8363i, 35044);
            m16320a("bindVbo");
            this.f8362h.clear();
            this.f8362h = null;
        }
    }

    /* renamed from: c */
    public void m16316c() {
        FloatBuffer floatBuffer = this.f8362h;
        if (floatBuffer != null) {
            floatBuffer.clear();
        }
        ShortBuffer shortBuffer = this.f8363i;
        if (shortBuffer != null) {
            shortBuffer.clear();
        }
        if (this.f8361g != null) {
            this.f8361g = null;
        }
        GLES20.glDeleteBuffers(2, new int[]{this.f8357c, this.f8358d}, 0);
        int i = this.f8364j;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
        }
        this.f8357c = 0;
        this.f8358d = 0;
        this.f8356b = null;
        this.f8359e = false;
        this.f8360f = false;
        this.f8357c = 0;
        this.f8358d = 0;
        this.f8366l = null;
    }

    /* renamed from: a */
    public void m16322a(GlShaderManager czVar) {
        this.f8366l = czVar;
    }

    /* renamed from: f */
    private void m16313f() {
        try {
            if (this.f8366l != null) {
                this.f8365k = (GlShaderManager.C2012a) this.f8366l.m15674a(4);
            }
        } catch (Throwable unused) {
            f8355a = 1;
            GlShaderManager czVar = this.f8366l;
            if (czVar != null) {
                this.f8365k = (GlShaderManager.C2012a) czVar.m15674a(4);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m16320a(String str) {
        synchronized (FakeInstanceMultiPoint.class) {
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                Log.e("amap", str + ": glError " + glGetError);
                throw new RuntimeException(str + ": glError " + glGetError);
            }
        }
    }

    /* renamed from: d */
    public boolean m16315d() {
        return this.f8366l != null;
    }
}
