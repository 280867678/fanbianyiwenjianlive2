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
    void mo28162a(@Nullable Parcelable parcelable);

    /* renamed from: a */
    void mo28161a(List<Pair<Rect, View>> list);

    /* renamed from: a */
    void mo28160a(boolean z);

    /* renamed from: a */
    boolean mo28164a();

    /* renamed from: a */
    boolean mo28163a(int i);

    /* renamed from: b */
    void mo28159b();

    /* renamed from: b */
    boolean mo28158b(int i);

    /* renamed from: c */
    int mo28156c(int i);

    @Nullable
    /* renamed from: c */
    Integer mo28157c();

    /* renamed from: d */
    boolean mo28155d();

    /* renamed from: d */
    boolean mo28154d(int i);

    /* renamed from: e */
    Parcelable mo28153e();

    /* renamed from: e */
    void mo28152e(int i);

    /* renamed from: f */
    void mo28150f(int i);
}
