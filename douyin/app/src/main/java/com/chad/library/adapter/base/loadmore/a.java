package com.chad.library.adapter.base.loadmore;

/* loaded from: classes.dex */
public final /* synthetic */ class a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f4287a = new int[LoadMoreStatus.values().length];

    static {
        f4287a[LoadMoreStatus.Complete.ordinal()] = 1;
        f4287a[LoadMoreStatus.Loading.ordinal()] = 2;
        f4287a[LoadMoreStatus.Fail.ordinal()] = 3;
        f4287a[LoadMoreStatus.End.ordinal()] = 4;
    }
}
