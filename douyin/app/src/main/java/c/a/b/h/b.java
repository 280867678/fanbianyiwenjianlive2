package c.a.b.h;

import android.text.TextUtils;
import com.alipay.sdk.util.e;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f2622a;

    /* renamed from: b  reason: collision with root package name */
    private final String f2623b;

    public b(String str, String str2) {
        this.f2622a = str;
        this.f2623b = str2;
    }

    public String a() {
        return this.f2622a;
    }

    public String b() {
        return this.f2623b;
    }

    public JSONObject c() {
        if (TextUtils.isEmpty(this.f2623b)) {
            return null;
        }
        try {
            return new JSONObject(this.f2623b);
        } catch (Exception e) {
            e.a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f2622a, this.f2623b);
    }
}
