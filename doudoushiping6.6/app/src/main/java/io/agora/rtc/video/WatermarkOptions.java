package io.agora.rtc.video;

/* loaded from: classes.dex */
public class WatermarkOptions {
    public boolean visibleInPreview = true;
    public Rectangle positionInLandscapeMode = new Rectangle();
    public Rectangle positionInPortraitMode = new Rectangle();

    /* loaded from: classes.dex */
    public static class Rectangle {
        public int height;
        public int width;

        /* renamed from: x */
        public int f55713x;

        /* renamed from: y */
        public int f55714y;

        public Rectangle() {
            this.f55713x = 0;
            this.f55714y = 0;
            this.width = 0;
            this.height = 0;
            this.f55713x = 0;
            this.f55714y = 0;
            this.width = 0;
            this.height = 0;
        }

        public Rectangle(int i, int i2, int i3, int i4) {
            this.f55713x = 0;
            this.f55714y = 0;
            this.width = 0;
            this.height = 0;
            this.f55713x = i;
            this.f55714y = i2;
            this.width = i3;
            this.height = i4;
        }
    }
}
