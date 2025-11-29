package p114io.agora.rtc.video;

/* renamed from: io.agora.rtc.video.CameraCapturerConfiguration */
public class CameraCapturerConfiguration {
    public CAMERA_DIRECTION cameraDirection;
    public CAPTURER_OUTPUT_PREFERENCE preference;

    /* renamed from: io.agora.rtc.video.CameraCapturerConfiguration$CAPTURER_OUTPUT_PREFERENCE */
    public enum CAPTURER_OUTPUT_PREFERENCE {
        CAPTURER_OUTPUT_PREFERENCE_AUTO(0),
        CAPTURER_OUTPUT_PREFERENCE_PERFORMANCE(1),
        CAPTURER_OUTPUT_PREFERENCE_PREVIEW(2);
        
        private int value;

        private CAPTURER_OUTPUT_PREFERENCE(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* renamed from: io.agora.rtc.video.CameraCapturerConfiguration$CAMERA_DIRECTION */
    public enum CAMERA_DIRECTION {
        CAMERA_REAR(0),
        CAMERA_FRONT(1);
        
        private int value;

        private CAMERA_DIRECTION(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    public CameraCapturerConfiguration(CAPTURER_OUTPUT_PREFERENCE capturer_output_preference, CAMERA_DIRECTION camera_direction) {
        this.preference = capturer_output_preference;
        this.cameraDirection = camera_direction;
    }
}
