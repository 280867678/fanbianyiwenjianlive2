package cn.jpush.android.p163v;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1333i;
import cn.jpush.android.p159s.C1443j;

/* renamed from: cn.jpush.android.v.e */
/* loaded from: classes.dex */
public class C1510e {

    /* renamed from: a */
    public static int f7265a = 327938;

    /* renamed from: b */
    private int f7266b = 65824;

    /* renamed from: a */
    public static DisplayMetrics m17684a(Context context) {
        WindowManager windowManager;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (!(context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null)) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        Logger.m18398d("InflaterConfigModule", "display metrics, height: " + displayMetrics.heightPixels + ", width: " + displayMetrics.widthPixels + ", scaledDensity: " + displayMetrics.scaledDensity);
        return displayMetrics;
    }

    /* renamed from: a */
    public static String m17685a(int i, int i2) {
        if (i2 == 1) {
            switch (i) {
                case 0:
                    return "FULL_SCREEN_PORTRAIT";
                case 1:
                    return "BANNER_PORTRAIT";
                case 2:
                    return "MODAL_PORTRAIT";
                case 3:
                    return "FLOAT_PORTRAIT";
                default:
                    return null;
            }
        } else {
            switch (i) {
                case 0:
                    return "FULL_SCREEN_LANDSCAPE";
                case 1:
                    return "BANNER_LANDSCAPE";
                case 2:
                    return "MODAL_LANDSCAPE";
                case 3:
                    return "FLOAT_LANDSCAPE";
                default:
                    return null;
            }
        }
    }

    /* renamed from: a */
    public C1443j m17683a(Context context, DisplayMetrics displayMetrics, C1508c cVar) {
        if (displayMetrics == null || cVar == null) {
            Logger.m18398d("InflaterConfigModule", "provide portrait banner layout param is null, displayMetrics: " + displayMetrics + ", appMsg: " + cVar);
            return null;
        }
        C1502a aVar = cVar instanceof C1502a ? (C1502a) cVar : null;
        if (aVar == null) {
            Logger.m18388w("InflaterConfigModule", "not banner in app message instance");
            return null;
        }
        return C1443j.m17984a().m17944a(Float.valueOf(0.3f)).m17938b(Float.valueOf(0.3f)).m17943a(Integer.valueOf((int) (displayMetrics.heightPixels * 0.5f))).m17937b(Integer.valueOf((int) (displayMetrics.widthPixels * 0.9f))).m17932c(Integer.valueOf(aVar.m17725c() == 0 ? 48 : 80)).m17929d(Integer.valueOf(this.f7266b)).m17927e((Integer) (-1)).m17926f(-2).m17931d(2).m17928e(2).m17945a(Boolean.TRUE).m17939b(Boolean.valueOf(aVar.m17727a() != -1)).m17934c(Boolean.valueOf(aVar.m17724d())).m17942a(true).m17947a(aVar.m17723e()).m17941b(aVar.m17722f()).m17936c(aVar.m17721g()).m17946a(aVar.m17727a()).m17940b(aVar.m17726b()).m17948a();
    }

    /* renamed from: b */
    public C1443j m17682b(Context context, DisplayMetrics displayMetrics, C1508c cVar) {
        if (displayMetrics == null || cVar == null) {
            Logger.m18398d("InflaterConfigModule", "provide landscape banner layout param is null, displayMetrics: " + displayMetrics + ", appMsg: " + cVar);
            return null;
        }
        C1502a aVar = cVar instanceof C1502a ? (C1502a) cVar : null;
        if (aVar == null) {
            Logger.m18388w("InflaterConfigModule", "not banner in app message instance");
            return null;
        }
        return C1443j.m17984a().m17944a(Float.valueOf(0.3f)).m17938b(Float.valueOf(0.3f)).m17943a(Integer.valueOf((int) (displayMetrics.heightPixels * 0.5f))).m17937b(Integer.valueOf((int) (displayMetrics.widthPixels * 0.9f))).m17932c(Integer.valueOf(aVar.m17725c() == 0 ? 48 : 80)).m17929d(Integer.valueOf(this.f7266b)).m17927e((Integer) (-1)).m17926f(-2).m17931d(20).m17928e(20).m17945a(Boolean.TRUE).m17939b(Boolean.valueOf(aVar.m17727a() != -1)).m17934c(Boolean.valueOf(aVar.m17724d())).m17942a(true).m17947a(aVar.m17723e()).m17941b(aVar.m17722f()).m17936c(aVar.m17721g()).m17946a(aVar.m17727a()).m17940b(aVar.m17726b()).m17948a();
    }

    /* renamed from: c */
    public C1443j m17681c(Context context, DisplayMetrics displayMetrics, C1508c cVar) {
        if (displayMetrics == null || cVar == null || context == null) {
            Logger.m18398d("InflaterConfigModule", "provide portrait float layout param is null, displayMetrics: " + displayMetrics + ", appMsg: " + cVar + ", context: " + context);
            return null;
        }
        C1505b bVar = cVar instanceof C1505b ? (C1505b) cVar : null;
        if (bVar == null) {
            Logger.m18388w("InflaterConfigModule", "not float message instance");
            return null;
        }
        int a = bVar.m17711a();
        double b = bVar.m17710b();
        int i = (int) (displayMetrics.heightPixels * b);
        int j = bVar.m17699j();
        int a2 = C1333i.m18580a(context, j);
        Logger.m18398d("InflaterConfigModule", "portrait float, orientation: " + a + ", heightPixels: " + displayMetrics.heightPixels + ", marginY: " + i + ", marginYPer: " + b + ", webwidth: " + j + ", pxWebWidth: " + a2);
        return C1443j.m17984a().m17943a(Integer.valueOf((int) (displayMetrics.heightPixels * 0.2f))).m17937b(Integer.valueOf((int) (displayMetrics.widthPixels * 0.2f))).m17938b(Float.valueOf(0.4f)).m17944a(Float.valueOf(0.4f)).m17932c(Integer.valueOf(a)).m17935c(i).m17929d(Integer.valueOf(this.f7266b)).m17927e(Integer.valueOf(a2)).m17926f(-2).m17945a(Boolean.TRUE).m17939b(Boolean.FALSE).m17934c(Boolean.FALSE).m17947a(bVar.m17709c()).m17948a();
    }

    /* renamed from: d */
    public C1443j m17680d(Context context, DisplayMetrics displayMetrics, C1508c cVar) {
        if (displayMetrics == null || cVar == null || context == null) {
            Logger.m18398d("InflaterConfigModule", "provide portrait float layout param is null, displayMetrics: " + displayMetrics + ", appMsg: " + cVar + ", context: " + context);
            return null;
        }
        C1505b bVar = cVar instanceof C1505b ? (C1505b) cVar : null;
        if (bVar == null) {
            Logger.m18388w("InflaterConfigModule", "not float message instance");
            return null;
        }
        int a = bVar.m17711a();
        double b = bVar.m17710b();
        int i = (int) (displayMetrics.heightPixels * b);
        int j = bVar.m17699j();
        int a2 = C1333i.m18580a(context, j);
        Logger.m18398d("InflaterConfigModule", "landscape float, orientation: " + a + ", heightPixels: " + displayMetrics.heightPixels + ", marginY: " + i + ", marginYPer: " + b + ", webwidth: " + j + ", pxWebWidth: " + a2);
        return C1443j.m17984a().m17943a(Integer.valueOf((int) (displayMetrics.heightPixels * 0.9f))).m17937b(Integer.valueOf((int) (displayMetrics.widthPixels * 0.9f))).m17938b(Float.valueOf(0.8f)).m17944a(Float.valueOf(0.8f)).m17932c(Integer.valueOf(a)).m17935c(i).m17929d(Integer.valueOf(this.f7266b)).m17927e(Integer.valueOf(a2)).m17926f(-2).m17945a(Boolean.FALSE).m17939b(Boolean.FALSE).m17934c(Boolean.FALSE).m17947a(bVar.m17709c()).m17948a();
    }

    /* renamed from: e */
    public C1443j m17679e(Context context, DisplayMetrics displayMetrics, C1508c cVar) {
        if (displayMetrics != null) {
            return C1443j.m17984a().m17943a(Integer.valueOf((int) (displayMetrics.heightPixels * 0.8d))).m17937b(Integer.valueOf((int) (displayMetrics.widthPixels * 0.7f))).m17944a(Float.valueOf(0.6f)).m17933c(Float.valueOf(0.1f)).m17938b(Float.valueOf(0.9f)).m17930d(Float.valueOf(0.9f)).m17932c((Integer) 17).m17929d(Integer.valueOf(f7265a)).m17927e((Integer) (-1)).m17926f(-1).m17945a(Boolean.FALSE).m17939b(Boolean.FALSE).m17934c(Boolean.FALSE).m17948a();
        }
        Logger.m18398d("InflaterConfigModule", "provide portrait modal config displayMetrics is null");
        return null;
    }

    /* renamed from: f */
    public C1443j m17678f(Context context, DisplayMetrics displayMetrics, C1508c cVar) {
        if (displayMetrics != null) {
            return C1443j.m17984a().m17943a(Integer.valueOf((int) (displayMetrics.heightPixels * 0.8d))).m17937b(Integer.valueOf(displayMetrics.widthPixels)).m17944a(Float.valueOf(1.0f)).m17938b(Float.valueOf(0.4f)).m17933c(Float.valueOf(0.6f)).m17930d(Float.valueOf(0.4f)).m17932c((Integer) 17).m17929d(Integer.valueOf(f7265a)).m17927e((Integer) (-1)).m17926f(-1).m17945a(Boolean.FALSE).m17939b(Boolean.FALSE).m17934c(Boolean.FALSE).m17948a();
        }
        Logger.m18398d("InflaterConfigModule", "provide landscape modal config displayMetrics is null");
        return null;
    }
}
