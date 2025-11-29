package tencent.p558r7;

import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.y9 */
/* loaded from: classes.dex */
public final class C5062y9 implements AbstractC4793c4 {

    /* renamed from: a */
    public final /* synthetic */ String f19563a;

    /* renamed from: b */
    public final /* synthetic */ C4859ha f19564b;

    public C5062y9(C4859ha haVar, String str) {
        this.f19564b = haVar;
        this.f19563a = str;
    }

    /* JADX WARN: Finally extract failed */
    @Override // tencent.p558r7.AbstractC4793c4
    /* renamed from: a */
    public final void mo3903a(String str, int i, Throwable th, byte[] bArr, Map map) {
        C4908m mVar;
        long longValue;
        C4859ha haVar = this.f19564b;
        haVar.mo4177a().mo4266h();
        haVar.m4210g();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                haVar.f18923t = false;
                haVar.m4228B();
            }
        }
        List<Long> list = haVar.f18927x;
        Objects.requireNonNull(list, "null reference");
        haVar.f18927x = null;
        if (i != 200) {
            if (i == 204) {
                i = 204;
            }
            haVar.mo4174d().f19586n.m3907c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            C4889k4 k4Var = haVar.f18912i.f18769k;
            Objects.requireNonNull((C2384c) haVar.mo4172f());
            k4Var.m4118b(System.currentTimeMillis());
            if (i != 503 || i == 429) {
                C4889k4 k4Var2 = haVar.f18912i.f18767i;
                Objects.requireNonNull((C2384c) haVar.mo4172f());
                k4Var2.m4118b(System.currentTimeMillis());
            }
            C4908m mVar2 = haVar.f18906c;
            C4859ha.m4221I(mVar2);
            mVar2.m4073Q(list);
            haVar.m4226D();
        }
        if (th == null) {
            try {
                C4889k4 k4Var3 = haVar.f18912i.f18768j;
                Objects.requireNonNull((C2384c) haVar.mo4172f());
                k4Var3.m4118b(System.currentTimeMillis());
                haVar.f18912i.f18769k.m4118b(0L);
                haVar.m4226D();
                haVar.mo4174d().f19586n.m3907c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                C4908m mVar3 = haVar.f18906c;
                C4859ha.m4221I(mVar3);
                mVar3.m4075O();
            } catch (SQLiteException e) {
                haVar.mo4174d().f19578f.m3908b("Database error while trying to delete uploaded bundles", e);
                Objects.requireNonNull((C2384c) haVar.mo4172f());
                haVar.f18918o = SystemClock.elapsedRealtime();
                haVar.mo4174d().f19586n.m3908b("Disable upload, time", Long.valueOf(haVar.f18918o));
            }
            try {
                for (Long l : list) {
                    try {
                        mVar = haVar.f18906c;
                        C4859ha.m4221I(mVar);
                        longValue = l.longValue();
                        mVar.mo4266h();
                        mVar.m3916i();
                    } catch (SQLiteException e2) {
                        List list2 = haVar.f18928y;
                        if (list2 == null || !list2.contains(l)) {
                            throw e2;
                        }
                    }
                    try {
                        if (mVar.m4089A().delete("queue", "rowid=?", new String[]{String.valueOf(longValue)}) != 1) {
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                            break;
                        }
                    } catch (SQLiteException e3) {
                        mVar.f18755a.mo4174d().f19578f.m3908b("Failed to delete a bundle in a queue table", e3);
                        throw e3;
                        break;
                    }
                }
                C4908m mVar4 = haVar.f18906c;
                C4859ha.m4221I(mVar4);
                mVar4.m4070m();
                C4908m mVar5 = haVar.f18906c;
                C4859ha.m4221I(mVar5);
                mVar5.m4074P();
                haVar.f18928y = null;
                C4829f4 f4Var = haVar.f18905b;
                C4859ha.m4221I(f4Var);
                if (!f4Var.m4268l() || !haVar.m4224F()) {
                    haVar.f18929z = -1L;
                    haVar.m4226D();
                } else {
                    haVar.m4196u();
                }
                haVar.f18918o = 0L;
            } catch (Throwable th2) {
                C4908m mVar6 = haVar.f18906c;
                C4859ha.m4221I(mVar6);
                mVar6.m4074P();
                throw th2;
            }
        }
        haVar.mo4174d().f19586n.m3907c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
        C4889k4 k4Var4 = haVar.f18912i.f18769k;
        Objects.requireNonNull((C2384c) haVar.mo4172f());
        k4Var4.m4118b(System.currentTimeMillis());
        if (i != 503) {
        }
        C4889k4 k4Var22 = haVar.f18912i.f18767i;
        Objects.requireNonNull((C2384c) haVar.mo4172f());
        k4Var22.m4118b(System.currentTimeMillis());
        C4908m mVar22 = haVar.f18906c;
        C4859ha.m4221I(mVar22);
        mVar22.m4073Q(list);
        haVar.m4226D();
    }
}
