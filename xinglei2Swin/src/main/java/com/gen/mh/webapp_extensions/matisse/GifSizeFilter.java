package com.gen.mh.webapp_extensions.matisse;

import android.content.Context;
import android.graphics.Point;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.filter.Filter;
import com.gen.mh.webapp_extensions.matisse.internal.entity.IncapableCause;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Item;
import com.gen.mh.webapp_extensions.matisse.internal.utils.PhotoMetadataUtils;
import java.util.Set;

public class GifSizeFilter extends Filter {
    private int mMaxSize;
    private int mMinHeight;
    private int mMinWidth;

    public GifSizeFilter(int i, int i2, int i3) {
        this.mMinWidth = i;
        this.mMinHeight = i2;
        this.mMaxSize = i3;
    }

    public Set<MimeType> constraintTypes() {
        return new GifSizeFilter$1(this);
    }

    public IncapableCause filter(Context context, Item item) {
        if (!needFiltering(context, item)) {
            return null;
        }
        Point bitmapBound = PhotoMetadataUtils.getBitmapBound(context.getContentResolver(), item.getContentUri());
        if (bitmapBound.x >= this.mMinWidth && bitmapBound.y >= this.mMinHeight) {
            if (item.size <= ((long) this.mMaxSize)) {
                return null;
            }
        }
        return new IncapableCause(1, context.getString(R.string.error_gif, new Object[]{Integer.valueOf(this.mMinWidth), String.valueOf(PhotoMetadataUtils.getSizeInMB((long) this.mMaxSize))}));
    }
}
