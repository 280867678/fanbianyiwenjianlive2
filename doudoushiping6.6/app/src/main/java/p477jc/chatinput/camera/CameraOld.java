package p477jc.chatinput.camera;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.hardware.Camera;
import android.media.MediaRecorder;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p477jc.chatinput.listener.CameraEventListener;
import p477jc.chatinput.listener.OnCameraCallbackListener;

/* renamed from: jc.chatinput.camera.CameraOld */
/* loaded from: classes.dex */
public class CameraOld implements CameraSupport {
    private static SparseIntArray ORIENTATIONS = new SparseIntArray();
    private static final int SENSOR_ORIENTATION_DEFAULT_DEGREES = 90;
    private static final int SENSOR_ORIENTATION_INVERSE_DEGREES = 270;
    private static final String TAG = "CameraOld";
    private Camera mCamera;
    private OnCameraCallbackListener mCameraCallbackListener;
    private CameraEventListener mCameraEventListener;
    private int mCameraId;
    private Context mContext;
    private File mDir;
    private File mLastPhoto;
    private MediaRecorder mMediaRecorder;
    private String mNextVideoAbsolutePath;
    private File mPhoto;
    private Camera.Size mPreviewSize;
    private TextureView mTextureView;
    private boolean mIsTakingPicture = false;
    private boolean mIsFacingBack = true;

    static {
        ORIENTATIONS.append(0, 0);
        ORIENTATIONS.append(1, 90);
        ORIENTATIONS.append(2, 180);
        ORIENTATIONS.append(3, 270);
    }

    public CameraOld(Context context, TextureView textureView) {
        this.mContext = context;
        this.mTextureView = textureView;
        initPhotoPath();
    }

    @Override // p477jc.chatinput.camera.CameraSupport
    public CameraSupport open(int i, int i2, int i3, boolean z, float f) {
        try {
            this.mCameraId = i;
            this.mCamera = Camera.open(i);
            this.mIsFacingBack = z;
            Camera.Parameters parameters = this.mCamera.getParameters();
            float f2 = i3;
            float f3 = i2 / f2;
            this.mPreviewSize = getProperSize(parameters.getSupportedPictureSizes(), f3);
            if (this.mPreviewSize != null) {
                parameters.setPictureSize(this.mPreviewSize.width, this.mPreviewSize.height);
            } else {
                this.mPreviewSize = parameters.getPictureSize();
            }
            Camera.Size properSize = getProperSize(parameters.getSupportedPreviewSizes(), f3);
            if (properSize != null) {
                Log.v(TAG, properSize.width + C16737c.f52602r + properSize.height);
                parameters.setPreviewSize(properSize.width, properSize.height);
            }
            this.mTextureView.setLayoutParams(new FrameLayout.LayoutParams((int) (f2 * (this.mPreviewSize.width / this.mPreviewSize.height)), i3));
            parameters.setJpegQuality((int) (f * 100.0f));
            if (parameters.getSupportedFocusModes().contains("continuous-picture")) {
                parameters.setFocusMode("continuous-picture");
            }
            this.mCamera.cancelAutoFocus();
            parameters.setPictureFormat(256);
            this.mCamera.setParameters(parameters);
            this.mCamera.setPreviewTexture(this.mTextureView.getSurfaceTexture());
            this.mCamera.setDisplayOrientation(90);
            this.mCamera.startPreview();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public int getOrientation(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        return cameraInfo.orientation;
    }

    @Override // p477jc.chatinput.camera.CameraSupport
    public void release() {
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.setPreviewCallback(null);
            this.mCamera.stopPreview();
            this.mCamera.lock();
            this.mCamera.release();
            this.mCamera = null;
        }
        releaseMediaRecorder();
        this.mIsTakingPicture = false;
    }

    private void initPhotoPath() {
        this.mDir = new File(this.mContext.getFilesDir().getAbsolutePath() + "/photo");
        if (!this.mDir.exists()) {
            this.mDir.mkdirs();
        }
    }

    @Override // p477jc.chatinput.camera.CameraSupport
    public void takePicture() {
        if (this.mIsTakingPicture) {
            Log.i(TAG, "Is taking picture now,please wait.");
            return;
        }
        this.mIsTakingPicture = true;
        this.mCamera.takePicture(null, null, new Camera.PictureCallback() { // from class: jc.chatinput.camera.CameraOld.1
            @Override // android.hardware.Camera.PictureCallback
            public void onPictureTaken(byte[] bArr, Camera camera) {
                Bitmap bitmap;
                try {
                    if (!(((Activity) CameraOld.this.mContext) == null || CameraOld.this.mCamera == null)) {
                        CameraOld cameraOld = CameraOld.this;
                        File file = CameraOld.this.mDir;
                        cameraOld.mPhoto = new File(file, new SimpleDateFormat("yyyy-MM-dd-HHmmss", Locale.getDefault()).format(new Date()) + ".png");
                        FileOutputStream fileOutputStream = new FileOutputStream(CameraOld.this.mPhoto);
                        Matrix matrix = new Matrix();
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                        int width = decodeByteArray.getWidth();
                        int height = decodeByteArray.getHeight();
                        if (!CameraOld.this.mIsFacingBack) {
                            matrix.postScale(-1.0f, 1.0f);
                            matrix.postRotate(90.0f);
                            bitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, width, height, matrix, true);
                        } else {
                            matrix.postRotate(90.0f);
                            bitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, width, height, matrix, true);
                        }
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        CameraOld.this.mCamera.startPreview();
                        fileOutputStream.close();
                        if (CameraOld.this.mCameraCallbackListener != null) {
                            if (CameraOld.this.mLastPhoto == null || !CameraOld.this.mLastPhoto.getAbsolutePath().equals(CameraOld.this.mPhoto.getAbsolutePath())) {
                                CameraOld.this.mCameraCallbackListener.onTakePictureCompleted(CameraOld.this.mPhoto.getAbsolutePath());
                                CameraOld.this.mLastPhoto = CameraOld.this.mPhoto;
                                CameraOld.this.mIsTakingPicture = false;
                            } else {
                                return;
                            }
                        }
                        if (CameraOld.this.mCameraEventListener != null) {
                            CameraOld.this.mCameraEventListener.onFinishTakePicture();
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override // p477jc.chatinput.camera.CameraSupport
    public void setCameraCallbackListener(OnCameraCallbackListener onCameraCallbackListener) {
        this.mCameraCallbackListener = onCameraCallbackListener;
    }

    @Override // p477jc.chatinput.camera.CameraSupport
    public void setCameraEventListener(CameraEventListener cameraEventListener) {
        this.mCameraEventListener = cameraEventListener;
    }

    public static Camera.Size getProperSize(List<Camera.Size> list, float f) {
        Camera.Size size = null;
        Collections.sort(list, new SizeComparator());
        for (Camera.Size size2 : list) {
            if ((size2.width / size2.height) - f == 0.0f) {
                size = size2;
            }
        }
        if (size == null) {
            for (Camera.Size size3 : list) {
                if (size3.width / size3.height == 0.75f) {
                    size = size3;
                }
            }
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.chatinput.camera.CameraOld$SizeComparator */
    /* loaded from: classes.dex */
    public static class SizeComparator implements Comparator<Camera.Size> {
        private SizeComparator() {
        }

        public int compare(Camera.Size size, Camera.Size size2) {
            if (size.width < size2.width) {
                return -1;
            }
            if (size.width != size2.width || size.height >= size2.height) {
                return (size.width == size2.width && size.height == size2.height) ? 0 : 1;
            }
            return -1;
        }
    }

    public void setUpMediaRecorder() {
        Context context = this.mContext;
        if (context != null) {
            Activity activity = (Activity) context;
            this.mMediaRecorder = new MediaRecorder();
            this.mCamera.stopPreview();
            this.mCamera.unlock();
            this.mMediaRecorder.setCamera(this.mCamera);
            this.mMediaRecorder.setAudioSource(1);
            this.mMediaRecorder.setVideoSource(1);
            this.mMediaRecorder.setOutputFormat(2);
            this.mNextVideoAbsolutePath = getVideoFilePath(activity);
            this.mMediaRecorder.setOutputFile(this.mNextVideoAbsolutePath);
            this.mMediaRecorder.setVideoFrameRate(30);
            this.mMediaRecorder.setVideoEncodingBitRate(10000000);
            this.mMediaRecorder.setVideoSize(this.mPreviewSize.width, this.mPreviewSize.height);
            this.mMediaRecorder.setVideoEncoder(2);
            this.mMediaRecorder.setAudioEncoder(3);
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            int orientation = getOrientation(this.mCameraId);
            if (orientation == 90) {
                this.mMediaRecorder.setOrientationHint(ORIENTATIONS.get(rotation));
            } else if (orientation == 270) {
                this.mMediaRecorder.setOrientationHint(rotation);
            }
            try {
                this.mMediaRecorder.prepare();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private String getVideoFilePath(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + "/video");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + "/" + System.currentTimeMillis() + ".mp4";
    }

    @Override // p477jc.chatinput.camera.CameraSupport
    public void startRecordingVideo() {
        try {
            setUpMediaRecorder();
            this.mMediaRecorder.start();
        } catch (RuntimeException e) {
            e.printStackTrace();
            Log.e(TAG, "MediaRecorder start error");
            releaseMediaRecorder();
        }
    }

    private void releaseMediaRecorder() {
        MediaRecorder mediaRecorder = this.mMediaRecorder;
        if (mediaRecorder != null) {
            mediaRecorder.release();
            this.mMediaRecorder = null;
        }
    }

    @Override // p477jc.chatinput.camera.CameraSupport
    public void cancelRecordingVideo() {
        this.mMediaRecorder.stop();
        this.mMediaRecorder.reset();
        this.mCamera.startPreview();
        String str = this.mNextVideoAbsolutePath;
        if (str != null) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                file.delete();
            }
        }
    }

    @Override // p477jc.chatinput.camera.CameraSupport
    public String finishRecordingVideo() {
        this.mMediaRecorder.stop();
        this.mMediaRecorder.reset();
        OnCameraCallbackListener onCameraCallbackListener = this.mCameraCallbackListener;
        if (onCameraCallbackListener != null) {
            onCameraCallbackListener.onFinishVideoRecord(this.mNextVideoAbsolutePath);
        }
        return this.mNextVideoAbsolutePath;
    }
}
