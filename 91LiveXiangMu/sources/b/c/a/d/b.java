package b.c.a.d;

import android.support.v4.app.NotificationCompat;
import b.c.a.C0107p;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.zzz.ipfssdk.LogUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public c f182a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f183b;
    public final /* synthetic */ c c;

    public b(c cVar, String str) {
        this.c = cVar;
        this.f183b = str;
        this.f182a = this.c;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json");
            hashMap.put("Connection", MainFragment.CLOSE_EVENT);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("playId", this.f183b);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            StringBuilder sb = new StringBuilder();
            str = this.c.f185b;
            sb.append(str);
            sb.append("getkey");
            String a2 = C0107p.a().a(sb.toString(), "POST", hashMap, jSONObject, 5000, 5000);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getKey结果反馈");
            sb2.append(a2);
            LogUtil.d("EncodeKeyManager", sb2.toString());
            if (a2 != null) {
                JSONObject jSONObject2 = new JSONObject(a2);
                if (jSONObject2.getInt(NotificationCompat.CATEGORY_STATUS) == 0) {
                    String string = jSONObject2.getString("key");
                    this.f182a.a(this.f183b, string);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("find a key:");
                    sb3.append(string);
                    sb3.append(" for playid ");
                    sb3.append(this.f183b);
                    sb3.append(" from net ");
                    LogUtil.d("EncodeKeyManager", sb3.toString());
                    return;
                }
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append("获取key失败 playId = ");
            sb4.append(this.f183b);
            LogUtil.e("EncodeKeyManager", sb4.toString());
            Thread.sleep(500L);
            l.a().a(this);
        } catch (Exception e) {
            l.a().a(this);
            e.printStackTrace();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }
}
