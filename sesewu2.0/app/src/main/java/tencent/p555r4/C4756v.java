package tencent.p555r4;

import android.database.Cursor;
import tencent.p555r4.SQLiteEventStore;

/* compiled from: lambda */
/* renamed from: tencent.r4.v */
/* loaded from: classes.dex */
public final /* synthetic */ class C4756v implements SQLiteEventStore.AbstractC4739b {

    /* renamed from: a */
    public static final /* synthetic */ C4756v f18548a = new C4756v();

    @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
    public final Object apply(Object obj) {
        return Boolean.valueOf(((Cursor) obj).moveToNext());
    }
}
