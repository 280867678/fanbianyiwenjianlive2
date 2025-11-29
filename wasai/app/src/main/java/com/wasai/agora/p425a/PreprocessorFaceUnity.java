package com.wasai.agora.p425a;

import android.content.Context;
import android.util.Log;
import cn.tillusory.sdk.bean.TiRotation;
import cn.tillusory.tiui.NasiSDKManager;
import com.wasai.apk.p429d.NasiBugly;
import com.wasai.apk.ttt.QiNiuChecker;
import io.agora.capture.framework.modules.channels.VideoChannel;
import io.agora.capture.framework.modules.processors.IPreprocessor;
import io.agora.capture.video.camera.VideoCaptureFrame;

/* renamed from: com.wasai.agora.a.a */
/* loaded from: classes2.dex */
public class PreprocessorFaceUnity implements IPreprocessor {

    /* renamed from: a */
    private static final String f19322a = "a";

    /* renamed from: b */
    private Context f19323b;

    /* renamed from: c */
    private boolean f19324c = true;

    public PreprocessorFaceUnity(Context context) {
        this.f19323b = context;
    }

    @Override // io.agora.capture.framework.modules.processors.IPreprocessor
    public VideoCaptureFrame onPreProcessFrame(VideoCaptureFrame videoCaptureFrame, VideoChannel.ChannelContext channelContext) {
        if (!this.f19324c) {
            return videoCaptureFrame;
        }
        try {
            videoCaptureFrame.textureId = NasiSDKManager.renderOESTexture(videoCaptureFrame.textureId, videoCaptureFrame.format.getWidth(), videoCaptureFrame.format.getHeight(), TiRotation.fromValue(videoCaptureFrame.rotation), videoCaptureFrame.mirrored);
            videoCaptureFrame.format.setTexFormat(3553);
        } catch (Exception e) {
            NasiBugly.m4378a(e);
        }
        try {
            QiNiuChecker.m3683a().m3674a(videoCaptureFrame.image, videoCaptureFrame.format.getWidth(), videoCaptureFrame.format.getHeight());
        } catch (Exception e2) {
            NasiBugly.m4378a(e2);
        }
        return videoCaptureFrame;
    }

    @Override // io.agora.capture.framework.modules.processors.IPreprocessor
    public void initPreprocessor() {
        Log.e(f19322a, "initPreprocessor: ");
    }

    @Override // io.agora.capture.framework.modules.processors.IPreprocessor
    public void enablePreProcess(boolean z) {
        this.f19324c = z;
    }

    @Override // io.agora.capture.framework.modules.processors.IPreprocessor
    public void releasePreprocessor(VideoChannel.ChannelContext channelContext) {
        Log.d(f19322a, "releasePreprocessor: ");
    }
}
