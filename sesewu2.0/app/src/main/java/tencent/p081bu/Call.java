package tencent.p081bu;

import tencent.p332jt.Request;

/* renamed from: tencent.bu.d */
/* loaded from: classes.dex */
public interface Call<T> extends Cloneable {
    /* renamed from: S */
    Response<T> mo9580S();

    /* renamed from: T */
    Call<T> mo9579T();

    /* renamed from: W */
    Request mo9578W();

    /* renamed from: a0 */
    void mo9576a0(Callback<T> fVar);

    void cancel();

    /* renamed from: d0 */
    boolean mo9573d0();
}
