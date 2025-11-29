package io.agora.capture.framework.modules.producers;

import io.agora.capture.video.camera.VideoCaptureFrame;

/* loaded from: classes2.dex */
public interface IVideoProducer {
    void connectChannel(int i);

    void disconnect();

    void pushVideoFrame(VideoCaptureFrame videoCaptureFrame);
}
