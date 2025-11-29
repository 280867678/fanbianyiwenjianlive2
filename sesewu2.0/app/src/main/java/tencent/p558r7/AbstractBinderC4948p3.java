package tencent.p558r7;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import tencent.p465o7.BinderC3862n0;
import tencent.p465o7.C3877o0;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.p3 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC4948p3 extends BinderC3862n0 implements AbstractC4960q3 {
    public AbstractBinderC4948p3() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // tencent.p465o7.BinderC3862n0
    /* renamed from: A */
    public final boolean mo3975A(int i, Parcel parcel, Parcel parcel2, int i2) {
        ArrayList arrayList;
        boolean z = false;
        switch (i) {
            case 1:
                C5016v vVar = (C5016v) C3877o0.m5825a(parcel, C5016v.CREATOR);
                C4991sa saVar = (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR);
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var = (BinderC4783b6) this;
                Objects.requireNonNull(vVar, "null reference");
                b6Var.m4287C(saVar);
                b6Var.m4288B(new RunnableC4998t5(b6Var, vVar, saVar));
                parcel2.writeNoException();
                break;
            case 2:
                C4895ka kaVar = (C4895ka) C3877o0.m5825a(parcel, C4895ka.CREATOR);
                C4991sa saVar2 = (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR);
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var2 = (BinderC4783b6) this;
                Objects.requireNonNull(kaVar, "null reference");
                b6Var2.m4287C(saVar2);
                b6Var2.m4288B(new RunnableC5034w5(b6Var2, kaVar, saVar2));
                parcel2.writeNoException();
                break;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                C4991sa saVar3 = (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR);
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var3 = (BinderC4783b6) this;
                b6Var3.m4287C(saVar3);
                b6Var3.m4288B(new RunnableC5058y5(b6Var3, saVar3));
                parcel2.writeNoException();
                break;
            case 5:
                C5016v vVar2 = (C5016v) C3877o0.m5825a(parcel, C5016v.CREATOR);
                String readString = parcel.readString();
                parcel.readString();
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var4 = (BinderC4783b6) this;
                Objects.requireNonNull(vVar2, "null reference");
                C5817h0.m2436n(readString);
                b6Var4.m4286D(readString, true);
                b6Var4.m4288B(new RunnableC5010u5(b6Var4, vVar2, readString));
                parcel2.writeNoException();
                break;
            case 6:
                C4991sa saVar4 = (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR);
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var5 = (BinderC4783b6) this;
                b6Var5.m4287C(saVar4);
                b6Var5.m4288B(new RunnableC4974r5(b6Var5, saVar4));
                parcel2.writeNoException();
                break;
            case 7:
                C4991sa saVar5 = (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR);
                if (parcel.readInt() != 0) {
                    z = true;
                }
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var6 = (BinderC4783b6) this;
                b6Var6.m4287C(saVar5);
                String str = saVar5.f19403a;
                Objects.requireNonNull(str, "null reference");
                try {
                    List<C4919ma> list = (List) ((FutureTask) b6Var6.f18720a.mo4177a().m4264p(new CallableC5046x5(b6Var6, str))).get();
                    arrayList = new ArrayList(list.size());
                    for (C4919ma maVar : list) {
                        if (z || !C4943oa.m4017V(maVar.f19112c)) {
                            arrayList.add(new C4895ka(maVar));
                        }
                    }
                } catch (InterruptedException | ExecutionException e) {
                    b6Var6.f18720a.mo4174d().f19578f.m3907c("Failed to get user properties. appId", C5068z3.m3890t(saVar5.f19403a), e);
                    arrayList = null;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                break;
            case 9:
                String readString2 = parcel.readString();
                C3877o0.m5824b(parcel);
                byte[] b = ((BinderC4783b6) this).mo3970b((C5016v) C3877o0.m5825a(parcel, C5016v.CREATOR), readString2);
                parcel2.writeNoException();
                parcel2.writeByteArray(b);
                break;
            case 10:
                long readLong = parcel.readLong();
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                C3877o0.m5824b(parcel);
                ((BinderC4783b6) this).mo3968h(readLong, readString3, readString4, readString5);
                parcel2.writeNoException();
                break;
            case 11:
                C3877o0.m5824b(parcel);
                String q = ((BinderC4783b6) this).mo3962q((C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(q);
                break;
            case 12:
                C3877o0.m5824b(parcel);
                ((BinderC4783b6) this).mo3965l((C4788c) C3877o0.m5825a(parcel, C4788c.CREATOR), (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR));
                parcel2.writeNoException();
                break;
            case 13:
                C4788c cVar = (C4788c) C3877o0.m5825a(parcel, C4788c.CREATOR);
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var7 = (BinderC4783b6) this;
                Objects.requireNonNull(cVar, "null reference");
                Objects.requireNonNull(cVar.f18738c, "null reference");
                C5817h0.m2436n(cVar.f18736a);
                b6Var7.m4286D(cVar.f18736a, true);
                b6Var7.m4288B(new RunnableC4902l5(b6Var7, new C4788c(cVar)));
                parcel2.writeNoException();
                break;
            case 14:
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                ClassLoader classLoader = C3877o0.f15963a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                C3877o0.m5824b(parcel);
                List k = ((BinderC4783b6) this).mo3966k(readString6, readString7, z, (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(k);
                break;
            case 15:
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                ClassLoader classLoader2 = C3877o0.f15963a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                C3877o0.m5824b(parcel);
                List m = ((BinderC4783b6) this).mo3964m(readString8, readString9, readString10, z);
                parcel2.writeNoException();
                parcel2.writeTypedList(m);
                break;
            case 16:
                C3877o0.m5824b(parcel);
                List v = ((BinderC4783b6) this).mo3958v(parcel.readString(), parcel.readString(), (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(v);
                break;
            case 17:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                String readString13 = parcel.readString();
                C3877o0.m5824b(parcel);
                List t = ((BinderC4783b6) this).mo3960t(readString11, readString12, readString13);
                parcel2.writeNoException();
                parcel2.writeTypedList(t);
                break;
            case 18:
                C4991sa saVar6 = (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR);
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var8 = (BinderC4783b6) this;
                C5817h0.m2436n(saVar6.f19403a);
                b6Var8.m4286D(saVar6.f19403a, false);
                b6Var8.m4288B(new RunnableC4962q5(b6Var8, saVar6));
                parcel2.writeNoException();
                break;
            case 19:
                C4991sa saVar7 = (C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR);
                C3877o0.m5824b(parcel);
                BinderC4783b6 b6Var9 = (BinderC4783b6) this;
                b6Var9.m4287C(saVar7);
                String str2 = saVar7.f19403a;
                Objects.requireNonNull(str2, "null reference");
                b6Var9.m4288B(new RunnableC4878j5(b6Var9, str2, (Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR)));
                parcel2.writeNoException();
                break;
            case 20:
                C3877o0.m5824b(parcel);
                ((BinderC4783b6) this).mo3969c((C4991sa) C3877o0.m5825a(parcel, C4991sa.CREATOR));
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
