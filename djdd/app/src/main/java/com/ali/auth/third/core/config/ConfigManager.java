package com.ali.auth.third.core.config;

import com.ali.auth.third.core.model.SNSConfig;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public class ConfigManager {
    public static boolean DEBUG;
    public static String LOGOUT_URLS;
    public static String POSTFIX_OF_SECURITY_JPG_USER_SET;

    /* renamed from: a  reason: collision with root package name */
    Map<String, Object> f920a;

    /* renamed from: c  reason: collision with root package name */
    private Environment f921c;

    /* renamed from: f  reason: collision with root package name */
    private String f924f;

    /* renamed from: g  reason: collision with root package name */
    private String f925g;

    /* renamed from: h  reason: collision with root package name */
    private Class<?> f926h;

    /* renamed from: j  reason: collision with root package name */
    private SNSConfig f928j;
    public static final Version SDK_VERSION = new Version(2, 0, 0);

    /* renamed from: b  reason: collision with root package name */
    private static final ConfigManager f919b = new ConfigManager();
    public static String LOGIN_HOST = m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf211\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾒ\ue06aꄌ\uf215ﾌ\ue067ꄉ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄊ\uf208ﾒ").intern();
    public static String bindUrl = m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄏ\uf252ﾋ\ue062ꄍ\uf21eﾞ\ue06cꅌ\uf21fﾐ\ue06eꅍ\uf21fﾐ\ue06cꄒ\uf219ﾍ\ue062ꄖ\uf215ﾐ\ue06dꅍ\uf21eﾖ\ue06dꄆ\uf230ﾐ\ue064ꄋ\uf212\uffd1\ue06bꄖ\uf211\uffc0\ue060ꄍ\uf218ﾚ\ue03eꅇ\uf20f\uffd9\ue04aꄠ\uf23eￂ\ue026ꄑ\uf25aﾞ\ue073ꄒ\uf217ﾚ\ue07aꅟ\uf259ﾌ").intern();
    public static String unbindUrl = m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue062ꄁ\uf21fﾐ\ue076ꄌ\uf208ﾓ\ue06aꄌ\uf217\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾌ\ue067ꄉ\uf229ﾑ\ue061ꄋ\uf212ﾛ\ue02dꄊ\uf208ﾒ").intern();
    public static String LOGIN_URLS = m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾒ\ue02dꄖ\uf21dﾐ\ue061ꄃ\uf213\uffd1\ue060ꄍ\uf211\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf214ﾋ\ue06eꅊ\uf252ￕ\ue02aꅎ\uf254ￗ\ue06bꄖ\uf208ﾏ\ue070ꄞ\uf214ﾋ\ue077ꄒ\uf255ￅ\ue02cꅍ\uf255ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄖ\uf211ﾞ\ue06fꄎ\uf252ﾜ\ue06cꄏ\uf254\uffd1\ue029ꅋ\uf250ￗ\ue02bꄊ\uf208ﾋ\ue073ꄑ\uf200ﾗ\ue077ꄖ\uf20cￖ\ue039ꅍ\uf253ￖ\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf208ﾞ\ue06cꄀ\uf21dﾐ\ue02dꄁ\uf213ﾒ\ue02cꄏ\uf219ﾒ\ue061ꄇ\uf20e\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf216ﾗ\ue077ꄏ\uf210ￗ\ue02dꅈ\uf255").intern();
    public static int APP_KEY_INDEX = 0;
    public static int DAILY_APP_KEY_INDEX = 0;
    public static String POSTFIX_OF_SECURITY_JPG = "";
    public static String getQrCodeContentUrl = m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue072ꄐ\uf210ﾐ\ue064ꄋ\uf212\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾎ\ue071ꄁ\uf213ﾛ\ue066ꄎ\uf213ﾘ\ue06aꄌ\uf253ﾘ\ue066ꄌ\uf219ﾍ\ue062ꄖ\uf219ﾱ\ue06cꄮ\uf213ﾘ\ue06aꄌ\uf22dﾭ\ue040ꄍ\uf218ﾚ\ue02dꄆ\uf213\uffc0\ue06fꄖ\uf241ﾒ").intern();
    public static String qrCodeLoginUrl = m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf211\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾎ\ue071ꄁ\uf213ﾛ\ue066ꄱ\uf214ﾐ\ue074ꅌ\uf214ﾋ\ue06eꅝ\uf21dﾏ\ue073ꄩ\uf219ﾆ\ue03eꅇ\uf20f\uffd9\ue065ꄐ\uf213ﾒ\ue03eꄀ\uf21fﾎ\ue071ꄎ\uf213ﾘ\ue06aꄌ").intern();
    public static String qrCodeLoginUrl_daily = m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄕ\uf21dﾏ\ue077ꄇ\uf20fﾋ\ue02dꄖ\uf21dﾐ\ue061ꄃ\uf213\uffd1\ue060ꄍ\uf211\uffd0\ue072ꄐ\uf21fﾐ\ue067ꄇ\uf22fﾗ\ue06cꄕ\uf252ﾗ\ue077ꄏ\uf243ﾞ\ue073ꄒ\uf237ﾚ\ue07aꅟ\uf259ﾌ\ue025ꄄ\uf20eﾐ\ue06eꅟ\uf21eﾜ\ue072ꄐ\uf210ﾐ\ue064ꄋ\uf212").intern();
    public static String qrLoginConfirmUrl = m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf211\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾎ\ue071ꄁ\uf213ﾛ\ue066ꄮ\uf213ﾘ\ue06aꄌ\uf252ﾗ\ue077ꄏ\uf243ﾌ\ue06bꄍ\uf20eﾋ\ue056ꄰ\uf230ￂ\ue026ꄑ\uf25aﾙ\ue071ꄍ\uf211ￂ\ue061ꄁ\uf20dﾍ\ue06fꄍ\uf21bﾖ\ue06d").intern();
    public static int site = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f922d = 3;

    /* renamed from: e  reason: collision with root package name */
    private boolean f923e = true;

    /* renamed from: i  reason: collision with root package name */
    private int f927i = 0;

    private ConfigManager() {
    }

    public static int getAppKeyIndex() {
        return (getInstance().getEnvironment() == null || !getInstance().getEnvironment().equals(Environment.TEST)) ? APP_KEY_INDEX : DAILY_APP_KEY_INDEX;
    }

    public static int getDailyAppKeyIndex() {
        return DAILY_APP_KEY_INDEX;
    }

    public static ConfigManager getInstance() {
        return f919b;
    }

    public static int getSite() {
        return site;
    }

    public static void setAppKeyIndex(int i2) {
        APP_KEY_INDEX = i2;
    }

    public static void setAppKeyIndex(int i2, int i3) {
        APP_KEY_INDEX = i2;
        DAILY_APP_KEY_INDEX = i3;
    }

    public static void setSite(int i2) {
        site = i2;
    }

    /* renamed from: ًًٌٍٍٍُِّّّّْْْْْٟٖٕٕٟٜٟٖٕٙٗٞٓٛ٘ٚٞٗ٘ٛٚٛٓ  reason: not valid java name and contains not printable characters */
    private static int m28(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2032546850);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍَُُِِّْٖٜٜٖٕٕٟٟٟٕٕٗ٘ٓٛٝٙٔٙٝٔٔٓٛٗٞٔٙٙ  reason: not valid java name and contains not printable characters */
    private static String m29(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57347));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41314));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62076));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public SNSConfig getAlipay3Config() {
        return this.f928j;
    }

    public Environment getEnvironment() {
        return this.f921c;
    }

    public Class<?> getFullyCustomizedLoginFragment() {
        return this.f926h;
    }

    public int getMaxHistoryAccount() {
        return this.f922d;
    }

    public String getOfflineDeviceID() {
        return this.f924f;
    }

    public int getOrientation() {
        return this.f927i;
    }

    public String getQrCodeLoginUrl() {
        return (getEnvironment() == null || !getEnvironment().equals(Environment.TEST)) ? qrCodeLoginUrl : qrCodeLoginUrl_daily;
    }

    public Map<String, Object> getScanParams() {
        return this.f920a;
    }

    public String getSsoToken() {
        return this.f925g;
    }

    public void init(int i2) {
        this.f921c = Environment.values()[i2];
        LOGIN_HOST = new String[]{m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf20bﾞ\ue073ꄖ\uf219ﾌ\ue077ꅌ\uf208ﾝ\ue070ꄃ\uf212ﾛ\ue061ꄍ\uf204\uffd1\ue060ꄍ\uf211\uffd0\ue06eꄋ\uf212ﾖ\ue070ꄆ\uf217\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf214ﾋ\ue06e").intern(), m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf20bﾞ\ue073ꄖ\uf219ﾌ\ue077ꅌ\uf208ﾞ\ue06cꄀ\uf21dﾐ\ue02dꄁ\uf213ﾒ\ue02cꄏ\uf215ﾑ\ue06aꄑ\uf218ﾔ\ue02cꄎ\uf213ﾘ\ue06aꄌ\uf252ﾗ\ue077ꄏ").intern(), m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf20bﾞ\ue073ꄃ\uf252ﾋ\ue062ꄍ\uf21eﾞ\ue06cꅌ\uf21fﾐ\ue06eꅍ\uf211ﾖ\ue06dꄋ\uf20fﾛ\ue068ꅍ\uf210ﾐ\ue064ꄋ\uf212\uffd1\ue06bꄖ\uf211").intern(), m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf211\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾒ\ue06aꄌ\uf215ﾌ\ue067ꄉ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄊ\uf208ﾒ").intern()}[i2];
        LOGIN_URLS = new String[]{m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾈ\ue062ꄒ\uf208ﾚ\ue070ꄖ\uf252ﾋ\ue061ꄑ\uf21dﾑ\ue067ꄀ\uf213ﾇ\ue02dꄁ\uf213ﾒ\ue02cꄎ\uf213ﾘ\ue06aꄌ\uf252ﾗ\ue077ꄏ\uf254\uffd1\ue029ꅋ").intern(), m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾈ\ue062ꄒ\uf208ﾚ\ue070ꄖ\uf252ﾋ\ue062ꄍ\uf21eﾞ\ue06cꅌ\uf21fﾐ\ue06eꅍ\uf210ﾐ\ue064ꄋ\uf212\uffd1\ue06bꄖ\uf211ￗ\ue02dꅈ\uf255").intern(), m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾈ\ue062ꄒ\uf21d\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄊ\uf208ﾒ\ue02bꅌ\uf256ￖ").intern(), m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾒ\ue02dꄖ\uf21dﾐ\ue061ꄃ\uf213\uffd1\ue060ꄍ\uf211\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf214ﾋ\ue06eꅊ\uf252ￕ\ue02aꅎ\uf254ￗ\ue06bꄖ\uf208ﾏ\ue070ꄞ\uf214ﾋ\ue077ꄒ\uf255ￅ\ue02cꅍ\uf255ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄖ\uf211ﾞ\ue06fꄎ\uf252ﾜ\ue06cꄏ\uf254\uffd1\ue029ꅋ\uf250ￗ\ue02bꄊ\uf208ﾋ\ue073ꄑ\uf200ﾗ\ue077ꄖ\uf20cￖ\ue039ꅍ\uf253ￖ\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf208ﾞ\ue06cꄀ\uf21dﾐ\ue02dꄁ\uf213ﾒ\ue02cꄏ\uf219ﾒ\ue061ꄇ\uf20e\uffd0\ue06fꄍ\uf21bﾖ\ue06dꅌ\uf216ﾗ\ue077ꄏ\uf210ￗ\ue02dꅈ\uf255").intern()}[i2];
        LOGOUT_URLS = new String[]{m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾈ\ue062ꄒ\uf208ﾚ\ue070ꄖ\uf252ﾋ\ue061ꄑ\uf21dﾑ\ue067ꄀ\uf213ﾇ\ue02dꄁ\uf213ﾒ\ue02cꄎ\uf213ﾘ\ue06cꄗ\uf208\uffd1\ue06bꄖ\uf211ￗ\ue02dꅈ\uf255").intern(), m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾈ\ue062ꄒ\uf208ﾚ\ue070ꄖ\uf252ﾋ\ue062ꄍ\uf21eﾞ\ue06cꅌ\uf21fﾐ\ue06eꅍ\uf210ﾐ\ue064ꄍ\uf209ﾋ\ue02dꄊ\uf208ﾒ\ue02bꅌ\uf256ￖ").intern(), m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾈ\ue062ꄒ\uf21d\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾓ\ue06cꄅ\uf213ﾊ\ue077ꅌ\uf214ﾋ\ue06eꅊ\uf252ￕ\ue02a").intern(), m29("\ue02bꅊ\uf214ﾋ\ue077ꄒ\uf20fﾃ\ue06bꄖ\uf208ﾏ\ue02aꅘ\uf253\uffd0\ue02aꄎ\uf213ﾘ\ue06aꄌ\uf252ﾒ\ue02dꄖ\uf21dﾐ\ue061ꄃ\uf213\uffd1\ue060ꄍ\uf211\uffd0\ue06fꄍ\uf21bﾐ\ue076ꄖ\uf252ﾗ\ue077ꄏ\uf254\uffd1\ue029ꅋ").intern()}[i2];
        bindUrl = new String[]{m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄕ\uf21dﾏ\ue077ꄇ\uf20fﾋ\ue02dꄖ\uf21eﾌ\ue062ꄌ\uf218ﾝ\ue06cꄚ\uf252ﾜ\ue06cꄏ\uf253ﾜ\ue06cꄍ\uf20cﾚ\ue071ꄃ\uf208ﾖ\ue06cꄌ\uf253ﾝ\ue06aꄌ\uf218ﾳ\ue06cꄅ\uf215ﾑ\ue02dꄊ\uf208ﾒ\ue03cꄁ\uf213ﾛ\ue066ꅟ\uf259ﾌ\ue025ꄫ\uf23eﾽ\ue03eꅇ\uf20f\uffd9\ue062ꄒ\uf20cﾔ\ue066ꄛ\uf241ￚ\ue070").intern(), m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄕ\uf21dﾏ\ue077ꄇ\uf20fﾋ\ue02dꄖ\uf21dﾐ\ue061ꄃ\uf213\uffd1\ue060ꄍ\uf211\uffd0\ue060ꄍ\uf213ﾏ\ue066ꄐ\uf21dﾋ\ue06aꄍ\uf212\uffd0\ue061ꄋ\uf212ﾛ\ue04fꄍ\uf21bﾖ\ue06dꅌ\uf214ﾋ\ue06eꅝ\uf21fﾐ\ue067ꄇ\uf241ￚ\ue070ꅄ\uf235ﾽ\ue041ꅟ\uf259ﾌ\ue025ꄃ\uf20cﾏ\ue068ꄇ\uf205ￂ\ue026ꄑ").intern(), m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄕ\uf21dﾏ\ue062ꅌ\uf208ﾞ\ue06cꄀ\uf21dﾐ\ue02dꄁ\uf213ﾒ\ue02cꄁ\uf213ﾐ\ue073ꄇ\uf20eﾞ\ue077ꄋ\uf213ﾑ\ue02cꄀ\uf215ﾑ\ue067ꄮ\uf213ﾘ\ue06aꄌ\uf252ﾗ\ue077ꄏ\uf243ﾜ\ue06cꄆ\uf219ￂ\ue026ꄑ\uf25aﾶ\ue041ꄠ\uf241ￚ\ue070ꅄ\uf21dﾏ\ue073ꄉ\uf219ﾆ\ue03eꅇ\uf20f").intern(), m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄏ\uf252ﾋ\ue062ꄍ\uf21eﾞ\ue06cꅌ\uf21fﾐ\ue06eꅍ\uf21fﾐ\ue06cꄒ\uf219ﾍ\ue062ꄖ\uf215ﾐ\ue06dꅍ\uf21eﾖ\ue06dꄆ\uf230ﾐ\ue064ꄋ\uf212\uffd1\ue06bꄖ\uf211\uffc0\ue060ꄍ\uf218ﾚ\ue03eꅇ\uf20f\uffd9\ue04aꄠ\uf23eￂ\ue026ꄑ\uf25aﾞ\ue073ꄒ\uf217ﾚ\ue07aꅟ\uf259ﾌ").intern()}[i2];
        String intern = m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue062ꄁ\uf21fﾐ\ue076ꄌ\uf208ﾓ\ue06aꄌ\uf217\uffd1\ue067ꄃ\uf215ﾓ\ue07aꅌ\uf208ﾞ\ue06cꄀ\uf21dﾐ\ue02dꄌ\uf219ﾋ\ue02cꄑ\uf218ﾔ\ue056ꄌ\uf21eﾖ\ue06dꄆ\uf252ﾗ\ue077ꄏ").intern();
        String intern2 = m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue062ꄁ\uf21fﾐ\ue076ꄌ\uf208ﾓ\ue06aꄌ\uf217\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾌ\ue067ꄉ\uf229ﾑ\ue061ꄋ\uf212ﾛ\ue02dꄊ\uf208ﾒ").intern();
        unbindUrl = new String[]{intern, intern, intern2, intern2}[i2];
        String intern3 = m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄕ\uf21dﾏ\ue077ꄇ\uf20fﾋ\ue02dꄖ\uf21dﾐ\ue061ꄃ\uf213\uffd1\ue060ꄍ\uf211\uffd0\ue072ꄐ\uf21fﾐ\ue067ꄇ\uf22fﾗ\ue06cꄕ\uf252ﾗ\ue077ꄏ\uf243ﾞ\ue073ꄒ\uf237ﾚ\ue07aꅟ\uf259ﾌ\ue025ꄄ\uf20eﾐ\ue06eꅟ\uf21eﾜ\ue072ꄐ\uf210ﾐ\ue064ꄋ\uf212").intern();
        qrCodeLoginUrl = new String[]{intern3, intern3, m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄕ\uf21dﾏ\ue062ꅌ\uf208ﾞ\ue06cꄀ\uf21dﾐ\ue02dꄁ\uf213ﾒ\ue02cꄓ\uf20eﾜ\ue06cꄆ\uf219ﾬ\ue06bꄍ\uf20b\uffd1\ue06bꄖ\uf211\uffc0\ue062ꄒ\uf20cﾴ\ue066ꄛ\uf241ￚ\ue070ꅄ\uf21aﾍ\ue06cꄏ\uf241ﾝ\ue060ꄓ\uf20eﾓ\ue06cꄅ\uf215ﾑ").intern(), m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾓ\ue06cꄅ\uf215ﾑ\ue02dꄏ\uf252ﾋ\ue062ꄍ\uf21eﾞ\ue06cꅌ\uf21fﾐ\ue06eꅍ\uf20dﾍ\ue060ꄍ\uf218ﾚ\ue050ꄊ\uf213ﾈ\ue02dꄊ\uf208ﾒ\ue03cꄃ\uf20cﾏ\ue048ꄇ\uf205ￂ\ue026ꄑ\uf25aﾙ\ue071ꄍ\uf211ￂ\ue061ꄁ\uf20dﾍ\ue06fꄍ\uf21bﾖ\ue06d").intern()}[i2];
        String intern4 = m29("\ue06bꄖ\uf208ﾏ\ue039ꅍ\uf253ﾎ\ue071ꄎ\uf213ﾘ\ue06aꄌ\uf252ﾛ\ue062ꄋ\uf210ﾆ\ue02dꄖ\uf21dﾐ\ue061ꄃ\uf213\uffd1\ue06dꄇ\uf208\uffd0\ue072ꄐ\uf21fﾐ\ue067ꄇ\uf210ﾐ\ue064ꄋ\uf212\uffd0\ue064ꄇ\uf212ﾚ\ue071ꄃ\uf208ﾚ\ue04dꄍ\uf230ﾐ\ue064ꄋ\uf212ﾮ\ue051ꄡ\uf213ﾛ\ue066ꅌ\uf218ﾐ\ue03cꄎ\uf208ￂ\ue06e").intern();
        String intern5 = m29("\ue06bꄖ\uf208ﾏ\ue070ꅘ\uf253\uffd0\ue072ꄐ\uf210ﾐ\ue064ꄋ\uf212\uffd1\ue077ꄃ\uf213ﾝ\ue062ꄍ\uf252ﾜ\ue06cꄏ\uf253ﾎ\ue071ꄁ\uf213ﾛ\ue066ꄎ\uf213ﾘ\ue06aꄌ\uf253ﾘ\ue066ꄌ\uf219ﾍ\ue062ꄖ\uf219ﾱ\ue06cꄮ\uf213ﾘ\ue06aꄌ\uf22dﾭ\ue040ꄍ\uf218ﾚ\ue02dꄆ\uf213\uffc0\ue06fꄖ\uf241ﾒ").intern();
        getQrCodeContentUrl = new String[]{intern4, intern4, intern5, intern5}[i2];
        String str = POSTFIX_OF_SECURITY_JPG_USER_SET;
        if (str == null) {
            POSTFIX_OF_SECURITY_JPG = new String[]{"", "", "", ""}[i2];
        } else {
            POSTFIX_OF_SECURITY_JPG = str;
        }
    }

    public boolean isSaveHistoryWithSalt() {
        return this.f923e;
    }

    public void setAlipay3Config(SNSConfig sNSConfig) {
        this.f928j = sNSConfig;
    }

    public void setFullyCustomizedLoginFragment(Class<?> cls) {
        this.f926h = cls;
    }

    public void setMaxHistoryAccount(int i2) {
        this.f922d = i2;
    }

    public void setOfflineDeviceID(String str) {
        this.f924f = str;
    }

    public void setOrientation(int i2) {
        this.f927i = i2;
    }

    public void setSaveHistoryWithSalt(boolean z) {
        this.f923e = z;
    }

    public void setScanParams(Map<String, Object> map) {
        this.f920a = map;
    }

    public void setSsoToken(String str) {
        this.f925g = str;
    }
}
