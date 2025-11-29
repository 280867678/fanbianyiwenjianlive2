package tencent.p740x3;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: tencent.x3.c4 */
/* loaded from: classes.dex */
public final class C6368c4 extends AbstractC6601t6 {

    /* renamed from: b */
    public final String f24157b;

    /* renamed from: c */
    public final String f24158c;

    public C6368c4(String str, String str2) {
        this.f24157b = str == null ? "" : str;
        this.f24158c = str2 == null ? "" : str2;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        if (!TextUtils.isEmpty(this.f24157b)) {
            a.put("fl.language", this.f24157b);
        }
        if (!TextUtils.isEmpty(this.f24158c)) {
            a.put("fl.country", this.f24158c);
        }
        return a;
    }
}
