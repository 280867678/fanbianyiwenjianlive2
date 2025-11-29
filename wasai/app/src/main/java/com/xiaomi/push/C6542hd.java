package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6699bm;
import com.xiaomi.push.service.C6700bn;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hd */
/* loaded from: classes2.dex */
public class C6542hd {

    /* renamed from: a */
    private static volatile C6542hd f24838a;

    /* renamed from: a */
    private final Context f24839a;

    /* renamed from: a */
    private Map<String, AbstractC6543he> f24840a = new HashMap();

    private C6542hd(Context context) {
        this.f24839a = context;
    }

    /* renamed from: a */
    public static C6542hd m1648a(Context context) {
        if (context == null) {
            AbstractC6188c.m3163d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (f24838a == null) {
            synchronized (C6542hd.class) {
                if (f24838a == null) {
                    f24838a = new C6542hd(context);
                }
            }
        }
        return f24838a;
    }

    /* renamed from: a */
    private boolean m1644a(String str, String str2, String str3, String str4, long j, String str5) {
        C6548hj hjVar = new C6548hj();
        hjVar.m1608d(str3);
        hjVar.m1612c(str4);
        hjVar.m1627a(j);
        hjVar.m1616b(str5);
        hjVar.m1621a(true);
        hjVar.m1624a("push_sdk_channel");
        hjVar.m1605e(str2);
        return m1646a(hjVar, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC6543he m1650a() {
        AbstractC6543he heVar = this.f24840a.get("UPLOADER_PUSH_CHANNEL");
        if (heVar != null) {
            return heVar;
        }
        AbstractC6543he heVar2 = this.f24840a.get("UPLOADER_HTTP");
        if (heVar2 != null) {
            return heVar2;
        }
        return null;
    }

    /* renamed from: a */
    Map<String, AbstractC6543he> m1649a() {
        return this.f24840a;
    }

    /* renamed from: a */
    public void m1647a(AbstractC6543he heVar, String str) {
        if (heVar == null) {
            AbstractC6188c.m3163d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            AbstractC6188c.m3163d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m1649a().put(str, heVar);
        }
    }

    /* renamed from: a */
    public boolean m1646a(C6548hj hjVar, String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC6188c.m3173a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        } else if (C6699bm.m567a(hjVar, false)) {
            return false;
        } else {
            if (TextUtils.isEmpty(hjVar.m1610d())) {
                hjVar.m1603f(C6699bm.m569a());
            }
            hjVar.m1601g(str);
            C6700bn.m562a(this.f24839a, hjVar);
            return true;
        }
    }

    /* renamed from: a */
    public boolean m1645a(String str, String str2, long j, String str3) {
        return m1644a(this.f24839a.getPackageName(), this.f24839a.getPackageName(), str, str2, j, str3);
    }
}
