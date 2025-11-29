package p114io.agora.rtc.mediaio;

/* renamed from: io.agora.rtc.mediaio.IVideoSource */
public interface IVideoSource {
    int getBufferType();

    int getCaptureType();

    int getContentHint();

    void onDispose();

    boolean onInitialize(IVideoFrameConsumer iVideoFrameConsumer);

    boolean onStart();

    void onStop();
}
