package io.agora.capture.framework.modules.consumers;

import io.agora.capture.framework.modules.channels.VideoChannel;
import io.agora.capture.video.camera.VideoCaptureFrame;

/* loaded from: classes2.dex */
public interface IVideoConsumer {
    public static final int TYPE_OFF_SCREEN = 1;
    public static final int TYPE_ON_SCREEN = 0;

    void connectChannel(int i);

    void disconnectChannel(int i);

    Object getDrawingTarget();

    String getId();

    void onConsumeFrame(VideoCaptureFrame videoCaptureFrame, VideoChannel.ChannelContext channelContext);

    int onMeasuredHeight();

    int onMeasuredWidth();

    void recycle();

    void setMirrorMode(int i);
}
