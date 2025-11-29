package com.niming.baseadapter;

import android.view.View;

/* renamed from: com.niming.baseadapter.h */
/* loaded from: classes2.dex */
public interface IHeaderFooter {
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
