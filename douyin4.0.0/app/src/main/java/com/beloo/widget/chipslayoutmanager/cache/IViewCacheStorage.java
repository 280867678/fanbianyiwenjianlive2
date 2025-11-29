package com.beloo.widget.chipslayoutmanager.cache;

import android.graphics.Rect;
import android.os.Parcelable;
import android.util.Pair;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.cache.a */
/* loaded from: classes.dex */
public interface IViewCacheStorage {
    /* renamed from: a */
    void mo32011a(@Nullable Parcelable parcelable);

    /* renamed from: a */
    void mo32010a(List<Pair<Rect, View>> list);

    /* renamed from: a */
    void mo32009a(boolean z);

    /* renamed from: a */
    boolean mo32013a();

    /* renamed from: a */
    boolean mo32012a(int i);

    /* renamed from: b */
    void mo32008b();

    /* renamed from: b */
    boolean mo32007b(int i);

    /* renamed from: c */
    int mo32005c(int i);

    @Nullable
    /* renamed from: c */
    Integer mo32006c();

    /* renamed from: d */
    boolean mo32004d();

    /* renamed from: d */
    boolean mo32003d(int i);

    /* renamed from: e */
    Parcelable mo32002e();

    /* renamed from: e */
    void mo32001e(int i);

    /* renamed from: f */
    void mo31999f(int i);
}
