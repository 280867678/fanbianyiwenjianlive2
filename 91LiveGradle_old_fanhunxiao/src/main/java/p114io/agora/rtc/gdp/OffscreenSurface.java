package p114io.agora.rtc.gdp;

/* renamed from: io.agora.rtc.gdp.OffscreenSurface */
public class OffscreenSurface extends EglSurfaceBase {
    public OffscreenSurface(EglCore eglCore, int i, int i2) {
        super(eglCore);
        createOffscreenSurface(i, i2);
    }

    public void release() {
        releaseEglSurface();
    }
}
