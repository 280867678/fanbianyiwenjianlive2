package io.agora.capture.framework.modules.channels;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import io.agora.capture.framework.gles.ProgramTexture2d;
import io.agora.capture.framework.gles.ProgramTextureOES;
import io.agora.capture.framework.gles.core.EglCore;
import io.agora.capture.framework.modules.channels.ChannelManager;
import io.agora.capture.framework.modules.consumers.IVideoConsumer;
import io.agora.capture.framework.modules.processors.IPreprocessor;
import io.agora.capture.framework.modules.processors.RotateProcessor;
import io.agora.capture.framework.modules.producers.IVideoProducer;
import io.agora.capture.video.camera.VideoCaptureFrame;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoChannel extends HandlerThread {
    private static final String TAG = "VideoChannel";
    private int mChannelId;
    private EGLSurface mDummyEglSurface;
    private Handler mHandler;
    private boolean mOffScreenMode;
    private int mOnScreenConsumerMirrorMode;
    private IPreprocessor mPreprocessor;
    private IVideoProducer mProducer;
    private RotateProcessor mRotateProcessor;
    private List<IVideoConsumer> mOnScreenConsumers = new ArrayList();
    private List<IVideoConsumer> mOffScreenConsumers = new ArrayList();
    private ChannelContext mContext = new ChannelContext();

    protected void onChannelContextCreated() {
    }

    public VideoChannel(Context context, int i) {
        super(ChannelManager.ChannelID.toString(i));
        this.mChannelId = i;
        this.mContext.setContext(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPreprocessor(IPreprocessor iPreprocessor) {
        this.mPreprocessor = iPreprocessor;
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() {
        init();
        super.run();
        release();
    }

    private void init() {
        Log.i(TAG, "channel opengl init");
        initOpenGL();
        initPreprocessor();
        initRotateProcessor();
        onChannelContextCreated();
    }

    private void initOpenGL() {
        EglCore eglCore = new EglCore();
        this.mContext.setEglCore(eglCore);
        this.mDummyEglSurface = eglCore.createOffscreenSurface(1, 1);
        eglCore.makeCurrent(this.mDummyEglSurface);
        this.mContext.setProgram2D(new ProgramTexture2d());
        this.mContext.setProgramOES(new ProgramTextureOES());
    }

    private void initPreprocessor() {
        IPreprocessor iPreprocessor = this.mPreprocessor;
        if (iPreprocessor != null) {
            iPreprocessor.initPreprocessor();
        }
    }

    private void initRotateProcessor() {
        this.mRotateProcessor = new RotateProcessor();
        this.mRotateProcessor.init(this.mContext);
    }

    private void release() {
        Log.i(TAG, "channel opengl release");
        releasePreprocessor();
        releaseRotateProcessor();
        releaseOpenGL();
    }

    private void releasePreprocessor() {
        IPreprocessor iPreprocessor = this.mPreprocessor;
        if (iPreprocessor != null) {
            iPreprocessor.releasePreprocessor(getChannelContext());
            this.mPreprocessor = null;
        }
    }

    private void releaseRotateProcessor() {
        RotateProcessor rotateProcessor = this.mRotateProcessor;
        if (rotateProcessor != null) {
            rotateProcessor.release(this.mContext);
            this.mRotateProcessor = null;
        }
    }

    private void releaseOpenGL() {
        this.mContext.getProgram2D().release();
        this.mContext.getProgramOES().release();
        this.mContext.getEglCore().releaseSurface(this.mDummyEglSurface);
        this.mContext.getEglCore().release();
        this.mContext = null;
    }

    public ChannelContext getChannelContext() {
        return this.mContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IPreprocessor getPreprocessor() {
        return this.mPreprocessor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void startChannel() {
        if (!isRunning()) {
            start();
            this.mHandler = new Handler(getLooper());
        }
    }

    public Handler getHandler() {
        checkThreadRunningState();
        return this.mHandler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stopChannel() {
        Log.i(TAG, "StopChannel");
        IVideoProducer iVideoProducer = this.mProducer;
        if (iVideoProducer != null) {
            iVideoProducer.disconnect();
            this.mProducer = null;
        }
        if (!this.mOffScreenConsumers.isEmpty()) {
            for (IVideoConsumer iVideoConsumer : this.mOffScreenConsumers) {
                iVideoConsumer.recycle();
                iVideoConsumer.disconnectChannel(this.mChannelId);
            }
        }
        this.mOffScreenConsumers.clear();
        removeOnScreenConsumer();
        quit();
    }

    private void resetOpenGLSurface() {
        this.mHandler.post(new Runnable() { // from class: io.agora.capture.framework.modules.channels.-$$Lambda$VideoChannel$f6gcjOVI9yXpNMYMzs6NFb7860w
            @Override // java.lang.Runnable
            public final void run() {
                VideoChannel.this.makeDummySurfaceCurrent();
            }
        });
    }

    private void removeOnScreenConsumer() {
        if (this.mOnScreenConsumers != null) {
            this.mHandler.post(new Runnable() { // from class: io.agora.capture.framework.modules.channels.-$$Lambda$VideoChannel$eP84DZNlBJJE-iitIrCm2X1Lu6o
                @Override // java.lang.Runnable
                public final void run() {
                    VideoChannel.lambda$removeOnScreenConsumer$0(VideoChannel.this);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$removeOnScreenConsumer$0(VideoChannel videoChannel) {
        for (IVideoConsumer iVideoConsumer : videoChannel.mOnScreenConsumers) {
            iVideoConsumer.recycle();
            iVideoConsumer.disconnectChannel(videoChannel.mChannelId);
        }
        videoChannel.mOnScreenConsumers.clear();
        videoChannel.makeDummySurfaceCurrent();
    }

    public boolean isRunning() {
        return isAlive();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void connectProducer(IVideoProducer iVideoProducer) {
        checkThreadRunningState();
        if (this.mProducer == null) {
            this.mProducer = iVideoProducer;
        }
    }

    public void disconnectProducer() {
        checkThreadRunningState();
        this.mProducer = null;
    }

    public void connectConsumer(final IVideoConsumer iVideoConsumer, final int i) {
        if (iVideoConsumer != null) {
            checkThreadRunningState();
            this.mHandler.post(new Runnable() { // from class: io.agora.capture.framework.modules.channels.-$$Lambda$VideoChannel$iM3OhncTJFoqudXAiYD1izIG114
                @Override // java.lang.Runnable
                public final void run() {
                    VideoChannel.lambda$connectConsumer$1(VideoChannel.this, i, iVideoConsumer);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$connectConsumer$1(VideoChannel videoChannel, int i, IVideoConsumer iVideoConsumer) {
        if (i == 0) {
            videoChannel.removeSameConsumers(videoChannel.mOnScreenConsumers, iVideoConsumer.getDrawingTarget(), iVideoConsumer.getId());
            videoChannel.mOnScreenConsumers.add(iVideoConsumer);
            iVideoConsumer.setMirrorMode(videoChannel.mOnScreenConsumerMirrorMode);
        } else if (i == 1) {
            videoChannel.removeSameConsumers(videoChannel.mOffScreenConsumers, iVideoConsumer.getDrawingTarget(), iVideoConsumer.getId());
            videoChannel.mOffScreenConsumers.add(iVideoConsumer);
        }
    }

    private void removeSameConsumers(List<IVideoConsumer> list, Object obj, String str) {
        ArrayList<IVideoConsumer> arrayList = new ArrayList();
        for (IVideoConsumer iVideoConsumer : list) {
            Object drawingTarget = iVideoConsumer.getDrawingTarget();
            String id = iVideoConsumer.getId();
            if (drawingTarget == obj) {
                arrayList.add(iVideoConsumer);
            } else if (!TextUtils.isEmpty(id) && id.equals(str)) {
                arrayList.add(iVideoConsumer);
            }
        }
        for (IVideoConsumer iVideoConsumer2 : arrayList) {
            iVideoConsumer2.recycle();
            list.remove(iVideoConsumer2);
        }
        arrayList.clear();
    }

    public void setOnScreenConsumerMirror(int i) {
        this.mOnScreenConsumerMirrorMode = i;
        this.mHandler.post(new Runnable() { // from class: io.agora.capture.framework.modules.channels.-$$Lambda$VideoChannel$HLlL5_pmVRqlaqDxfj33RcF8unE
            @Override // java.lang.Runnable
            public final void run() {
                VideoChannel.lambda$setOnScreenConsumerMirror$2(VideoChannel.this);
            }
        });
    }

    public static /* synthetic */ void lambda$setOnScreenConsumerMirror$2(VideoChannel videoChannel) {
        for (IVideoConsumer iVideoConsumer : videoChannel.mOnScreenConsumers) {
            iVideoConsumer.setMirrorMode(videoChannel.mOnScreenConsumerMirrorMode);
        }
    }

    public void disconnectConsumer(final IVideoConsumer iVideoConsumer) {
        checkThreadRunningState();
        this.mHandler.post(new Runnable() { // from class: io.agora.capture.framework.modules.channels.-$$Lambda$VideoChannel$wNce_71n-1adIGz4i85EDa64yao
            @Override // java.lang.Runnable
            public final void run() {
                VideoChannel.lambda$disconnectConsumer$3(VideoChannel.this, iVideoConsumer);
            }
        });
    }

    public static /* synthetic */ void lambda$disconnectConsumer$3(VideoChannel videoChannel, IVideoConsumer iVideoConsumer) {
        if (videoChannel.mOnScreenConsumers.contains(iVideoConsumer)) {
            iVideoConsumer.recycle();
            videoChannel.mOnScreenConsumers.remove(iVideoConsumer);
            String str = TAG;
            Log.d(str, "On-screen consumer disconnected:" + iVideoConsumer);
        } else if (videoChannel.mOffScreenConsumers.contains(iVideoConsumer)) {
            iVideoConsumer.recycle();
            videoChannel.mOffScreenConsumers.remove(iVideoConsumer);
            String str2 = TAG;
            Log.d(str2, "Off-screen consumer disconnected:" + iVideoConsumer);
        }
        if (videoChannel.mOnScreenConsumers.isEmpty() && videoChannel.mOffScreenConsumers.isEmpty()) {
            videoChannel.resetOpenGLSurface();
        }
    }

    public void enablePreProcess(final boolean z) {
        if (this.mPreprocessor != null) {
            this.mHandler.post(new Runnable() { // from class: io.agora.capture.framework.modules.channels.-$$Lambda$VideoChannel$4T-twMe7uUihYaxNTT73zcOfeqA
                @Override // java.lang.Runnable
                public final void run() {
                    VideoChannel.this.mPreprocessor.enablePreProcess(z);
                }
            });
        }
    }

    public void pushVideoFrame(VideoCaptureFrame videoCaptureFrame) {
        checkThreadRunningState();
        IPreprocessor iPreprocessor = this.mPreprocessor;
        if (iPreprocessor != null) {
            videoCaptureFrame = iPreprocessor.onPreProcessFrame(videoCaptureFrame, getChannelContext());
            makeDummySurfaceCurrent();
        }
        RotateProcessor rotateProcessor = this.mRotateProcessor;
        if (rotateProcessor != null) {
            videoCaptureFrame = rotateProcessor.process(videoCaptureFrame, getChannelContext());
            makeDummySurfaceCurrent();
        }
        if (this.mOnScreenConsumers.size() > 0) {
            for (IVideoConsumer iVideoConsumer : this.mOnScreenConsumers) {
                iVideoConsumer.onConsumeFrame(videoCaptureFrame, this.mContext);
                makeDummySurfaceCurrent();
            }
        }
        if (this.mOnScreenConsumers.size() > 0 || this.mOffScreenMode) {
            for (IVideoConsumer iVideoConsumer2 : this.mOffScreenConsumers) {
                iVideoConsumer2.onConsumeFrame(videoCaptureFrame, this.mContext);
                makeDummySurfaceCurrent();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeDummySurfaceCurrent() {
        if (!this.mContext.isCurrent(this.mDummyEglSurface)) {
            this.mContext.makeCurrent(this.mDummyEglSurface);
        }
    }

    private void checkThreadRunningState() {
        if (!isAlive()) {
            throw new IllegalStateException("Video Channel is not alive");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void enableOffscreenMode(boolean z) {
        this.mOffScreenMode = z;
    }

    /* loaded from: classes2.dex */
    public static class ChannelContext {
        private Context mContext;
        private EglCore mEglCore;
        private ProgramTexture2d mProgram2D;
        private ProgramTextureOES mProgramOES;

        public Context getContext() {
            return this.mContext;
        }

        public void setContext(Context context) {
            this.mContext = context;
        }

        public EglCore getEglCore() {
            return this.mEglCore;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEglCore(EglCore eglCore) {
            this.mEglCore = eglCore;
        }

        public EGLContext getEglContext() {
            return getEglCore().getEGLContext();
        }

        public ProgramTexture2d getProgram2D() {
            return this.mProgram2D;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProgram2D(ProgramTexture2d programTexture2d) {
            this.mProgram2D = programTexture2d;
        }

        public ProgramTextureOES getProgramOES() {
            return this.mProgramOES;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProgramOES(ProgramTextureOES programTextureOES) {
            this.mProgramOES = programTextureOES;
        }

        public EGLSurface getCurrentSurface() {
            return this.mEglCore.getCurrentDrawingSurface();
        }

        public void makeCurrent(EGLSurface eGLSurface) {
            this.mEglCore.makeCurrent(eGLSurface);
        }

        public boolean isCurrent(EGLSurface eGLSurface) {
            return this.mEglCore.isCurrent(eGLSurface);
        }
    }
}
