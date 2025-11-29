package com.xiaomi.push;

import android.content.Context;
import android.database.Cursor;
import com.xiaomi.push.C6369cg;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.cb */
/* loaded from: classes2.dex */
public class C6364cb extends C6369cg.AbstractC6371b<Long> {

    /* renamed from: a */
    private long f24138a = 0;

    /* renamed from: a */
    private String f24139a;

    public C6364cb(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i, String str6) {
        super(str, list, str2, strArr, str3, str4, str5, i);
        this.f24139a = str6;
    }

    /* renamed from: a */
    public static C6364cb m2426a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("count(*)");
        return new C6364cb(str, arrayList, null, null, null, null, null, 0, "job to get count of all message");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xiaomi.push.C6369cg.AbstractC6371b
    /* renamed from: a */
    public Long mo2404a(Context context, Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // com.xiaomi.push.C6369cg.AbstractC6371b, com.xiaomi.push.C6369cg.AbstractRunnableC6370a
    /* renamed from: a */
    public Object mo2405a() {
        return Long.valueOf(this.f24138a);
    }

    @Override // com.xiaomi.push.C6369cg.AbstractC6371b
    /* renamed from: a */
    public void mo2403a(Context context, List<Long> list) {
        if (context != null && list != null && list.size() > 0) {
            this.f24138a = list.get(0).longValue();
        }
    }
}
