package androidx.camera.core.impl;

import androidx.camera.core.impl.CaptureConfig.Builder;

public interface CaptureStage {

    public static final class DefaultCaptureStage implements CaptureStage {
        private final CaptureConfig mCaptureConfig = new Builder().build();

        public int getId() {
            return 0;
        }

        public CaptureConfig getCaptureConfig() {
            return this.mCaptureConfig;
        }
    }

    CaptureConfig getCaptureConfig();

    int getId();
}
