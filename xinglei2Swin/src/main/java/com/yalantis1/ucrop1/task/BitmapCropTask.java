package com.yalantis1.ucrop1.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.yalantis1.ucrop1.callback.BitmapCropCallback;
import com.yalantis1.ucrop1.model.CropParameters;
import com.yalantis1.ucrop1.model.ImageState;
import com.yalantis1.ucrop1.util.BitmapLoadUtils;
import com.yalantis1.ucrop1.util.FileUtils;
import com.yalantis1.ucrop1.util.ImageHeaderParser;
import com.yalantis1.ucrop1.util.MimeType;
import com.yalantis1.ucrop1.util.SdkUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;

public class BitmapCropTask extends AsyncTask<Void, Void, Throwable> {
    private static final String TAG = "BitmapCropTask";
    private int cropOffsetX;
    private int cropOffsetY;
    private final CompressFormat mCompressFormat;
    private final int mCompressQuality;
    private final WeakReference<Context> mContextWeakReference;
    private final BitmapCropCallback mCropCallback;
    private final RectF mCropRect;
    private int mCroppedImageHeight;
    private int mCroppedImageWidth;
    private float mCurrentAngle;
    private final RectF mCurrentImageRect;
    private float mCurrentScale;
    private final String mImageInputPath;
    private final String mImageOutputPath;
    private final int mMaxResultImageSizeX;
    private final int mMaxResultImageSizeY;
    private Bitmap mViewBitmap;

    public BitmapCropTask(@NonNull Context context, @Nullable Bitmap bitmap, @NonNull ImageState imageState, @NonNull CropParameters cropParameters, @Nullable BitmapCropCallback bitmapCropCallback) {
        this.mContextWeakReference = new WeakReference(context);
        this.mViewBitmap = bitmap;
        this.mCropRect = imageState.getCropRect();
        this.mCurrentImageRect = imageState.getCurrentImageRect();
        this.mCurrentScale = imageState.getCurrentScale();
        this.mCurrentAngle = imageState.getCurrentAngle();
        this.mMaxResultImageSizeX = cropParameters.getMaxResultImageSizeX();
        this.mMaxResultImageSizeY = cropParameters.getMaxResultImageSizeY();
        this.mCompressFormat = cropParameters.getCompressFormat();
        this.mCompressQuality = cropParameters.getCompressQuality();
        this.mImageInputPath = cropParameters.getImageInputPath();
        this.mImageOutputPath = cropParameters.getImageOutputPath();
        this.mCropCallback = bitmapCropCallback;
    }

    private Context getContext() {
        return (Context) this.mContextWeakReference.get();
    }

    @Nullable
    protected Throwable doInBackground(Void... voidArr) {
        voidArr = this.mViewBitmap;
        if (voidArr == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (voidArr.isRecycled() != null) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.mCurrentImageRect.isEmpty() != null) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            crop();
            this.mViewBitmap = null;
            return null;
        } catch (Void[] voidArr2) {
            return voidArr2;
        }
    }

    private boolean crop() throws IOException {
        Bitmap bitmap;
        if (this.mMaxResultImageSizeX > 0 && this.mMaxResultImageSizeY > 0) {
            float width = this.mCropRect.width() / this.mCurrentScale;
            float height = this.mCropRect.height() / this.mCurrentScale;
            if (width > ((float) this.mMaxResultImageSizeX) || height > ((float) this.mMaxResultImageSizeY)) {
                width = Math.min(((float) this.mMaxResultImageSizeX) / width, ((float) this.mMaxResultImageSizeY) / height);
                bitmap = this.mViewBitmap;
                bitmap = Bitmap.createScaledBitmap(bitmap, Math.round(((float) bitmap.getWidth()) * width), Math.round(((float) this.mViewBitmap.getHeight()) * width), false);
                Bitmap bitmap2 = this.mViewBitmap;
                if (bitmap2 != bitmap) {
                    bitmap2.recycle();
                }
                this.mViewBitmap = bitmap;
                this.mCurrentScale /= width;
            }
        }
        if (this.mCurrentAngle != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.mCurrentAngle, (float) (this.mViewBitmap.getWidth() / 2), (float) (this.mViewBitmap.getHeight() / 2));
            bitmap = this.mViewBitmap;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.mViewBitmap.getHeight(), matrix, true);
            bitmap = this.mViewBitmap;
            if (bitmap != createBitmap) {
                bitmap.recycle();
            }
            this.mViewBitmap = createBitmap;
        }
        this.cropOffsetX = Math.round((this.mCropRect.left - this.mCurrentImageRect.left) / this.mCurrentScale);
        this.cropOffsetY = Math.round((this.mCropRect.top - this.mCurrentImageRect.top) / this.mCurrentScale);
        this.mCroppedImageWidth = Math.round(this.mCropRect.width() / this.mCurrentScale);
        this.mCroppedImageHeight = Math.round(this.mCropRect.height() / this.mCurrentScale);
        boolean shouldCrop = shouldCrop(this.mCroppedImageWidth, this.mCroppedImageHeight);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Should crop: ");
        stringBuilder.append(shouldCrop);
        Log.i(TAG, stringBuilder.toString());
        String str = "r";
        Closeable closeable;
        if (shouldCrop) {
            ExifInterface exifInterface;
            closeable = null;
            if (SdkUtils.isQ() && MimeType.isContent(this.mImageInputPath)) {
                closeable = getContext().getContentResolver().openFileDescriptor(Uri.parse(this.mImageInputPath), str);
                exifInterface = new ExifInterface(new FileInputStream(closeable.getFileDescriptor()));
            } else {
                exifInterface = new ExifInterface(this.mImageInputPath);
            }
            saveImage(Bitmap.createBitmap(this.mViewBitmap, this.cropOffsetX, this.cropOffsetY, this.mCroppedImageWidth, this.mCroppedImageHeight));
            if (this.mCompressFormat.equals(CompressFormat.JPEG)) {
                ImageHeaderParser.copyExif(exifInterface, this.mCroppedImageWidth, this.mCroppedImageHeight, this.mImageOutputPath);
            }
            if (closeable != null) {
                BitmapLoadUtils.close(closeable);
            }
            return true;
        }
        if (SdkUtils.isQ() && MimeType.isContent(this.mImageInputPath)) {
            closeable = getContext().getContentResolver().openFileDescriptor(Uri.parse(this.mImageInputPath), str);
            FileUtils.copyFile(new FileInputStream(closeable.getFileDescriptor()), this.mImageOutputPath);
            BitmapLoadUtils.close(closeable);
        } else {
            FileUtils.copyFile(this.mImageInputPath, this.mImageOutputPath);
        }
        return false;
    }

    private void saveImage(@NonNull Bitmap bitmap) throws FileNotFoundException {
        Context context = getContext();
        if (context != null) {
            Closeable closeable = null;
            try {
                closeable = context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.mImageOutputPath)));
                bitmap.compress(this.mCompressFormat, this.mCompressQuality, closeable);
                bitmap.recycle();
            } finally {
                BitmapLoadUtils.close(closeable);
            }
        }
    }

    private boolean shouldCrop(int i, int i2) {
        i = Math.round(((float) Math.max(i, i2)) / 1148846080) + 1;
        if (this.mMaxResultImageSizeX > 0 && this.mMaxResultImageSizeY > 0) {
            return true;
        }
        i = (float) i;
        if (Math.abs(this.mCropRect.left - this.mCurrentImageRect.left) > i || Math.abs(this.mCropRect.top - this.mCurrentImageRect.top) > i || Math.abs(this.mCropRect.bottom - this.mCurrentImageRect.bottom) > i || Math.abs(this.mCropRect.right - this.mCurrentImageRect.right) > i) {
            return true;
        }
        if (this.mCurrentAngle != 0) {
            return true;
        }
        return false;
    }

    protected void onPostExecute(@Nullable Throwable th) {
        BitmapCropCallback bitmapCropCallback = this.mCropCallback;
        if (bitmapCropCallback == null) {
            return;
        }
        if (th == null) {
            this.mCropCallback.onBitmapCropped(Uri.fromFile(new File(this.mImageOutputPath)), this.cropOffsetX, this.cropOffsetY, this.mCroppedImageWidth, this.mCroppedImageHeight);
            return;
        }
        bitmapCropCallback.onCropFailure(th);
    }
}
