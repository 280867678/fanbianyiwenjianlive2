package com.seven.movie.net.mob;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.yanzhenjie.permission.runtime.Permission;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public class MobCardUtils {
    private static final String CM_MOBILE1 = "46000";
    private static final String CM_MOBILE2 = "46002";
    private static final String CM_MOBILE3 = "46004";
    private static final String CM_MOBILE4 = "46007";
    private static final String CT_MOBILE1 = "46003";
    private static final String CT_MOBILE2 = "46005";
    private static final String CT_MOBILE3 = "46011";
    private static final String CU_MOBILE1 = "46001";
    private static final String CU_MOBILE2 = "46006";
    private static final String CU_MOBILE3 = "46009";
    private static final String TAG = "MobCardUtils";
    private static String sSim1Imei;

    public static String getSim1Imei() {
        return sSim1Imei;
    }

    public static void setSim1Imei(String str) {
        sSim1Imei = str;
    }

    private static String getOperators(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(CM_MOBILE1) || str.startsWith(CM_MOBILE2) || str.startsWith(CM_MOBILE3) || str.startsWith(CM_MOBILE4)) {
            return "CM";
        }
        if (str.startsWith(CU_MOBILE1) || str.startsWith(CU_MOBILE2) || str.startsWith(CU_MOBILE3)) {
            return "CU";
        }
        if (str.startsWith(CT_MOBILE1) || str.startsWith(CT_MOBILE2) || str.startsWith(CT_MOBILE3)) {
            return "CT";
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:5|(1:7)(1:8)|(2:109|9)|13|(1:17)(1:16)|18|(2:99|19)|(2:103|20)|25|(3:27|(1:29)|30)|31|(3:33|(1:35)|36)|97|37|101|38|43|89|44|91|45|50|(2:52|(1:54)(1:55))(1:56)|57|(2:59|(1:61)(1:62))(1:63)|64|(1:66)(1:67)|68|(4:70|(4:107|76|79|(1:83))|84|85)(1:112)) */
    /* JADX WARN: Can't wrap try/catch for region: R(30:5|(1:7)(1:8)|(2:109|9)|13|(1:17)(1:16)|18|99|19|(2:103|20)|25|(3:27|(1:29)|30)|31|(3:33|(1:35)|36)|97|37|101|38|43|89|44|91|45|50|(2:52|(1:54)(1:55))(1:56)|57|(2:59|(1:61)(1:62))(1:63)|64|(1:66)(1:67)|68|(4:70|(4:107|76|79|(1:83))|84|85)(1:112)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009e, code lost:
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
        r4 = getSIMOperator(r8, "getSubscriberId", 0);
        r2 = getSIMOperator(r8, "getSubscriberId", 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a8, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a9, code lost:
        android.util.Log.i(com.seven.movie.net.mob.MobCardUtils.TAG, r2.toString());
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ca, code lost:
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cb, code lost:
        r2 = getOperators(getSIMOperator(r8, "getSimOperator", 0));
        r0 = getOperators(getSIMOperator(r8, "getSimOperator", 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00dc, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00dd, code lost:
        android.util.Log.i(com.seven.movie.net.mob.MobCardUtils.TAG, r0.toString());
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016a  */
    @SuppressLint({"HardwareIds", "MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void mobGetCardInfo(Context context, SimCardBean simCardBean) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            boolean z2 = telephonyManager.getSimState() == 5;
            try {
                try {
                    z2 = getSIMStateBySlot(telephonyManager, "getSimStateGemini", 0);
                    z = getSIMStateBySlot(telephonyManager, "getSimStateGemini", 1);
                } catch (MobException e) {
                    Log.i(TAG, e.toString());
                    z = false;
                }
            } catch (MobException unused) {
                z2 = getSIMStateBySlot(telephonyManager, "getSimState", 0);
                z = getSIMStateBySlot(telephonyManager, "getSimState", 1);
            }
            simCardBean.setSim1Ready(z2);
            simCardBean.setSim2Ready(z);
            simCardBean.setTwoCard(z2 && z);
            String str5 = null;
            try {
                str = getSIMOperator(telephonyManager, "getDeviceIdGemini", 0);
            } catch (MobException unused2) {
                str = null;
            }
            try {
                str2 = getSIMOperator(telephonyManager, "getDeviceIdGemini", 1);
            } catch (MobException unused3) {
                try {
                    str = getSIMOperator(telephonyManager, "getDeviceId", 0);
                    str2 = getSIMOperator(telephonyManager, "getDeviceId", 1);
                } catch (MobException e2) {
                    Log.i(TAG, e2.toString());
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str)) {
                }
                if (!TextUtils.isEmpty(str2)) {
                }
                String str6 = getSIMOperator(telephonyManager, "getSubscriberIdGemini", 0);
                String str7 = getSIMOperator(telephonyManager, "getSubscriberIdGemini", 1);
                simCardBean.setSim1Imsi(str6);
                simCardBean.setSim2Imsi(str7);
                str3 = getOperators(getSIMOperator(telephonyManager, "getSimOperatorGemini", 0));
                str4 = getOperators(getSIMOperator(telephonyManager, "getSimOperatorGemini", 1));
                simCardBean.setSimSlotIndex(getDefaultDataSub(context));
                simCardBean.setMeid(MidInfo.getMeid(context));
                simInfoQuery(context, simCardBean);
                if (TextUtils.isEmpty(str3)) {
                }
                if (TextUtils.isEmpty(str4)) {
                }
                simCardBean.setOperator(simCardBean.getSimSlotIndex() != 0 ? simCardBean.getSim1ImsiOperator() : simCardBean.getSim2ImsiOperator());
                if (!TextUtils.isEmpty(simCardBean.getOperator())) {
                }
            }
            if (!TextUtils.isEmpty(str)) {
                if (!MidInfo.isNumeric(str)) {
                    str = null;
                }
                simCardBean.setSim1Imei(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                if (!MidInfo.isNumeric(str2)) {
                    str2 = null;
                }
                simCardBean.setSim2Imei(str2);
            }
            String str62 = getSIMOperator(telephonyManager, "getSubscriberIdGemini", 0);
            String str72 = getSIMOperator(telephonyManager, "getSubscriberIdGemini", 1);
            simCardBean.setSim1Imsi(str62);
            simCardBean.setSim2Imsi(str72);
            str3 = getOperators(getSIMOperator(telephonyManager, "getSimOperatorGemini", 0));
            str4 = getOperators(getSIMOperator(telephonyManager, "getSimOperatorGemini", 1));
            simCardBean.setSimSlotIndex(getDefaultDataSub(context));
            simCardBean.setMeid(MidInfo.getMeid(context));
            simInfoQuery(context, simCardBean);
            if (TextUtils.isEmpty(str3)) {
                simCardBean.setSim1ImsiOperator(str3);
            } else if (TextUtils.isEmpty(simCardBean.getSim1carrierName())) {
                simCardBean.setSim1ImsiOperator(getIccidOperators(simCardBean.getSim1IccId()));
            } else {
                simCardBean.setSim1ImsiOperator(getCarrierOperators(simCardBean.getSim1carrierName()));
            }
            if (TextUtils.isEmpty(str4)) {
                simCardBean.setSim2ImsiOperator(str4);
            } else if (TextUtils.isEmpty(simCardBean.getSim2carrierName())) {
                simCardBean.setSim2ImsiOperator(getIccidOperators(simCardBean.getSim2IccId()));
            } else {
                simCardBean.setSim2ImsiOperator(getCarrierOperators(simCardBean.getSim2carrierName()));
            }
            simCardBean.setOperator(simCardBean.getSimSlotIndex() != 0 ? simCardBean.getSim1ImsiOperator() : simCardBean.getSim2ImsiOperator());
            if (!TextUtils.isEmpty(simCardBean.getOperator())) {
                String simOperator = telephonyManager.getSimOperator();
                if (TextUtils.isEmpty(simOperator) && Build.VERSION.SDK_INT <= 28 && checkPermission(context, Permission.READ_PHONE_STATE)) {
                    try {
                        str5 = telephonyManager.getSubscriberId();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(str5) && str5.length() >= 5) {
                        simOperator = str5.substring(0, 5);
                    }
                }
                simCardBean.setOperator(getOperators(simOperator));
            }
        }
    }

    private static boolean checkPermission(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        return packageManager != null && packageManager.checkPermission(str, context.getPackageName()) == 0;
    }

    private static String getIccidOperators(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("898600") || str.startsWith("898602") || str.startsWith("898604") || str.startsWith("898607")) {
            return "CM";
        }
        if (str.startsWith("898601") || str.startsWith("898606") || str.startsWith("898609")) {
            return "CU";
        }
        if (str.startsWith("898603") || str.startsWith("898611")) {
            return "CT";
        }
        return null;
    }

    private static String getCarrierOperators(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("中国移动")) {
                return "CM";
            }
            if (str.startsWith("中国联通")) {
                return "CU";
            }
            if (str.startsWith("中国电信")) {
                return "CT";
            }
        }
        return null;
    }

    private static void simInfoQuery(Context context, SimCardBean simCardBean) {
        Uri parse = Uri.parse("content://telephony/siminfo");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(parse, new String[]{TransferTable.COLUMN_ID, "icc_id", "sim_id", "mcc", "mnc", "carrier_name", "number"}, "sim_id>=?", new String[]{"0"}, null);
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        String string = cursor.getString(cursor.getColumnIndex("icc_id"));
                        int i = cursor.getInt(cursor.getColumnIndex("sim_id"));
                        int i2 = cursor.getInt(cursor.getColumnIndex(TransferTable.COLUMN_ID));
                        String string2 = cursor.getString(cursor.getColumnIndex("mcc"));
                        String string3 = cursor.getString(cursor.getColumnIndex("mnc"));
                        String string4 = cursor.getString(cursor.getColumnIndex("carrier_name"));
                        if (i == 0) {
                            simCardBean.setSim1IccId(string);
                            simCardBean.setSim1SimId(i);
                            simCardBean.setSim1subId(i2);
                            simCardBean.setSim1mcc(string2);
                            simCardBean.setSim1mnc(string3);
                            simCardBean.setSim1carrierName(string4);
                        } else if (i == 1) {
                            simCardBean.setSim2IccId(string);
                            simCardBean.setSim2SimId(i);
                            simCardBean.setSim2subId(i2);
                            simCardBean.setSim2mcc(string2);
                            simCardBean.setSim2mnc(string3);
                            simCardBean.setSim2carrierName(string4);
                        }
                    }
                }
                if (cursor == null) {
                    return;
                }
            } catch (Exception e) {
                Log.i("print", e.getMessage());
                if (cursor == null) {
                    return;
                }
            }
            cursor.close();
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private static boolean getSIMStateBySlot(TelephonyManager telephonyManager, String str, int i) throws MobException {
        try {
            Object invoke = Class.forName(telephonyManager.getClass().getName()).getMethod(str, Integer.TYPE).invoke(telephonyManager, Integer.valueOf(i));
            if (invoke != null) {
                if (Integer.parseInt(invoke.toString()) == 5) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            throw new MobException(str);
        }
    }

    private static int getDefaultDataSub(Context context) {
        int i = -1;
        if (Build.VERSION.SDK_INT < 22) {
            return -1;
        }
        SubscriptionManager from = SubscriptionManager.from(context);
        try {
            try {
                try {
                    Method declaredMethod = from.getClass().getDeclaredMethod("getDefaultDataSubscriptionId", new Class[0]);
                    if (declaredMethod != null) {
                        try {
                            i = ((Integer) declaredMethod.invoke(from, new Object[0])).intValue();
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                    }
                    return i;
                } catch (NoSuchMethodException unused) {
                    Method declaredMethod2 = from.getClass().getDeclaredMethod("getDefaultDataSubId", new Class[0]);
                    if (declaredMethod2 != null) {
                        try {
                            i = ((Integer) declaredMethod2.invoke(from, new Object[0])).intValue();
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            e2.printStackTrace();
                        }
                    }
                    return i;
                }
            } catch (NoSuchMethodException e3) {
                e3.printStackTrace();
                return i;
            }
        } catch (NoSuchMethodException unused2) {
            try {
                return ((SubscriptionInfo) from.getClass().getMethod("getDefaultDataSubscriptionInfo", new Class[0]).invoke(from, new Object[0])).getSimSlotIndex();
            } catch (IllegalAccessException | InvocationTargetException e4) {
                e4.printStackTrace();
                return i;
            }
        }
    }

    private static String getSIMOperator(TelephonyManager telephonyManager, String str, int i) throws MobException {
        try {
            Object invoke = Class.forName(telephonyManager.getClass().getName()).getMethod(str, Integer.TYPE).invoke(telephonyManager, Integer.valueOf(i));
            return invoke != null ? invoke.toString() : "$unknown";
        } catch (Exception unused) {
            throw new MobException(str);
        }
    }

    public static boolean hasSimCard(Context context) {
        try {
            int simState = ((TelephonyManager) context.getSystemService("phone")).getSimState();
            return (simState == 0 || simState == 1) ? false : true;
        } catch (Exception unused) {
            return true;
        }
    }
}
