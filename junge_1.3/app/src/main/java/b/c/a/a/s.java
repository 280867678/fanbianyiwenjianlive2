package b.c.a.a;

import android.os.Message;
import com.junge.algorithmAide.Activity.LogListViewActivity;
import com.junge.algorithmAide.MyApplication;
import com.junge.algorithmAide.bean.DynamicClassData;
import com.junge.algorithmAide.bean.LogData;
import com.junge.algorithmAide.bean.MessageDigestData;
import com.junge.algorithmAide.db.DaoSession;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class s extends Thread {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LogListViewActivity f2585b;

    public s(LogListViewActivity logListViewActivity) {
        this.f2585b = logListViewActivity;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Message obtain = Message.obtain();
        try {
            DaoSession a2 = MyApplication.f2876c.a(this.f2585b.q);
            this.f2585b.r = a2.getDynamicClassDataDao();
            this.f2585b.s = a2.getMessageDigestDataDao();
            this.f2585b.t = a2.getCipherDataDao();
            LogListViewActivity logListViewActivity = this.f2585b;
            ArrayList<LogData> arrayList = logListViewActivity.u;
            logListViewActivity.getClass();
            try {
                for (DynamicClassData dynamicClassData : logListViewActivity.r.queryBuilder().a()) {
                    arrayList.add(new LogData(0, dynamicClassData));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            LogListViewActivity logListViewActivity2 = this.f2585b;
            ArrayList<LogData> arrayList2 = logListViewActivity2.u;
            logListViewActivity2.getClass();
            try {
                for (MessageDigestData messageDigestData : logListViewActivity2.s.queryBuilder().a()) {
                    arrayList2.add(new LogData(1, messageDigestData));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            LogListViewActivity logListViewActivity3 = this.f2585b;
            logListViewActivity3.x(logListViewActivity3.u);
            obtain.what = 1;
        } catch (Exception unused) {
            obtain.what = 0;
        }
        this.f2585b.y.sendMessage(obtain);
    }
}
