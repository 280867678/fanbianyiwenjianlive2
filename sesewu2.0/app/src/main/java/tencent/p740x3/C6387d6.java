package tencent.p740x3;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: tencent.x3.d6 */
/* loaded from: classes.dex */
public final class C6387d6 extends AbstractC6601t6 {

    /* renamed from: b */
    public final String f24192b;

    /* renamed from: c */
    public final boolean f24193c;

    public C6387d6(String str, boolean z) {
        this.f24192b = str;
        this.f24193c = z;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        if (!TextUtils.isEmpty(this.f24192b)) {
            a.put("fl.notification.key", this.f24192b);
        }
        a.put("fl.notification.enabled", this.f24193c);
        return a;
    }
}
