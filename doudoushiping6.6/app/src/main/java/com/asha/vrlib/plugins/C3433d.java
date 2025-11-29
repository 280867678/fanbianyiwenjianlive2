package com.asha.vrlib.plugins;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.asha.vrlib.common.C3323b;

/* renamed from: com.asha.vrlib.plugins.d */
/* loaded from: classes2.dex */
public class C3433d {

    /* renamed from: a */
    private int f10248a;

    /* renamed from: b */
    private int f10249b;

    /* renamed from: c */
    private int f10250c;

    /* renamed from: d */
    private Rect f10251d = new Rect();

    /* renamed from: e */
    private int[] f10252e = new int[1];

    /* renamed from: b */
    private void m60458b(int i, int i2) {
        if (this.f10251d.width() != i || this.f10251d.height() != i2) {
            m60457c(i, i2);
            this.f10251d.set(0, 0, i, i2);
        }
    }

    /* renamed from: c */
    private void m60457c(int i, int i2) {
        int i3 = this.f10248a;
        if (i3 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i3}, 0);
        }
        int i4 = this.f10250c;
        if (i4 != 0) {
            GLES20.glDeleteRenderbuffers(1, new int[]{i4}, 0);
        }
        int i5 = this.f10249b;
        if (i5 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i5}, 0);
        }
        GLES20.glGetIntegerv(36006, this.f10252e, 0);
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        this.f10249b = iArr[0];
        C3323b.m60876a("Multi Fish Eye frame buffer");
        int[] iArr2 = {0};
        GLES20.glGenRenderbuffers(1, iArr2, 0);
        GLES20.glBindRenderbuffer(36161, iArr2[0]);
        GLES20.glRenderbufferStorage(36161, 33189, i, i2);
        this.f10250c = iArr2[0];
        C3323b.m60876a("Multi Fish Eye renderer buffer");
        int[] iArr3 = {0};
        GLES20.glGenTextures(1, iArr3, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iArr3[0]);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
        this.f10248a = iArr3[0];
        C3323b.m60876a("Multi Fish Eye texture");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f10248a, 0);
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, iArr2[0]);
        C3323b.m60876a("Multi Fish Eye attach");
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus != 36053) {
            String valueOf = String.valueOf(Integer.toHexString(glCheckFramebufferStatus));
            String str = "Framebuffer is not complete: ";
            if (valueOf.length() != 0) {
                str = str.concat(valueOf);
            }
            throw new RuntimeException(str);
        }
        GLES20.glBindFramebuffer(36160, this.f10252e[0]);
        C3323b.m60876a("Multi Fish Eye attach");
    }

    /* renamed from: a */
    public void m60460a(int i, int i2) {
        m60458b(i, i2);
        GLES20.glGetIntegerv(36006, this.f10252e, 0);
        GLES20.glBindFramebuffer(36160, this.f10249b);
    }

    /* renamed from: a */
    public int m60461a() {
        return this.f10248a;
    }

    /* renamed from: b */
    public void m60459b() {
        GLES20.glBindFramebuffer(36160, this.f10252e[0]);
    }
}
