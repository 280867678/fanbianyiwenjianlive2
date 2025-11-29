package com.beloo.widget.chipslayoutmanager.cache;

import android.graphics.Rect;
import android.os.Parcelable;
import android.util.Pair;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.List;

/* compiled from: IViewCacheStorage.java */
/* loaded from: classes.dex */
public interface a {
    @Nullable
    Integer a();

    void a(@Nullable Parcelable parcelable);

    void a(List<Pair<Rect, View>> list);

    void a(boolean z);

    boolean a(int i);

    void b(int i);

    boolean b();

    int c(int i);

    Parcelable c();

    void d();

    boolean d(int i);

    boolean e();

    boolean e(int i);

    void f(int i);
}
