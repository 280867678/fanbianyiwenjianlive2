package com.gen.p060mh.webapp_extensions.matisse.filter;

import android.content.Context;
import com.gen.p060mh.webapp_extensions.matisse.MimeType;
import com.gen.p060mh.webapp_extensions.matisse.internal.entity.IncapableCause;
import com.gen.p060mh.webapp_extensions.matisse.internal.entity.Item;
import java.util.Set;

/* renamed from: com.gen.mh.webapp_extensions.matisse.filter.Filter */
public abstract class Filter {

    /* renamed from: K */
    public static final int f1356K = 1024;
    public static final int MAX = Integer.MAX_VALUE;
    public static final int MIN = 0;

    /* access modifiers changed from: protected */
    public abstract Set<MimeType> constraintTypes();

    public abstract IncapableCause filter(Context context, Item item);

    /* access modifiers changed from: protected */
    public boolean needFiltering(Context context, Item item) {
        for (MimeType mimeType : constraintTypes()) {
            if (mimeType.checkType(context.getContentResolver(), item.getContentUri())) {
                return true;
            }
        }
        return false;
    }
}
