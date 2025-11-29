package com.beloo.widget.chipslayoutmanager.p121c.p122a;

import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.a.g */
/* loaded from: classes.dex */
public class LoggerFactory {
    @NonNull
    /* renamed from: a */
    public IFillLogger m28178a(SparseArray<View> sparseArray) {
        return new FillLogger(sparseArray);
    }
}
