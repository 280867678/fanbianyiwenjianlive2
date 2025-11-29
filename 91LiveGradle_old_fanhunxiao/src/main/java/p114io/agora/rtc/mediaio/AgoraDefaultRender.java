package p114io.agora.rtc.mediaio;

import java.nio.ByteBuffer;

/* renamed from: io.agora.rtc.mediaio.AgoraDefaultRender */
public class AgoraDefaultRender implements IVideoSink {
    @Override // p114io.agora.rtc.mediaio.IVideoFrameConsumer
    public void consumeByteArrayFrame(byte[] bArr, int i, int i2, int i3, int i4, long j) {
    }

    @Override // p114io.agora.rtc.mediaio.IVideoFrameConsumer
    public void consumeByteBufferFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
    }

    @Override // p114io.agora.rtc.mediaio.IVideoFrameConsumer
    public void consumeTextureFrame(int i, int i2, int i3, int i4, int i5, long j, float[] fArr) {
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSink
    public int getBufferType() {
        return 0;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSink
    public long getEGLContextHandle() {
        return 0;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSink
    public int getPixelFormat() {
        return 0;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSink
    public void onDispose() {
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSink
    public boolean onInitialize() {
        return true;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSink
    public boolean onStart() {
        return true;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSink
    public void onStop() {
    }
}
