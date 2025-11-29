package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.os.Build.VERSION;
import java.util.List;

public final class StrictChecker implements PermissionChecker {
    public boolean hasPermission(Context context, String... strArr) {
        if (VERSION.SDK_INT < 21) {
            return true;
        }
        for (String hasPermission : strArr) {
            if (!hasPermission(context, hasPermission)) {
                return false;
            }
        }
        return true;
    }

    public boolean hasPermission(Context context, List<String> list) {
        if (VERSION.SDK_INT < 21) {
            return true;
        }
        for (String hasPermission : list) {
            if (!hasPermission(context, hasPermission)) {
                return null;
            }
        }
        return true;
    }

    private boolean hasPermission(android.content.Context r5, java.lang.String r6) {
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
        r4 = this;
        r0 = -1;
        r1 = 0;
        r2 = r6.hashCode();	 Catch:{ all -> 0x0178 }
        r3 = 1;	 Catch:{ all -> 0x0178 }
        switch(r2) {
            case -2062386608: goto L_0x010f;
            case -1928411001: goto L_0x0105;
            case -1921431796: goto L_0x00fa;
            case -1888586689: goto L_0x00f0;
            case -1479758289: goto L_0x00e5;
            case -1238066820: goto L_0x00da;
            case -895679497: goto L_0x00cf;
            case -895673731: goto L_0x00c4;
            case -406040016: goto L_0x00b9;
            case -63024214: goto L_0x00af;
            case -5573545: goto L_0x00a3;
            case 52602690: goto L_0x0097;
            case 112197485: goto L_0x008b;
            case 214526995: goto L_0x0080;
            case 463403621: goto L_0x0075;
            case 603653886: goto L_0x006a;
            case 610633091: goto L_0x005e;
            case 784519842: goto L_0x0052;
            case 952819282: goto L_0x0046;
            case 1271781903: goto L_0x003b;
            case 1365911975: goto L_0x002f;
            case 1831139720: goto L_0x0023;
            case 1977429404: goto L_0x0018;
            case 2133799037: goto L_0x000c;
            default: goto L_0x000a;
        };	 Catch:{ all -> 0x0178 }
    L_0x000a:
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x000c:
        r2 = "com.android.voicemail.permission.ADD_VOICEMAIL";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0014:
        r0 = 13;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0018:
        r2 = "android.permission.READ_CONTACTS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0020:
        r0 = 3;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0023:
        r2 = "android.permission.RECORD_AUDIO";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x002b:
        r0 = 8;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x002f:
        r2 = "android.permission.WRITE_EXTERNAL_STORAGE";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0037:
        r0 = 23;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x003b:
        r2 = "android.permission.GET_ACCOUNTS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0043:
        r0 = 5;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0046:
        r2 = "android.permission.PROCESS_OUTGOING_CALLS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x004e:
        r0 = 15;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0052:
        r2 = "android.permission.USE_SIP";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x005a:
        r0 = 14;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x005e:
        r2 = "android.permission.WRITE_CALL_LOG";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0066:
        r0 = 12;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x006a:
        r2 = "android.permission.WRITE_CALENDAR";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0072:
        r0 = 1;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0075:
        r2 = "android.permission.CAMERA";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x007d:
        r0 = 2;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0080:
        r2 = "android.permission.WRITE_CONTACTS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0088:
        r0 = 4;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x008b:
        r2 = "android.permission.CALL_PHONE";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0093:
        r0 = 10;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0097:
        r2 = "android.permission.SEND_SMS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x009f:
        r0 = 17;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00a3:
        r2 = "android.permission.READ_PHONE_STATE";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00ab:
        r0 = 9;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00af:
        r2 = "android.permission.ACCESS_COARSE_LOCATION";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00b7:
        r0 = 6;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00b9:
        r2 = "android.permission.READ_EXTERNAL_STORAGE";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00c1:
        r0 = 22;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00c4:
        r2 = "android.permission.RECEIVE_SMS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00cc:
        r0 = 21;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00cf:
        r2 = "android.permission.RECEIVE_MMS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00d7:
        r0 = 18;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00da:
        r2 = "android.permission.BODY_SENSORS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00e2:
        r0 = 16;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00e5:
        r2 = "android.permission.RECEIVE_WAP_PUSH";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00ed:
        r0 = 20;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00f0:
        r2 = "android.permission.ACCESS_FINE_LOCATION";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00f8:
        r0 = 7;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x00fa:
        r2 = "android.permission.READ_CALL_LOG";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0102:
        r0 = 11;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0105:
        r2 = "android.permission.READ_CALENDAR";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x010d:
        r0 = 0;	 Catch:{ all -> 0x0178 }
        goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x010f:
        r2 = "android.permission.READ_SMS";	 Catch:{ all -> 0x0178 }
        r6 = r6.equals(r2);	 Catch:{ all -> 0x0178 }
        if (r6 == 0) goto L_0x0119;	 Catch:{ all -> 0x0178 }
    L_0x0117:
        r0 = 19;	 Catch:{ all -> 0x0178 }
    L_0x0119:
        switch(r0) {
            case 0: goto L_0x0172;
            case 1: goto L_0x016d;
            case 2: goto L_0x0168;
            case 3: goto L_0x0163;
            case 4: goto L_0x015e;
            case 5: goto L_0x015d;
            case 6: goto L_0x0158;
            case 7: goto L_0x0153;
            case 8: goto L_0x014e;
            case 9: goto L_0x0149;
            case 10: goto L_0x0148;
            case 11: goto L_0x0143;
            case 12: goto L_0x013e;
            case 13: goto L_0x0139;
            case 14: goto L_0x0134;
            case 15: goto L_0x0133;
            case 16: goto L_0x012e;
            case 17: goto L_0x012d;
            case 18: goto L_0x012d;
            case 19: goto L_0x0128;
            case 20: goto L_0x0127;
            case 21: goto L_0x0127;
            case 22: goto L_0x0122;
            case 23: goto L_0x011d;
            default: goto L_0x011c;
        };	 Catch:{ all -> 0x0178 }
    L_0x011c:
        goto L_0x0177;	 Catch:{ all -> 0x0178 }
    L_0x011d:
        r5 = checkWriteStorage();	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0122:
        r5 = checkReadStorage();	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0127:
        return r3;	 Catch:{ all -> 0x0178 }
    L_0x0128:
        r5 = checkReadSms(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x012d:
        return r3;	 Catch:{ all -> 0x0178 }
    L_0x012e:
        r5 = checkSensors(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0133:
        return r3;	 Catch:{ all -> 0x0178 }
    L_0x0134:
        r5 = checkSip(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0139:
        r5 = checkAddVoicemail(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x013e:
        r5 = checkWriteCallLog(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0143:
        r5 = checkReadCallLog(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0148:
        return r3;	 Catch:{ all -> 0x0178 }
    L_0x0149:
        r5 = checkReadPhoneState(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x014e:
        r5 = checkRecordAudio(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0153:
        r5 = checkFineLocation(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0158:
        r5 = checkCoarseLocation(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x015d:
        return r3;	 Catch:{ all -> 0x0178 }
    L_0x015e:
        r5 = checkWriteContacts(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0163:
        r5 = checkReadContacts(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0168:
        r5 = checkCamera(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x016d:
        r5 = checkWriteCalendar(r5);	 Catch:{ all -> 0x0178 }
        return r5;	 Catch:{ all -> 0x0178 }
    L_0x0172:
        r5 = checkReadCalendar(r5);	 Catch:{ all -> 0x0178 }
        return r5;
    L_0x0177:
        return r3;
    L_0x0178:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.checker.StrictChecker.hasPermission(android.content.Context, java.lang.String):boolean");
    }

    private static boolean checkReadCalendar(Context context) throws Throwable {
        return new CalendarReadTest(context).test();
    }

    private static boolean checkWriteCalendar(Context context) throws Throwable {
        return new CalendarWriteTest(context).test();
    }

    private static boolean checkCamera(Context context) throws Throwable {
        return new CameraTest(context).test();
    }

    private static boolean checkReadContacts(Context context) throws Throwable {
        return new ContactsReadTest(context).test();
    }

    private static boolean checkWriteContacts(Context context) throws Throwable {
        return new ContactsWriteTest(context.getContentResolver()).test();
    }

    private static boolean checkCoarseLocation(Context context) throws Throwable {
        return new LocationCoarseTest(context).test();
    }

    private static boolean checkFineLocation(Context context) throws Throwable {
        return new LocationFineTest(context).test();
    }

    private static boolean checkRecordAudio(Context context) throws Throwable {
        return new RecordAudioTest(context).test();
    }

    private static boolean checkReadPhoneState(Context context) throws Throwable {
        return new PhoneStateReadTest(context).test();
    }

    private static boolean checkReadCallLog(Context context) throws Throwable {
        return new CallLogReadTest(context).test();
    }

    private static boolean checkWriteCallLog(Context context) throws Throwable {
        return new CallLogWriteTest(context).test();
    }

    private static boolean checkAddVoicemail(Context context) throws Throwable {
        return new AddVoicemailTest(context).test();
    }

    private static boolean checkSip(Context context) throws Throwable {
        return new SipTest(context).test();
    }

    private static boolean checkSensors(Context context) throws Throwable {
        return new SensorsTest(context).test();
    }

    private static boolean checkReadSms(Context context) throws Throwable {
        return new SmsReadTest(context).test();
    }

    private static boolean checkReadStorage() throws Throwable {
        return new StorageReadTest().test();
    }

    private static boolean checkWriteStorage() throws Throwable {
        return new StorageWriteTest().test();
    }
}
