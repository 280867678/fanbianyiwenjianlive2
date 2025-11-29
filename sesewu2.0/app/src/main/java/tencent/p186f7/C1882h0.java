package tencent.p186f7;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import tencent.p434n7.C3411a;
import tencent.p434n7.C3413c;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.h0 */
/* loaded from: classes.dex */
public final class C1882h0 extends C3411a implements AbstractC1876f {
    public C1882h0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // tencent.p186f7.AbstractC1876f
    /* renamed from: d */
    public final Account mo8669d() {
        Parcel A = m6826A(2, m6825B());
        Account account = (Account) C3413c.m6823a(A, Account.CREATOR);
        A.recycle();
        return account;
    }
}
