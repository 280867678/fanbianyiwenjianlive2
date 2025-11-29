package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util;

import android.text.TextUtils;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCache;

public class DanmakuUtils {
    public static int getCacheSize(int i, int i2, int i3) {
        return (i * i2) * i3;
    }

    public static boolean willHitInDuration(IDisplayer iDisplayer, BaseDanmaku baseDanmaku, BaseDanmaku baseDanmaku2, long j, long j2) {
        int type = baseDanmaku.getType();
        if (type != baseDanmaku2.getType() || baseDanmaku.isOutside()) {
            return false;
        }
        long actualTime = baseDanmaku2.getActualTime() - baseDanmaku.getActualTime();
        boolean z = true;
        if (actualTime <= 0) {
            return true;
        }
        if (Math.abs(actualTime) < j && baseDanmaku.isTimeOut() == null) {
            if (baseDanmaku2.isTimeOut() == null) {
                if (type != 5) {
                    if (type != 4) {
                        if (checkHitAtTime(iDisplayer, baseDanmaku, baseDanmaku2, j2) == null) {
                            if (checkHitAtTime(iDisplayer, baseDanmaku, baseDanmaku2, baseDanmaku.getActualTime() + baseDanmaku.getDuration()) == null) {
                                z = false;
                            }
                        }
                    }
                }
                return z;
            }
        }
        return false;
    }

    private static boolean checkHitAtTime(IDisplayer iDisplayer, BaseDanmaku baseDanmaku, BaseDanmaku baseDanmaku2, long j) {
        float[] rectAtTime = baseDanmaku.getRectAtTime(iDisplayer, j);
        iDisplayer = baseDanmaku2.getRectAtTime(iDisplayer, j);
        if (rectAtTime != null) {
            if (iDisplayer != null) {
                return checkHit(baseDanmaku.getType(), baseDanmaku2.getType(), rectAtTime, iDisplayer);
            }
        }
        return null;
    }

    private static boolean checkHit(int i, int i2, float[] fArr, float[] fArr2) {
        boolean z = false;
        if (i != i2) {
            return false;
        }
        if (i == 1) {
            if (fArr2[0] < fArr[2]) {
                z = true;
            }
            return z;
        }
        if (i == 6 && fArr2[2] > fArr[0]) {
            z = true;
        }
        return z;
    }

    public static DrawingCache buildDanmakuDrawingCache(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, DrawingCache drawingCache, int i) {
        if (drawingCache == null) {
            drawingCache = new DrawingCache();
        }
        drawingCache.build((int) Math.ceil((double) baseDanmaku.paintWidth), (int) Math.ceil((double) baseDanmaku.paintHeight), iDisplayer.getDensityDpi(), false, i);
        i = drawingCache.get();
        if (i != 0) {
            ((AbsDisplayer) iDisplayer).drawDanmaku(baseDanmaku, i.canvas, 0.0f, 0.0f, true);
            if (iDisplayer.isHardwareAccelerated() != null) {
                i.splitWith(iDisplayer.getWidth(), iDisplayer.getHeight(), iDisplayer.getMaximumCacheWidth(), iDisplayer.getMaximumCacheHeight());
            }
        }
        return drawingCache;
    }

    public static final boolean isDuplicate(BaseDanmaku baseDanmaku, BaseDanmaku baseDanmaku2) {
        boolean z = false;
        if (baseDanmaku == baseDanmaku2) {
            return false;
        }
        baseDanmaku = baseDanmaku.text;
        baseDanmaku2 = baseDanmaku2.text;
        if (baseDanmaku == baseDanmaku2) {
            return true;
        }
        if (!(baseDanmaku == null || baseDanmaku.equals(baseDanmaku2) == null)) {
            z = true;
        }
        return z;
    }

    public static final int compare(BaseDanmaku baseDanmaku, BaseDanmaku baseDanmaku2) {
        if (baseDanmaku == baseDanmaku2) {
            return null;
        }
        int i = -1;
        if (baseDanmaku == null) {
            return -1;
        }
        if (baseDanmaku2 == null) {
            return 1;
        }
        long time = baseDanmaku.getTime() - baseDanmaku2.getTime();
        if (time > 0) {
            return 1;
        }
        if (time < 0) {
            return -1;
        }
        int i2 = baseDanmaku.index - baseDanmaku2.index;
        if (i2 == 0) {
            return baseDanmaku.hashCode() - baseDanmaku.hashCode();
        }
        if (i2 >= 0) {
            i = 1;
        }
        return i;
    }

    public static final boolean isOverSize(IDisplayer iDisplayer, BaseDanmaku baseDanmaku) {
        return (!iDisplayer.isHardwareAccelerated() || (baseDanmaku.paintWidth <= ((float) iDisplayer.getMaximumCacheWidth()) && baseDanmaku.paintHeight <= ((float) iDisplayer.getMaximumCacheHeight()))) ? null : true;
    }

    public static void fillText(BaseDanmaku baseDanmaku, CharSequence charSequence) {
        baseDanmaku.text = charSequence;
        if (!TextUtils.isEmpty(charSequence)) {
            charSequence = charSequence.toString();
            Object obj = BaseDanmaku.DANMAKU_BR_CHAR;
            if (charSequence.contains(obj) != null) {
                charSequence = String.valueOf(baseDanmaku.text).split(obj, -1);
                if (charSequence.length > 1) {
                    baseDanmaku.lines = charSequence;
                }
            }
        }
    }
}
