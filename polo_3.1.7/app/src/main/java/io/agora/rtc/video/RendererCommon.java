package io.agora.rtc.video;

/* loaded from: classes2.dex */
public class RendererCommon {

    /* loaded from: classes2.dex */
    public interface GlDrawer {
        void drawOes(int i2, float[] fArr, int i3, int i4, int i5, int i6);

        void drawRgb(int i2, float[] fArr, int i3, int i4, int i5, int i6);

        void drawYuv(int[] iArr, float[] fArr, int i2, int i3, int i4, int i5);

        void release();
    }
}
