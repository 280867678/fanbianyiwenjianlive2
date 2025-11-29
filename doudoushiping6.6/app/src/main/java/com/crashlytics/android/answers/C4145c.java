package com.crashlytics.android.answers;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: com.crashlytics.android.answers.c */
/* loaded from: classes2.dex */
class C4145c {

    /* renamed from: a */
    final C4147e f12120a;

    /* renamed from: b */
    final Map<String, Object> f12121b = new ConcurrentHashMap();

    public C4145c(C4147e eVar) {
        this.f12120a = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56797a(String str, String str2) {
        if (!this.f12120a.m56793a(str, TransferTable.f7663g) && !this.f12120a.m56793a(str2, "value")) {
            m56798a(this.f12120a.m56791a(str), (Object) this.f12120a.m56791a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56799a(String str, Number number) {
        if (!this.f12120a.m56793a(str, TransferTable.f7663g) && !this.f12120a.m56793a(number, "value")) {
            m56798a(this.f12120a.m56791a(str), (Object) number);
        }
    }

    /* renamed from: a */
    void m56798a(String str, Object obj) {
        if (!this.f12120a.m56790a(this.f12121b, str)) {
            this.f12121b.put(str, obj);
        }
    }

    public String toString() {
        return new JSONObject(this.f12121b).toString();
    }
}
