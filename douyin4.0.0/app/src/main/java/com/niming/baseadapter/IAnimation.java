package com.niming.baseadapter;

import androidx.recyclerview.widget.RecyclerView;
import com.niming.baseadapter.p289a.AbstractC5109b;

/* renamed from: com.niming.baseadapter.g */
/* loaded from: classes2.dex */
public interface IAnimation {
    void addLoadAnimation(RecyclerView.AbstractC0959t tVar);

    void cancelLoadAnimation();

    void enableLoadAnimation();

    void enableLoadAnimation(long j, AbstractC5109b bVar);

    void setOnlyOnce(boolean z);
}
