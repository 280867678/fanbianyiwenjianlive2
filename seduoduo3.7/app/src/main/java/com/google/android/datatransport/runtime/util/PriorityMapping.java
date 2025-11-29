package com.google.android.datatransport.runtime.util;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.datatransport.Priority;
import java.util.EnumMap;

/* loaded from: classes.dex */
public final class PriorityMapping {

    /* renamed from: a */
    public static SparseArray<Priority> f13693a = new SparseArray<>();

    /* renamed from: b */
    public static EnumMap<Priority, Integer> f13694b = new EnumMap<>(Priority.class);

    static {
        f13694b.put((EnumMap<Priority, Integer>) Priority.DEFAULT, (Priority) 0);
        f13694b.put((EnumMap<Priority, Integer>) Priority.VERY_LOW, (Priority) 1);
        f13694b.put((EnumMap<Priority, Integer>) Priority.HIGHEST, (Priority) 2);
        for (Priority priority : f13694b.keySet()) {
            f13693a.append(f13694b.get(priority).intValue(), priority);
        }
    }

    @NonNull
    /* renamed from: a */
    public static Priority m30822a(int i) {
        Priority priority = f13693a.get(i);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }

    /* renamed from: a */
    public static int m30821a(@NonNull Priority priority) {
        Integer num = f13694b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }
}
