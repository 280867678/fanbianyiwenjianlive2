package b.c.a.d;

import android.support.v4.app.NotificationCompat;
import b.a.a.b.g;
import b.c.a.C0144p;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.sdkReport.Dao.ReportItemJsonWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public ReportItemJsonWrapper f206a;

    /* renamed from: b  reason: collision with root package name */
    public String f207b;
    public l c;
    public final /* synthetic */ ReportItemJsonWrapper d;
    public final /* synthetic */ String e;
    public final /* synthetic */ l f;

    public k(l lVar, ReportItemJsonWrapper reportItemJsonWrapper, String str) {
        this.f = lVar;
        this.d = reportItemJsonWrapper;
        this.e = str;
        this.f206a = this.d;
        this.f207b = this.e;
        this.c = this.f;
    }

    @Override // java.lang.Runnable
    public void run() {
        String a2;
        g gVar;
        g gVar2;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/json");
            hashMap.put("Connection", MainFragment.CLOSE_EVENT);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("playId", this.f206a.getPlayId());
            linkedHashMap.put(AopConstants.APP_PROPERTIES_KEY, this.f207b);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            a2 = this.c.a(this.f206a.getType());
            if (a2 != "") {
                String a3 = C0144p.a().a(a2, "POST", hashMap, jSONObject, 5000, 5000);
                StringBuilder sb = new StringBuilder();
                sb.append("REPORT_SERVER_IP：");
                sb.append(a2);
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(a3);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                int i = new JSONObject(a3).getInt(NotificationCompat.CATEGORY_STATUS);
                if (i == 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("上报成功, 从数据库移除 ");
                    sb2.append(this.f206a);
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, sb2.toString());
                    gVar2 = this.c.c;
                    gVar2.a("curTimeStamp", Long.valueOf(this.f206a.getCurTimeStamp()));
                } else if (-5 == i) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("WRONG_KEY, 重新走上报流程。 ");
                    sb3.append(this.f206a);
                    LogUtil.d(LogUtil.TAG_IPFS_SDK, sb3.toString());
                    c.a().b(this.f206a.getPlayId());
                    this.c.a(this.f206a);
                } else if (-3 == i) {
                    Thread.sleep(500L);
                    this.c.a(this);
                } else {
                    gVar = this.c.c;
                    gVar.a("curTimeStamp", Long.valueOf(this.f206a.getCurTimeStamp()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.c.a(this);
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }
}
