package io.agora.rtc.video;

import android.view.View;

/* loaded from: classes2.dex */
public class VideoCanvas {
    @Deprecated
    public static final int RENDER_MODE_ADAPTIVE = 3;
    public static final int RENDER_MODE_FILL = 4;
    public static final int RENDER_MODE_FIT = 2;
    public static final int RENDER_MODE_HIDDEN = 1;
    public String channelId;
    public int mirrorMode;
    public int renderMode;
    public int uid;
    public View view;

    public VideoCanvas(View view) {
        this.view = view;
        this.renderMode = 1;
        this.mirrorMode = 0;
        this.uid = 0;
    }

    public VideoCanvas(View view, int i2, int i3) {
        this.view = view;
        this.renderMode = i2;
        this.uid = i3;
        this.mirrorMode = 0;
    }

    public VideoCanvas(View view, int i2, String str, int i3) {
        this.view = view;
        this.renderMode = i2;
        this.channelId = str;
        this.uid = i3;
        this.mirrorMode = 0;
    }

    public VideoCanvas(View view, int i2, int i3, int i4) {
        this.view = view;
        this.renderMode = i2;
        this.uid = i3;
        this.mirrorMode = i4;
    }

    public VideoCanvas(View view, int i2, String str, int i3, int i4) {
        this.view = view;
        this.renderMode = i2;
        this.mirrorMode = i4;
        this.channelId = str;
        this.uid = i3;
    }
}
