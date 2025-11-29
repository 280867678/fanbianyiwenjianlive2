package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12445k;
import com.tencent.liteav.basic.p363e.EnumC12444j;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.beauty.b.ab */
/* loaded from: classes5.dex */
public class C12494ab extends C12431g {

    /* renamed from: r */
    public int f42939r;

    /* renamed from: s */
    public int f42940s;

    /* renamed from: t */
    public int f42941t;

    /* renamed from: u */
    public int f42942u;

    /* renamed from: v */
    public int f42943v;

    /* renamed from: w */
    public int f42944w;

    /* renamed from: x */
    private ByteBuffer f42945x;

    /* renamed from: y */
    private ByteBuffer f42946y;

    public C12494ab(String str) {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\nattribute vec4 inputTextureCoordinate3;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\nvarying vec2 textureCoordinate3;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n    textureCoordinate3 = inputTextureCoordinate3.xy;\n}", str);
        m29747a(EnumC12444j.NORMAL, false, true);
    }

    public C12494ab(String str, String str2) {
        super(str, str2);
        this.f42941t = -1;
        this.f42944w = -1;
        m29747a(EnumC12444j.NORMAL, false, true);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        GLES20.glUseProgram(m30013q());
        this.f42939r = GLES20.glGetAttribLocation(m30013q(), "inputTextureCoordinate2");
        this.f42942u = GLES20.glGetAttribLocation(m30013q(), "inputTextureCoordinate3");
        this.f42940s = GLES20.glGetUniformLocation(m30013q(), "inputImageTexture2");
        this.f42943v = GLES20.glGetUniformLocation(m30013q(), "inputImageTexture3");
        GLES20.glEnableVertexAttribArray(this.f42939r);
        GLES20.glEnableVertexAttribArray(this.f42942u);
        return a;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo28357a(int i, int i2, int i3) {
        return m29748a(i, i2, i3, this.f42612m, this.f42613n);
    }

    /* renamed from: a */
    public int m29748a(int i, int i2, int i3, int i4, int i5) {
        this.f42941t = i2;
        this.f42944w = i3;
        return super.mo28357a(i, i4, i5);
    }

    /* renamed from: b */
    public int m29746b(int i, int i2, int i3) {
        this.f42941t = i2;
        this.f42944w = i3;
        return m30027b(i);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        super.mo28335a(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: i */
    public void mo29659i() {
        GLES20.glEnableVertexAttribArray(this.f42939r);
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.f42941t);
        GLES20.glUniform1i(this.f42940s, 3);
        this.f42945x.position(0);
        GLES20.glVertexAttribPointer(this.f42939r, 2, 5126, false, 0, (Buffer) this.f42945x);
        GLES20.glEnableVertexAttribArray(this.f42942u);
        GLES20.glActiveTexture(33988);
        GLES20.glBindTexture(3553, this.f42944w);
        GLES20.glUniform1i(this.f42943v, 4);
        this.f42946y.position(0);
        GLES20.glVertexAttribPointer(this.f42942u, 2, 5126, false, 0, (Buffer) this.f42946y);
    }

    /* renamed from: a */
    public void m29747a(EnumC12444j jVar, boolean z, boolean z2) {
        float[] a = C12445k.m29993a(jVar, z, z2);
        ByteBuffer order = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = order.asFloatBuffer();
        asFloatBuffer.put(a);
        asFloatBuffer.flip();
        this.f42945x = order;
        ByteBuffer order2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = order2.asFloatBuffer();
        asFloatBuffer2.put(a);
        asFloatBuffer2.flip();
        this.f42946y = order2;
    }
}
