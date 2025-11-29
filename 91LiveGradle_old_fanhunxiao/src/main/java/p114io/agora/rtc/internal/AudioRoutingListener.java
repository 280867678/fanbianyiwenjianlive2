package p114io.agora.rtc.internal;

/* renamed from: io.agora.rtc.internal.AudioRoutingListener */
interface AudioRoutingListener {
    void onAudioRoutingChanged(int i);

    void onAudioRoutingDestroyed();

    void onAudioRoutingError(int i);
}
