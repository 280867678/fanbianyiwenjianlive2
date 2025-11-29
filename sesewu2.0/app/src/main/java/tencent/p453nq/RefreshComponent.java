package tencent.p453nq;

import android.view.View;
import tencent.p484oq.SpinnerStyle;
import tencent.p546qq.OnStateChangedListener;

/* renamed from: tencent.nq.a */
/* loaded from: classes.dex */
public interface RefreshComponent extends OnStateChangedListener {
    /* renamed from: a */
    void mo6711a(RefreshLayout fVar, int i, int i2);

    /* renamed from: c */
    void mo6710c(float f, int i, int i2);

    /* renamed from: d */
    int mo6709d(RefreshLayout fVar, boolean z);

    /* renamed from: e */
    void mo6708e(boolean z, float f, int i, int i2, int i3);

    /* renamed from: f */
    void mo6707f(RefreshKernel eVar, int i, int i2);

    /* renamed from: g */
    boolean mo6706g();

    SpinnerStyle getSpinnerStyle();

    View getView();

    /* renamed from: i */
    void mo6705i(RefreshLayout fVar, int i, int i2);

    void setPrimaryColors(int... iArr);
}
