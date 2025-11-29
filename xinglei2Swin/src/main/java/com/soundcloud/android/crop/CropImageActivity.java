package com.soundcloud.android.crop;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES10;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import com.soundcloud.android.crop.ImageViewTouchBase.Recycler;
import com.soundcloud.android.crop.MonitoredActivity.LifeCycleListener;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;

public class CropImageActivity extends MonitoredActivity {
    private static final int SIZE_DEFAULT = 2048;
    private static final int SIZE_LIMIT = 4096;
    private int aspectX;
    private int aspectY;
    private HighlightView cropView;
    private int exifRotation;
    private final Handler handler = new Handler();
    private CropImageView imageView;
    private boolean isSaving;
    private int maxX;
    private int maxY;
    private RotateBitmap rotateBitmap;
    private int sampleSize;
    private Uri saveUri;
    private Uri sourceUri;

    private class Cropper {
        private Cropper() {
        }

        private void makeDefault() {
            if (CropImageActivity.this.rotateBitmap != null) {
                int i;
                HighlightView highlightView = new HighlightView(CropImageActivity.this.imageView);
                int width = CropImageActivity.this.rotateBitmap.getWidth();
                int height = CropImageActivity.this.rotateBitmap.getHeight();
                boolean z = false;
                Rect rect = new Rect(0, 0, width, height);
                int min = (Math.min(width, height) * 4) / 5;
                if (CropImageActivity.this.aspectX == 0 || CropImageActivity.this.aspectY == 0) {
                    i = min;
                } else if (CropImageActivity.this.aspectX > CropImageActivity.this.aspectY) {
                    i = (CropImageActivity.this.aspectY * min) / CropImageActivity.this.aspectX;
                } else {
                    i = min;
                    min = (CropImageActivity.this.aspectX * min) / CropImageActivity.this.aspectY;
                }
                width = (width - min) / 2;
                height = (height - i) / 2;
                RectF rectF = new RectF((float) width, (float) height, (float) (width + min), (float) (height + i));
                Matrix unrotatedMatrix = CropImageActivity.this.imageView.getUnrotatedMatrix();
                if (!(CropImageActivity.this.aspectX == 0 || CropImageActivity.this.aspectY == 0)) {
                    z = true;
                }
                highlightView.setup(unrotatedMatrix, rect, rectF, z);
                CropImageActivity.this.imageView.add(highlightView);
            }
        }

        public void crop() {
            CropImageActivity.this.handler.post(new Runnable() {
                public void run() {
                    Cropper.this.makeDefault();
                    CropImageActivity.this.imageView.invalidate();
                    if (CropImageActivity.this.imageView.highlightViews.size() == 1) {
                        CropImageActivity cropImageActivity = CropImageActivity.this;
                        cropImageActivity.cropView = (HighlightView) cropImageActivity.imageView.highlightViews.get(0);
                        CropImageActivity.this.cropView.setFocus(true);
                    }
                }
            });
        }
    }

    public boolean onSearchRequested() {
        return false;
    }

    public /* bridge */ /* synthetic */ void addLifeCycleListener(LifeCycleListener lifeCycleListener) {
        super.addLifeCycleListener(lifeCycleListener);
    }

    public /* bridge */ /* synthetic */ void removeLifeCycleListener(LifeCycleListener lifeCycleListener) {
        super.removeLifeCycleListener(lifeCycleListener);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setupWindowFlags();
        setupViews();
        loadInput();
        if (this.rotateBitmap == null) {
            finish();
        } else {
            startCrop();
        }
    }

    @TargetApi(19)
    private void setupWindowFlags() {
        requestWindowFeature(1);
        if (VERSION.SDK_INT >= 19) {
            getWindow().clearFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        }
    }

    private void setupViews() {
        setContentView(R.layout.crop__activity_crop);
        this.imageView = (CropImageView) findViewById(R.id.crop_image);
        CropImageView cropImageView = this.imageView;
        cropImageView.context = this;
        cropImageView.setRecycler(new Recycler() {
            public void recycle(Bitmap bitmap) {
                bitmap.recycle();
                System.gc();
            }
        });
        findViewById(R.id.btn_cancel).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                CropImageActivity.this.setResult(0);
                CropImageActivity.this.finish();
            }
        });
        findViewById(R.id.btn_done).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                CropImageActivity.this.onSaveClicked();
            }
        });
    }

    private void loadInput() {
        Throwable e;
        StringBuilder stringBuilder;
        Throwable th;
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.aspectX = extras.getInt(Extra.ASPECT_X);
            this.aspectY = extras.getInt(Extra.ASPECT_Y);
            this.maxX = extras.getInt(Extra.MAX_X);
            this.maxY = extras.getInt(Extra.MAX_Y);
            this.saveUri = (Uri) extras.getParcelable("output");
        }
        this.sourceUri = intent.getData();
        if (this.sourceUri != null) {
            ContentResolver contentResolver = getContentResolver();
            Closeable closeable = this.sourceUri;
            this.exifRotation = CropUtil.getExifRotation(CropUtil.getFromMediaUri(this, contentResolver, closeable));
            try {
                this.sampleSize = calculateBitmapSampleSize(this.sourceUri);
                closeable = getContentResolver().openInputStream(this.sourceUri);
                try {
                    Options options = new Options();
                    options.inSampleSize = this.sampleSize;
                    this.rotateBitmap = new RotateBitmap(BitmapFactory.decodeStream(closeable, null, options), this.exifRotation);
                } catch (IOException e2) {
                    e = e2;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Error reading image: ");
                    stringBuilder.append(e.getMessage());
                    Log.e(stringBuilder.toString(), e);
                    setResultException(e);
                    CropUtil.closeSilently(closeable);
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("OOM reading image: ");
                    stringBuilder.append(e.getMessage());
                    Log.e(stringBuilder.toString(), e);
                    setResultException(e);
                    CropUtil.closeSilently(closeable);
                }
            } catch (Throwable e4) {
                th = e4;
                closeable = null;
                e = th;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Error reading image: ");
                stringBuilder.append(e.getMessage());
                Log.e(stringBuilder.toString(), e);
                setResultException(e);
                CropUtil.closeSilently(closeable);
            } catch (Throwable e42) {
                th = e42;
                closeable = null;
                e = th;
                stringBuilder = new StringBuilder();
                stringBuilder.append("OOM reading image: ");
                stringBuilder.append(e.getMessage());
                Log.e(stringBuilder.toString(), e);
                setResultException(e);
                CropUtil.closeSilently(closeable);
            } catch (Throwable th2) {
                e = th2;
                CropUtil.closeSilently(closeable);
                throw e;
            }
            CropUtil.closeSilently(closeable);
        }
    }

    private int calculateBitmapSampleSize(Uri uri) throws IOException {
        Throwable th;
        Options options = new Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        Closeable closeable = null;
        try {
            uri = getContentResolver().openInputStream(uri);
            try {
                BitmapFactory.decodeStream(uri, null, options);
                CropUtil.closeSilently(uri);
                int maxImageSize = getMaxImageSize();
                while (true) {
                    if (options.outHeight / i <= maxImageSize) {
                        if (options.outWidth / i <= maxImageSize) {
                            return i;
                        }
                    }
                    i <<= 1;
                }
            } catch (Throwable th2) {
                th = th2;
                closeable = uri;
                CropUtil.closeSilently(closeable);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            CropUtil.closeSilently(closeable);
            throw th;
        }
    }

    private int getMaxImageSize() {
        int maxTextureSize = getMaxTextureSize();
        if (maxTextureSize == 0) {
            return 2048;
        }
        return Math.min(maxTextureSize, 4096);
    }

    private int getMaxTextureSize() {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        return iArr[0];
    }

    private void startCrop() {
        if (!isFinishing()) {
            this.imageView.setImageRotateBitmapResetBase(this.rotateBitmap, true);
            CropUtil.startBackgroundJob(this, null, getResources().getString(R.string.crop__wait), new Runnable() {
                public void run() {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    CropImageActivity.this.handler.post(new Runnable() {
                        public void run() {
                            if (CropImageActivity.this.imageView.getScale() == 1.0f) {
                                CropImageActivity.this.imageView.center();
                            }
                            countDownLatch.countDown();
                        }
                    });
                    try {
                        countDownLatch.await();
                        new Cropper().crop();
                    } catch (Throwable e) {
                        throw new RuntimeException(e);
                    }
                }
            }, this.handler);
        }
    }

    private void onSaveClicked() {
        HighlightView highlightView = this.cropView;
        if (highlightView != null) {
            if (!this.isSaving) {
                this.isSaving = true;
                Rect scaledCropRect = highlightView.getScaledCropRect((float) this.sampleSize);
                int width = scaledCropRect.width();
                int height = scaledCropRect.height();
                int i = this.maxX;
                if (i > 0) {
                    int i2 = this.maxY;
                    if (i2 > 0 && (width > i || height > i2)) {
                        float f = ((float) width) / ((float) height);
                        height = this.maxX;
                        float f2 = (float) height;
                        i2 = this.maxY;
                        if (f2 / ((float) i2) > f) {
                            width = (int) ((((float) i2) * f) + 0.5f);
                            height = i2;
                        } else {
                            int i3 = height;
                            height = (int) ((((float) height) / f) + 0.5f);
                            width = i3;
                        }
                    }
                }
                try {
                    Bitmap decodeRegionCrop = decodeRegionCrop(scaledCropRect, width, height);
                    if (decodeRegionCrop != null) {
                        this.imageView.setImageRotateBitmapResetBase(new RotateBitmap(decodeRegionCrop, this.exifRotation), true);
                        this.imageView.center();
                        this.imageView.highlightViews.clear();
                    }
                    saveImage(decodeRegionCrop);
                } catch (Throwable e) {
                    setResultException(e);
                    finish();
                }
            }
        }
    }

    private void saveImage(final Bitmap bitmap) {
        if (bitmap != null) {
            CropUtil.startBackgroundJob(this, null, getResources().getString(R.string.crop__saving), new Runnable() {
                public void run() {
                    CropImageActivity.this.saveOutput(bitmap);
                }
            }, this.handler);
        } else {
            finish();
        }
    }

    private Bitmap decodeRegionCrop(Rect rect, int i, int i2) {
        int width;
        int height;
        Rect rect2;
        Throwable e;
        Bitmap bitmap;
        StringBuilder stringBuilder;
        CropImageActivity cropImageActivity = this;
        int i3 = i;
        int i4 = i2;
        String str = ",";
        clearImageView();
        Closeable closeable = null;
        Closeable openInputStream;
        try {
            openInputStream = getContentResolver().openInputStream(cropImageActivity.sourceUri);
            try {
                BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(openInputStream, false);
                width = newInstance.getWidth();
                height = newInstance.getHeight();
                if (cropImageActivity.exifRotation != 0) {
                    Matrix matrix = new Matrix();
                    matrix.setRotate((float) (-cropImageActivity.exifRotation));
                    RectF rectF = new RectF();
                    matrix.mapRect(rectF, new RectF(rect));
                    float f = 0.0f;
                    float f2 = rectF.left < 0.0f ? (float) width : 0.0f;
                    if (rectF.top < 0.0f) {
                        f = (float) height;
                    }
                    rectF.offset(f2, f);
                    rect2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                } else {
                    rect2 = rect;
                }
                Bitmap decodeRegion = newInstance.decodeRegion(rect2, new Options());
                if (rect2.width() > i3 || rect2.height() > i4) {
                    Matrix matrix2 = new Matrix();
                    matrix2.postScale(((float) i3) / ((float) rect2.width()), ((float) i4) / ((float) rect2.height()));
                    decodeRegion = Bitmap.createBitmap(decodeRegion, 0, 0, decodeRegion.getWidth(), decodeRegion.getHeight(), matrix2, true);
                }
                CropUtil.closeSilently(openInputStream);
                return decodeRegion;
            } catch (Throwable e2) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Rectangle ");
                stringBuilder2.append(rect2);
                stringBuilder2.append(" is outside of the image (");
                stringBuilder2.append(width);
                stringBuilder2.append(str);
                stringBuilder2.append(height);
                stringBuilder2.append(str);
                stringBuilder2.append(cropImageActivity.exifRotation);
                stringBuilder2.append(")");
                throw new IllegalArgumentException(stringBuilder2.toString(), e2);
            } catch (IOException e3) {
                e2 = e3;
                bitmap = null;
                closeable = openInputStream;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Error cropping image: ");
                stringBuilder.append(e2.getMessage());
                Log.e(stringBuilder.toString(), e2);
                setResultException(e2);
                CropUtil.closeSilently(closeable);
                return bitmap;
            } catch (OutOfMemoryError e4) {
                e2 = e4;
                bitmap = null;
                closeable = openInputStream;
                stringBuilder = new StringBuilder();
                stringBuilder.append("OOM cropping image: ");
                stringBuilder.append(e2.getMessage());
                Log.e(stringBuilder.toString(), e2);
                setResultException(e2);
                CropUtil.closeSilently(closeable);
                return bitmap;
            } catch (Throwable th) {
                e2 = th;
                CropUtil.closeSilently(openInputStream);
                throw e2;
            }
        } catch (IOException e5) {
            e2 = e5;
            bitmap = null;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error cropping image: ");
            stringBuilder.append(e2.getMessage());
            Log.e(stringBuilder.toString(), e2);
            setResultException(e2);
            CropUtil.closeSilently(closeable);
            return bitmap;
        } catch (OutOfMemoryError e6) {
            e2 = e6;
            bitmap = null;
            stringBuilder = new StringBuilder();
            stringBuilder.append("OOM cropping image: ");
            stringBuilder.append(e2.getMessage());
            Log.e(stringBuilder.toString(), e2);
            setResultException(e2);
            CropUtil.closeSilently(closeable);
            return bitmap;
        } catch (Throwable th2) {
            e2 = th2;
            openInputStream = closeable;
            CropUtil.closeSilently(openInputStream);
            throw e2;
        }
    }

    private void clearImageView() {
        this.imageView.clear();
        RotateBitmap rotateBitmap = this.rotateBitmap;
        if (rotateBitmap != null) {
            rotateBitmap.recycle();
        }
        System.gc();
    }

    private void saveOutput(final Bitmap bitmap) {
        if (this.saveUri != null) {
            Closeable closeable = null;
            try {
                closeable = getContentResolver().openOutputStream(this.saveUri);
                if (closeable != null) {
                    bitmap.compress(CompressFormat.JPEG, 90, closeable);
                }
            } catch (Throwable e) {
                setResultException(e);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Cannot open file: ");
                stringBuilder.append(this.saveUri);
                Log.e(stringBuilder.toString(), e);
            } catch (Throwable th) {
                CropUtil.closeSilently(null);
            }
            CropUtil.closeSilently(closeable);
            CropUtil.copyExifRotation(CropUtil.getFromMediaUri(this, getContentResolver(), this.sourceUri), CropUtil.getFromMediaUri(this, getContentResolver(), this.saveUri));
            setResultUri(this.saveUri);
        }
        this.handler.post(new Runnable() {
            public void run() {
                CropImageActivity.this.imageView.clear();
                bitmap.recycle();
            }
        });
        finish();
    }

    protected void onDestroy() {
        super.onDestroy();
        RotateBitmap rotateBitmap = this.rotateBitmap;
        if (rotateBitmap != null) {
            rotateBitmap.recycle();
        }
    }

    public boolean isSaving() {
        return this.isSaving;
    }

    private void setResultUri(Uri uri) {
        setResult(-1, new Intent().putExtra("output", uri));
    }

    private void setResultException(Throwable th) {
        setResult(404, new Intent().putExtra("error", th));
    }
}
