package com.tencent.qcloud.tim.uikit.component.gatherimage;

import android.graphics.Bitmap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class MultiImageData {
    static final int maxSize = 9;
    Map<Integer, Bitmap> bitmapMap;
    int defaultImageResId;
    List<Object> imageUrls;

    public MultiImageData() {
    }

    public MultiImageData(int i) {
        this.defaultImageResId = i;
    }

    public MultiImageData(List<Object> list, int i) {
        this.imageUrls = list;
        this.defaultImageResId = i;
    }

    public int getDefaultImageResId() {
        return this.defaultImageResId;
    }

    public void setDefaultImageResId(int i) {
        this.defaultImageResId = i;
    }

    public List<Object> getImageUrls() {
        return this.imageUrls;
    }

    public void setImageUrls(List<Object> list) {
        this.imageUrls = list;
    }

    public void putBitmap(Bitmap bitmap, int i) {
        Map<Integer, Bitmap> map = this.bitmapMap;
        if (map != null) {
            synchronized (map) {
                this.bitmapMap.put(Integer.valueOf(i), bitmap);
            }
            return;
        }
        this.bitmapMap = new HashMap();
        synchronized (this.bitmapMap) {
            this.bitmapMap.put(Integer.valueOf(i), bitmap);
        }
    }

    public Bitmap getBitmap(int i) {
        Bitmap bitmap;
        Map<Integer, Bitmap> map = this.bitmapMap;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            bitmap = this.bitmapMap.get(Integer.valueOf(i));
        }
        return bitmap;
    }

    public int size() {
        List<Object> list = this.imageUrls;
        if (list == null) {
            return 0;
        }
        if (list.size() > 9) {
            return 9;
        }
        return this.imageUrls.size();
    }
}
