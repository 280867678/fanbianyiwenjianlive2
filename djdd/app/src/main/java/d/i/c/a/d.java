package d.i.c.a;

import android.content.Context;
import android.util.Log;
import com.pgl.sys.ces.b;
import d.i.a.b.f;
import d.i.c.a.a.a;
import d.i.c.a.c.c;
import java.util.Calendar;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private a f9558a;

    /* renamed from: b  reason: collision with root package name */
    private Context f9559b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, a aVar) {
        this.f9558a = aVar;
        this.f9559b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb;
        b bVar;
        String str;
        byte[] bArr;
        String valueOf = String.valueOf(System.currentTimeMillis());
        try {
            try {
                str = d.i.a.a.a.b() + "/v1/getInfoPgl";
                long j2 = 0;
                long timeInMillis = b.a().f5541a ? Calendar.getInstance().getTimeInMillis() : 0L;
                bArr = (byte[]) com.pgl.sys.ces.a.meta(301, this.f9559b, null);
                if (b.a().f5541a) {
                    j2 = Calendar.getInstance().getTimeInMillis();
                }
                if (b.a().f5541a) {
                    Log.d("CZL_Efficient", "[Efficient] selas : " + (j2 - timeInMillis));
                }
            } catch (Throwable unused) {
                b.f9552b = 500;
                bVar = b.a();
                sb = new StringBuilder();
            }
            if (bArr == null || bArr.length <= 0) {
                throw new NullPointerException("NullPointerException");
            }
            HashMap hashMap = new HashMap();
            hashMap.put("os", "android");
            hashMap.put("app_key", b.f9554d + "");
            hashMap.put("version", "1.0.3");
            hashMap.put("version_code", "4");
            hashMap.put("time", valueOf);
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= 3) {
                    break;
                }
                JSONObject jSONObject = new JSONObject(c.a(str, hashMap, bArr));
                i3 = jSONObject.getInt("code");
                if (i3 == 500) {
                    i2++;
                    f.a(i2 * 3 * 1000);
                } else if (i3 == 200) {
                    b.f9553c = true;
                    b.f9555e = jSONObject.getString("token_id");
                } else if (i3 == 202) {
                    b.f9553c = true;
                    String string = jSONObject.getString("token_id");
                    b.f9555e = string;
                    com.pgl.sys.ces.a.meta(302, this.f9559b, string);
                }
            }
            b.f9552b = i3;
            bVar = b.a();
            sb = new StringBuilder();
            sb.append("SS-");
            sb.append(b.f9552b);
            bVar.reportNow(sb.toString());
            a aVar = this.f9558a;
            if (aVar != null) {
                aVar.a(b.a());
            }
        } catch (Throwable th) {
            b.a().reportNow("SS-" + b.f9552b);
            throw th;
        }
    }
}
