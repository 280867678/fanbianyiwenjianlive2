package p114io.agora.rtc.internal;

/* renamed from: io.agora.rtc.internal.AudioRoutingListenerImpl */
class AudioRoutingListenerImpl implements AudioRoutingListener {
    private long mAudioRoutingNativeHandle = 0;

    /* access modifiers changed from: package-private */
    public native void nativeAudioRoutingChanged(long j, int i);

    /* access modifiers changed from: package-private */
    public native void nativeAudioRoutingError(long j, int i);

    AudioRoutingListenerImpl(long j) {
        this.mAudioRoutingNativeHandle = j;
    }

    @Override // p114io.agora.rtc.internal.AudioRoutingListener
    public void onAudioRoutingChanged(int i) {
        synchronized (this) {
            nativeAudioRoutingChanged(this.mAudioRoutingNativeHandle, i);
        }
    }

    @Override // p114io.agora.rtc.internal.AudioRoutingListener
    public void onAudioRoutingError(int i) {
        synchronized (this) {
            nativeAudioRoutingError(this.mAudioRoutingNativeHandle, i);
        }
    }

    @Override // p114io.agora.rtc.internal.AudioRoutingListener
    public void onAudioRoutingDestroyed() {
        synchronized (this) {
            this.mAudioRoutingNativeHandle = 0;
        }
    }
}
