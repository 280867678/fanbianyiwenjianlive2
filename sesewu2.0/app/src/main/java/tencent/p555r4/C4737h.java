package tencent.p555r4;

import android.database.Cursor;
import android.util.Base64;
import java.util.ArrayList;
import tencent.p214g4.Encoding;
import tencent.p307j4.AutoValue_TransportContext;
import tencent.p307j4.TransportContext;
import tencent.p555r4.SQLiteEventStore;
import tencent.p648u4.PriorityMapping;

/* compiled from: lambda */
/* renamed from: tencent.r4.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C4737h implements SQLiteEventStore.AbstractC4739b {

    /* renamed from: a */
    public static final /* synthetic */ C4737h f18500a = new C4737h();

    @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
    public final Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        Encoding aVar = SQLiteEventStore.f18501f;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            TransportContext.AbstractC2588a a = TransportContext.m7840a();
            a.mo7835b(cursor.getString(1));
            a.mo7834c(PriorityMapping.m3128b(cursor.getInt(2)));
            String string = cursor.getString(3);
            AutoValue_TransportContext.C2583b bVar = (AutoValue_TransportContext.C2583b) a;
            bVar.f11458b = string == null ? null : Base64.decode(string, 0);
            arrayList.add(bVar.mo7836a());
        }
        return arrayList;
    }
}
