package com.heytap.mcssdk.n;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class d {
    public static final String APP_ID = "appID";
    public static final String APP_PACKAGE = "appPackage";
    public static final String BALANCE_TIME = "balanceTime";
    public static final String CONTENT = "content";
    public static final int CONTENT_DISTINCT = 1;
    public static final int CONTENT__NOT_DISTINCT = 0;
    public static final int DELIVERY_FORCED = 1;
    public static final int DELIVERY_NOT_FORCED = 0;
    public static final String DESCRIPTION = "description";
    public static final String DISTINCT_CONTENT = "distinctBycontent";
    public static final String END_DATE = "endDate";
    public static final String FORCED_DELIVERY = "forcedDelivery";
    public static final String GLOBAL_ID = "globalID";
    public static final String MESSAGE = "message";
    public static final int MESSAGE_ALARM = 4100;
    public static final int MESSAGE_APP = 4098;
    public static final int MESSAGE_BASE = 4096;
    public static final int MESSAGE_CMD_DATA = 4105;
    public static final int MESSAGE_FIND_PHONE = 4101;
    public static final String MESSAGE_ID = "messageID";
    public static final int MESSAGE_LAUNCH_ALARM = 4102;
    public static final int MESSAGE_NOTIFICATION = 4097;
    public static final int MESSAGE_P2P = 4099;
    public static final int MESSAGE_SMS_DATA = 4106;
    public static final int MESSAGE_SPT_DATA = 4103;
    public static final int MESSAGE_STAT = 4196;
    public static final String PRIORITY = "priority";
    public static final String RULE = "rule";
    public static final String SHOW_MODE = "showMode";
    public static final String START_DATE = "startDate";
    public static final String TASK_ID = "taskID";
    public static final String TIME_RANGES = "timeRanges";
    public static final String TITLE = "title";
    public static final String TYPE = "type";

    /* renamed from: a  reason: collision with root package name */
    private int f5342a;

    /* renamed from: b  reason: collision with root package name */
    private String f5343b;

    /* renamed from: c  reason: collision with root package name */
    private String f5344c = "";

    /* renamed from: ًًٌٌٍٍََََُِِّْْٕٖٜٜٟٕٖٖٕٕٟ٘ٞ٘ٓٓٛٙٙٚٙٙٛٓ  reason: not valid java name and contains not printable characters */
    private static String m4379(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15336));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9818));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58268));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍَََََُُُِِّّْْْْٕٟٜٟٝٗٗٞٔٔٛ٘ٚ٘ٛٚ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m4380(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 712189761;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        return this.f5343b;
    }

    public void a(int i2) {
        this.f5342a = i2;
    }

    public void a(String str) {
        this.f5343b = str;
    }

    public int b() {
        return this.f5342a;
    }

    public void b(int i2) {
        this.f5344c = String.valueOf(i2);
    }

    public void b(String str) {
        this.f5344c = str;
    }

    public String c() {
        return this.f5344c;
    }

    public abstract int d();
}
