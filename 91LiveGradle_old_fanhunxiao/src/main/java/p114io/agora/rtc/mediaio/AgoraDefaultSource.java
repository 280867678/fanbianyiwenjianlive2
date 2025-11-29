package p114io.agora.rtc.mediaio;

/* renamed from: io.agora.rtc.mediaio.AgoraDefaultSource */
public class AgoraDefaultSource implements IVideoSource {
    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public int getBufferType() {
        return 0;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public int getCaptureType() {
        return 0;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public int getContentHint() {
        return 0;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public void onDispose() {
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public boolean onInitialize(IVideoFrameConsumer iVideoFrameConsumer) {
        return true;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public boolean onStart() {
        return true;
    }

    @Override // p114io.agora.rtc.mediaio.IVideoSource
    public void onStop() {
    }
}
