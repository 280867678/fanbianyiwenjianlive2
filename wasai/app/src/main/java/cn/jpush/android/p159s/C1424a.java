package cn.jpush.android.p159s;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1353a;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p156p.C1406b;
import cn.jpush.android.p163v.C1508c;
import cn.jpush.android.service.JPushMessageReceiver;
import com.p416ut.device.AidConstants;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.s.a */
/* loaded from: classes.dex */
public class C1424a extends AbstractC1442i implements AbstractC1432e {

    /* renamed from: f */
    private static HashMap<Integer, Integer> f6953f = new HashMap<>();

    /* renamed from: g */
    private static HashMap<Integer, Integer> f6954g = new HashMap<>();

    /* renamed from: a */
    private C1433f f6955a;

    /* renamed from: b */
    private AbstractC1426b f6956b;

    /* renamed from: c */
    private List<C1356d> f6957c;

    /* renamed from: e */
    private C1356d f6959e;

    /* renamed from: h */
    private int f6960h = 0;

    /* renamed from: d */
    private int f6958d = 3;

    /* renamed from: cn.jpush.android.s.a$a */
    /* loaded from: classes.dex */
    public class C1425a extends AbstractRunnableC1327e {

        /* renamed from: a */
        Context f6961a;

        /* renamed from: b */
        int f6962b;

        /* renamed from: c */
        C1508c f6963c;

        /* renamed from: d */
        Object[] f6964d;

        C1425a(Context context, int i, C1508c cVar, Object... objArr) {
            this.f6961a = context;
            this.f6962b = i;
            this.f6963c = cVar;
            this.f6964d = objArr;
        }

        /* renamed from: a */
        private boolean m18076a(Context context, int i, C1508c cVar, Object... objArr) {
            C1424a aVar;
            boolean z = false;
            if (context == null || cVar == null) {
                Logger.m18387ww("AdInAppHelper", "unexpected error, context is " + context + ", message is " + cVar);
                String l = cVar != null ? cVar.m17697l() : "";
                if (!TextUtils.isEmpty(l)) {
                    C1438g.m18015a(JPushConstants.mApplicationContext, "nullParam", l);
                }
                return false;
            }
            Integer num = null;
            try {
                String l2 = cVar.m17697l();
                int i2 = cVar.m17690s().f6706bj;
                switch (i) {
                    case AidConstants.EVENT_REQUEST_STARTED /* 1000 */:
                    case 1018:
                    case Constants.WARN_ADM_PLAYOUT_ABNORMAL_FREQUENCY /* 1020 */:
                        C1438g.m18015a(context, "onDisplayEvent", l2);
                        if (i == 1000) {
                            aVar = C1424a.this;
                            aVar.m18079b(context, 0);
                            break;
                        }
                        break;
                    case 1001:
                    case 1002:
                    case 1015:
                        Integer valueOf = Integer.valueOf(C1424a.this.m18091a(i));
                        Logger.m18398d("AdInAppHelper", "eventType: " + i + ", reportCode: " + valueOf);
                        if (valueOf.intValue() > 0) {
                            C1374c.m18377a(l2, valueOf.intValue(), context);
                        } else {
                            C1424a.this.m18090a(context, cVar);
                        }
                        aVar = C1424a.this;
                        aVar.m18079b(context, 0);
                        break;
                    case 1003:
                    case 1011:
                    case 1016:
                    case 1022:
                        break;
                    case 1004:
                    case 1006:
                    case 1007:
                    case 1008:
                    case 1009:
                    case 1010:
                    case 1017:
                    case 1021:
                    default:
                        Integer valueOf2 = Integer.valueOf(C1424a.this.m18091a(i));
                        Logger.m18398d("AdInAppHelper", "eventType: " + i + ", reportCode: " + valueOf2);
                        if (valueOf2.intValue() > 0) {
                            C1374c.m18377a(l2, valueOf2.intValue(), context);
                            break;
                        }
                        break;
                    case 1005:
                        if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Integer)) {
                            C1374c.m18377a(cVar.m17697l(), Integer.valueOf(((Integer) objArr[0]).intValue() == 2 ? 1303 : 1236).intValue(), context);
                        }
                        aVar = C1424a.this;
                        aVar.m18079b(context, 0);
                        break;
                    case 1012:
                        return false;
                    case 1013:
                        if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Integer)) {
                            num = (Integer) C1424a.f6954g.get(Integer.valueOf(((Integer) objArr[0]).intValue()));
                        }
                        C1424a.this.m18088a(context, cVar, num);
                        break;
                    case 1014:
                        JSONObject jSONObject = new JSONObject();
                        if (objArr != null && objArr.length > 1 && (objArr[0] instanceof Boolean) && (objArr[1] instanceof JSONObject)) {
                            z = ((Boolean) objArr[0]).booleanValue();
                            jSONObject = (JSONObject) objArr[1];
                        }
                        C1424a.this.m18087a(context, cVar, z, jSONObject.toString());
                        break;
                    case 1019:
                        if (objArr != null && objArr.length > 1 && (objArr[0] instanceof Integer) && (objArr[1] instanceof String)) {
                            C1374c.m18377a(cVar.m17697l(), ((Integer) objArr[0]).intValue() == 0 ? 1249 : 1219, context);
                            String str = (String) objArr[1];
                            int a = cVar.m17702a(context, str);
                            if (a == 0) {
                                C1438g.m18018a(context, cVar);
                                break;
                            } else {
                                Logger.m18388w("AdInAppHelper", "click action jump failed, not found action key. actionKey: " + str);
                                C1374c.m18377a(cVar.m17697l(), a, context);
                                break;
                            }
                        }
                        break;
                }
                C1424a.this.m18089a(context, cVar, i, objArr);
            } catch (Throwable th) {
                Logger.m18388w("AdInAppHelper", "onDisplayEvent error, " + th.getMessage());
            }
            return true;
        }

        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
        /* renamed from: a */
        public void mo17533a() {
            m18076a(this.f6961a, this.f6962b, this.f6963c, this.f6964d);
        }
    }

    static {
        f6953f.put(1015, 0);
        f6953f.put(1001, 1292);
        f6953f.put(1002, 1284);
        f6953f.put(1006, 1262);
        f6953f.put(1008, 1254);
        f6953f.put(1009, 1200);
        f6953f.put(1010, 1201);
        f6953f.put(1007, 1229);
        f6953f.put(1004, 1271);
        f6953f.put(1017, 1235);
        f6953f.put(1021, 1249);
        f6953f.put(1023, 1319);
        f6953f.put(1024, 1320);
        f6953f.put(1025, 1321);
        f6953f.put(1027, 1322);
        f6953f.put(1026, 1322);
        f6953f.put(1028, 1324);
        f6954g.put(100, 1253);
        f6954g.put(101, 1296);
        f6954g.put(102, 1297);
        f6954g.put(103, 1254);
    }

    public C1424a(C1433f fVar, AbstractC1426b bVar) {
        this.f6956b = bVar;
        this.f6955a = fVar;
        this.f6955a.m18059a(200, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m18091a(int i) {
        Integer num = f6953f.get(Integer.valueOf(i));
        if (num == null || num.intValue() <= 0) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18090a(Context context, C1508c cVar) {
        int i;
        switch (cVar.f7256u) {
            case 1:
                i = 1315;
                break;
            case 2:
                i = 1316;
                break;
            case 3:
                i = 1317;
                break;
            case 4:
                i = 1318;
                break;
            default:
                i = 0;
                break;
        }
        if (i > 0) {
            C1374c.m18377a(cVar.m17697l(), i, context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18089a(Context context, C1508c cVar, int i, Object... objArr) {
        if (m18080a(cVar, i)) {
            C1353a a = cVar.m17690s().m18432a();
            if (i == 1017 && objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                C1356d dVar = new C1356d();
                dVar.f6711c = (String) objArr[0];
                dVar.f6715g = "";
                a = dVar.m18432a();
            }
            C1445k.m17924a(context, a, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18088a(Context context, C1508c cVar, Integer num) {
        String l = cVar.m17697l();
        int i = cVar.m17690s().f6706bj;
        if (num != null) {
            C1374c.m18377a(l, num.intValue(), context);
        }
        C1374c.m18377a(l, 1211, context);
        m18079b(context, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18087a(Context context, C1508c cVar, boolean z, String str) {
        C1406b.m18208d(context);
        if (cVar.m17696m() == 1) {
            C1438g.m18019a(context, cVar.m17690s());
        }
        String l = cVar.m17697l();
        if (z) {
            C1374c.m18377a(l, 1295, context);
        }
        C1374c.m18376a(l, 1210, str, context);
        m18079b(context, 2);
        C1445k.m17924a(context, cVar.m17690s().m18432a(), true);
    }

    /* renamed from: a */
    private boolean m18080a(C1508c cVar, int i) {
        return i == 1017 || i == 1019 || i == 1021 || i == 1029 || i == 1027 || i == 1026 || (i == 1015 && (cVar.f7256u == 1 || cVar.f7256u == 2 || cVar.f7256u == 3 || cVar.f7256u == 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m18079b(Context context, int i) {
        this.f6960h = i;
        AbstractC1426b bVar = this.f6956b;
        if (bVar != null) {
            bVar.mo18075a(context, 200, i);
        }
    }

    /* renamed from: e */
    private static boolean m18078e(Context context, C1356d dVar) {
        int i = dVar.f6695az;
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        Logger.m18387ww("AdInAppHelper", "unsupported in app message type. type: " + dVar.f6695az);
        C1374c.m18377a(dVar.f6711c, 1226, context);
        return false;
    }

    /* renamed from: g */
    public static byte m18077g(Context context) {
        String messageReceiverClass;
        if (context == null) {
            return (byte) 0;
        }
        try {
            messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
        } catch (Throwable th) {
            Logger.m18388w("AdInAppHelper", "[onCheckInAppMessageState]  error. " + th.getMessage());
        }
        if (Class.forName(messageReceiverClass).getMethod("onCheckInAppMessageState", Context.class, String.class) == null) {
            Logger.m18398d("AdInAppHelper", "not found onCheckInAppMessageState method");
            return (byte) 0;
        }
        if (!TextUtils.isEmpty(messageReceiverClass)) {
            byte onCheckInAppMessageState = ((JPushMessageReceiver) Class.forName(messageReceiverClass).newInstance()).onCheckInAppMessageState(context, C1320a.m18647d(context));
            Logger.m18398d("AdInAppHelper", "check InAppMessageState:" + ((int) onCheckInAppMessageState));
            return onCheckInAppMessageState;
        }
        return (byte) 0;
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public int mo17888a(Context context) {
        return this.f6958d;
    }

    @Override // cn.jpush.android.p159s.AbstractC1432e
    /* renamed from: a */
    public Boolean mo17886a(Context context, int i, C1508c cVar, Object... objArr) {
        JCoreHelper.normalExecutor(context, "AdInAppHelper", new C1425a(context, i, cVar, objArr));
        return Boolean.valueOf(i != 1012);
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17887a(Context context, int i) {
        C1433f fVar = this.f6955a;
        if (fVar != null) {
            fVar.m18057a(context, i);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17885a(Context context, C1356d dVar) {
        if (dVar != null) {
            boolean e = m18078e(context, dVar);
            if (e) {
                this.f6958d = dVar.f6707bk;
                this.f6959e = dVar;
                JCoreHelper.normalExecutor(context, JPushConstants.SDK_TYPE, new C1441h(context, dVar, this.f6956b));
            }
            if (!e) {
                m18079b(context, 0);
            }
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17884a(Context context, C1508c cVar, int i) {
        C1433f fVar = this.f6955a;
        if (fVar != null) {
            fVar.m18052a(context, cVar, i);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17990a(Context context, C1508c cVar, String str) {
        if (!TextUtils.isEmpty(str) && cVar != null) {
            C1374c.m18376a(cVar.m17697l(), 1234, str, context);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17989a(Context context, String str) {
        C1433f fVar = this.f6955a;
        if (fVar != null) {
            fVar.m18050a(context, str);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public void mo17883a(C1508c cVar, int i, String str) {
        C1433f fVar = this.f6955a;
        if (fVar != null) {
            fVar.m18042a(cVar, i, str);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: a */
    public boolean mo17988a(Context context, boolean z, C1356d dVar) {
        return z;
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: b */
    public C1356d mo17882b(Context context) {
        List<C1356d> list = this.f6957c;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = this.f6957c.size() - 1;
        C1356d dVar = this.f6957c.get(size);
        this.f6957c.remove(size);
        Logger.m18398d("AdInAppHelper", "get in app message, current size is " + this.f6957c.size());
        return dVar;
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: b */
    public void mo17881b(Context context, C1356d dVar) {
        try {
            if (dVar == null) {
                Logger.m18388w("AdInAppHelper", "cache ad in app, message is null");
                return;
            }
            if (this.f6957c == null) {
                this.f6957c = new LinkedList();
            }
            if (this.f6957c.contains(dVar)) {
                Logger.m18388w("AdInAppHelper", "the ad message cache already, messageId: " + dVar.f6711c);
                return;
            }
            if (this.f6957c.size() >= 5) {
                this.f6957c.remove(0);
                Logger.m18398d("AdInAppHelper", "cache in app size large 5");
            }
            this.f6957c.add(dVar);
            this.f6958d = dVar.f6707bk;
            Logger.m18398d("AdInAppHelper", "in app message cache, current size is " + this.f6957c.size());
            C1374c.m18377a(dVar.f6711c, 1310, context);
        } catch (Throwable th) {
            Logger.m18388w("AdInAppHelper", "cache in app data failed, " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: b */
    public void mo17987b(Context context, String str) {
        C1433f fVar = this.f6955a;
        if (fVar != null) {
            fVar.m18036b(context, str);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: c */
    public void mo17877c(Context context, String str) {
        C1433f fVar = this.f6955a;
        if (fVar != null) {
            fVar.m18030c(context, str);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: c */
    public boolean mo17879c(Context context) {
        List<C1356d> list = this.f6957c;
        return list != null && list.size() > 0;
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: c */
    public boolean mo17878c(Context context, C1356d dVar) {
        C1433f fVar = this.f6955a;
        if (fVar == null) {
            return false;
        }
        this.f6959e = dVar;
        return fVar.m18054a(context, dVar);
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: d */
    public void mo17876d(Context context) {
        C1433f fVar = this.f6955a;
        if (fVar != null && this.f6960h == 2) {
            fVar.m18058a(context);
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: e */
    public boolean mo17986e(Context context) {
        String messageReceiverClass;
        try {
            messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
        } catch (Throwable th) {
            Logger.m18388w("AdInAppHelper", "check user intercept in app display failed, " + th.getMessage());
        }
        if (Class.forName(messageReceiverClass).getMethod("onInAppMessageUnShow", Context.class, NotificationMessage.class) == null) {
            Logger.m18397dd("AdInAppHelper", "not found onInAppMessageUnShow method");
            return false;
        }
        if (!TextUtils.isEmpty(messageReceiverClass) && !((JPushMessageReceiver) Class.forName(messageReceiverClass).newInstance()).isNeedShowInAppMessage(context, new NotificationMessage(), C1320a.m18647d(context))) {
            Logger.m18397dd("AdInAppHelper", "user intercept in app display");
            return true;
        }
        return false;
    }

    @Override // cn.jpush.android.p159s.AbstractC1442i
    /* renamed from: f */
    public void mo17985f(Context context) {
        ArrayList<C1353a> a = C1445k.m17925a(context);
        if (a != null && a.size() > 0) {
            Iterator<C1353a> it2 = a.iterator();
            while (it2.hasNext()) {
                C1353a next = it2.next();
                if (!TextUtils.isEmpty(next.f6613a)) {
                    C1374c.m18377a(next.f6613a, 1323, context);
                }
            }
        }
    }
}
