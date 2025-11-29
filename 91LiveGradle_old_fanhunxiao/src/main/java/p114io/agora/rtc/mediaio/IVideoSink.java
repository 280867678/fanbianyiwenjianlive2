package p114io.agora.rtc.mediaio;

/* renamed from: io.agora.rtc.mediaio.IVideoSink */
public interface IVideoSink extends IVideoFrameConsumer {
    int getBufferType();

    long getEGLContextHandle();

    int getPixelFormat();

    void onDispose();

    boolean onInitialize();

    boolean onStart();

    void onStop();
}
