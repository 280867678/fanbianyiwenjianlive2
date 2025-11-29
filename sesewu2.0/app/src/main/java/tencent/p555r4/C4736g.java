package tencent.p555r4;

import android.database.Cursor;
import java.util.ArrayList;
import tencent.p214g4.Encoding;
import tencent.p555r4.SQLiteEventStore;

/* compiled from: lambda */
/* renamed from: tencent.r4.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C4736g implements SQLiteEventStore.AbstractC4739b {

    /* renamed from: a */
    public static final /* synthetic */ C4736g f18499a = new C4736g();

    @Override // tencent.p555r4.SQLiteEventStore.AbstractC4739b
    public final Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        Encoding aVar = SQLiteEventStore.f18501f;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i += blob.length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr2 = (byte[]) arrayList.get(i3);
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        return bArr;
    }
}
