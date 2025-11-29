package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12445k;
import com.tencent.liteav.basic.p363e.EnumC12444j;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.beauty.b.ac */
/* loaded from: classes5.dex */
public class C12495ac extends C12431g {

    /* renamed from: r */
    private ByteBuffer f42947r;

    /* renamed from: u */
    public int f42948u;

    /* renamed from: v */
    public int f42949v;

    /* renamed from: w */
    public int f42950w;

    public C12495ac(String str) {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n}", str);
    }

    public C12495ac(String str, String str2) {
        super(str, str2);
        this.f42948u = -1;
        this.f42950w = -1;
        m29744a(EnumC12444j.NORMAL, false, true);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        if (a) {
            this.f42948u = GLES20.glGetAttribLocation(m30013q(), "inputTextureCoordinate2");
            this.f42949v = GLES20.glGetUniformLocation(m30013q(), "inputImageTexture2");
            GLES20.glEnableVertexAttribArray(this.f42948u);
        }
        return a;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        super.mo29295b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: i */
    public void mo29659i() {
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.f42950w);
        GLES20.glUniform1i(this.f42949v, 3);
        int i = this.f42948u;
        if (i != -1) {
            GLES20.glEnableVertexAttribArray(i);
            this.f42947r.position(0);
            GLES20.glVertexAttribPointer(this.f42948u, 2, 5126, false, 0, (Buffer) this.f42947r);
        }
    }

    /* renamed from: a */
    public void m29744a(EnumC12444j jVar, boolean z, boolean z2) {
        float[] a = C12445k.m29993a(jVar, z, z2);
        ByteBuffer order = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = order.asFloatBuffer();
        asFloatBuffer.put(a);
        asFloatBuffer.flip();
        this.f42947r = order;
    }

    /* renamed from: c */
    public int m29743c(int i, int i2) {
        this.f42950w = i2;
        return mo28357a(i, this.f42612m, this.f42613n);
    }

    /* renamed from: a */
    public int m29745a(int i, int i2, int i3, int i4) {
        this.f42950w = i2;
        return mo28357a(i, i3, i4);
    }

    /* renamed from: d */
    public int m29742d(int i, int i2) {
        this.f42950w = i2;
        return m30027b(i);
    }
}
