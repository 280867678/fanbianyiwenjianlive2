package io.agora.rtc.mediaio;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.ImageFormat;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession.CaptureCallback;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice.StateCallback;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest.Builder;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.Image.Plane;
import android.media.ImageReader;
import android.media.ImageReader.OnImageAvailableListener;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.WindowManager;
import io.agora.rtc.mediaio.MediaIO.BufferType;
import io.agora.rtc.mediaio.MediaIO.CaptureType;
import io.agora.rtc.mediaio.MediaIO.ContentHint;
import io.agora.rtc.mediaio.MediaIO.PixelFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

@TargetApi(21)
public class AgoraBufferedCamera2 extends CameraSource {
    private static final int STATE_PREVIEW = 0;
    private static final int STATE_WAITING_LOCK = 1;
    private static final int STATE_WAITING_NON_PRECAPTURE = 3;
    private static final int STATE_WAITING_PRECAPTURE = 2;
    private static final String TAG = "AgoraBufferedCamera2";
    private int cameraOrientation;
    private boolean isCameraFrontFacing;
    private Handler mBackgroundHandler;
    private HandlerThread mBackgroundThread;
    private byte[] mBufferArrayData;
    private ByteBuffer mByteBufferData;
    private CameraDevice mCameraDevice;
    private String mCameraId;
    private Semaphore mCameraOpenCloseLock = new Semaphore(1);
    private CaptureCallback mCaptureCallback = new CaptureCallback() {
        private void process(CaptureResult captureResult) {
            int access$900 = AgoraBufferedCamera2.this.mState;
            if (access$900 == 0) {
                return;
            }
            Integer num;
            if (access$900 == 1) {
                Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null) {
                    if (4 == num2.intValue() || 5 == num2.intValue()) {
                        num = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                        if (num != null) {
                            num.intValue();
                        }
                    }
                }
            } else if (access$900 == 2) {
                num = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num == null || num.intValue() == 5 || num.intValue() == 4) {
                    AgoraBufferedCamera2.this.mState = 3;
                }
            } else if (access$900 == 3) {
                num = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num != null) {
                    captureResult = num.intValue();
                }
            }
        }

        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            process(captureResult);
        }

        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            process(totalCaptureResult);
        }
    };
    private CameraCaptureSession mCaptureSession;
    private CameraCharacteristics mCharacteristics;
    private Context mContext;
    private boolean mFlashSupported;
    private ImageReader mImageReader;
    private final OnImageAvailableListener mOnImageAvailableListener = new OnImageAvailableListener() {
        public void onImageAvailable(android.media.ImageReader r11) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r10 = this;
            r0 = "x";
            r1 = 0;
            r1 = r11.acquireLatestImage();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r1 != 0) goto L_0x000f;
        L_0x0009:
            if (r1 == 0) goto L_0x000e;
        L_0x000b:
            r1.close();
        L_0x000e:
            return;
        L_0x000f:
            r2 = r1.getFormat();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = 35;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r2 != r3) goto L_0x0114;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x0017:
            r2 = r1.getPlanes();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = r2.length;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = 3;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r2 == r3) goto L_0x0021;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x001f:
            goto L_0x0114;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x0021:
            r2 = r11.getWidth();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = r1.getWidth();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r2 != r3) goto L_0x00d9;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x002b:
            r2 = r11.getHeight();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = r1.getHeight();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r2 != r3) goto L_0x00d9;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x0035:
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.mBufferArrayData;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            io.agora.rtc.mediaio.AgoraBufferedCamera2.readImageIntoBuffer(r1, r11);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r7 = r11.getFrameOrientation();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.consumer;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r11 == 0) goto L_0x007c;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x004a:
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.mParameters;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.bufferType;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0 = io.agora.rtc.mediaio.MediaIO.BufferType.BYTE_ARRAY;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0 = r0.intValue();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r11 != r0) goto L_0x007c;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x005a:
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = r11.consumer;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = r11.mBufferArrayData;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.mParameters;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r4 = r11.pixelFormat;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r5 = r1.getWidth();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r6 = r1.getHeight();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r8 = java.lang.System.currentTimeMillis();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2.consumeByteArrayFrame(r3, r4, r5, r6, r7, r8);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            goto L_0x00d3;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x007c:
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.consumer;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r11 == 0) goto L_0x00d3;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x0082:
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.mParameters;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.bufferType;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0 = io.agora.rtc.mediaio.MediaIO.BufferType.BYTE_BUFFER;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0 = r0.intValue();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r11 != r0) goto L_0x00d3;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x0092:
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.mByteBufferData;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11.rewind();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.mByteBufferData;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0 = r0.mBufferArrayData;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = 0;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = r3.mBufferArrayData;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = r3.length;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11.put(r0, r2, r3);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = r11.consumer;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = r11.mByteBufferData;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.mParameters;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r4 = r11.pixelFormat;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r5 = r1.getWidth();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r6 = r1.getHeight();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r8 = java.lang.System.currentTimeMillis();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2.consumeByteBufferFrame(r3, r4, r5, r6, r7, r8);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x00d3:
            if (r1 == 0) goto L_0x00d8;
        L_0x00d5:
            r1.close();
        L_0x00d8:
            return;
        L_0x00d9:
            r2 = new java.lang.IllegalStateException;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3 = new java.lang.StringBuilder;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.<init>();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r4 = "ImageReader size ";	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.append(r4);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r4 = r11.getWidth();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.append(r4);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.append(r0);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r11.getHeight();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.append(r11);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = " did not match Image size: ";	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.append(r11);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r1.getWidth();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.append(r11);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.append(r0);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r1.getHeight();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r3.append(r11);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r11 = r3.toString();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2.<init>(r11);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            throw r2;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
        L_0x0114:
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.TAG;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0 = new java.lang.StringBuilder;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0.<init>();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = "Unexpected image format: ";	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0.append(r2);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = r1.getFormat();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0.append(r2);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = "or #planes:";	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0.append(r2);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = r1.getPlanes();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r2 = r2.length;	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0.append(r2);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            r0 = r0.toString();	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            io.agora.rtc.internal.Logging.e(r11, r0);	 Catch:{ IllegalStateException -> 0x0154, Exception -> 0x0145 }
            if (r1 == 0) goto L_0x0142;
        L_0x013f:
            r1.close();
        L_0x0142:
            return;
        L_0x0143:
            r11 = move-exception;
            goto L_0x0164;
        L_0x0145:
            r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.TAG;	 Catch:{ all -> 0x0143 }
            r0 = "fetch image failed...";	 Catch:{ all -> 0x0143 }
            android.util.Log.e(r11, r0);	 Catch:{ all -> 0x0143 }
            if (r1 == 0) goto L_0x0153;
        L_0x0150:
            r1.close();
        L_0x0153:
            return;
        L_0x0154:
            r11 = move-exception;
            r0 = io.agora.rtc.mediaio.AgoraBufferedCamera2.TAG;	 Catch:{ all -> 0x0143 }
            r2 = "acquireLastest Image():";	 Catch:{ all -> 0x0143 }
            android.util.Log.e(r0, r2, r11);	 Catch:{ all -> 0x0143 }
            if (r1 == 0) goto L_0x0163;
        L_0x0160:
            r1.close();
        L_0x0163:
            return;
        L_0x0164:
            if (r1 == 0) goto L_0x0169;
        L_0x0166:
            r1.close();
        L_0x0169:
            throw r11;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.mediaio.AgoraBufferedCamera2.1.onImageAvailable(android.media.ImageReader):void");
        }
    };
    private CaptureParameters mParameters;
    private CaptureRequest mPreviewRequest;
    private Builder mPreviewRequestBuilder;
    private int mState = 0;
    private final StateCallback mStateCallback = new StateCallback() {
        public void onOpened(CameraDevice cameraDevice) {
            AgoraBufferedCamera2.this.mCameraDevice = cameraDevice;
            AgoraBufferedCamera2.this.createCameraPreviewSession();
            AgoraBufferedCamera2.this.mCameraOpenCloseLock.release();
        }

        public void onDisconnected(CameraDevice cameraDevice) {
            cameraDevice.close();
            AgoraBufferedCamera2.this.mCameraDevice = null;
            AgoraBufferedCamera2.this.mCameraOpenCloseLock.release();
        }

        public void onError(CameraDevice cameraDevice, int i) {
            cameraDevice.close();
            AgoraBufferedCamera2.this.mCameraDevice = 0;
            AgoraBufferedCamera2.this.mCameraOpenCloseLock.release();
        }
    };

    static class CompareSizesByArea implements Comparator<Size> {
        CompareSizesByArea() {
        }

        public int compare(Size size, Size size2) {
            return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        }
    }

    public AgoraBufferedCamera2(Context context) {
        this.mContext = context;
        this.mParameters = new CaptureParameters();
        context = this.mParameters;
        context.width = 640;
        context.height = 480;
        context.fps = 15;
        context.pixelFormat = PixelFormat.I420.intValue();
        this.mParameters.bufferType = BufferType.BYTE_BUFFER.intValue();
        this.mParameters.captureType = CaptureType.CAMERA.intValue();
        this.mParameters.contentHint = ContentHint.NONE.intValue();
    }

    public AgoraBufferedCamera2(Context context, CaptureParameters captureParameters) {
        this.mContext = context;
        if (captureParameters != null) {
            this.mParameters = new CaptureParameters();
            context = this.mParameters;
            context.width = captureParameters.width;
            context.height = captureParameters.height;
            context.fps = captureParameters.fps;
            context.pixelFormat = captureParameters.pixelFormat;
            context.bufferType = captureParameters.bufferType;
            context.captureType = captureParameters.captureType;
            context.contentHint = captureParameters.contentHint;
        }
    }

    public void useFrontCamera(boolean z) {
        this.isCameraFrontFacing = z;
    }

    public boolean onInitialize(IVideoFrameConsumer iVideoFrameConsumer) {
        this.consumer = iVideoFrameConsumer;
        allocateBuffer(this.mParameters.pixelFormat);
        return true;
    }

    public boolean onStart() {
        startBackgroundThread();
        CaptureParameters captureParameters = this.mParameters;
        openCamera(captureParameters.width, captureParameters.height);
        return true;
    }

    public void onStop() {
        doStop();
    }

    public void onDispose() {
        doStop();
        this.mBufferArrayData = null;
        this.mByteBufferData = null;
    }

    public int getBufferType() {
        return this.mParameters.bufferType;
    }

    public int getCaptureType() {
        return this.mParameters.captureType;
    }

    public int getContentHint() {
        return this.mParameters.contentHint;
    }

    private void allocateBuffer(int i) {
        int bitsPerPixel;
        if (i == PixelFormat.I420.intValue()) {
            i = this.mParameters;
            bitsPerPixel = ((i.width * i.height) * ImageFormat.getBitsPerPixel(35)) / 8;
        } else {
            bitsPerPixel = 0;
        }
        if (this.mParameters.bufferType == BufferType.BYTE_ARRAY.intValue()) {
            this.mBufferArrayData = new byte[bitsPerPixel];
        } else if (this.mParameters.bufferType == BufferType.BYTE_BUFFER.intValue()) {
            this.mBufferArrayData = new byte[bitsPerPixel];
            this.mByteBufferData = ByteBuffer.allocateDirect(bitsPerPixel);
        }
    }

    private void openCamera(int i, int i2) {
        setUpCameraOutputs(i, i2);
        CameraManager cameraManager = (CameraManager) this.mContext.getSystemService("camera");
        try {
            if (this.mCameraOpenCloseLock.tryAcquire(2500, TimeUnit.MILLISECONDS) != 0) {
                cameraManager.openCamera(this.mCameraId, this.mStateCallback, this.mBackgroundHandler);
                return;
            }
            throw new RuntimeException("Time out waiting to lock camera opening.");
        } catch (int i3) {
            Log.e(TAG, i3.toString());
        } catch (int i32) {
            throw new RuntimeException("Interrupted while trying to lock camera opening.", i32);
        } catch (int i322) {
            Log.e(TAG, i322.toString());
        }
    }

    private void doStop() {
        closeCamera();
        stopBackgroundThread();
    }

    private void createCameraPreviewSession() {
        try {
            this.mPreviewRequestBuilder = this.mCameraDevice.createCaptureRequest(1);
            this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(1));
            this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_MODE, Integer.valueOf(1));
            this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(3));
            this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.valueOf(false));
            if (this.mFlashSupported) {
                this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(2));
            }
            this.mPreviewRequestBuilder.addTarget(this.mImageReader.getSurface());
            this.mCameraDevice.createCaptureSession(Arrays.asList(new Surface[]{this.mImageReader.getSurface()}), new CameraCaptureSession.StateCallback() {
                public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                    if (AgoraBufferedCamera2.this.mCameraDevice != null) {
                        AgoraBufferedCamera2.this.mCaptureSession = cameraCaptureSession;
                        try {
                            AgoraBufferedCamera2.this.mPreviewRequest = AgoraBufferedCamera2.this.mPreviewRequestBuilder.build();
                            AgoraBufferedCamera2.this.mCaptureSession.setRepeatingRequest(AgoraBufferedCamera2.this.mPreviewRequest, AgoraBufferedCamera2.this.mCaptureCallback, AgoraBufferedCamera2.this.mBackgroundHandler);
                        } catch (CameraAccessException e) {
                            cameraCaptureSession = e;
                            cameraCaptureSession.printStackTrace();
                        } catch (IllegalStateException e2) {
                            cameraCaptureSession = e2;
                            cameraCaptureSession.printStackTrace();
                        }
                    }
                }

                public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                    Log.e(AgoraBufferedCamera2.TAG, "Configure camera failed");
                }
            }, null);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    private void setUpCameraOutputs(int r5, int r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r5 = r4.mContext;
        r6 = "camera";
        r5 = r5.getSystemService(r6);
        r5 = (android.hardware.camera2.CameraManager) r5;
        r6 = r5.getCameraIdList();	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r0 = 0;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r1 = 0;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x0010:
        r2 = r6.length;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        if (r1 >= r2) goto L_0x0059;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x0013:
        r2 = r6[r1];	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r4.mCameraId = r2;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r5.getCameraCharacteristics(r2);	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r4.mCharacteristics = r2;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r4.mCharacteristics;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r3 = android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r2.get(r3);	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = (java.lang.Integer) r2;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r2.intValue();	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r4.cameraOrientation = r2;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r4.mCharacteristics;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r3 = android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r2.get(r3);	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = (java.lang.Boolean) r2;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        if (r2 != 0) goto L_0x003b;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x0039:
        r2 = 0;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        goto L_0x003f;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x003b:
        r2 = r2.booleanValue();	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x003f:
        r4.mFlashSupported = r2;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r4.isCameraFrontFacing;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        if (r2 == 0) goto L_0x0059;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x0045:
        r2 = r4.mCharacteristics;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r3 = android.hardware.camera2.CameraCharacteristics.LENS_FACING;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r2.get(r3);	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = (java.lang.Integer) r2;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r2 = r2.intValue();	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        if (r2 != 0) goto L_0x0056;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x0055:
        goto L_0x0059;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x0056:
        r1 = r1 + 1;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        goto L_0x0010;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
    L_0x0059:
        r5 = r4.mParameters;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r5 = r5.width;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r6 = r4.mParameters;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r6 = r6.height;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r0 = r4.mParameters;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r0 = r0.pixelFormat;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r0 = r4.getAndroidImageFormat(r0);	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r1 = 2;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r5 = android.media.ImageReader.newInstance(r5, r6, r0, r1);	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r4.mImageReader = r5;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r5 = r4.mImageReader;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r6 = r4.mOnImageAvailableListener;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r0 = r4.mBackgroundHandler;	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        r5.setOnImageAvailableListener(r6, r0);	 Catch:{ CameraAccessException -> 0x007a, NullPointerException -> 0x007e }
        goto L_0x007e;
    L_0x007a:
        r5 = move-exception;
        r5.printStackTrace();
    L_0x007e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.mediaio.AgoraBufferedCamera2.setUpCameraOutputs(int, int):void");
    }

    private int getAndroidImageFormat(int i) {
        return i == PixelFormat.I420.intValue() ? 35 : 0;
    }

    private static Size chooseOptimalSize(Size[] sizeArr, int i, int i2, int i3, int i4, Size size) {
        Collection arrayList = new ArrayList();
        Collection arrayList2 = new ArrayList();
        int width = size.getWidth();
        size = size.getHeight();
        for (Size size2 : sizeArr) {
            if (size2.getWidth() <= i3 && size2.getHeight() <= i4 && size2.getHeight() == (size2.getWidth() * size) / width) {
                if (size2.getWidth() < i || size2.getHeight() < i2) {
                    arrayList2.add(size2);
                } else {
                    arrayList.add(size2);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Size) Collections.min(arrayList, new CompareSizesByArea());
        }
        if (arrayList2.size() > 0) {
            return (Size) Collections.max(arrayList2, new CompareSizesByArea());
        }
        Log.e(TAG, "Couldn't find any suitable preview size");
        return sizeArr[0];
    }

    private void closeCamera() {
        try {
            this.mCameraOpenCloseLock.acquire();
            if (this.mCaptureSession != null) {
                this.mCaptureSession.close();
                this.mCaptureSession = null;
            }
            if (this.mCameraDevice != null) {
                this.mCameraDevice.close();
                this.mCameraDevice = null;
            }
            if (this.mImageReader != null) {
                this.mImageReader.close();
                this.mImageReader = null;
            }
            this.mCameraOpenCloseLock.release();
        } catch (Throwable e) {
            throw new RuntimeException("Interrupted while trying to lock camera closing.", e);
        } catch (Throwable th) {
            this.mCameraOpenCloseLock.release();
        }
    }

    private void startBackgroundThread() {
        this.mBackgroundThread = new HandlerThread("CameraBackground");
        this.mBackgroundThread.start();
        this.mBackgroundHandler = new Handler(this.mBackgroundThread.getLooper());
    }

    private void stopBackgroundThread() {
        HandlerThread handlerThread = this.mBackgroundThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                this.mBackgroundThread.join();
                this.mBackgroundThread = null;
                this.mBackgroundHandler = null;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private static void readImageIntoBuffer(Image image, byte[] bArr) {
        byte[] bArr2 = bArr;
        int width = image.getWidth();
        int height = image.getHeight();
        Plane[] planes = image.getPlanes();
        int i = 0;
        for (int i2 = 0; i2 < planes.length; i2++) {
            int i3;
            int i4;
            ByteBuffer buffer = planes[i2].getBuffer();
            int rowStride = planes[i2].getRowStride();
            int pixelStride = planes[i2].getPixelStride();
            if (i2 == 0) {
                i3 = width;
            } else {
                i3 = width / 2;
            }
            if (i2 == 0) {
                i4 = height;
            } else {
                i4 = height / 2;
            }
            if (pixelStride == 1 && rowStride == i3) {
                i3 *= i4;
                buffer.get(bArr2, i, i3);
                i += i3;
            } else {
                byte[] bArr3 = new byte[rowStride];
                int i5 = i;
                i = 0;
                while (i < i4 - 1) {
                    buffer.get(bArr3, 0, rowStride);
                    int i6 = i5;
                    i5 = 0;
                    while (i5 < i3) {
                        int i7 = i6 + 1;
                        bArr2[i6] = bArr3[i5 * pixelStride];
                        i5++;
                        i6 = i7;
                    }
                    i++;
                    i5 = i6;
                }
                buffer.get(bArr3, 0, Math.min(rowStride, buffer.remaining()));
                i = 0;
                while (i < i3) {
                    int i8 = i5 + 1;
                    bArr2[i5] = bArr3[i * pixelStride];
                    i++;
                    i5 = i8;
                }
                i = i5;
            }
        }
    }

    private int getDeviceOrientation() {
        int rotation = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        } else {
            return 180;
        }
    }

    private int getFrameOrientation() {
        int deviceOrientation = getDeviceOrientation();
        if (!this.isCameraFrontFacing) {
            deviceOrientation = 360 - deviceOrientation;
        }
        return (this.cameraOrientation + deviceOrientation) % 360;
    }
}
