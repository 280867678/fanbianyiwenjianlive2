package io.agora.rtc;

import android.opengl.EGLContext;

/* loaded from: classes2.dex */
public abstract class RtcEngineEx extends RtcEngine {
    public abstract int enableRecap(int i2);

    public abstract int enableTransportQualityIndication(boolean z);

    public abstract String getParameters(String str);

    public abstract String makeQualityReportUrl(String str, int i2, int i3, int i4);

    public abstract int monitorAudioRouteChange(boolean z);

    public abstract int playRecap();

    public abstract int setApiCallMode(int i2);

    public abstract int setAppType(int i2);

    public abstract int setProfile(String str, boolean z);

    public abstract int setTextureId(int i2, EGLContext eGLContext, int i3, int i4, long j);

    public abstract int setTextureId(int i2, javax.microedition.khronos.egl.EGLContext eGLContext, int i3, int i4, long j);

    public abstract int updateSharedContext(EGLContext eGLContext);

    public abstract int updateSharedContext(javax.microedition.khronos.egl.EGLContext eGLContext);
}
