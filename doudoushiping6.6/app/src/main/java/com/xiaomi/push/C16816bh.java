package com.xiaomi.push;

import android.content.Context;
import android.database.Cursor;
import com.xiaomi.push.C16821bm;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.bh */
/* loaded from: classes3.dex */
public class C16816bh extends C16821bm.AbstractC16823b<Long> {

    /* renamed from: a */
    private long f52795a = 0;

    /* renamed from: d */
    private String f52796d;

    public C16816bh(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i, String str6) {
        super(str, list, str2, strArr, str3, str4, str5, i);
        this.f52796d = str6;
    }

    /* renamed from: a */
    public static C16816bh m21302a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("count(*)");
        return new C16816bh(str, arrayList, null, null, null, null, null, 0, "job to get count of all message");
    }

    /* renamed from: a */
    public Long mo21280b(Context context, Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // com.xiaomi.push.C16821bm.AbstractRunnableC16822a
    /* renamed from: a */
    public Object mo21288a() {
        return Long.valueOf(this.f52795a);
    }

    @Override // com.xiaomi.push.C16821bm.AbstractC16823b
    /* renamed from: a */
    public void mo21281a(Context context, List<Long> list) {
        if (context != null && list != null && list.size() > 0) {
            this.f52795a = list.get(0).longValue();
        }
    }
}
