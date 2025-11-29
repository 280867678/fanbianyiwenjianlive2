package tencent.p558r7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import tencent.p465o7.C3847m0;
import tencent.p465o7.C3877o0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.o3 */
/* loaded from: classes.dex */
public final class C4936o3 extends C3847m0 implements AbstractC4960q3 {
    public C4936o3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: b */
    public final byte[] mo3970b(C5016v vVar, String str) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, vVar);
        A.writeString(str);
        Parcel B = m5981B(9, A);
        byte[] createByteArray = B.createByteArray();
        B.recycle();
        return createByteArray;
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: c */
    public final void mo3969c(C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, saVar);
        m5980C(20, A);
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: h */
    public final void mo3968h(long j, String str, String str2, String str3) {
        Parcel A = m5982A();
        A.writeLong(j);
        A.writeString(str);
        A.writeString(str2);
        A.writeString(str3);
        m5980C(10, A);
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: j */
    public final void mo3967j(Bundle bundle, C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, bundle);
        C3877o0.m5823c(A, saVar);
        m5980C(19, A);
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: k */
    public final List mo3966k(String str, String str2, boolean z, C4991sa saVar) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeString(str2);
        ClassLoader classLoader = C3877o0.f15963a;
        A.writeInt(z ? 1 : 0);
        C3877o0.m5823c(A, saVar);
        Parcel B = m5981B(14, A);
        ArrayList createTypedArrayList = B.createTypedArrayList(C4895ka.CREATOR);
        B.recycle();
        return createTypedArrayList;
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: l */
    public final void mo3965l(C4788c cVar, C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, cVar);
        C3877o0.m5823c(A, saVar);
        m5980C(12, A);
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: m */
    public final List mo3964m(String str, String str2, String str3, boolean z) {
        Parcel A = m5982A();
        A.writeString(null);
        A.writeString(str2);
        A.writeString(str3);
        ClassLoader classLoader = C3877o0.f15963a;
        A.writeInt(z ? 1 : 0);
        Parcel B = m5981B(15, A);
        ArrayList createTypedArrayList = B.createTypedArrayList(C4895ka.CREATOR);
        B.recycle();
        return createTypedArrayList;
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: n */
    public final void mo3963n(C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, saVar);
        m5980C(18, A);
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: q */
    public final String mo3962q(C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, saVar);
        Parcel B = m5981B(11, A);
        String readString = B.readString();
        B.recycle();
        return readString;
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: r */
    public final void mo3961r(C5016v vVar, C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, vVar);
        C3877o0.m5823c(A, saVar);
        m5980C(1, A);
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: t */
    public final List mo3960t(String str, String str2, String str3) {
        Parcel A = m5982A();
        A.writeString(null);
        A.writeString(str2);
        A.writeString(str3);
        Parcel B = m5981B(17, A);
        ArrayList createTypedArrayList = B.createTypedArrayList(C4788c.CREATOR);
        B.recycle();
        return createTypedArrayList;
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: u */
    public final void mo3959u(C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, saVar);
        m5980C(4, A);
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: v */
    public final List mo3958v(String str, String str2, C4991sa saVar) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeString(str2);
        C3877o0.m5823c(A, saVar);
        Parcel B = m5981B(16, A);
        ArrayList createTypedArrayList = B.createTypedArrayList(C4788c.CREATOR);
        B.recycle();
        return createTypedArrayList;
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: x */
    public final void mo3957x(C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, saVar);
        m5980C(6, A);
    }

    @Override // tencent.p558r7.AbstractC4960q3
    /* renamed from: y */
    public final void mo3956y(C4895ka kaVar, C4991sa saVar) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, kaVar);
        C3877o0.m5823c(A, saVar);
        m5980C(2, A);
    }
}
