package com.brentvatne.receiver;

public interface BecomingNoisyListener {
    public static final BecomingNoisyListener NO_OP = new BecomingNoisyListener() {
        /* class com.brentvatne.receiver.BecomingNoisyListener.AnonymousClass1 */

        @Override // com.brentvatne.receiver.BecomingNoisyListener
        public void onAudioBecomingNoisy() {
        }
    };

    void onAudioBecomingNoisy();
}
