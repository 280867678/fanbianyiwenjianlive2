package io.agora.rtc.video;

/* loaded from: classes2.dex */
public class WatermarkOptions {
    public boolean visibleInPreview = true;
    public Rectangle positionInLandscapeMode = new Rectangle();
    public Rectangle positionInPortraitMode = new Rectangle();

    /* loaded from: classes2.dex */
    public static class Rectangle {
        public int height;
        public int width;

        /* renamed from: x */
        public int f21132x;

        /* renamed from: y */
        public int f21133y;

        public Rectangle() {
            this.f21132x = 0;
            this.f21133y = 0;
            this.width = 0;
            this.height = 0;
            this.f21132x = 0;
            this.f21133y = 0;
            this.width = 0;
            this.height = 0;
        }

        public Rectangle(int i, int i2, int i3, int i4) {
            this.f21132x = 0;
            this.f21133y = 0;
            this.width = 0;
            this.height = 0;
            this.f21132x = i;
            this.f21133y = i2;
            this.width = i3;
            this.height = i4;
        }
    }
}
