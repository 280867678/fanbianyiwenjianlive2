package com.scwang.smartrefresh.layout.p392a;

import android.view.View;
import com.scwang.smartrefresh.layout.p393b.SpinnerStyle;
import com.scwang.smartrefresh.layout.p396e.OnStateChangedListener;

/* renamed from: com.scwang.smartrefresh.layout.a.g */
/* loaded from: classes.dex */
public interface RefreshInternal extends OnStateChangedListener {
    /* renamed from: a */
    int mo6459a(RefreshLayout iVar, boolean z);

    /* renamed from: a */
    void mo6465a(float f, int i, int i2);

    /* renamed from: a */
    void mo6503a(RefreshKernel hVar, int i, int i2);

    /* renamed from: a */
    void mo6461a(RefreshLayout iVar, int i, int i2);

    /* renamed from: a */
    void mo6458a(boolean z, float f, int i, int i2, int i3);

    /* renamed from: a */
    boolean mo6466a();

    /* renamed from: b */
    void mo6470b(RefreshLayout iVar, int i, int i2);

    SpinnerStyle getSpinnerStyle();

    View getView();

    void setPrimaryColors(int... iArr);
}
