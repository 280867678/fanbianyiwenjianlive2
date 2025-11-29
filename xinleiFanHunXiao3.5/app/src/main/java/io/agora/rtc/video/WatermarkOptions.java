package io.agora.rtc.video;

/* loaded from: classes11.dex */
public class WatermarkOptions {
    public boolean visibleInPreview = true;
    public Rectangle positionInLandscapeMode = new Rectangle();
    public Rectangle positionInPortraitMode = new Rectangle();

    /* loaded from: classes11.dex */
    public static class Rectangle {
        public int height;
        public int width;

        /* renamed from: x */
        public int f4264x;

        /* renamed from: y */
        public int f4265y;

        public Rectangle() {
            this.f4264x = 0;
            this.f4265y = 0;
            this.width = 0;
            this.height = 0;
            this.f4264x = 0;
            this.f4265y = 0;
            this.width = 0;
            this.height = 0;
        }

        public Rectangle(int i, int i2, int i3, int i4) {
            this.f4264x = 0;
            this.f4265y = 0;
            this.width = 0;
            this.height = 0;
            this.f4264x = i;
            this.f4265y = i2;
            this.width = i3;
            this.height = i4;
        }
    }
}
