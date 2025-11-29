package p007b.p023c.p024a.p028d;

import android.support.p002v4.app.NotificationCompat;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.sdkReport.Dao.ReportItemJsonWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;
import p007b.p023c.p024a.C0801p;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.d.k */
public class RunnableC0770k implements Runnable {

    /* renamed from: a */
    public ReportItemJsonWrapper f590a = this.f593d;

    /* renamed from: b */
    public String f591b = this.f594e;

    /* renamed from: c */
    public RunnableC0771l f592c = this.f595f;

    /* renamed from: d */
    public final /* synthetic */ ReportItemJsonWrapper f593d;

    /* renamed from: e */
    public final /* synthetic */ String f594e;

    /* renamed from: f */
    public final /* synthetic */ RunnableC0771l f595f;

    public RunnableC0770k(RunnableC0771l lVar, ReportItemJsonWrapper reportItemJsonWrapper, String str) {
        this.f595f = lVar;
        this.f593d = reportItemJsonWrapper;
        this.f594e = str;
    }

    public void run() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json");
            hashMap.put("Connection", MainFragment.CLOSE_EVENT);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("playId", this.f590a.getPlayId());
            linkedHashMap.put("data", this.f591b);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            String str = this.f592c.mo11707a(this.f590a.getType());
            if (str != "") {
                String a = C0801p.m798a().mo11822a(str, "POST", hashMap, jSONObject, 5000, 5000);
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "REPORT_SERVER_IP：" + str + ConstantUtils.PLACEHOLDER_STR_ONE + a);
                int i = new JSONObject(a).getInt(NotificationCompat.CATEGORY_STATUS);
                if (i == 0) {
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "上报成功, 从数据库移除 " + this.f590a);
                    this.f592c.f598c.mo11228a("curTimeStamp", Long.valueOf(this.f590a.getCurTimeStamp()));
                } else if (-5 == i) {
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "WRONG_KEY, 重新走上报流程。 " + this.f590a);
                    C0762c.m584a().mo11619b(this.f590a.getPlayId());
                    this.f592c.mo11709a(this.f590a);
                } else if (-3 == i) {
                    Thread.sleep(500);
                    this.f592c.mo11711a(this);
                } else {
                    this.f592c.f598c.mo11228a("curTimeStamp", Long.valueOf(this.f590a.getCurTimeStamp()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.f592c.mo11711a(this);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }
}
