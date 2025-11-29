package io.agora.rtc.video;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import io.agora.rtc.internal.ATrace;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.p468gl.EglBase;
import io.agora.rtc.p468gl.SurfaceTextureHelper;
import io.agora.rtc.p468gl.VideoFrame;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes2.dex */
public abstract class VideoCapture {
    public static boolean FORCE_TEXTURE_OES = false;
    protected static final int MAX_BUFFER_CNT = 8;
    private static final String TAG = "VideoCapture";
    public static final int kCaptureFpsDefault = 0;
    public static final int kCaptureFpsLowPower = 1;
    public static final int kCaptureFpsUnknown = -1;
    private static final int kVideoI420 = 0;
    private static final int kVideoNV12 = 11;
    private static final int kVideoNV21 = 12;
    private static final int kVideoUnknown = 99;
    private static final int kVideoYUY2 = 2;
    private static final int kVideoYV12 = 1;
    protected int mCameraNativeOrientation;
    protected final Context mContext;
    protected EglBase.Context mEglContext;
    protected final int mId;
    protected long mNativeVideoCaptureDeviceAndroid;
    protected int mPQFirst;
    protected final EglBase.Context mShareContext;
    protected SurfaceTextureHelper mSurfaceTextureHelper;
    @CaptureOutputDataType
    protected int mCaptureOutputDataType = 0;
    protected int mExpectedRawBufferSize = 0;
    protected TextureAndRawBufferSynchronizer mTextureAndRawBufferSynchronizer = null;
    protected int mDroppedTextureBufferCount = 0;
    private int mLastRotation = -1;

    /* loaded from: classes2.dex */
    @interface CaptureOutputDataType {
        public static final int CAPTURE_OUTPUT_RAW = 0;
        public static final int CAPTURE_OUTPUT_TEXTURE = 1;
        public static final int CAPTURE_OUTPUT_TEXTURE_AND_RAW = 2;
    }

    public static native int ConvertFrameToI420(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i4, int i5, byte[] bArr);

    private native void ProvideCameraTexture(VideoFrame.TextureBuffer textureBuffer, int i, long j, long j2);

    private native void ProvideCameraTextureAndRaw(VideoFrame.TextureBuffer textureBuffer, int i, long j, byte[] bArr, int i2, long j2);

    public static int translateToAndroidFormat(int i) {
        if (i == 12) {
            return 17;
        }
        switch (i) {
            case 0:
                return 35;
            case 1:
                return 842094169;
            case 2:
                return 20;
            default:
                return 0;
        }
    }

    @CaptureOutputDataType
    public static int translateToCaptureOutputDataType(int i) {
        switch (i) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 0;
        }
    }

    public static int translateToEngineFormat(int i) {
        if (i == 17) {
            return 12;
        }
        if (i == 20) {
            return 2;
        }
        if (i != 35) {
            return i != 842094169 ? 99 : 1;
        }
        return 0;
    }

    public native void NotifyCameraExposureAreaChanged(float f, float f2, float f3, float f4, long j);

    public native void NotifyCameraFocusAreaChanged(float f, float f2, float f3, float f4, long j);

    public native void NotifyFaceDetection(int i, int i2, RectF[] rectFArr, long j, long j2);

    public native void ProvideCameraFrame(byte[] bArr, int i, long j);

    public abstract int UnRegisterNativeHandle();

    public abstract int allocate();

    public abstract void deallocate();

    public abstract float getMaxZoom();

    public native boolean isAutoFaceFocusEnabled(long j);

    public abstract boolean isAutoFaceFocusSupported();

    public abstract boolean isExposureSupported();

    public native boolean isFaceDetectionEnabled(long j);

    public abstract boolean isFocusSupported();

    public abstract boolean isTorchSupported();

    public abstract boolean isZoomSupported();

    public native void onCameraError(long j, String str);

    public abstract int setAntiBandingMode(int i);

    public abstract int setAutoFaceFocus(boolean z);

    public abstract int setCaptureFormat(int i, int i2, boolean z);

    public abstract int setEdgeEnhanceMode(int i);

    public abstract int setExposure(float f, float f2, boolean z);

    public abstract int setExposureCompensation(int i);

    public abstract int setFaceDetection(boolean z);

    public abstract int setFocus(float f, float f2, boolean z);

    public abstract int setNoiseReductionMode(int i);

    public abstract int setTorchMode(boolean z);

    public abstract int setVideoStabilityMode(int i);

    public abstract int setZoom(float f);

    public abstract int startCapture(int i, int i2, int i3);

    public abstract int stopCapture();

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoCapture(Context context, int i, int i2, EglBase.Context context2, long j) {
        this.mPQFirst = -1;
        this.mNativeVideoCaptureDeviceAndroid = j;
        this.mContext = context;
        this.mId = i;
        this.mPQFirst = i2;
        this.mShareContext = context2;
    }

    public static String fetchCapability(int i, Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("CamCaps2", 0);
        String string = sharedPreferences.getString("CaptureName", null);
        if (string == null || !string.equals(str)) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.commit();
            return null;
        }
        return sharedPreferences.getString("Cam_" + i, null);
    }

    public static void clearCapabilityCache(Context context) {
        context.getSharedPreferences("CamCaps2", 0).edit().clear().commit();
    }

    public static void cacheCapability(int i, Context context, String str, String str2) {
        SharedPreferences.Editor edit = context.getSharedPreferences("CamCaps2", 0).edit();
        edit.putString("Cam_" + i, str);
        edit.putString("CaptureName", str2);
        edit.commit();
    }

    public static boolean isEmulator() {
        if ("nokia".equalsIgnoreCase(Build.MANUFACTURER) && ("Nokia_N1".equalsIgnoreCase(Build.DEVICE) || "N1".equalsIgnoreCase(Build.MODEL))) {
            return false;
        }
        try {
            Process start = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(start.getInputStream(), "utf-8"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                stringBuffer.append(readLine);
            }
            bufferedReader.close();
            String lowerCase = stringBuffer.toString().toLowerCase();
            return lowerCase.contains("intel") || lowerCase.contains("amd");
        } catch (IOException unused) {
            return false;
        } catch (Exception unused2) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int checkOrientation() {
        Display defaultDisplay;
        Context context = this.mContext;
        if (context == null || context.getSystemService("window") == null || (defaultDisplay = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay()) == null) {
            return this.mLastRotation;
        }
        try {
            return defaultDisplay.getRotation();
        } catch (RuntimeException unused) {
            Logging.m115e(TAG, "video capture checkOrientation display getRotation throwout exception");
            return this.mLastRotation;
        }
    }

    public static boolean checkVideoPermission(Context context) {
        return context != null && context.checkCallingOrSelfPermission("android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onRawBufferAvailable(byte[] bArr, int i) {
        AgoraVideoDebugger.onRawBufferAvailable(this, bArr, i);
        int i2 = this.mCaptureOutputDataType;
        if (i2 == 0) {
            ProvideCameraFrame(bArr, i, this.mNativeVideoCaptureDeviceAndroid);
        } else if (i2 == 2) {
            this.mTextureAndRawBufferSynchronizer.onRawBufferAvailable(bArr, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onTextureBufferAvailable(VideoFrame.TextureBuffer textureBuffer, int i, long j) {
        SurfaceTextureHelper surfaceTextureHelper = this.mSurfaceTextureHelper;
        if (surfaceTextureHelper == null) {
            textureBuffer = null;
        } else if (!FORCE_TEXTURE_OES) {
            textureBuffer = surfaceTextureHelper.textureCopy(textureBuffer);
        }
        if (textureBuffer == null) {
            this.mDroppedTextureBufferCount++;
            if (this.mDroppedTextureBufferCount % 50 == 1) {
                Logging.m110w(TAG, "Dropped texture buffer count: " + this.mDroppedTextureBufferCount);
            }
            if (this.mCaptureOutputDataType == 2) {
                this.mTextureAndRawBufferSynchronizer.onDropTextureBuffer(j);
            }
            AgoraVideoDebugger.onDropTextureBuffer(j);
            return;
        }
        ATrace.beginSection("onTextureBufferAvailable");
        AgoraVideoDebugger.onTextureBufferAvailable(this, this.mEglContext, textureBuffer, i, j);
        int i2 = this.mCaptureOutputDataType;
        if (i2 == 1) {
            ProvideCameraTexture(textureBuffer, i, j, this.mNativeVideoCaptureDeviceAndroid);
        } else if (i2 == 2) {
            this.mTextureAndRawBufferSynchronizer.onTextureBufferAvailable(textureBuffer, i, j);
        }
        ATrace.endSection();
        textureBuffer.release();
    }

    protected void onTextureAndRawBufferAvailable(VideoFrame.TextureBuffer textureBuffer, int i, long j, byte[] bArr, int i2) {
        AgoraVideoDebugger.onTextureAndRawBufferAvailable(this, textureBuffer, i, j, bArr, i2);
        ProvideCameraTextureAndRaw(textureBuffer, i, j, bArr, i2, this.mNativeVideoCaptureDeviceAndroid);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public class TextureAndRawBufferSynchronizer {
        Queue<RawBuffer> rawBufferQueue = new LinkedList();
        Queue<TexBuffer> texBufferQueue = new LinkedList();
        int pendingRemoveRawBufferCount = 0;

        /* JADX INFO: Access modifiers changed from: protected */
        public TextureAndRawBufferSynchronizer() {
        }

        void onRawBufferAvailable(byte[] bArr, int i) {
            checkAndResetIfNeeded();
            int i2 = this.pendingRemoveRawBufferCount;
            if (i2 > 0) {
                this.pendingRemoveRawBufferCount = i2 - 1;
                return;
            }
            TexBuffer poll = this.texBufferQueue.poll();
            if (poll != null) {
                VideoCapture.this.onTextureAndRawBufferAvailable(poll.textureBuffer, poll.rotation, poll.timestampNs, bArr, i);
                poll.textureBuffer.release();
                return;
            }
            this.rawBufferQueue.offer(new RawBuffer(Arrays.copyOf(bArr, i), i));
        }

        void onTextureBufferAvailable(VideoFrame.TextureBuffer textureBuffer, int i, long j) {
            checkAndResetIfNeeded();
            RawBuffer poll = this.rawBufferQueue.poll();
            if (poll != null) {
                VideoCapture.this.onTextureAndRawBufferAvailable(textureBuffer, i, j, poll.data, poll.length);
                return;
            }
            textureBuffer.retain();
            this.texBufferQueue.offer(new TexBuffer(textureBuffer, i, j));
        }

        void onDropTextureBuffer(long j) {
            if (this.rawBufferQueue.poll() == null) {
                this.pendingRemoveRawBufferCount++;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void reset() {
            Logging.m112i(VideoCapture.TAG, "TextureAndRawBufferSynchronizer reset");
            this.rawBufferQueue.clear();
            for (TexBuffer texBuffer : this.texBufferQueue) {
                texBuffer.textureBuffer.release();
            }
            this.texBufferQueue.clear();
            this.pendingRemoveRawBufferCount = 0;
        }

        private void checkAndResetIfNeeded() {
            if (this.texBufferQueue.size() > 16 || this.rawBufferQueue.size() > 16) {
                String str = this.texBufferQueue.size() > 16 ? "raw" : "texture";
                String str2 = VideoCapture.TAG;
                Logging.m115e(str2, str + " buffer stall, something is broken!");
                reset();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class RawBuffer {
        byte[] data;
        int length;

        RawBuffer(byte[] bArr, int i) {
            this.data = bArr;
            this.length = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class TexBuffer {
        int rotation;
        VideoFrame.TextureBuffer textureBuffer;
        long timestampNs;

        TexBuffer(VideoFrame.TextureBuffer textureBuffer, int i, long j) {
            this.textureBuffer = textureBuffer;
            this.rotation = i;
            this.timestampNs = j;
        }
    }
}
