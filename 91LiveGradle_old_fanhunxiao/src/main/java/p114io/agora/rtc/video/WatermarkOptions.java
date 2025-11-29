package p114io.agora.rtc.video;

/* renamed from: io.agora.rtc.video.WatermarkOptions */
public class WatermarkOptions {
    public Rectangle positionInLandscapeMode = new Rectangle();
    public Rectangle positionInPortraitMode = new Rectangle();
    public boolean visibleInPreview = true;

    /* renamed from: io.agora.rtc.video.WatermarkOptions$Rectangle */
    public static class Rectangle {
        public int height;
        public int width;

        /* renamed from: x */
        public int f3012x;

        /* renamed from: y */
        public int f3013y;

        public Rectangle() {
            this.f3012x = 0;
            this.f3013y = 0;
            this.width = 0;
            this.height = 0;
            this.f3012x = 0;
            this.f3013y = 0;
            this.width = 0;
            this.height = 0;
        }

        public Rectangle(int i, int i2, int i3, int i4) {
            this.f3012x = 0;
            this.f3013y = 0;
            this.width = 0;
            this.height = 0;
            this.f3012x = i;
            this.f3013y = i2;
            this.width = i3;
            this.height = i4;
        }
    }
}
