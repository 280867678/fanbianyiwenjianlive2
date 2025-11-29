package co.tinode.tindroid.widgets.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.text.TextUtils;
import co.tinode.tindroid.C1528R;

/* loaded from: classes2.dex */
public class LetterTileDrawable extends Drawable {
    public static Bitmap DEFAULT_GROUP_AVATAR = null;
    public static Bitmap DEFAULT_PERSON_AVATAR = null;
    public static final int INTRINSIC_SIZE = 128;
    public static final int TYPE_DEFAULT = 1;
    public static final int TYPE_GROUP = 2;
    public static final int TYPE_PERSON = 1;
    public static TypedArray sColorsDark;
    public static TypedArray sColorsLight;
    public static int sDefaultColor;
    public static float sLetterToTileRatio;
    public static int sTileFontColorDark;
    public static int sTileFontColorLight;
    public int mColor;
    public final Paint mPaint;
    public static final Paint sPaint = new Paint();
    public static final Rect sRect = new Rect();
    public static final char[] sFirstChar = new char[1];
    public final String TAG = "LetterTileDrawable";
    public int mContactType = 1;
    public float mScale = 0.7f;
    public float mOffset = 0.0f;
    public boolean mIsCircle = true;
    public Character mLetter = null;
    public int mHashCode = 0;

    public LetterTileDrawable(Context context) {
        Resources resources = context.getResources();
        if (sColorsLight == null) {
            sColorsLight = resources.obtainTypedArray(C1528R.array.ui_letter_tile_colors_light);
            sColorsDark = resources.obtainTypedArray(C1528R.array.ui_letter_tile_colors_dark);
            sDefaultColor = resources.getColor(C1528R.color.ui_grey);
            sTileFontColorLight = resources.getColor(C1528R.color.ui_letter_tile_text_color_light);
            sTileFontColorDark = resources.getColor(C1528R.color.ui_letter_tile_text_color_dark);
            sLetterToTileRatio = 0.75f;
            DEFAULT_PERSON_AVATAR = getBitmapFromVectorDrawable(context, C1528R.C1530drawable.ui_ic_person_white);
            DEFAULT_GROUP_AVATAR = getBitmapFromVectorDrawable(context, C1528R.C1530drawable.ui_ic_group_white);
            sPaint.setTextAlign(Paint.Align.CENTER);
            sPaint.setAntiAlias(true);
        }
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setFilterBitmap(true);
        this.mPaint.setDither(true);
        this.mColor = sDefaultColor;
    }

    private void drawBitmap(Bitmap bitmap, int i, int i2, Canvas canvas) {
        Rect copyBounds = copyBounds();
        int min = (int) ((this.mScale * Math.min(copyBounds.width(), copyBounds.height())) / 2.0f);
        copyBounds.set(copyBounds.centerX() - min, (int) ((copyBounds.centerY() - min) + (this.mOffset * copyBounds.height())), copyBounds.centerX() + min, (int) (copyBounds.centerY() + min + (this.mOffset * copyBounds.height())));
        sRect.set(0, 0, i, i2);
        canvas.drawBitmap(bitmap, sRect, copyBounds, this.mPaint);
    }

    private void drawLetterTile(Canvas canvas) {
        sPaint.setColor(this.mColor);
        sPaint.setAlpha(this.mPaint.getAlpha());
        Rect bounds = getBounds();
        int min = Math.min(bounds.width(), bounds.height());
        if (this.mIsCircle) {
            canvas.drawCircle(bounds.centerX(), bounds.centerY(), min / 2, sPaint);
        } else {
            canvas.drawRect(bounds, sPaint);
        }
        Character ch = this.mLetter;
        if (ch != null) {
            sFirstChar[0] = ch.charValue();
            sPaint.setTextSize(this.mScale * sLetterToTileRatio * min);
            sPaint.getTextBounds(sFirstChar, 0, 1, sRect);
            sPaint.setColor(this.mContactType == 1 ? sTileFontColorDark : sTileFontColorLight);
            canvas.drawText(sFirstChar, 0, 1, bounds.centerX(), (bounds.centerY() + (this.mOffset * bounds.height())) - sRect.exactCenterY(), sPaint);
            return;
        }
        Bitmap bitmapForContactType = getBitmapForContactType(this.mContactType);
        drawBitmap(bitmapForContactType, bitmapForContactType.getWidth(), bitmapForContactType.getHeight(), canvas);
    }

    public static Bitmap getBitmapForContactType(int i) {
        if (i != 1 && i == 2) {
            return DEFAULT_GROUP_AVATAR;
        }
        return DEFAULT_PERSON_AVATAR;
    }

    public static Bitmap getBitmapFromVectorDrawable(Context context, int i) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (Build.VERSION.SDK_INT < 21) {
            drawable = DrawableCompat.wrap(drawable).mutate();
        }
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    private int pickColor() {
        if (this.mHashCode == 0) {
            return sDefaultColor;
        }
        TypedArray typedArray = this.mContactType == 1 ? sColorsDark : sColorsLight;
        return typedArray.getColor(this.mHashCode % typedArray.length(), sDefaultColor);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@AbstractC0208af Canvas canvas) {
        Rect bounds = getBounds();
        if (isVisible() && !bounds.isEmpty()) {
            drawLetterTile(canvas);
        }
    }

    public int getColor() {
        return this.mColor;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return 128;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return 128;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    public LetterTileDrawable setColor(int i) {
        this.mColor = i;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    public LetterTileDrawable setContactTypeAndColor(int i) {
        this.mContactType = i;
        this.mColor = pickColor();
        return this;
    }

    public LetterTileDrawable setIsCircular(boolean z) {
        this.mIsCircle = z;
        return this;
    }

    public LetterTileDrawable setLetter(Character ch) {
        this.mLetter = ch;
        return this;
    }

    public LetterTileDrawable setLetterAndColor(String str, String str2) {
        int i = 0;
        this.mLetter = (str == null || str.length() <= 0) ? null : Character.valueOf(Character.toUpperCase(str.charAt(0)));
        if (!TextUtils.isEmpty(str2)) {
            i = Math.abs(str2.hashCode());
        }
        this.mHashCode = i;
        this.mColor = pickColor();
        return this;
    }

    public LetterTileDrawable setOffset(float f) {
        this.mOffset = Math.min(Math.max(f, -0.5f), 0.5f);
        return this;
    }

    public LetterTileDrawable setScale(float f) {
        this.mScale = f;
        return this;
    }
}
