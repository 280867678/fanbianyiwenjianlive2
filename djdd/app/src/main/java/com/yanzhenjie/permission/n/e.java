package com.yanzhenjie.permission.n;

import android.content.Context;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Permission.java */
/* loaded from: classes.dex */
public class e {
    public static final String ACCESS_COARSE_LOCATION = "android.permission.ACCESS_COARSE_LOCATION";
    public static final String ACCESS_FINE_LOCATION = "android.permission.ACCESS_FINE_LOCATION";
    public static final String ADD_VOICEMAIL = "com.android.voicemail.permission.ADD_VOICEMAIL";
    public static final String ANSWER_PHONE_CALLS = "android.permission.ANSWER_PHONE_CALLS";
    public static final String BODY_SENSORS = "android.permission.BODY_SENSORS";
    public static final String CALL_PHONE = "android.permission.CALL_PHONE";
    public static final String CAMERA = "android.permission.CAMERA";
    public static final String GET_ACCOUNTS = "android.permission.GET_ACCOUNTS";
    public static final String PROCESS_OUTGOING_CALLS = "android.permission.PROCESS_OUTGOING_CALLS";
    public static final String READ_CALENDAR = "android.permission.READ_CALENDAR";
    public static final String READ_CALL_LOG = "android.permission.READ_CALL_LOG";
    public static final String READ_CONTACTS = "android.permission.READ_CONTACTS";
    public static final String READ_EXTERNAL_STORAGE = "android.permission.READ_EXTERNAL_STORAGE";
    public static final String READ_PHONE_NUMBERS = "android.permission.READ_PHONE_NUMBERS";
    public static final String READ_PHONE_STATE = "android.permission.READ_PHONE_STATE";
    public static final String READ_SMS = "android.permission.READ_SMS";
    public static final String RECEIVE_MMS = "android.permission.RECEIVE_MMS";
    public static final String RECEIVE_SMS = "android.permission.RECEIVE_SMS";
    public static final String RECEIVE_WAP_PUSH = "android.permission.RECEIVE_WAP_PUSH";
    public static final String RECORD_AUDIO = "android.permission.RECORD_AUDIO";
    public static final String SEND_SMS = "android.permission.SEND_SMS";
    public static final String USE_SIP = "android.permission.USE_SIP";
    public static final String WRITE_CALENDAR = "android.permission.WRITE_CALENDAR";
    public static final String WRITE_CALL_LOG = "android.permission.WRITE_CALL_LOG";
    public static final String WRITE_CONTACTS = "android.permission.WRITE_CONTACTS";
    public static final String WRITE_EXTERNAL_STORAGE = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* renamed from: a  reason: collision with root package name */
    static final String f6206a = "android.permission.ADD_VOICEMAIL";

    /* compiled from: Permission.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static final String[] CALENDAR = {m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픢뉈ﾠ\udffa픢뉀ﾺ\udff7픧뉍ﾭ").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾨ\udfeb픪뉘ﾺ\udfe6픠뉍ﾳ\udffc픭뉈ﾾ\udfeb").intern()};
        public static final String[] CAMERA = {m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾼ\udff8픮뉉ﾭ\udff8").intern()};
        public static final String[] CONTACTS = {m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픢뉈ﾠ\udffa픬뉂ﾫ\udff8픠뉘ﾬ").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾨ\udfeb픪뉘ﾺ\udfe6픠뉃ﾱ\udfed픢뉏ﾫ\udfea").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾸ\udffc픷뉓ﾾ\udffa픠뉃ﾪ\udff7픷뉟").intern()};
        public static final String[] LOCATION = {m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾾ\udffa픠뉉ﾬ\udfea피뉊ﾶ\udff7픦뉓ﾳ\udff6픠뉍ﾫ\udff0픬뉂").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾾ\udffa픠뉉ﾬ\udfea피뉏ﾰ\udff8픱뉟ﾺ\udfe6픯뉃ﾼ\udff8픷뉅ﾰ\udff7").intern()};
        public static final String[] MICROPHONE = {m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픠뉃ﾭ\udffd피뉍ﾪ\udffd픪뉃").intern()};
        public static final String[] PHONE;
        public static final String[] SENSORS;
        public static final String[] SMS;
        public static final String[] STORAGE;

        static {
            int i2 = Build.VERSION.SDK_INT;
            String intern = m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾯ\udfeb픬뉏ﾺ\udfea픰뉓ﾰ\udfec픷뉋ﾰ\udff0픭뉋ﾠ\udffa픢뉀ﾳ\udfea").intern();
            String intern2 = m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾪ\udfea픦뉓ﾬ\udff0픳").intern();
            String intern3 = m5559("\udfda플뉡\uffd1\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfcf플뉥ﾜ\udfdc픎뉭ﾖ\udfd5핍뉼ﾚ\udfcb픎뉥ﾌ\udfca픊뉣ﾑ\udf97픢뉈ﾻ\udfe6픵뉃ﾶ\udffa픦뉁ﾾ\udff0픯").intern();
            String intern4 = m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾨ\udfeb픪뉘ﾺ\udfe6픠뉍ﾳ\udff5피뉀ﾰ\udffe").intern();
            String intern5 = m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픢뉈ﾠ\udffa픢뉀ﾳ\udfe6픯뉃ﾸ").intern();
            String intern6 = m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾼ\udff8픯뉀ﾠ\udfe9픫뉃ﾱ\udffc").intern();
            String intern7 = m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픢뉈ﾠ\udfe9픫뉃ﾱ\udffc피뉟ﾫ\udff8픷뉉").intern();
            if (i2 >= 26) {
                PHONE = new String[]{intern7, intern6, intern5, intern4, intern3, intern2, intern, m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픢뉈ﾠ\udfe9픫뉃ﾱ\udffc피뉂ﾪ\udff4픡뉉ﾭ\udfea").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾾ\udff7픰뉛ﾺ\udfeb피뉜ﾷ\udff6픭뉉ﾠ\udffa픢뉀ﾳ\udfea").intern()};
            } else {
                PHONE = new String[]{intern7, intern6, intern5, intern4, intern3, intern2, intern};
            }
            SENSORS = new String[]{m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾽ\udff6픧뉕ﾠ\udfea픦뉂ﾬ\udff6픱뉟").intern()};
            SMS = new String[]{m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾬ\udffc픭뉈ﾠ\udfea픮뉟").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픠뉉ﾶ\udfef픦뉓ﾬ\udff4픰").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픢뉈ﾠ\udfea픮뉟").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픠뉉ﾶ\udfef픦뉓ﾨ\udff8픳뉓ﾯ\udfec픰뉄").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픠뉉ﾶ\udfef픦뉓ﾲ\udff4픰").intern()};
            STORAGE = new String[]{m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾭ\udffc픢뉈ﾠ\udffc픻뉘ﾺ\udfeb픭뉍ﾳ\udfe6픰뉘ﾰ\udfeb픢뉋ﾺ").intern(), m5559("\udfd8픍뉨ﾍ\udfd6픊뉨\uffd1\udfc9픆뉾ﾒ\udfd0픐뉿ﾖ\udfd6픍눢ﾨ\udfeb픪뉘ﾺ\udfe6픦뉔ﾫ\udffc픱뉂ﾾ\udff5피뉟ﾫ\udff6픱뉍ﾸ\udffc").intern()};
        }

        /* renamed from: ٌٌٌٍٍٍَِِّْْْٟٕٟٟٜٟٜ٘ٔٛٔٝٛٔٙٛٞٗ٘ٔٓٓ٘ٝٛ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m5558(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1560378587);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍَََُّْْٟٖٖٖٜٝٛٔٔٚٔٓٗٝٞٝ٘ٓٝٓٝٔٙٗٝٝٚ  reason: not valid java name and contains not printable characters */
        private static String m5559(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57273));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54627));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45580));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public static List<String> a(Context context, String... strArr) {
        return a(context, Arrays.asList(strArr));
    }

    /* renamed from: ًًٌٍٍٍٍٍٍَُِِّْٕٜٖٟٕٛٝٔٙٔٙٔٔٞٛٗ٘ٓٗٓٔٓٗٙٛ  reason: not valid java name and contains not printable characters */
    private static String m5556(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10028));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54559));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14203));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍٍََِِِّّٜٕٜٟٕٟٕٟٟ٘ٛٚٞٛٔ٘ٔٝٙٓٙٔٙٗٙٝ  reason: not valid java name and contains not printable characters */
    private static int m5557(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 996410377;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static List<String> a(Context context, String[]... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String[] strArr2 : strArr) {
            arrayList.addAll(Arrays.asList(strArr2));
        }
        return a(context, arrayList);
    }

    public static List<String> a(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -2062386608:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩핞㜿ﾠ❿핒㜨").intern())) {
                        c2 = 22;
                        break;
                    }
                    break;
                case -1928411001:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩핞㜿ﾠ❯핞㜷ﾺ❢핛㜺ﾭ").intern())) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1921431796:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩핞㜿ﾠ❯핞㜷ﾳ❳핓㜴ﾸ").intern())) {
                        c2 = 11;
                        break;
                    }
                    break;
                case -1888586689:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾾ❯한㜾ﾬ❿핀㜽ﾶ❢핚㜤ﾳ❣한㜺ﾫ❥핐㜵").intern())) {
                        c2 = 6;
                        break;
                    }
                    break;
                case -1674700861:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾾ❢핌㜬ﾺ❾핀㜫ﾷ❣핑㜾ﾠ❯핞㜷ﾳ❿").intern())) {
                        c2 = 18;
                        break;
                    }
                    break;
                case -1479758289:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩한㜾ﾶ❺핚㜤ﾨ❭핏㜤ﾯ❹핌㜳").intern())) {
                        c2 = 23;
                        break;
                    }
                    break;
                case -1238066820:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾽ❣핛㜢ﾠ❿핚㜵ﾬ❣핍㜨").intern())) {
                        c2 = 19;
                        break;
                    }
                    break;
                case -1164582768:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩핞㜿ﾠ❼핗㜴ﾱ❩핀㜵ﾪ❡핝㜾ﾭ❿").intern())) {
                        c2 = 17;
                        break;
                    }
                    break;
                case -895679497:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩한㜾ﾶ❺핚㜤ﾲ❡핌").intern())) {
                        c2 = 24;
                        break;
                    }
                    break;
                case -895673731:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩한㜾ﾶ❺핚㜤ﾬ❡핌").intern())) {
                        c2 = 21;
                        break;
                    }
                    break;
                case -406040016:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩핞㜿ﾠ❩핇㜯ﾺ❾핑㜺ﾳ❳핌㜯ﾰ❾핞㜼ﾺ").intern())) {
                        c2 = 25;
                        break;
                    }
                    break;
                case -63024214:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾾ❯한㜾ﾬ❿핀㜸ﾰ❭핍㜨ﾺ❳핓㜴ﾼ❭핋㜲ﾰ❢").intern())) {
                        c2 = 7;
                        break;
                    }
                    break;
                case -5573545:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩핞㜿ﾠ❼핗㜴ﾱ❩핀㜨ﾫ❭핋㜾").intern())) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 52602690:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾬ❩핑㜿ﾠ❿핒㜨").intern())) {
                        c2 = 20;
                        break;
                    }
                    break;
                case 112197485:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾼ❭핓㜷ﾠ❼핗㜴ﾱ❩").intern())) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 214526995:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾨ❾핖㜯ﾺ❳한㜴ﾱ❸핞㜸ﾫ❿").intern())) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 463403621:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾼ❭핒㜾ﾭ❭").intern())) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 603653886:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾨ❾핖㜯ﾺ❳한㜺ﾳ❩핑㜿ﾾ❾").intern())) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 610633091:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾨ❾핖㜯ﾺ❳한㜺ﾳ❠핀㜷ﾰ❫").intern())) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case 784519842:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾪ❿핚㜤ﾬ❥핏").intern())) {
                        c2 = 15;
                        break;
                    }
                    break;
                case 952819282:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾯ❾핐㜸ﾺ❿핌㜤ﾰ❹핋㜼ﾰ❥핑㜼ﾠ❯핞㜷ﾳ❿").intern())) {
                        c2 = 16;
                        break;
                    }
                    break;
                case 1271781903:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾸ❩핋㜤ﾾ❯한㜴ﾪ❢핋㜨").intern())) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1365911975:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾨ❾핖㜯ﾺ❳핚㜣ﾫ❩핍㜵ﾾ❠핀㜨ﾫ❣핍㜺ﾸ❩").intern())) {
                        c2 = 26;
                        break;
                    }
                    break;
                case 1831139720:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩한㜴ﾭ❨핀㜺ﾪ❨핖㜴").intern())) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1897049163:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾾ❨핛㜤ﾩ❣핖㜸ﾺ❡핞㜲ﾳ").intern())) {
                        c2 = 14;
                        break;
                    }
                    break;
                case 1977429404:
                    if (str.equals(m5556("❍핱㜟ﾍ❃핶㜟\uffd1❜핺㜉ﾒ❅핬㜈ﾖ❃핱㝕ﾭ❩핞㜿ﾠ❯핐㜵ﾫ❭한㜯ﾬ").intern())) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 2133799037:
                    if (str.equals(m5556("❏핰㜖\uffd1❍핱㜟ﾍ❃핶㜟\uffd1❚핰㜒ﾜ❉핲㜚ﾖ❀픱㜋ﾚ❞핲㜒ﾌ❟핶㜔ﾑ✂핞㜿ﾻ❳핉㜴ﾶ❯핚㜶ﾾ❥핓").intern())) {
                        c2 = '\r';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                    String string = context.getString(f.h.permission_name_calendar);
                    if (!arrayList.contains(string)) {
                        arrayList.add(string);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    String string2 = context.getString(f.h.permission_name_camera);
                    if (!arrayList.contains(string2)) {
                        arrayList.add(string2);
                        break;
                    } else {
                        break;
                    }
                case 3:
                case 4:
                    String string3 = context.getString(f.h.permission_name_contacts);
                    if (!arrayList.contains(string3)) {
                        arrayList.add(string3);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    String string4 = context.getString(f.h.permission_name_accounts);
                    if (!arrayList.contains(string4)) {
                        arrayList.add(string4);
                        break;
                    } else {
                        break;
                    }
                case 6:
                case 7:
                    String string5 = context.getString(f.h.permission_name_location);
                    if (!arrayList.contains(string5)) {
                        arrayList.add(string5);
                        break;
                    } else {
                        break;
                    }
                case '\b':
                    String string6 = context.getString(f.h.permission_name_microphone);
                    if (!arrayList.contains(string6)) {
                        arrayList.add(string6);
                        break;
                    } else {
                        break;
                    }
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                    String string7 = context.getString(f.h.permission_name_phone);
                    if (!arrayList.contains(string7)) {
                        arrayList.add(string7);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    String string8 = context.getString(f.h.permission_name_sensors);
                    if (!arrayList.contains(string8)) {
                        arrayList.add(string8);
                        break;
                    } else {
                        break;
                    }
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    String string9 = context.getString(f.h.permission_name_sms);
                    if (!arrayList.contains(string9)) {
                        arrayList.add(string9);
                        break;
                    } else {
                        break;
                    }
                case 25:
                case 26:
                    String string10 = context.getString(f.h.permission_name_storage);
                    if (!arrayList.contains(string10)) {
                        arrayList.add(string10);
                        break;
                    } else {
                        break;
                    }
            }
        }
        return arrayList;
    }
}
