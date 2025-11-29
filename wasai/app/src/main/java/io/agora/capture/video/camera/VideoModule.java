package io.agora.capture.video.camera;

import android.content.Context;
import android.util.Log;
import io.agora.capture.framework.modules.channels.ChannelManager;
import io.agora.capture.framework.modules.channels.VideoChannel;
import io.agora.capture.framework.modules.consumers.IVideoConsumer;
import io.agora.capture.framework.modules.processors.IPreprocessor;
import io.agora.capture.framework.modules.producers.IVideoProducer;

/* loaded from: classes2.dex */
public class VideoModule {
    private static final String TAG = "VideoModule";
    private static volatile VideoModule mSelf;
    private ChannelManager mChannelManager;
    private boolean mHasInitialized;

    public static VideoModule instance() {
        if (mSelf == null) {
            synchronized (VideoModule.class) {
                mSelf = new VideoModule();
            }
        }
        return mSelf;
    }

    private VideoModule() {
    }

    public void init(Context context) {
        this.mChannelManager = new ChannelManager(context);
        this.mHasInitialized = true;
    }

    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    public VideoChannel connectProducer(IVideoProducer iVideoProducer, int i) {
        return this.mChannelManager.connectProducer(iVideoProducer, i);
    }

    public VideoChannel connectConsumer(IVideoConsumer iVideoConsumer, int i, int i2) {
        return this.mChannelManager.connectConsumer(iVideoConsumer, i, i2);
    }

    public void disconnectProducer(IVideoProducer iVideoProducer, int i) {
        this.mChannelManager.disconnectProducer(i);
    }

    public void disconnectConsumer(IVideoConsumer iVideoConsumer, int i) {
        this.mChannelManager.disconnectConsumer(iVideoConsumer, i);
    }

    public void startChannel(int i) {
        this.mChannelManager.ensureChannelRunning(i);
    }

    public void stopChannel(int i) {
        this.mChannelManager.stopChannel(i);
    }

    public void stopAllChannels() {
        stopChannel(0);
        stopChannel(1);
        stopChannel(2);
    }

    public void enableOffscreenMode(int i, boolean z) {
        this.mChannelManager.enableOffscreenMode(i, z);
    }

    public void setPreprocessor(int i, IPreprocessor iPreprocessor) {
        if (getPreprocessor(i) == null) {
            Log.i(TAG, "current preprocessor has not been set");
            this.mChannelManager.setPreprocessor(i, iPreprocessor);
        }
    }

    public void enablePreprocessor(int i, boolean z) {
        if (getPreprocessor(i) != null) {
            this.mChannelManager.getVideoChannel(i).enablePreProcess(z);
        }
    }

    public IPreprocessor getPreprocessor(int i) {
        return this.mChannelManager.getPreprocessor(i);
    }

    public VideoChannel getVideoChannel(int i) {
        return this.mChannelManager.getVideoChannel(i);
    }
}
