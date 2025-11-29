package com.niming.baseadapter;

import androidx.recyclerview.widget.RecyclerView;
import com.niming.baseadapter.p266a.BaseAnimation;

/* renamed from: com.niming.baseadapter.g */
/* loaded from: classes2.dex */
public interface IAnimation {
    void addLoadAnimation(RecyclerView.AbstractC0832u uVar);

    void cancelLoadAnimation();

    void enableLoadAnimation();

    void enableLoadAnimation(long j, BaseAnimation bVar);

    void setOnlyOnce(boolean z);
}
