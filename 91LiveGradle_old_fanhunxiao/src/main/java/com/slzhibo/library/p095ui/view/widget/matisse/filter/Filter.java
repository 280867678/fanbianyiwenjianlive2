package com.slzhibo.library.p095ui.view.widget.matisse.filter;

import android.content.Context;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.entity.IncapableCause;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.entity.Item;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.filter.Filter */
public abstract class Filter {
    public abstract IncapableCause filter(Context context, Item item);
}
