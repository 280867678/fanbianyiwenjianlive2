package p114io.agora.rtc.audio;

/* access modifiers changed from: package-private */
/* renamed from: io.agora.rtc.audio.IHardwareEarback */
public interface IHardwareEarback {
    void destroy();

    int enableEarbackFeature(boolean z);

    void initialize();

    boolean isHardwareEarbackSupported();

    int setHardwareEarbackVolume(int i);
}
