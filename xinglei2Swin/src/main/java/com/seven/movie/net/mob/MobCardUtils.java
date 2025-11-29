package com.seven.movie.net.mob;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;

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
        if (!(str.startsWith(CM_MOBILE1) || str.startsWith(CM_MOBILE2) || str.startsWith(CM_MOBILE3))) {
            if (!str.startsWith(CM_MOBILE4)) {
                if (!(str.startsWith(CU_MOBILE1) || str.startsWith(CU_MOBILE2))) {
                    if (!str.startsWith(CU_MOBILE3)) {
                        if (!(str.startsWith(CT_MOBILE1) || str.startsWith(CT_MOBILE2))) {
                            if (str.startsWith(CT_MOBILE3) == null) {
                                return null;
                            }
                        }
                        return "CT";
                    }
                }
                return "CU";
            }
        }
        return "CM";
    }

    @android.annotation.SuppressLint({"HardwareIds", "MissingPermission"})
    public static void mobGetCardInfo(android.content.Context r13, com.seven.movie.net.mob.SimCardBean r14) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "getSimOperator";
        r1 = "getSimOperatorGemini";
        r2 = "getSubscriberId";
        r3 = "getSubscriberIdGemini";
        r4 = "getDeviceId";
        r5 = "getDeviceIdGemini";
        r6 = "getSimState";
        r7 = "getSimStateGemini";
        r8 = "phone";
        r8 = r13.getSystemService(r8);
        r8 = (android.telephony.TelephonyManager) r8;
        if (r8 != 0) goto L_0x001b;
    L_0x001a:
        return;
    L_0x001b:
        r9 = r8.getSimState();
        r10 = 5;
        r11 = 1;
        r12 = 0;
        if (r9 != r10) goto L_0x0026;
    L_0x0024:
        r9 = 1;
        goto L_0x0027;
    L_0x0026:
        r9 = 0;
    L_0x0027:
        r9 = getSIMStateBySlot(r8, r7, r12);	 Catch:{ MobException -> 0x0030 }
        r6 = getSIMStateBySlot(r8, r7, r11);	 Catch:{ MobException -> 0x0030 }
        goto L_0x0044;
    L_0x0030:
        r9 = getSIMStateBySlot(r8, r6, r12);	 Catch:{ MobException -> 0x0039 }
        r6 = getSIMStateBySlot(r8, r6, r11);	 Catch:{ MobException -> 0x0039 }
        goto L_0x0044;
    L_0x0039:
        r6 = move-exception;
        r7 = TAG;
        r6 = r6.toString();
        android.util.Log.i(r7, r6);
        r6 = 0;
    L_0x0044:
        r14.setSim1Ready(r9);
        r14.setSim2Ready(r6);
        if (r9 == 0) goto L_0x0050;
    L_0x004c:
        if (r6 == 0) goto L_0x0050;
    L_0x004e:
        r6 = 1;
        goto L_0x0051;
    L_0x0050:
        r6 = 0;
    L_0x0051:
        r14.setTwoCard(r6);
        r6 = 0;
        r7 = getSIMOperator(r8, r5, r12);	 Catch:{ MobException -> 0x005e }
        r4 = getSIMOperator(r8, r5, r11);	 Catch:{ MobException -> 0x005f }
        goto L_0x0073;
    L_0x005e:
        r7 = r6;
    L_0x005f:
        r7 = getSIMOperator(r8, r4, r12);	 Catch:{ MobException -> 0x0068 }
        r4 = getSIMOperator(r8, r4, r11);	 Catch:{ MobException -> 0x0068 }
        goto L_0x0073;
    L_0x0068:
        r4 = move-exception;
        r5 = TAG;
        r4 = r4.toString();
        android.util.Log.i(r5, r4);
        r4 = r6;
    L_0x0073:
        r5 = android.text.TextUtils.isEmpty(r7);
        if (r5 != 0) goto L_0x0084;
    L_0x0079:
        r5 = com.seven.movie.net.mob.MidInfo.isNumeric(r7);
        if (r5 == 0) goto L_0x0080;
    L_0x007f:
        goto L_0x0081;
    L_0x0080:
        r7 = r6;
    L_0x0081:
        r14.setSim1Imei(r7);
    L_0x0084:
        r5 = android.text.TextUtils.isEmpty(r4);
        if (r5 != 0) goto L_0x0095;
    L_0x008a:
        r5 = com.seven.movie.net.mob.MidInfo.isNumeric(r4);
        if (r5 == 0) goto L_0x0091;
    L_0x0090:
        goto L_0x0092;
    L_0x0091:
        r4 = r6;
    L_0x0092:
        r14.setSim2Imei(r4);
    L_0x0095:
        r4 = getSIMOperator(r8, r3, r12);	 Catch:{ MobException -> 0x009e }
        r2 = getSIMOperator(r8, r3, r11);	 Catch:{ MobException -> 0x009f }
        goto L_0x00b3;
    L_0x009e:
        r4 = r6;
    L_0x009f:
        r4 = getSIMOperator(r8, r2, r12);	 Catch:{ MobException -> 0x00a8 }
        r2 = getSIMOperator(r8, r2, r11);	 Catch:{ MobException -> 0x00a8 }
        goto L_0x00b3;
    L_0x00a8:
        r2 = move-exception;
        r3 = TAG;
        r2 = r2.toString();
        android.util.Log.i(r3, r2);
        r2 = r6;
    L_0x00b3:
        r14.setSim1Imsi(r4);
        r14.setSim2Imsi(r2);
        r2 = getSIMOperator(r8, r1, r12);	 Catch:{ MobException -> 0x00ca }
        r2 = getOperators(r2);	 Catch:{ MobException -> 0x00ca }
        r1 = getSIMOperator(r8, r1, r11);	 Catch:{ MobException -> 0x00cb }
        r0 = getOperators(r1);	 Catch:{ MobException -> 0x00cb }
        goto L_0x00e7;
    L_0x00ca:
        r2 = r6;
    L_0x00cb:
        r1 = getSIMOperator(r8, r0, r12);	 Catch:{ MobException -> 0x00dc }
        r2 = getOperators(r1);	 Catch:{ MobException -> 0x00dc }
        r0 = getSIMOperator(r8, r0, r11);	 Catch:{ MobException -> 0x00dc }
        r0 = getOperators(r0);	 Catch:{ MobException -> 0x00dc }
        goto L_0x00e7;
    L_0x00dc:
        r0 = move-exception;
        r1 = TAG;
        r0 = r0.toString();
        android.util.Log.i(r1, r0);
        r0 = r6;
    L_0x00e7:
        r1 = getDefaultDataSub(r13);
        r14.setSimSlotIndex(r1);
        r1 = com.seven.movie.net.mob.MidInfo.getMeid(r13);
        r14.setMeid(r1);
        simInfoQuery(r13, r14);
        r1 = android.text.TextUtils.isEmpty(r2);
        if (r1 == 0) goto L_0x0120;
    L_0x00fe:
        r1 = r14.getSim1carrierName();
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 == 0) goto L_0x0114;
    L_0x0108:
        r1 = r14.getSim1IccId();
        r1 = getIccidOperators(r1);
        r14.setSim1ImsiOperator(r1);
        goto L_0x0123;
    L_0x0114:
        r1 = r14.getSim1carrierName();
        r1 = getCarrierOperators(r1);
        r14.setSim1ImsiOperator(r1);
        goto L_0x0123;
    L_0x0120:
        r14.setSim1ImsiOperator(r2);
    L_0x0123:
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 == 0) goto L_0x014b;
    L_0x0129:
        r0 = r14.getSim2carrierName();
        r0 = android.text.TextUtils.isEmpty(r0);
        if (r0 == 0) goto L_0x013f;
    L_0x0133:
        r0 = r14.getSim2IccId();
        r0 = getIccidOperators(r0);
        r14.setSim2ImsiOperator(r0);
        goto L_0x014e;
    L_0x013f:
        r0 = r14.getSim2carrierName();
        r0 = getCarrierOperators(r0);
        r14.setSim2ImsiOperator(r0);
        goto L_0x014e;
    L_0x014b:
        r14.setSim2ImsiOperator(r0);
    L_0x014e:
        r0 = r14.getSimSlotIndex();
        if (r0 != 0) goto L_0x0159;
    L_0x0154:
        r0 = r14.getSim1ImsiOperator();
        goto L_0x015d;
    L_0x0159:
        r0 = r14.getSim2ImsiOperator();
    L_0x015d:
        r14.setOperator(r0);
        r0 = r14.getOperator();
        r0 = android.text.TextUtils.isEmpty(r0);
        if (r0 == 0) goto L_0x01a2;
    L_0x016a:
        r0 = r8.getSimOperator();
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 == 0) goto L_0x019b;
    L_0x0174:
        r1 = android.os.Build.VERSION.SDK_INT;
        r2 = 28;
        if (r1 > r2) goto L_0x019b;
    L_0x017a:
        r1 = "android.permission.READ_PHONE_STATE";
        r13 = checkPermission(r13, r1);
        if (r13 == 0) goto L_0x019b;
    L_0x0182:
        r6 = r8.getSubscriberId();	 Catch:{ Exception -> 0x0187 }
        goto L_0x018b;
    L_0x0187:
        r13 = move-exception;
        r13.printStackTrace();
    L_0x018b:
        r13 = android.text.TextUtils.isEmpty(r6);
        if (r13 != 0) goto L_0x019b;
    L_0x0191:
        r13 = r6.length();
        if (r13 < r10) goto L_0x019b;
    L_0x0197:
        r0 = r6.substring(r12, r10);
    L_0x019b:
        r13 = getOperators(r0);
        r14.setOperator(r13);
    L_0x01a2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.mob.MobCardUtils.mobGetCardInfo(android.content.Context, com.seven.movie.net.mob.SimCardBean):void");
    }

    private static boolean checkPermission(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        return (packageManager == null || packageManager.checkPermission(str, context.getPackageName()) != null) ? null : true;
    }

    private static String getIccidOperators(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!(str.startsWith("898600") || str.startsWith("898602") || str.startsWith("898604"))) {
            if (!str.startsWith("898607")) {
                if (!(str.startsWith("898601") || str.startsWith("898606"))) {
                    if (!str.startsWith("898609")) {
                        if (!str.startsWith("898603")) {
                            if (str.startsWith("898611") == null) {
                                return null;
                            }
                        }
                        return "CT";
                    }
                }
                return "CU";
            }
        }
        return "CM";
    }

    private static String getCarrierOperators(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("中国移动")) {
                return "CM";
            }
            if (str.startsWith("中国联通")) {
                return "CU";
            }
            if (str.startsWith("中国电信") != null) {
                return "CT";
            }
        }
        return null;
    }

    private static void simInfoQuery(Context context, SimCardBean simCardBean) {
        Uri parse = Uri.parse("content://telephony/siminfo");
        ContentResolver contentResolver = context.getContentResolver();
        context = null;
        try {
            context = contentResolver.query(parse, new String[]{TransferTable.COLUMN_ID, "icc_id", "sim_id", "mcc", "mnc", "carrier_name", "number"}, "sim_id>=?", new String[]{"0"}, null);
            if (context != null) {
                while (context.moveToNext()) {
                    String string = context.getString(context.getColumnIndex("icc_id"));
                    int i = context.getInt(context.getColumnIndex("sim_id"));
                    int i2 = context.getInt(context.getColumnIndex(TransferTable.COLUMN_ID));
                    String string2 = context.getString(context.getColumnIndex("mcc"));
                    String string3 = context.getString(context.getColumnIndex("mnc"));
                    String string4 = context.getString(context.getColumnIndex("carrier_name"));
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
            if (context == null) {
            }
        } catch (SimCardBean simCardBean2) {
            Log.i("print", simCardBean2.getMessage());
        } finally {
            if (context != null) {
                context.close();
            }
        }
    }

    private static boolean getSIMStateBySlot(android.telephony.TelephonyManager r5, java.lang.String r6, int r7) throws com.seven.movie.net.mob.MobException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r5.getClass();	 Catch:{ Exception -> 0x0034 }
        r0 = r0.getName();	 Catch:{ Exception -> 0x0034 }
        r0 = java.lang.Class.forName(r0);	 Catch:{ Exception -> 0x0034 }
        r1 = 1;	 Catch:{ Exception -> 0x0034 }
        r2 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x0034 }
        r3 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x0034 }
        r4 = 0;	 Catch:{ Exception -> 0x0034 }
        r2[r4] = r3;	 Catch:{ Exception -> 0x0034 }
        r0 = r0.getMethod(r6, r2);	 Catch:{ Exception -> 0x0034 }
        r2 = new java.lang.Object[r1];	 Catch:{ Exception -> 0x0034 }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ Exception -> 0x0034 }
        r2[r4] = r7;	 Catch:{ Exception -> 0x0034 }
        r5 = r0.invoke(r5, r2);	 Catch:{ Exception -> 0x0034 }
        if (r5 == 0) goto L_0x0032;	 Catch:{ Exception -> 0x0034 }
    L_0x0026:
        r5 = r5.toString();	 Catch:{ Exception -> 0x0034 }
        r5 = java.lang.Integer.parseInt(r5);	 Catch:{ Exception -> 0x0034 }
        r6 = 5;
        if (r5 != r6) goto L_0x0032;
    L_0x0031:
        goto L_0x0033;
    L_0x0032:
        r1 = 0;
    L_0x0033:
        return r1;
    L_0x0034:
        r5 = new com.seven.movie.net.mob.MobException;
        r5.<init>(r6);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.mob.MobCardUtils.getSIMStateBySlot(android.telephony.TelephonyManager, java.lang.String, int):boolean");
    }

    private static int getDefaultDataSub(android.content.Context r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = -1;
        r2 = 22;
        if (r0 < r2) goto L_0x0075;
    L_0x0007:
        r5 = android.telephony.SubscriptionManager.from(r5);
        r0 = 0;
        r2 = r5.getClass();	 Catch:{ NoSuchMethodException -> 0x002e }
        r3 = "getDefaultDataSubscriptionId";	 Catch:{ NoSuchMethodException -> 0x002e }
        r4 = new java.lang.Class[r0];	 Catch:{ NoSuchMethodException -> 0x002e }
        r2 = r2.getDeclaredMethod(r3, r4);	 Catch:{ NoSuchMethodException -> 0x002e }
        if (r2 == 0) goto L_0x0075;
    L_0x001a:
        r3 = new java.lang.Object[r0];	 Catch:{ IllegalAccessException -> 0x0029, InvocationTargetException -> 0x0027 }
        r2 = r2.invoke(r5, r3);	 Catch:{ IllegalAccessException -> 0x0029, InvocationTargetException -> 0x0027 }
        r2 = (java.lang.Integer) r2;	 Catch:{ IllegalAccessException -> 0x0029, InvocationTargetException -> 0x0027 }
        r1 = r2.intValue();	 Catch:{ IllegalAccessException -> 0x0029, InvocationTargetException -> 0x0027 }
        goto L_0x0075;
    L_0x0027:
        r2 = move-exception;
        goto L_0x002a;
    L_0x0029:
        r2 = move-exception;
    L_0x002a:
        r2.printStackTrace();	 Catch:{ NoSuchMethodException -> 0x002e }
        goto L_0x0075;
    L_0x002e:
        r2 = r5.getClass();	 Catch:{ NoSuchMethodException -> 0x0050 }
        r3 = "getDefaultDataSubId";	 Catch:{ NoSuchMethodException -> 0x0050 }
        r4 = new java.lang.Class[r0];	 Catch:{ NoSuchMethodException -> 0x0050 }
        r2 = r2.getDeclaredMethod(r3, r4);	 Catch:{ NoSuchMethodException -> 0x0050 }
        if (r2 == 0) goto L_0x0075;
    L_0x003c:
        r3 = new java.lang.Object[r0];	 Catch:{ IllegalAccessException -> 0x004b, InvocationTargetException -> 0x0049 }
        r2 = r2.invoke(r5, r3);	 Catch:{ IllegalAccessException -> 0x004b, InvocationTargetException -> 0x0049 }
        r2 = (java.lang.Integer) r2;	 Catch:{ IllegalAccessException -> 0x004b, InvocationTargetException -> 0x0049 }
        r1 = r2.intValue();	 Catch:{ IllegalAccessException -> 0x004b, InvocationTargetException -> 0x0049 }
        goto L_0x0075;
    L_0x0049:
        r2 = move-exception;
        goto L_0x004c;
    L_0x004b:
        r2 = move-exception;
    L_0x004c:
        r2.printStackTrace();	 Catch:{ NoSuchMethodException -> 0x0050 }
        goto L_0x0075;
    L_0x0050:
        r2 = r5.getClass();	 Catch:{ NoSuchMethodException -> 0x0071 }
        r3 = "getDefaultDataSubscriptionInfo";	 Catch:{ NoSuchMethodException -> 0x0071 }
        r4 = new java.lang.Class[r0];	 Catch:{ NoSuchMethodException -> 0x0071 }
        r2 = r2.getMethod(r3, r4);	 Catch:{ NoSuchMethodException -> 0x0071 }
        r0 = new java.lang.Object[r0];	 Catch:{ IllegalAccessException -> 0x006c, InvocationTargetException -> 0x006a }
        r5 = r2.invoke(r5, r0);	 Catch:{ IllegalAccessException -> 0x006c, InvocationTargetException -> 0x006a }
        r5 = (android.telephony.SubscriptionInfo) r5;	 Catch:{ IllegalAccessException -> 0x006c, InvocationTargetException -> 0x006a }
        r5 = r5.getSimSlotIndex();	 Catch:{ IllegalAccessException -> 0x006c, InvocationTargetException -> 0x006a }
        r1 = r5;
        goto L_0x0075;
    L_0x006a:
        r5 = move-exception;
        goto L_0x006d;
    L_0x006c:
        r5 = move-exception;
    L_0x006d:
        r5.printStackTrace();	 Catch:{ NoSuchMethodException -> 0x0071 }
        goto L_0x0075;
    L_0x0071:
        r5 = move-exception;
        r5.printStackTrace();
    L_0x0075:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.mob.MobCardUtils.getDefaultDataSub(android.content.Context):int");
    }

    private static java.lang.String getSIMOperator(android.telephony.TelephonyManager r5, java.lang.String r6, int r7) throws com.seven.movie.net.mob.MobException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r5.getClass();	 Catch:{ Exception -> 0x002e }
        r0 = r0.getName();	 Catch:{ Exception -> 0x002e }
        r0 = java.lang.Class.forName(r0);	 Catch:{ Exception -> 0x002e }
        r1 = 1;	 Catch:{ Exception -> 0x002e }
        r2 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x002e }
        r3 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x002e }
        r4 = 0;	 Catch:{ Exception -> 0x002e }
        r2[r4] = r3;	 Catch:{ Exception -> 0x002e }
        r0 = r0.getMethod(r6, r2);	 Catch:{ Exception -> 0x002e }
        r1 = new java.lang.Object[r1];	 Catch:{ Exception -> 0x002e }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ Exception -> 0x002e }
        r1[r4] = r7;	 Catch:{ Exception -> 0x002e }
        r5 = r0.invoke(r5, r1);	 Catch:{ Exception -> 0x002e }
        if (r5 == 0) goto L_0x002b;	 Catch:{ Exception -> 0x002e }
    L_0x0026:
        r5 = r5.toString();	 Catch:{ Exception -> 0x002e }
        goto L_0x002d;
    L_0x002b:
        r5 = "$unknown";
    L_0x002d:
        return r5;
    L_0x002e:
        r5 = new com.seven.movie.net.mob.MobException;
        r5.<init>(r6);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.mob.MobCardUtils.getSIMOperator(android.telephony.TelephonyManager, java.lang.String, int):java.lang.String");
    }

    public static boolean hasSimCard(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 1;
        r1 = "phone";	 Catch:{ Exception -> 0x0014 }
        r2 = r2.getSystemService(r1);	 Catch:{ Exception -> 0x0014 }
        r2 = (android.telephony.TelephonyManager) r2;	 Catch:{ Exception -> 0x0014 }
        r2 = r2.getSimState();	 Catch:{ Exception -> 0x0014 }
        r1 = 0;
        if (r2 == 0) goto L_0x0013;
    L_0x0010:
        if (r2 == r0) goto L_0x0013;
    L_0x0012:
        goto L_0x0014;
    L_0x0013:
        r0 = 0;
    L_0x0014:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.mob.MobCardUtils.hasSimCard(android.content.Context):boolean");
    }
}
