package p007b.p023c.p024a.p028d;

import android.support.p002v4.app.NotificationCompat;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.sdkReport.Dao.ReportItemJsonWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;
import p007b.p008a.p009a.p011b.C0583g;
import p007b.p023c.p024a.C0801p;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.d.j */
public class RunnableC0769j implements Runnable {

    /* renamed from: a */
    public ReportItemJsonWrapper f584a = this.f587d;

    /* renamed from: b */
    public String f585b = this.f588e;

    /* renamed from: c */
    public RunnableC0771l f586c = this.f589f;

    /* renamed from: d */
    public final /* synthetic */ ReportItemJsonWrapper f587d;

    /* renamed from: e */
    public final /* synthetic */ String f588e;

    /* renamed from: f */
    public final /* synthetic */ RunnableC0771l f589f;

    public RunnableC0769j(RunnableC0771l lVar, ReportItemJsonWrapper reportItemJsonWrapper, String str) {
        this.f589f = lVar;
        this.f587d = reportItemJsonWrapper;
        this.f588e = str;
    }

    public void run() {
        C0583g gVar;
        long curTimeStamp;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json");
            hashMap.put("Connection", MainFragment.CLOSE_EVENT);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("playId", this.f584a.getPlayId());
            linkedHashMap.put("data", this.f585b);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            String str = this.f586c.mo11707a(this.f584a.getType());
            if (str != "") {
                String a = C0801p.m798a().mo11822a(str, "POST", hashMap, jSONObject, 5000, 5000);
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "REPORT_SERVER_IP：" + str + ConstantUtils.PLACEHOLDER_STR_ONE + a);
                int i = new JSONObject(a).getInt(NotificationCompat.CATEGORY_STATUS);
                if (i == 0) {
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "上报成功, 从数据库移除 " + this.f584a);
                    gVar = this.f586c.f598c;
                    curTimeStamp = this.f584a.getCurTimeStamp();
                } else if (-5 == i) {
                    LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "WRONG_KEY, 重新走上报流程。 " + this.f584a);
                    C0762c.m584a().mo11619b(this.f584a.getPlayId());
                    this.f586c.mo11709a(this.f584a);
                    return;
                } else if (-3 == i) {
                    Thread.sleep(500);
                    this.f586c.mo11711a(this);
                    return;
                } else {
                    gVar = this.f586c.f598c;
                    curTimeStamp = this.f584a.getCurTimeStamp();
                }
                gVar.mo11228a("curTimeStamp", Long.valueOf(curTimeStamp));
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.f586c.mo11711a(this);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }
}
