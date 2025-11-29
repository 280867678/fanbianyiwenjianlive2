package com.slzhibo.library.ui.view.sticker.core;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.Path.FillType;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import com.slzhibo.library.ui.view.sticker.core.clip.IMGClip.Anchor;
import com.slzhibo.library.ui.view.sticker.core.clip.IMGClipWindow;
import com.slzhibo.library.ui.view.sticker.core.homing.IMGHoming;
import com.slzhibo.library.ui.view.sticker.core.sticker.IMGSticker;
import com.slzhibo.library.ui.view.sticker.core.util.IMGUtils;
import java.util.ArrayList;
import java.util.List;

public class IMGImage {
    private static final int COLOR_SHADE = -872415232;
    private static final boolean DEBUG = false;
    private static final Bitmap DEFAULT_IMAGE = Bitmap.createBitmap(100, 100, Config.ARGB_8888);
    private static final int MAX_SIZE = 10000;
    private static final int MIN_SIZE = 500;
    private static final String TAG = "IMGImage";
    private Matrix M;
    private boolean isAnimCanceled = false;
    private boolean isDrawClip = false;
    private boolean isFreezing;
    private boolean isInitialHoming;
    private boolean isRequestToBaseFitting = false;
    private boolean isSteady = true;
    private Anchor mAnchor;
    private List<IMGSticker> mBackStickers;
    private RectF mBackupClipFrame = new RectF();
    private float mBackupClipRotate = 0.0f;
    private RectF mClipFrame = new RectF();
    private IMGClipWindow mClipWin = new IMGClipWindow();
    private List<IMGPath> mDoodles;
    private IMGSticker mForeSticker;
    private RectF mFrame = new RectF();
    private Bitmap mImage;
    private IMGMode mMode = IMGMode.NONE;
    private Bitmap mMosaicImage;
    private Paint mMosaicPaint;
    private List<IMGPath> mMosaics;
    private Paint mPaint;
    private float mRotate = 0.0f;
    private Path mShade = new Path();
    private Paint mShadePaint;
    private float mTargetRotate = 0.0f;
    private RectF mTempClipFrame = new RectF();
    private RectF mWindow;

    /* renamed from: com.slzhibo.library.ui.view.sticker.core.IMGImage$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$sticker$core$IMGMode = new int[IMGMode.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.sticker.core.IMGMode.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$sticker$core$IMGMode = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$sticker$core$IMGMode;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.sticker.core.IMGMode.DOODLE;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$sticker$core$IMGMode;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.sticker.core.IMGMode.MOSAIC;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.sticker.core.IMGImage.1.<clinit>():void");
        }
    }

    public void onScaleBegin() {
    }

    public void onScaleEnd() {
    }

    public IMGImage() {
        this.isFreezing = this.mMode == IMGMode.CLIP;
        this.mWindow = new RectF();
        this.isInitialHoming = false;
        this.mBackStickers = new ArrayList();
        this.mDoodles = new ArrayList();
        this.mMosaics = new ArrayList();
        this.M = new Matrix();
        this.mShade.setFillType(FillType.WINDING);
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Style.STROKE);
        this.mPaint.setStrokeWidth(20.0f);
        this.mPaint.setColor(SupportMenu.CATEGORY_MASK);
        this.mPaint.setPathEffect(new CornerPathEffect(20.0f));
        this.mPaint.setStrokeCap(Cap.ROUND);
        this.mPaint.setStrokeJoin(Join.ROUND);
        this.mImage = DEFAULT_IMAGE;
        if (this.mMode == IMGMode.CLIP) {
            initShadePaint();
        }
    }

    public void setBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        if (!bitmap.isRecycled()) {
            this.mImage = bitmap;
            bitmap = this.mMosaicImage;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.mMosaicImage = null;
            makeMosaicBitmap();
            onImageChanged();
        }
    }

    public IMGMode getMode() {
        return this.mMode;
    }

    public void setMode(IMGMode iMGMode) {
        if (this.mMode != iMGMode) {
            moveToBackground(this.mForeSticker);
            if (iMGMode == IMGMode.CLIP) {
                setFreezing(true);
            }
            this.mMode = iMGMode;
            iMGMode = this.mMode;
            if (iMGMode == IMGMode.CLIP) {
                initShadePaint();
                this.mBackupClipRotate = getRotate();
                this.mBackupClipFrame.set(this.mClipFrame);
                iMGMode = 1065353216 / getScale();
                Matrix matrix = this.M;
                RectF rectF = this.mFrame;
                matrix.setTranslate(-rectF.left, -rectF.top);
                this.M.postScale(iMGMode, iMGMode);
                this.M.mapRect(this.mBackupClipFrame);
                this.mClipWin.reset(this.mClipFrame, getTargetRotate());
            } else {
                if (iMGMode == IMGMode.MOSAIC) {
                    makeMosaicBitmap();
                }
                this.mClipWin.setClipping(false);
            }
        }
    }

    private void rotateStickers(float f) {
        this.M.setRotate(f, this.mClipFrame.centerX(), this.mClipFrame.centerY());
        for (IMGSticker iMGSticker : this.mBackStickers) {
            this.M.mapRect(iMGSticker.getFrame());
            iMGSticker.setRotation(iMGSticker.getRotation() + f);
            iMGSticker.setX(iMGSticker.getFrame().centerX() - iMGSticker.getPivotX());
            iMGSticker.setY(iMGSticker.getFrame().centerY() - iMGSticker.getPivotY());
        }
    }

    private void initShadePaint() {
        if (this.mShadePaint == null) {
            this.mShadePaint = new Paint(1);
            this.mShadePaint.setColor(COLOR_SHADE);
            this.mShadePaint.setStyle(Style.FILL);
        }
    }

    public boolean isMosaicEmpty() {
        return this.mMosaics.isEmpty();
    }

    public boolean isDoodleEmpty() {
        return this.mDoodles.isEmpty();
    }

    public void undoDoodle() {
        if (!this.mDoodles.isEmpty()) {
            List list = this.mDoodles;
            list.remove(list.size() - 1);
        }
    }

    public void undoMosaic() {
        if (!this.mMosaics.isEmpty()) {
            List list = this.mMosaics;
            list.remove(list.size() - 1);
        }
    }

    public RectF getClipFrame() {
        return this.mClipFrame;
    }

    public IMGHoming clip(float f, float f2) {
        RectF offsetFrame = this.mClipWin.getOffsetFrame(f, f2);
        this.M.setRotate(-getRotate(), this.mClipFrame.centerX(), this.mClipFrame.centerY());
        this.M.mapRect(this.mClipFrame, offsetFrame);
        return new IMGHoming(f + (this.mClipFrame.centerX() - offsetFrame.centerX()), f2 + (this.mClipFrame.centerY() - offsetFrame.centerY()), getScale(), getRotate());
    }

    public void toBackupClip() {
        this.M.setScale(getScale(), getScale());
        Matrix matrix = this.M;
        RectF rectF = this.mFrame;
        matrix.postTranslate(rectF.left, rectF.top);
        this.M.mapRect(this.mClipFrame, this.mBackupClipFrame);
        setTargetRotate(this.mBackupClipRotate);
        this.isRequestToBaseFitting = true;
    }

    public void resetClip() {
        setTargetRotate(getRotate() - (getRotate() % 360.0f));
        this.mClipFrame.set(this.mFrame);
        this.mClipWin.reset(this.mClipFrame, getTargetRotate());
    }

    private void makeMosaicBitmap() {
        if (this.mMosaicImage == null) {
            Bitmap bitmap = this.mImage;
            if (bitmap != null) {
                if (this.mMode == IMGMode.MOSAIC) {
                    int round = Math.round(((float) bitmap.getWidth()) / 64.0f);
                    int round2 = Math.round(((float) this.mImage.getHeight()) / 64.0f);
                    round = Math.max(round, 8);
                    round2 = Math.max(round2, 8);
                    if (this.mMosaicPaint == null) {
                        this.mMosaicPaint = new Paint(1);
                        this.mMosaicPaint.setFilterBitmap(false);
                        this.mMosaicPaint.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
                    }
                    this.mMosaicImage = Bitmap.createScaledBitmap(this.mImage, round, round2, false);
                }
            }
        }
    }

    private void onImageChanged() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onImageChanged...mWindow.width=");
        stringBuilder.append(this.mWindow.width());
        stringBuilder.append(" mWindow.height");
        stringBuilder.append(this.mWindow.height());
        Log.i("meme", stringBuilder.toString());
        this.isInitialHoming = false;
        onWindowChanged(this.mWindow.width(), this.mWindow.height());
        if (this.mMode == IMGMode.CLIP) {
            this.mClipWin.reset(this.mClipFrame, getTargetRotate());
        }
    }

    public RectF getFrame() {
        return this.mFrame;
    }

    public boolean onClipHoming() {
        return this.mClipWin.homing();
    }

    public IMGHoming getStartHoming(float f, float f2) {
        return new IMGHoming(f, f2, getScale(), getRotate());
    }

    public IMGHoming getEndHoming(float f, float f2) {
        IMGHoming iMGHoming = new IMGHoming(f, f2, getScale(), getTargetRotate());
        RectF rectF;
        RectF rectF2;
        if (this.mMode == IMGMode.CLIP) {
            rectF = new RectF(this.mClipWin.getTargetFrame());
            rectF.offset(f, f2);
            if (this.mClipWin.isResetting()) {
                f = new RectF();
                this.M.setRotate(getTargetRotate(), this.mClipFrame.centerX(), this.mClipFrame.centerY());
                this.M.mapRect(f, this.mClipFrame);
                iMGHoming.rConcat(IMGUtils.fill(rectF, f));
            } else {
                rectF2 = new RectF();
                if (this.mClipWin.isHoming()) {
                    this.M.setRotate(getTargetRotate() - getRotate(), this.mClipFrame.centerX(), this.mClipFrame.centerY());
                    this.M.mapRect(rectF2, this.mClipWin.getOffsetFrame(f, f2));
                    iMGHoming.rConcat(IMGUtils.fitHoming(rectF, rectF2, this.mClipFrame.centerX(), this.mClipFrame.centerY()));
                } else {
                    this.M.setRotate(getTargetRotate(), this.mClipFrame.centerX(), this.mClipFrame.centerY());
                    this.M.mapRect(rectF2, this.mFrame);
                    iMGHoming.rConcat(IMGUtils.fillHoming(rectF, rectF2, this.mClipFrame.centerX(), this.mClipFrame.centerY()));
                }
            }
        } else {
            rectF = new RectF();
            this.M.setRotate(getTargetRotate(), this.mClipFrame.centerX(), this.mClipFrame.centerY());
            this.M.mapRect(rectF, this.mClipFrame);
            rectF2 = new RectF(this.mWindow);
            rectF2.offset(f, f2);
            iMGHoming.rConcat(IMGUtils.fitHoming(rectF2, rectF, this.isRequestToBaseFitting));
            this.isRequestToBaseFitting = false;
        }
        return iMGHoming;
    }

    public <S extends IMGSticker> void addSticker(S s) {
        if (s != null) {
            moveToForeground(s);
        }
    }

    public void addPath(IMGPath iMGPath, float f, float f2) {
        if (iMGPath != null) {
            float scale = 1.0f / getScale();
            this.M.setTranslate(f, f2);
            this.M.postRotate(-getRotate(), this.mClipFrame.centerX(), this.mClipFrame.centerY());
            f = this.M;
            f2 = this.mFrame;
            f.postTranslate(-f2.left, -f2.top);
            this.M.postScale(scale, scale);
            iMGPath.transform(this.M);
            f = AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$sticker$core$IMGMode[iMGPath.getMode().ordinal()];
            if (f == Float.MIN_VALUE) {
                this.mDoodles.add(iMGPath);
            } else if (f == 2.8E-45f) {
                iMGPath.setWidth(iMGPath.getWidth() * scale);
                this.mMosaics.add(iMGPath);
            }
        }
    }

    private void moveToForeground(IMGSticker iMGSticker) {
        if (iMGSticker != null) {
            moveToBackground(this.mForeSticker);
            if (iMGSticker.isShowing()) {
                this.mForeSticker = iMGSticker;
                this.mBackStickers.remove(iMGSticker);
            } else {
                iMGSticker.show();
            }
        }
    }

    private void moveToBackground(IMGSticker iMGSticker) {
        if (iMGSticker != null) {
            if (iMGSticker.isShowing()) {
                iMGSticker.dismiss();
            } else {
                if (!this.mBackStickers.contains(iMGSticker)) {
                    this.mBackStickers.add(iMGSticker);
                }
                if (this.mForeSticker == iMGSticker) {
                    this.mForeSticker = null;
                }
            }
        }
    }

    public void stickAll() {
        moveToBackground(this.mForeSticker);
    }

    public void onDismiss(IMGSticker iMGSticker) {
        moveToBackground(iMGSticker);
    }

    public void onShowing(IMGSticker iMGSticker) {
        if (this.mForeSticker != iMGSticker) {
            moveToForeground(iMGSticker);
        }
    }

    public void onRemoveSticker(IMGSticker iMGSticker) {
        if (this.mForeSticker == iMGSticker) {
            this.mForeSticker = null;
        } else {
            this.mBackStickers.remove(iMGSticker);
        }
    }

    public void onWindowChanged(float f, float f2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onWindowChanged: width=");
        stringBuilder.append(f);
        stringBuilder.append(" height=");
        stringBuilder.append(f2);
        Log.i("meme", stringBuilder.toString());
        if (f == 0.0f) {
            return;
        }
        if (f2 != 0.0f) {
            this.mWindow.set(0.0f, 0.0f, f, f2);
            if (this.isInitialHoming) {
                this.M.setTranslate(this.mWindow.centerX() - this.mClipFrame.centerX(), this.mWindow.centerY() - this.mClipFrame.centerY());
                this.M.mapRect(this.mFrame);
                this.M.mapRect(this.mClipFrame);
            } else {
                onInitialHoming(f, f2);
            }
            this.mClipWin.setClipWinSize(f, f2);
        }
    }

    private void onInitialHoming(float f, float f2) {
        this.mFrame.set(0.0f, 0.0f, f, f2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onInitialHoming: mFrame ==> width=");
        stringBuilder.append(f);
        stringBuilder.append(" height=");
        stringBuilder.append(f2);
        Log.i("meme", stringBuilder.toString());
        this.mClipFrame.set(this.mFrame);
        this.mClipWin.setClipWinSize(f, f2);
        if (this.mClipFrame.isEmpty() == null) {
            toBaseHoming();
            this.isInitialHoming = true;
            onInitialHomingDone();
        }
    }

    private void toBaseHoming() {
        if (!this.mClipFrame.isEmpty()) {
            float min = Math.min(this.mWindow.width() / this.mClipFrame.width(), this.mWindow.height() / this.mClipFrame.height());
            this.M.setScale(min, min, this.mClipFrame.centerX(), this.mClipFrame.centerY());
            this.M.postTranslate(this.mWindow.centerX() - this.mClipFrame.centerX(), this.mWindow.centerY() - this.mClipFrame.centerY());
            this.M.mapRect(this.mFrame);
            this.M.mapRect(this.mClipFrame);
        }
    }

    private void onInitialHomingDone() {
        if (this.mMode == IMGMode.CLIP) {
            this.mClipWin.reset(this.mClipFrame, getTargetRotate());
        }
    }

    public void onDrawImage(Canvas canvas) {
        canvas.clipRect(this.mClipWin.isClipping() ? this.mFrame : this.mClipFrame);
        canvas.drawBitmap(this.mImage, null, this.mFrame, null);
    }

    public int onDrawMosaicsPath(Canvas canvas) {
        int saveLayer = canvas.saveLayer(this.mFrame, null, 31);
        if (!isMosaicEmpty()) {
            canvas.save();
            float scale = getScale();
            RectF rectF = this.mFrame;
            canvas.translate(rectF.left, rectF.top);
            canvas.scale(scale, scale);
            for (IMGPath onDrawMosaic : this.mMosaics) {
                onDrawMosaic.onDrawMosaic(canvas, this.mPaint);
            }
            canvas.restore();
        }
        return saveLayer;
    }

    public void onDrawMosaic(Canvas canvas, int i) {
        canvas.drawBitmap(this.mMosaicImage, null, this.mFrame, this.mMosaicPaint);
        canvas.restoreToCount(i);
    }

    public void onDrawDoodles(Canvas canvas) {
        if (!isDoodleEmpty()) {
            canvas.save();
            float scale = getScale();
            RectF rectF = this.mFrame;
            canvas.translate(rectF.left, rectF.top);
            canvas.scale(scale, scale);
            for (IMGPath onDrawDoodle : this.mDoodles) {
                onDrawDoodle.onDrawDoodle(canvas, this.mPaint);
            }
            canvas.restore();
        }
    }

    public void onDrawStickerClip(Canvas canvas) {
        this.M.setRotate(getRotate(), this.mClipFrame.centerX(), this.mClipFrame.centerY());
        this.M.mapRect(this.mTempClipFrame, this.mClipWin.isClipping() ? this.mFrame : this.mClipFrame);
        canvas.clipRect(this.mTempClipFrame);
    }

    public void onDrawStickers(Canvas canvas) {
        if (!this.mBackStickers.isEmpty()) {
            canvas.save();
            for (IMGSticker iMGSticker : this.mBackStickers) {
                if (!iMGSticker.isShowing()) {
                    float x = iMGSticker.getX() + iMGSticker.getPivotX();
                    float y = iMGSticker.getY() + iMGSticker.getPivotY();
                    canvas.save();
                    this.M.setTranslate(iMGSticker.getX(), iMGSticker.getY());
                    this.M.postScale(iMGSticker.getScale(), iMGSticker.getScale(), x, y);
                    this.M.postRotate(iMGSticker.getRotation(), x, y);
                    canvas.concat(this.M);
                    iMGSticker.onSticker(canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public void onDrawShade(Canvas canvas) {
        if (this.mMode == IMGMode.CLIP && this.isSteady) {
            this.mShade.reset();
            Path path = this.mShade;
            RectF rectF = this.mFrame;
            float f = rectF.top - 2.0f;
            float f2 = rectF.right + 2.0f;
            path.addRect(rectF.left - 2.0f, f, f2, rectF.bottom + 2.0f, Direction.CW);
            this.mShade.addRect(this.mClipFrame, Direction.CCW);
            canvas.drawPath(this.mShade, this.mShadePaint);
        }
    }

    public void onDrawClip(Canvas canvas, float f, float f2) {
        if (this.mMode == IMGMode.CLIP) {
            this.mClipWin.onDraw(canvas);
        }
    }

    public void onTouchDown(float f, float f2) {
        this.isSteady = false;
        moveToBackground(this.mForeSticker);
        if (this.mMode == IMGMode.CLIP) {
            this.mAnchor = this.mClipWin.getAnchor(f, f2);
        }
    }

    public void onTouchUp(float f, float f2) {
        if (this.mAnchor != null) {
            this.mAnchor = 0.0f;
        }
    }

    public void onSteady(float f, float f2) {
        this.isSteady = true;
        onClipHoming();
        this.mClipWin.setShowShade(true);
    }

    public IMGHoming onScroll(float f, float f2, float f3, float f4) {
        if (this.mMode == IMGMode.CLIP) {
            this.mClipWin.setShowShade(false);
            Anchor anchor = this.mAnchor;
            if (anchor != null) {
                this.mClipWin.onScroll(anchor, f3, f4);
                f3 = new RectF();
                this.M.setRotate(getRotate(), this.mClipFrame.centerX(), this.mClipFrame.centerY());
                this.M.mapRect(f3, this.mFrame);
                f4 = this.mClipWin.getOffsetFrame(f, f2);
                IMGHoming iMGHoming = new IMGHoming(f, f2, getScale(), getTargetRotate());
                iMGHoming.rConcat(IMGUtils.fillHoming(f4, f3, this.mClipFrame.centerX(), this.mClipFrame.centerY()));
                return iMGHoming;
            }
        }
        return 0.0f;
    }

    public float getTargetRotate() {
        return this.mTargetRotate;
    }

    public void setTargetRotate(float f) {
        this.mTargetRotate = f;
    }

    public void rotate(int i) {
        this.mTargetRotate = (float) (Math.round((this.mRotate + ((float) i)) / 1119092736) * 90);
        this.mClipWin.reset(this.mClipFrame, getTargetRotate());
    }

    public float getRotate() {
        return this.mRotate;
    }

    public void setRotate(float f) {
        this.mRotate = f;
    }

    public float getScale() {
        return (this.mFrame.width() * 1.0f) / ((float) this.mImage.getWidth());
    }

    public void setScale(float f) {
        setScale(f, this.mClipFrame.centerX(), this.mClipFrame.centerY());
    }

    public void setScale(float f, float f2, float f3) {
        onScale(f / getScale(), f2, f3);
    }

    public void onScale(float f, float f2, float f3) {
        if (f != 1.0f) {
            if (Math.max(this.mClipFrame.width(), this.mClipFrame.height()) >= 10000.0f || Math.min(this.mClipFrame.width(), this.mClipFrame.height()) <= 500.0f) {
                f += (1.0f - f) / 2.0f;
            }
            this.M.setScale(f, f, f2, f3);
            this.M.mapRect(this.mFrame);
            this.M.mapRect(this.mClipFrame);
            this.mFrame.contains(this.mClipFrame);
            for (IMGSticker iMGSticker : this.mBackStickers) {
                this.M.mapRect(iMGSticker.getFrame());
                float x = iMGSticker.getX() + iMGSticker.getPivotX();
                float y = iMGSticker.getY() + iMGSticker.getPivotY();
                iMGSticker.addScale(f);
                iMGSticker.setX((iMGSticker.getX() + iMGSticker.getFrame().centerX()) - x);
                iMGSticker.setY((iMGSticker.getY() + iMGSticker.getFrame().centerY()) - y);
            }
        }
    }

    public void onHomingStart(boolean z) {
        this.isAnimCanceled = false;
        this.isDrawClip = true;
    }

    public void onHoming(float f) {
        this.mClipWin.homing(f);
    }

    public boolean onHomingEnd(float f, float f2, boolean z) {
        this.isDrawClip = true;
        if (this.mMode == IMGMode.CLIP) {
            f2 = this.isAnimCanceled ^ Float.MIN_VALUE;
            this.mClipWin.setHoming(false);
            this.mClipWin.setClipping(true);
            this.mClipWin.setResetting(false);
            return f2;
        }
        if (this.isFreezing != null && this.isAnimCanceled == null) {
            setFreezing(false);
        }
        return false;
    }

    public boolean isFreezing() {
        return this.isFreezing;
    }

    private void setFreezing(boolean z) {
        if (z != this.isFreezing) {
            rotateStickers(z ? -getRotate() : getTargetRotate());
            this.isFreezing = z;
        }
    }

    public void onHomingCancel(boolean z) {
        this.isAnimCanceled = true;
        Log.d(TAG, "Homing cancel");
    }

    public void release() {
        Bitmap bitmap = this.mImage;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mImage.recycle();
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        Bitmap bitmap = DEFAULT_IMAGE;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }
}
