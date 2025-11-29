package com.niming.baseadapter;

import android.view.View;

/* compiled from: IHeaderFooter.java */
/* loaded from: classes2.dex */
public interface h {
    void addFooterView(View view);

    void addHeaderView(View view);

    View getFooterView();

    View getHeaderView();

    boolean hasFooterView();

    boolean hasHeaderView();

    boolean isFooterView(int i);

    boolean isHeaderView(int i);

    boolean removeFooterView();

    boolean removeHeaderView();
}
