package io.agora.rtc.video;

/* loaded from: classes2.dex */
public class VirtualBackgroundSource {
    public static final int BACKGROUND_COLOR = 1;
    public static final int BACKGROUND_IMG = 2;
    public int backgroundSourceType;
    public int color;
    public String source;

    public VirtualBackgroundSource(int i, int i2, String str) {
        this.source = null;
        this.backgroundSourceType = i;
        this.color = i2;
        this.source = str;
    }

    public VirtualBackgroundSource() {
        this.source = null;
        this.backgroundSourceType = 1;
        this.color = 16777215;
        this.source = "";
    }
}
