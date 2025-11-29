package com.amap.api.p213a.p214a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.List;

/* renamed from: com.amap.api.a.a.il */
/* loaded from: classes.dex */
public final class SoFileManager {

    /* renamed from: a */
    private static SoInfoEntity f10197a;

    /* renamed from: b */
    private static List<SoFileItem> f10198b;

    /* renamed from: a */
    public static SoInfoEntity m14538a(Context context) {
        if (context == null) {
            return null;
        }
        SoInfoEntity imVar = f10197a;
        if (imVar == null || !SoInfoEntity.m14526a(imVar)) {
            f10197a = m14535a(context, "SO_INFO_ENTITY_KEY");
        }
        return new SoInfoEntity(f10197a);
    }

    /* renamed from: a */
    public static void m14536a(Context context, SoInfoEntity imVar) {
        if (f10197a != null) {
            f10197a = null;
        }
        m14534a(context, "SO_INFO_ENTITY_KEY", imVar);
    }

    /* renamed from: b */
    public static void m14531b(Context context, SoInfoEntity imVar) {
        m14534a(context, "SO_TEMP_INFO_ENTITY_KEY", imVar);
    }

    /* renamed from: b */
    public static SoInfoEntity m14533b(Context context) {
        return m14535a(context, "SO_TEMP_INFO_ENTITY_KEY");
    }

    /* renamed from: c */
    public static void m14529c(Context context) {
        f10197a = null;
        if (context != null) {
            m14530b(context, "SO_INFO_ENTITY_KEY");
        }
    }

    /* renamed from: d */
    public static void m14528d(Context context) {
        m14530b(context, "SO_TEMP_INFO_ENTITY_KEY");
    }

    /* renamed from: a */
    private static void m14534a(Context context, String str, SoInfoEntity imVar) {
        if (context != null && !TextUtils.isEmpty(str) && imVar != null) {
            String e = imVar.m14519e();
            if (!TextUtils.isEmpty(e)) {
                String g = C2109gm.m14860g(AESMD5Util.m15070a(C2109gm.m14882a(e)));
                SharedPreferences.Editor edit = context.getSharedPreferences(MD5.m14931b("SO_DYNAMIC_FILE_KEY"), 0).edit();
                edit.putString(str, g);
                edit.commit();
            }
        }
    }

    /* renamed from: a */
    private static SoInfoEntity m14535a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return new SoInfoEntity();
        }
        return SoInfoEntity.m14522b(C2109gm.m14878a(AESMD5Util.m15069b(C2109gm.m14865e(context.getSharedPreferences(MD5.m14931b("SO_DYNAMIC_FILE_KEY"), 0).getString(str, "")))));
    }

    /* renamed from: b */
    private static void m14530b(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            SharedPreferences.Editor edit = context.getSharedPreferences(MD5.m14931b("SO_DYNAMIC_FILE_KEY"), 0).edit();
            edit.putString(str, "");
            edit.commit();
        }
    }

    /* renamed from: a */
    public static void m14537a(Context context, SoFileItem ikVar) {
        if (!(context == null || ikVar == null || !ikVar.m14539g())) {
            List<SoFileItem> list = f10198b;
            if (list != null) {
                list.clear();
                f10198b = null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(MD5.m14931b("SO_DYNAMIC_FILE_KEY"), 0);
            List<SoFileItem> c = SoFileItem.m14544c(C2109gm.m14878a(AESMD5Util.m15069b(C2109gm.m14865e(sharedPreferences.getString("SO_ERROR_KEY", "")))));
            for (int i = 0; i < c.size(); i++) {
                if (SoFileItem.m14551a(c.get(i), ikVar)) {
                    return;
                }
            }
            c.add(ikVar);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("SO_ERROR_KEY", C2109gm.m14860g(AESMD5Util.m15070a(C2109gm.m14882a(SoFileItem.m14548a(c)))));
            edit.commit();
        }
    }

    /* renamed from: b */
    public static boolean m14532b(Context context, SoFileItem ikVar) {
        if (context == null || ikVar == null || !ikVar.m14539g()) {
            return false;
        }
        List<SoFileItem> list = f10198b;
        if (list == null || list.isEmpty()) {
            f10198b = SoFileItem.m14544c(C2109gm.m14878a(AESMD5Util.m15069b(C2109gm.m14865e(context.getSharedPreferences(MD5.m14931b("SO_DYNAMIC_FILE_KEY"), 0).getString("SO_ERROR_KEY", "")))));
        }
        List<SoFileItem> list2 = f10198b;
        if (list2 != null) {
            for (SoFileItem ikVar2 : list2) {
                if (ikVar2 != null && SoFileItem.m14551a(ikVar2, ikVar)) {
                    return true;
                }
            }
        }
        return false;
    }
}
