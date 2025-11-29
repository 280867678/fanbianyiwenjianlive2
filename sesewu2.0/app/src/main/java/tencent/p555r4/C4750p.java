package tencent.p555r4;

import android.database.Cursor;
import tencent.p214g4.Encoding;
import tencent.p555r4.SQLiteEventStore;

/* compiled from: lambda */
/* renamed from: tencent.r4.p */
/* loaded from: classes.dex */
public final /* synthetic */ class C4750p implements SQLiteEventStore.AbstractC4739b {

    /* renamed from: a */
    public static final /* synthetic */ C4750p f18542a = new C4750p();

    @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
    public final Object apply(Object obj) {
        Encoding aVar = SQLiteEventStore.f18501f;
        return Boolean.valueOf(((Cursor) obj).getCount() > 0);
    }
}
