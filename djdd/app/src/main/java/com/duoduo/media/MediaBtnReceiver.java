package com.duoduo.media;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Handler;
import android.view.KeyEvent;
import com.duoduo.util.b0;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.n0;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* loaded from: classes.dex */
public class MediaBtnReceiver extends BroadcastReceiver {

    /* renamed from: b  reason: collision with root package name */
    private static boolean f3964b = false;

    /* renamed from: c  reason: collision with root package name */
    private static final int f3965c = 1000;

    /* renamed from: d  reason: collision with root package name */
    private static final int f3966d = 250;

    /* renamed from: e  reason: collision with root package name */
    private static final int f3967e = 500;

    /* renamed from: f  reason: collision with root package name */
    private static long f3968f;

    /* renamed from: g  reason: collision with root package name */
    private static long f3969g;

    /* renamed from: h  reason: collision with root package name */
    private static int f3970h;

    /* renamed from: i  reason: collision with root package name */
    private static Handler f3971i = new Handler();

    /* renamed from: a  reason: collision with root package name */
    private final String f3972a = m2891("䤞곚扄ﾖ䤲곽払ﾋ䤧곐扎ﾭ䤶곜扅ﾖ䤥곚扒").intern();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        /* renamed from: ًٌٍٍَََُِّّْْٖٟٖٕٝٝٝٙٙٞٓٙٚٓٔٚٛٚٝٛٓٔٚ٘ٛٚٔ  reason: not valid java name and contains not printable characters */
        private static int m2893(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 472721785;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍَُِِِِِْٖٜٟٖٜٖٖٜٕٕٖٝٗٛٗٛٗٔٝٝٝٞٓٞٔٞ  reason: not valid java name and contains not printable characters */
        private static String m2894(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25885));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 515));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19455));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            com.duoduo.util.v0.a.c(m2894("敐ɦ䮛ﾖ敼Ɂ䮊ﾋ敩ɬ䮑ﾭ數ɠ䮚ﾖ敫ɦ䮍").intern(), m2894("敭ɯ䮞ﾆ攽ɬ䮍\uffdf敮ɷ䮐ﾏ").intern());
            MediaBtnReceiver.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        /* renamed from: ًًٌٌٌٌٍُّّْْٟٟٟٕٖٕٟٟٜٜٖٖٞٚٓٓٞٞٝٚٚٗٙٙٗٙٔٚ  reason: not valid java name and contains not printable characters */
        private static String m2895(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13182));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39077));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12080));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌََُُِِّّْْْٖٟٟٖٟٖٟٕٗٔٝٗٞٙٔ٘ٓٔٙٞٚ٘ٗٗٛٗٛ  reason: not valid java name and contains not printable characters */
        private static int m2896(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-410051021);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.duoduo.util.v0.a.c(m2895("㌳飀⽔ﾖ㌟飧⽅ﾋ㌊飊⽞ﾭ㌛飆⽕ﾖ㌈飀⽂").intern(), m2895("㌎飉⽑ﾆ㍞飋⽕ﾇ㌊").intern());
            e.x().s();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        c() {
        }

        /* renamed from: ًًًًًٌُُُِِّّّّْٜٟٕٟٖٖٓٚٛٞٓٚٙٝٞ٘ٔٔ٘ٗٛ٘٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m2897(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1475933627);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٌٍََََُُُِْْْْٖٜٜٝٙٝٙٞٞٛٔٛٛٝٙٚٗٚٞٔ  reason: not valid java name and contains not printable characters */
        private static String m2898(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32424));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44200));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8321));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            com.duoduo.util.v0.a.c(m2898("绥곍⃥ﾖ绉곪\u20f4ﾋ络곇⃯ﾭ绍곋⃤ﾖ绞곍\u20f3").intern(), m2898("绘계⃠ﾆ纈곘\u20f3ﾚ绞곁⃮ﾊ绛").intern());
            e.x().w();
        }
    }

    static {
        StubApp.interface11(4983);
    }

    /* renamed from: ًًٌٌٌٍَُِِّّّّْْٖٟٕٕٜٕٟٖٖٕٕٝٙٛٛٙٞٔٙٓٞٞٚٛ  reason: not valid java name and contains not printable characters */
    private static String m2891(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18771));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44223));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25120));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍَُّّّْْْٟٖٜٜٕٖٟٜٜٖٕٟٟٜ٘ٝٓٛٗ٘ٚٝٗٞٗٚ  reason: not valid java name and contains not printable characters */
    private static int m2892(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 472536015;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (f0.a(m2891("䤠곏承ﾗ䤶곞扄ﾏ䤻곐扎ﾚ䤌곜扏ﾑ䤧곍扏ﾓ").intern(), true)) {
            abortBroadcast();
            d.e.b.a.SEND_HEADSET_MSG = true;
            KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra(m2891("䤲곑扄ﾍ䤼곖扄\uffd1䤺곑扔ﾚ䤽곋戎ﾚ䤫곋扒ﾞ䥽곴扥ﾦ䤌곺扶ﾺ䤝곫").intern());
            if (keyEvent != null) {
                if (m2891("䤲곑扄ﾍ䤼곖扄\uffd1䤺곑扔ﾚ䤽곋戎ﾞ䤰곋扉ﾐ䤽겑扭ﾺ䤗곶扡ﾠ䤑곪扴ﾫ䤜곱").intern().equals(intent.getAction())) {
                    int keyCode = keyEvent.getKeyCode();
                    int action = keyEvent.getAction();
                    long eventTime = keyEvent.getEventTime();
                    String intern = m2891("䤞곚扄ﾖ䤲곽払ﾋ䤧곐扎ﾭ䤶곜扅ﾖ䤥곚扒").intern();
                    com.duoduo.util.v0.a.b(intern, "" + eventTime + m2891("䥿겟扫ﾚ䤪과扏ﾛ䤶겅戀").intern() + keyCode + m2891("䥿겟扫ﾚ䤪곾扃ﾋ䤺곐扎ￅ").intern() + action);
                    if (keyCode != 79) {
                        if (!(keyCode == 126 || keyCode == 127)) {
                            switch (keyCode) {
                                case 85:
                                    break;
                                case 86:
                                    e.x().v();
                                    return;
                                case 87:
                                    com.duoduo.util.v0.a.b(intern, m2891("䤡곚扃ﾚ䤺곉扅\uffdf䤾곌扇\uffdf䤘곺批ﾼ䤜곻扥ﾠ䤞곺扤ﾶ䤒고扮ﾺ䤋곫").intern());
                                    if (b0.a(intern, 500L).booleanValue()) {
                                        com.duoduo.util.v0.a.b(intern, m2891("䤣곓扁ﾆ䥳곑扅ﾇ䤧").intern());
                                        e.x().s();
                                        return;
                                    }
                                    return;
                                case 88:
                                    com.duoduo.util.v0.a.b(intern, m2891("䤡곚扃ﾚ䤺곉扅\uffdf䤾곌扇\uffdf䤘곺批ﾼ䤜곻扥ﾠ䤞곺扤ﾶ䤒고扰ﾭ䤖곩扩ﾰ䤆곬").intern());
                                    if (b0.a(intern).booleanValue()) {
                                        com.duoduo.util.v0.a.b(intern, m2891("䤣곓扁ﾆ䥳곏扒ﾚ䤥곖扏ﾊ䤠").intern());
                                        e.x().w();
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                        }
                        if (b0.a(intern, 500L).booleanValue()) {
                            e.x().v();
                            return;
                        }
                        return;
                    }
                    com.duoduo.util.v0.a.b(intern, m2891("䤡곚扃ﾚ䤺곉扅\uffdf䤾곌扇\uffdf䤘곺批ﾼ䤜곻扥ﾠ䤞곺扤ﾶ䤒고扰ﾳ䤒곦承ﾯ䤒곪扳ﾺ").intern());
                    if (action == 0) {
                        if (!f3964b) {
                            f3968f = eventTime;
                            f3964b = true;
                        }
                    } else if (action == 1 && f3964b) {
                        com.duoduo.util.v0.a.b(intern, m2891("䤦곏戋").intern() + eventTime);
                        f3964b = false;
                        a(eventTime, context);
                    }
                }
            }
        }
    }

    public static void a(Context context, boolean z) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService(m2891("䤲곊扄ﾖ䤼").intern());
            ComponentName componentName = new ComponentName(context, MediaBtnReceiver.class);
            if (z) {
                AudioManager.class.getMethod(m2891("䤡곚扇ﾖ䤠곋扅ﾍ䤞곚扄ﾖ䤲곽払ﾋ䤧곐扎ﾺ䤥곚扎ﾋ䤁곚扃ﾚ䤺곉扅ﾍ").intern(), ComponentName.class).invoke(audioManager, componentName);
            } else {
                AudioManager.class.getMethod(m2891("䤦곑扒ﾚ䤴곖打ﾋ䤶곍扭ﾚ䤷곖扁ﾽ䤦곋扔ﾐ䤽곺扖ﾚ䤽곋扲ﾚ䤰곚扉ﾉ䤶곍").intern(), ComponentName.class).invoke(audioManager, componentName);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void a(long j2, Context context) {
        long j3 = j2 - f3968f;
        String intern = m2891("䤞곚扄ﾖ䤲곽払ﾋ䤧곐扎ﾭ䤶곜扅ﾖ䤥곚扒").intern();
        com.duoduo.util.v0.a.b(intern, m2891("䤶곓扁ﾏ䤠곚扄\uffdf䤧곖才ﾚ䥩겟").intern() + j3);
        if (j3 >= 1000) {
            f3970h = 0;
            com.duoduo.util.v0.a.b(intern, m2891("䤣곓扁ﾆ䤌곏扒ﾚ").intern());
            e.x().w();
        } else if (j3 <= 250) {
            if (j2 - f3969g > 500) {
                f3970h = 0;
            }
            f3970h++;
            f3969g = j2;
            com.duoduo.util.v0.a.b(intern, m2891("䤃곍扅ﾌ䤠겟扔ﾖ䤾곚戚").intern() + f3970h);
            int i2 = f3970h;
            if (i2 == 1) {
                f3971i.removeCallbacksAndMessages(null);
                f3971i.postDelayed(new a(), 250L);
            } else if (i2 == 2) {
                f3971i.removeCallbacksAndMessages(null);
                f3971i.postDelayed(new b(), 250L);
            } else if (i2 == 3) {
                f3971i.removeCallbacksAndMessages(null);
                f3971i.postDelayed(new c(), 250L);
            }
        } else {
            f3970h = 0;
            f3969g = j2;
            com.duoduo.util.v0.a.b(intern, m2891("䤣곓扁ﾆ䤜곍扳ﾋ䤼곏").intern());
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (!com.duoduo.util.c.c()) {
            n0.d(g.TIP_NO_SDCARD_PLAY);
        } else if (com.duoduo.util.c.a() <= 10) {
            n0.d(g.TIP_NO_SPACE);
        } else if (e.x().l() == -1) {
            n0.d(g.TIP_PLAYING_NONE);
        } else {
            e.x().v();
        }
    }
}
