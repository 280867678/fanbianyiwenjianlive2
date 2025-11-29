package com.amap.api.p213a.p214a;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.amap.api.p213a.p214a.GlShaderManager;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.lj */
/* loaded from: classes.dex */
public class GlModelCore {

    /* renamed from: a */
    List<Float> f10792a;

    /* renamed from: b */
    List<Float> f10793b;

    /* renamed from: c */
    private FloatBuffer f10794c;

    /* renamed from: d */
    private FloatBuffer f10795d;

    /* renamed from: e */
    private int f10796e = 0;

    /* renamed from: f */
    private float f10797f;

    /* renamed from: g */
    private float f10798g;

    /* renamed from: h */
    private float f10799h;

    public GlModelCore(List<Float> list, List<Float> list2) {
        this.f10792a = new ArrayList();
        this.f10793b = new ArrayList();
        this.f10798g = 0.0f;
        this.f10799h = 0.0f;
        this.f10792a = list;
        this.f10793b = list2;
        if (this.f10794c == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(list.size() * 4);
            allocateDirect.order(ByteOrder.nativeOrder());
            this.f10794c = allocateDirect.asFloatBuffer();
        }
        this.f10794c.clear();
        float f = 0.0f;
        float f2 = 1000000.0f;
        float f3 = 0.0f;
        float f4 = 1000000.0f;
        int i = 1;
        float f5 = 0.0f;
        for (int i2 = 1; i2 < list.size() + 1; i2++) {
            Float f6 = list.get(i2 - 1);
            this.f10794c.put(f6.floatValue());
            if (i == 1) {
                f = Math.max(f6.floatValue(), f);
                f2 = Math.min(f6.floatValue(), f2);
            }
            if (i == 2) {
                f3 = Math.max(f6.floatValue(), f3);
                f4 = Math.min(f6.floatValue(), f4);
            }
            if (i == 3) {
                f5 = Math.max(f5, f6.floatValue());
                i = 0;
            }
            i++;
        }
        float abs = Math.abs(f - f2);
        float abs2 = Math.abs(f3 - f4);
        int i3 = (abs > abs2 ? 1 : (abs == abs2 ? 0 : -1));
        this.f10798g = i3 > 0 ? abs : abs2;
        this.f10799h = i3 > 0 ? abs2 : abs;
        this.f10794c.position(0);
        if (this.f10795d == null) {
            ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(list2.size() * 4);
            allocateDirect2.order(ByteOrder.nativeOrder());
            this.f10795d = allocateDirect2.asFloatBuffer();
        }
        this.f10795d.clear();
        for (Float f7 : list2) {
            this.f10795d.put(f7.floatValue());
        }
        this.f10795d.position(0);
    }

    /* renamed from: a */
    public float m13995a() {
        return this.f10798g;
    }

    /* renamed from: b */
    public float m13991b() {
        return this.f10799h;
    }

    /* renamed from: a */
    public void m13993a(int i) {
        this.f10796e = i;
    }

    /* renamed from: a */
    public void m13994a(float f) {
        this.f10797f = -f;
    }

    /* renamed from: a */
    public void m13992a(GlShaderManager.C2013b bVar, float[] fArr) {
        Matrix.rotateM(fArr, 0, this.f10797f, 0.0f, 0.0f, 1.0f);
        GLES20.glUseProgram(bVar.f9210d);
        GLES20.glClear(256);
        GLES20.glEnable(2929);
        GLES20.glDepthMask(true);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glBlendColor(1.0f, 1.0f, 1.0f, 1.0f);
        GLES20.glBindTexture(3553, this.f10796e);
        GLES20.glEnableVertexAttribArray(bVar.f9232h);
        GLES20.glVertexAttribPointer(bVar.f9232h, 2, 5126, false, 8, (Buffer) this.f10795d);
        GLES20.glEnableVertexAttribArray(bVar.f9230c);
        GLES20.glVertexAttribPointer(bVar.f9230c, 3, 5126, false, 12, (Buffer) this.f10794c);
        GLES20.glUniformMatrix4fv(bVar.f9231g, 1, false, fArr, 0);
        GLES20.glDrawArrays(4, 0, this.f10792a.size() / 3);
        GLES20.glBindTexture(3553, 0);
        GLES20.glDisable(2929);
        GLES20.glDisableVertexAttribArray(bVar.f9230c);
        GLES20.glDisableVertexAttribArray(bVar.f9232h);
        GLES20.glUseProgram(0);
    }

    /* renamed from: c */
    public void m13990c() {
        this.f10792a.clear();
        this.f10795d.clear();
    }
}
