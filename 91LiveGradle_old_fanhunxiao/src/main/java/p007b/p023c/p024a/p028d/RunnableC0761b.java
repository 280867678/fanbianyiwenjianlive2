package p007b.p023c.p024a.p028d;

import android.support.p002v4.app.NotificationCompat;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.zzz.ipfssdk.LogUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;
import p007b.p023c.p024a.C0801p;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.d.b */
public class RunnableC0761b implements Runnable {

    /* renamed from: a */
    public C0762c f530a = this.f532c;

    /* renamed from: b */
    public final /* synthetic */ String f531b;

    /* renamed from: c */
    public final /* synthetic */ C0762c f532c;

    public RunnableC0761b(C0762c cVar, String str) {
        this.f532c = cVar;
        this.f531b = str;
    }

    public void run() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json");
            hashMap.put("Connection", MainFragment.CLOSE_EVENT);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("playId", this.f531b);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            String a = C0801p.m798a().mo11822a(this.f532c.f534b + "getkey", "POST", hashMap, jSONObject, 5000, 5000);
            LogUtil.m3267d("EncodeKeyManager", "getKey结果反馈" + a);
            if (a != null) {
                JSONObject jSONObject2 = new JSONObject(a);
                if (jSONObject2.getInt(NotificationCompat.CATEGORY_STATUS) == 0) {
                    String string = jSONObject2.getString("key");
                    this.f530a.mo11618a(this.f531b, string);
                    LogUtil.m3267d("EncodeKeyManager", "find a key:" + string + " for playid " + this.f531b + " from net ");
                    return;
                }
            }
            LogUtil.m3268e("EncodeKeyManager", "获取key失败 playId = " + this.f531b);
            Thread.sleep(500);
            RunnableC0771l.m670a().mo11711a(this);
        } catch (Exception e) {
            RunnableC0771l.m670a().mo11711a(this);
            e.printStackTrace();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }
}
