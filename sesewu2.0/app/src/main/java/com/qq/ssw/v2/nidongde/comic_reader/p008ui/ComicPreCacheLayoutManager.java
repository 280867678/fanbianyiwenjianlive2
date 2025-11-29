package com.qq.ssw.v2.nidongde.comic_reader.p008ui;

import android.content.Context;
import android.content.res.Resources;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p703vs.C5964j;

/* compiled from: ComicPreCacheLayoutManager.kt */
/* renamed from: com.qq.ssw.v2.nidongde.comic_reader.ui.ComicPreCacheLayoutManager */
/* loaded from: classes.dex */
public final class ComicPreCacheLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    public final int f2731a;

    public ComicPreCacheLayoutManager(Context context) {
        super(context);
        int i;
        if (canScrollHorizontally()) {
            i = Resources.getSystem().getDisplayMetrics().widthPixels;
        } else {
            i = Resources.getSystem().getDisplayMetrics().heightPixels;
        }
        this.f2731a = i;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void calculateExtraLayoutSpace(RecyclerView.C0149a0 a0Var, int[] iArr) {
        C5964j.m2153e(a0Var, "state");
        C5964j.m2153e(iArr, "extraLayoutSpace");
        int i = this.f2731a;
        iArr[0] = i;
        iArr[1] = i;
    }
}
