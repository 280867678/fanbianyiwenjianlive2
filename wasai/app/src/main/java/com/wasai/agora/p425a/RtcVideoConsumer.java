package com.wasai.agora.p425a;

import android.util.Log;
import io.agora.capture.framework.modules.channels.VideoChannel;
import io.agora.capture.framework.modules.consumers.IVideoConsumer;
import io.agora.capture.video.camera.VideoCaptureFrame;
import io.agora.capture.video.camera.VideoModule;
import io.agora.rtc.mediaio.IVideoFrameConsumer;
import io.agora.rtc.mediaio.IVideoSource;
import io.agora.rtc.mediaio.MediaIO;

/* renamed from: com.wasai.agora.a.b */
/* loaded from: classes2.dex */
public class RtcVideoConsumer implements IVideoConsumer, IVideoSource {

    /* renamed from: a */
    private static final String f19325a = "b";

    /* renamed from: b */
    private volatile IVideoFrameConsumer f19326b;

    /* renamed from: c */
    private volatile boolean f19327c;

    /* renamed from: d */
    private volatile VideoModule f19328d;

    /* renamed from: e */
    private int f19329e;

    @Override // io.agora.rtc.mediaio.IVideoSource
    public int getCaptureType() {
        return 0;
    }

    @Override // io.agora.rtc.mediaio.IVideoSource
    public int getContentHint() {
        return 0;
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public Object getDrawingTarget() {
        return null;
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public String getId() {
        return null;
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public int onMeasuredHeight() {
        return 0;
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public int onMeasuredWidth() {
        return 0;
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public void recycle() {
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public void setMirrorMode(int i) {
    }

    public RtcVideoConsumer() {
        this(0);
    }

    private RtcVideoConsumer(int i) {
        this.f19328d = VideoModule.instance();
        this.f19329e = i;
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public void onConsumeFrame(VideoCaptureFrame videoCaptureFrame, VideoChannel.ChannelContext channelContext) {
        if (this.f19327c) {
            int i = videoCaptureFrame.format.getTexFormat() == 3553 ? 10 : 11;
            if (this.f19326b != null) {
                this.f19326b.consumeTextureFrame(videoCaptureFrame.textureId, i, videoCaptureFrame.format.getWidth(), videoCaptureFrame.format.getHeight(), videoCaptureFrame.rotation, videoCaptureFrame.timestamp, videoCaptureFrame.textureTransform);
            }
        }
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public void connectChannel(int i) {
        this.f19328d.connectConsumer(this, i, 1);
    }

    @Override // io.agora.capture.framework.modules.consumers.IVideoConsumer
    public void disconnectChannel(int i) {
        this.f19328d.disconnectConsumer(this, i);
    }

    @Override // io.agora.rtc.mediaio.IVideoSource
    public boolean onInitialize(IVideoFrameConsumer iVideoFrameConsumer) {
        Log.i(f19325a, "onInitialize");
        this.f19326b = iVideoFrameConsumer;
        return true;
    }

    @Override // io.agora.rtc.mediaio.IVideoSource
    public boolean onStart() {
        Log.i(f19325a, "onStart");
        connectChannel(this.f19329e);
        this.f19327c = true;
        return true;
    }

    @Override // io.agora.rtc.mediaio.IVideoSource
    public void onStop() {
        this.f19327c = false;
        this.f19326b = null;
    }

    @Override // io.agora.rtc.mediaio.IVideoSource
    public void onDispose() {
        Log.i(f19325a, "onDispose");
        this.f19327c = false;
        this.f19326b = null;
        disconnectChannel(this.f19329e);
    }

    @Override // io.agora.rtc.mediaio.IVideoSource
    public int getBufferType() {
        return MediaIO.BufferType.TEXTURE.intValue();
    }
}
