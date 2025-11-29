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
        public int f26328x;

        /* renamed from: y */
        public int f26329y;

        public Rectangle() {
            this.f26328x = 0;
            this.f26329y = 0;
            this.width = 0;
            this.height = 0;
            this.f26328x = 0;
            this.f26329y = 0;
            this.width = 0;
            this.height = 0;
        }

        public Rectangle(int i, int i2, int i3, int i4) {
            this.f26328x = 0;
            this.f26329y = 0;
            this.width = 0;
            this.height = 0;
            this.f26328x = i;
            this.f26329y = i2;
            this.width = i3;
            this.height = i4;
        }
    }
}
