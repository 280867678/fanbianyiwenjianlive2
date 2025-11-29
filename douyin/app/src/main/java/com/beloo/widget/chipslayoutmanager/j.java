package com.beloo.widget.chipslayoutmanager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;

/* compiled from: IScrollingController.java */
/* loaded from: classes.dex */
public interface j {
    int a(int i, RecyclerView.s sVar, RecyclerView.x xVar);

    int a(RecyclerView.x xVar);

    RecyclerView.w a(@NonNull Context context, int i, int i2, AnchorViewState anchorViewState);

    boolean a();

    boolean a(RecyclerView.s sVar, RecyclerView.x xVar);

    int b(int i, RecyclerView.s sVar, RecyclerView.x xVar);

    int b(RecyclerView.x xVar);

    boolean b();

    int c(RecyclerView.x xVar);

    int d(RecyclerView.x xVar);

    int e(RecyclerView.x xVar);

    int f(RecyclerView.x xVar);
}
