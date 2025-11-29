package com.slzhibo.library.ui.view.sticker.core.util;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.slzhibo.library.ui.view.sticker.core.homing.IMGHoming;

public class IMGUtils {
    private static final Matrix M = new Matrix();

    public static int inSampleSize(int i) {
        int i2 = 1;
        for (int i3 = i; i3 > 1; i3 >>= 1) {
            i2 <<= 1;
        }
        return i2 != i ? i2 << 1 : i2;
    }

    private IMGUtils() {
    }

    public static void center(RectF rectF, RectF rectF2) {
        rectF2.offset(rectF.centerX() - rectF2.centerX(), rectF.centerY() - rectF2.centerY());
    }

    public static void fitCenter(RectF rectF, RectF rectF2) {
        fitCenter(rectF, rectF2, 0.0f);
    }

    public static void fitCenter(RectF rectF, RectF rectF2, float f) {
        fitCenter(rectF, rectF2, f, f, f, f);
    }

    public static void fitCenter(RectF rectF, RectF rectF2, float f, float f2, float f3, float f4) {
        if (!rectF.isEmpty()) {
            if (!rectF2.isEmpty()) {
                if (rectF.width() < f + f3) {
                    f = 0.0f;
                    f3 = 0.0f;
                }
                if (rectF.height() < f2 + f4) {
                    f2 = 0.0f;
                    f4 = 0.0f;
                }
                float min = Math.min(((rectF.width() - f) - f3) / rectF2.width(), ((rectF.height() - f2) - f4) / rectF2.height());
                rectF2.set(0.0f, 0.0f, rectF2.width() * min, rectF2.height() * min);
                rectF2.offset((rectF.centerX() + ((f - f3) / 2.0f)) - rectF2.centerX(), (rectF.centerY() + ((f2 - f4) / 2.0f)) - rectF2.centerY());
            }
        }
    }

    public static IMGHoming fitHoming(RectF rectF, RectF rectF2) {
        IMGHoming iMGHoming = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF)) {
            return iMGHoming;
        }
        float f;
        if (rectF2.width() < rectF.width() && rectF2.height() < rectF.height()) {
            iMGHoming.scale = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = M;
        float f2 = iMGHoming.scale;
        matrix.setScale(f2, f2, rectF2.centerX(), rectF2.centerY());
        M.mapRect(rectF3, rectF2);
        if (rectF3.width() < rectF.width()) {
            iMGHoming.x += rectF.centerX() - rectF3.centerX();
        } else {
            rectF2 = rectF3.left;
            f = rectF.left;
            if (rectF2 > f) {
                iMGHoming.x += f - rectF2;
            } else {
                rectF2 = rectF3.right;
                f = rectF.right;
                if (rectF2 < f) {
                    iMGHoming.x += f - rectF2;
                }
            }
        }
        if (rectF3.height() < rectF.height()) {
            iMGHoming.y += rectF.centerY() - rectF3.centerY();
        } else {
            rectF2 = rectF3.top;
            f = rectF.top;
            if (rectF2 > f) {
                iMGHoming.y += f - rectF2;
            } else {
                rectF2 = rectF3.bottom;
                rectF = rectF.bottom;
                if (rectF2 < rectF) {
                    iMGHoming.y += rectF - rectF2;
                }
            }
        }
        return iMGHoming;
    }

    public static IMGHoming fitHoming(RectF rectF, RectF rectF2, float f, float f2) {
        IMGHoming iMGHoming = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF)) {
            return iMGHoming;
        }
        if (rectF2.width() < rectF.width() && rectF2.height() < rectF.height()) {
            iMGHoming.scale = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = M;
        float f3 = iMGHoming.scale;
        matrix.setScale(f3, f3, f, f2);
        M.mapRect(rectF3, rectF2);
        if (rectF3.width() < rectF.width()) {
            iMGHoming.x += rectF.centerX() - rectF3.centerX();
        } else {
            rectF2 = rectF3.left;
            f = rectF.left;
            if (rectF2 > f) {
                iMGHoming.x += f - rectF2;
            } else {
                rectF2 = rectF3.right;
                f = rectF.right;
                if (rectF2 < f) {
                    iMGHoming.x += f - rectF2;
                }
            }
        }
        if (rectF3.height() < rectF.height()) {
            iMGHoming.y += rectF.centerY() - rectF3.centerY();
        } else {
            rectF2 = rectF3.top;
            f = rectF.top;
            if (rectF2 > f) {
                iMGHoming.y += f - rectF2;
            } else {
                rectF2 = rectF3.bottom;
                rectF = rectF.bottom;
                if (rectF2 < rectF) {
                    iMGHoming.y += rectF - rectF2;
                }
            }
        }
        return iMGHoming;
    }

    public static IMGHoming fitHoming(RectF rectF, RectF rectF2, boolean z) {
        IMGHoming iMGHoming = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF) && !z) {
            return iMGHoming;
        }
        float f;
        if (z || (rectF2.width() < rectF.width() && rectF2.height() < rectF.height())) {
            iMGHoming.scale = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        z = new RectF();
        Matrix matrix = M;
        float f2 = iMGHoming.scale;
        matrix.setScale(f2, f2, rectF2.centerX(), rectF2.centerY());
        M.mapRect(z, rectF2);
        if (z.width() < rectF.width()) {
            iMGHoming.x += rectF.centerX() - z.centerX();
        } else {
            rectF2 = z.left;
            f = rectF.left;
            if (rectF2 > f) {
                iMGHoming.x += f - rectF2;
            } else {
                rectF2 = z.right;
                f = rectF.right;
                if (rectF2 < f) {
                    iMGHoming.x += f - rectF2;
                }
            }
        }
        if (z.height() < rectF.height()) {
            iMGHoming.y += rectF.centerY() - z.centerY();
        } else {
            rectF2 = z.top;
            f = rectF.top;
            if (rectF2 > f) {
                iMGHoming.y += f - rectF2;
            } else {
                rectF2 = z.bottom;
                rectF = rectF.bottom;
                if (rectF2 < rectF) {
                    iMGHoming.y += rectF - rectF2;
                }
            }
        }
        return iMGHoming;
    }

    public static IMGHoming fillHoming(RectF rectF, RectF rectF2) {
        IMGHoming iMGHoming = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF)) {
            return iMGHoming;
        }
        if (rectF2.width() < rectF.width() || rectF2.height() < rectF.height()) {
            iMGHoming.scale = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = M;
        float f = iMGHoming.scale;
        matrix.setScale(f, f, rectF2.centerX(), rectF2.centerY());
        M.mapRect(rectF3, rectF2);
        rectF2 = rectF3.left;
        float f2 = rectF.left;
        if (rectF2 > f2) {
            iMGHoming.x += f2 - rectF2;
        } else {
            rectF2 = rectF3.right;
            f2 = rectF.right;
            if (rectF2 < f2) {
                iMGHoming.x += f2 - rectF2;
            }
        }
        rectF2 = rectF3.top;
        f2 = rectF.top;
        if (rectF2 > f2) {
            iMGHoming.y += f2 - rectF2;
        } else {
            rectF2 = rectF3.bottom;
            rectF = rectF.bottom;
            if (rectF2 < rectF) {
                iMGHoming.y += rectF - rectF2;
            }
        }
        return iMGHoming;
    }

    public static IMGHoming fillHoming(RectF rectF, RectF rectF2, float f, float f2) {
        IMGHoming iMGHoming = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF2.contains(rectF)) {
            return iMGHoming;
        }
        if (rectF2.width() < rectF.width() || rectF2.height() < rectF.height()) {
            iMGHoming.scale = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        }
        RectF rectF3 = new RectF();
        Matrix matrix = M;
        float f3 = iMGHoming.scale;
        matrix.setScale(f3, f3, f, f2);
        M.mapRect(rectF3, rectF2);
        rectF2 = rectF3.left;
        f = rectF.left;
        if (rectF2 > f) {
            iMGHoming.x += f - rectF2;
        } else {
            rectF2 = rectF3.right;
            f = rectF.right;
            if (rectF2 < f) {
                iMGHoming.x += f - rectF2;
            }
        }
        rectF2 = rectF3.top;
        f = rectF.top;
        if (rectF2 > f) {
            iMGHoming.y += f - rectF2;
        } else {
            rectF2 = rectF3.bottom;
            rectF = rectF.bottom;
            if (rectF2 < rectF) {
                iMGHoming.y += rectF - rectF2;
            }
        }
        return iMGHoming;
    }

    public static IMGHoming fill(RectF rectF, RectF rectF2) {
        IMGHoming iMGHoming = new IMGHoming(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF.equals(rectF2)) {
            return iMGHoming;
        }
        iMGHoming.scale = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        RectF rectF3 = new RectF();
        Matrix matrix = M;
        float f = iMGHoming.scale;
        matrix.setScale(f, f, rectF2.centerX(), rectF2.centerY());
        M.mapRect(rectF3, rectF2);
        iMGHoming.x += rectF.centerX() - rectF3.centerX();
        iMGHoming.y += rectF.centerY() - rectF3.centerY();
        return iMGHoming;
    }

    public static void rectFill(RectF rectF, RectF rectF2) {
        if (!rectF.equals(rectF2)) {
            float max = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
            M.setScale(max, max, rectF2.centerX(), rectF2.centerY());
            M.mapRect(rectF2);
            max = rectF2.left;
            float f = rectF.left;
            if (max > f) {
                rectF2.left = f;
            } else {
                max = rectF2.right;
                f = rectF.right;
                if (max < f) {
                    rectF2.right = f;
                }
            }
            max = rectF2.top;
            f = rectF.top;
            if (max > f) {
                rectF2.top = f;
            } else {
                max = rectF2.bottom;
                rectF = rectF.bottom;
                if (max < rectF) {
                    rectF2.bottom = rectF;
                }
            }
        }
    }
}
