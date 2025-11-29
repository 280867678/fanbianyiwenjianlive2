package p477jc.chatinput.emoji;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;

/* renamed from: jc.chatinput.emoji.EmojiDrawable */
/* loaded from: classes.dex */
public class EmojiDrawable extends Drawable {
    private static final Paint paint = new Paint(3);
    private Bitmap bmp;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.bmp;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, getBounds(), paint);
        }
    }

    public void setBitmap(Bitmap bitmap) {
        assertMainThread();
        if (bitmap != null) {
            if (Build.VERSION.SDK_INT < 12 || !bitmap.sameAs(this.bmp)) {
                this.bmp = bitmap;
                invalidateSelf();
            }
        }
    }

    public static void assertMainThread() {
        if (!isMainThread()) {
            throw new AssertionError("Main-thread assertion failed.");
        }
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
