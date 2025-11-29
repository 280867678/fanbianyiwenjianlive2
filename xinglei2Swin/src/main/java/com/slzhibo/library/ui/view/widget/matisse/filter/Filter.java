package com.slzhibo.library.ui.view.widget.matisse.filter;

import android.content.Context;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import java.util.Set;

public abstract class Filter {
    public static final int K = 1024;
    public static final int MAX = Integer.MAX_VALUE;
    public static final int MIN = 0;

    protected abstract Set<MimeType> constraintTypes();

    public abstract IncapableCause filter(Context context, Item item);

    protected boolean needFiltering(Context context, Item item) {
        for (MimeType checkType : constraintTypes()) {
            if (checkType.checkType(context.getContentResolver(), item.getContentUri())) {
                return true;
            }
        }
        return null;
    }
}
