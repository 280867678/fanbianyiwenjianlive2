package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.NativeBitmapFactory;
import java.lang.reflect.Array;

public class DrawingCacheHolder {
    public Bitmap bitmap;
    public Bitmap[][] bitmapArray;
    public Canvas canvas;
    public boolean drawn;
    public Object extra;
    public int height;
    private int mDensity;
    public int width;

    public void buildCache(int i, int i2, int i3, boolean z, int i4) {
        Object obj = 1;
        if (z) {
            if (i == this.width && i2 == this.height) {
                if (obj != null) {
                    z = this.bitmap;
                    if (z) {
                        z.eraseColor(0);
                        this.canvas.setBitmap(this.bitmap);
                        recycleBitmapArray();
                        return;
                    }
                }
                if (this.bitmap) {
                    recycle();
                }
                this.width = i;
                this.height = i2;
                z = Config.ARGB_4444;
                if (i4 == 32) {
                    z = Config.ARGB_8888;
                }
                this.bitmap = NativeBitmapFactory.createBitmap(i, i2, z);
                if (i3 > 0) {
                    this.mDensity = i3;
                    this.bitmap.setDensity(i3);
                }
                i = this.canvas;
                if (i == 0) {
                    this.canvas = new Canvas(this.bitmap);
                    this.canvas.setDensity(i3);
                } else {
                    i.setBitmap(this.bitmap);
                }
            }
        } else if (i <= this.width && i2 <= this.height) {
            if (obj != null) {
                z = this.bitmap;
                if (z) {
                    z.eraseColor(0);
                    this.canvas.setBitmap(this.bitmap);
                    recycleBitmapArray();
                    return;
                }
            }
            if (this.bitmap) {
                recycle();
            }
            this.width = i;
            this.height = i2;
            z = Config.ARGB_4444;
            if (i4 == 32) {
                z = Config.ARGB_8888;
            }
            this.bitmap = NativeBitmapFactory.createBitmap(i, i2, z);
            if (i3 > 0) {
                this.mDensity = i3;
                this.bitmap.setDensity(i3);
            }
            i = this.canvas;
            if (i == 0) {
                i.setBitmap(this.bitmap);
            } else {
                this.canvas = new Canvas(this.bitmap);
                this.canvas.setDensity(i3);
            }
        }
        obj = null;
        if (obj != null) {
            z = this.bitmap;
            if (z) {
                z.eraseColor(0);
                this.canvas.setBitmap(this.bitmap);
                recycleBitmapArray();
                return;
            }
        }
        if (this.bitmap) {
            recycle();
        }
        this.width = i;
        this.height = i2;
        z = Config.ARGB_4444;
        if (i4 == 32) {
            z = Config.ARGB_8888;
        }
        this.bitmap = NativeBitmapFactory.createBitmap(i, i2, z);
        if (i3 > 0) {
            this.mDensity = i3;
            this.bitmap.setDensity(i3);
        }
        i = this.canvas;
        if (i == 0) {
            this.canvas = new Canvas(this.bitmap);
            this.canvas.setDensity(i3);
        } else {
            i.setBitmap(this.bitmap);
        }
    }

    public void erase() {
        eraseBitmap(this.bitmap);
        eraseBitmapArray();
    }

    public synchronized void recycle() {
        Bitmap bitmap = this.bitmap;
        this.bitmap = null;
        this.height = 0;
        this.width = 0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        recycleBitmapArray();
        this.extra = null;
    }

    @SuppressLint({"NewApi"})
    public void splitWith(int i, int i2, int i3, int i4) {
        recycleBitmapArray();
        int i5 = this.width;
        if (i5 > 0) {
            int i6 = this.height;
            if (i6 > 0) {
                if (this.bitmap != null) {
                    if (i5 > i3 || i6 > i4) {
                        i = Math.min(i3, i);
                        i2 = Math.min(i4, i2);
                        i3 = this.width;
                        i4 = i3 / i;
                        i3 %= i;
                        i = 1;
                        i4 += i3 == 0 ? 0 : 1;
                        i3 = this.height;
                        i6 = i3 / i2;
                        if (i3 % i2 == 0) {
                            i = 0;
                        }
                        i6 += i;
                        i = this.width / i4;
                        i2 = this.height / i6;
                        Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance(Bitmap.class, new int[]{i6, i4});
                        if (this.canvas == null) {
                            this.canvas = new Canvas();
                            int i7 = this.mDensity;
                            if (i7 > 0) {
                                this.canvas.setDensity(i7);
                            }
                        }
                        Rect rect = new Rect();
                        Rect rect2 = new Rect();
                        for (int i8 = 0; i8 < i6; i8++) {
                            for (int i9 = 0; i9 < i4; i9++) {
                                Bitmap[] bitmapArr2 = bitmapArr[i8];
                                Bitmap createBitmap = NativeBitmapFactory.createBitmap(i, i2, Config.ARGB_8888);
                                bitmapArr2[i9] = createBitmap;
                                int i10 = this.mDensity;
                                if (i10 > 0) {
                                    createBitmap.setDensity(i10);
                                }
                                this.canvas.setBitmap(createBitmap);
                                i10 = i9 * i;
                                int i11 = i8 * i2;
                                rect.set(i10, i11, i10 + i, i11 + i2);
                                rect2.set(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                                this.canvas.drawBitmap(this.bitmap, rect, rect2, null);
                            }
                        }
                        this.canvas.setBitmap(this.bitmap);
                        this.bitmapArray = bitmapArr;
                    }
                }
            }
        }
    }

    private void eraseBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
    }

    private void eraseBitmapArray() {
        if (this.bitmapArray != null) {
            for (int i = 0; i < this.bitmapArray.length; i++) {
                int i2 = 0;
                while (true) {
                    Bitmap[][] bitmapArr = this.bitmapArray;
                    if (i2 >= bitmapArr[i].length) {
                        break;
                    }
                    eraseBitmap(bitmapArr[i][i2]);
                    i2++;
                }
            }
        }
    }

    private void recycleBitmapArray() {
        Bitmap[][] bitmapArr = this.bitmapArray;
        this.bitmapArray = null;
        if (bitmapArr != null) {
            for (int i = 0; i < bitmapArr.length; i++) {
                for (int i2 = 0; i2 < bitmapArr[i].length; i2++) {
                    if (bitmapArr[i][i2] != null) {
                        bitmapArr[i][i2].recycle();
                        bitmapArr[i][i2] = null;
                    }
                }
            }
        }
    }

    public final synchronized boolean draw(Canvas canvas, float f, float f2, Paint paint) {
        if (this.bitmapArray != null) {
            for (int i = 0; i < this.bitmapArray.length; i++) {
                for (int i2 = 0; i2 < this.bitmapArray[i].length; i2++) {
                    Bitmap bitmap = this.bitmapArray[i][i2];
                    if (bitmap != null) {
                        float width = ((float) (bitmap.getWidth() * i2)) + f;
                        if (width <= ((float) canvas.getWidth())) {
                            if (((float) bitmap.getWidth()) + width >= 0.0f) {
                                float height = ((float) (bitmap.getHeight() * i)) + f2;
                                if (height <= ((float) canvas.getHeight())) {
                                    if (((float) bitmap.getHeight()) + height >= 0.0f) {
                                        canvas.drawBitmap(bitmap, width, height, paint);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        } else if (this.bitmap == null) {
            return false;
        } else {
            canvas.drawBitmap(this.bitmap, f, f2, paint);
            return true;
        }
    }
}
