package com.bytedance.embedapplog;

import androidx.annotation.NonNull;
import com.bytedance.embedapplog.d.a;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class InitConfig {

    /* renamed from: a  reason: collision with root package name */
    private String f1309a;

    /* renamed from: b  reason: collision with root package name */
    private String f1310b;

    /* renamed from: c  reason: collision with root package name */
    private String f1311c;

    /* renamed from: d  reason: collision with root package name */
    private String f1312d;

    /* renamed from: e  reason: collision with root package name */
    private String f1313e;

    /* renamed from: f  reason: collision with root package name */
    private String f1314f;

    /* renamed from: g  reason: collision with root package name */
    private IPicker f1315g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1316h;

    /* renamed from: j  reason: collision with root package name */
    private String f1318j;

    /* renamed from: k  reason: collision with root package name */
    private String f1319k;
    private String l;
    private String m;
    private int n;
    private int o;
    private int p;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String z;

    /* renamed from: i  reason: collision with root package name */
    private int f1317i = 0;
    private boolean x = true;
    private boolean y = true;

    public InitConfig(@NonNull String str, @NonNull String str2) {
        this.f1309a = str;
        this.f1310b = str2;
    }

    /* renamed from: ًٌٌٌٍََُُُِِّْْٜٜٖٕٕٟٜ٘ٗٓٛٙٗٞٓٝٛٔٚٚٓٛٚٞ٘  reason: not valid java name and contains not printable characters */
    private static int m591(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-680041479);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍَُِّْْٖٜٖٜٜٜٕٜٜٖٟٟ٘ٚٔٔٗٝ٘ٛٛٗ٘ٗ٘ٗٚ٘٘  reason: not valid java name and contains not printable characters */
    private static String m592(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56433));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26634));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21603));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String getAbClient() {
        return this.r;
    }

    public String getAbFeature() {
        return this.u;
    }

    public String getAbGroup() {
        return this.t;
    }

    public String getAbVersion() {
        return this.s;
    }

    public String getAid() {
        return this.f1309a;
    }

    public String getAliyunUdid() {
        return this.f1314f;
    }

    public String getAppImei() {
        return this.z;
    }

    public String getAppName() {
        return this.f1319k;
    }

    public String getChannel() {
        return this.f1310b;
    }

    public String getGoogleAid() {
        return this.f1311c;
    }

    public String getLanguage() {
        return this.f1312d;
    }

    public String getManifestVersion() {
        return this.q;
    }

    public int getManifestVersionCode() {
        return this.p;
    }

    public IPicker getPicker() {
        return this.f1315g;
    }

    public int getProcess() {
        return this.f1317i;
    }

    public String getRegion() {
        return this.f1313e;
    }

    public String getReleaseBuild() {
        return this.f1318j;
    }

    public String getTweakedChannel() {
        return this.m;
    }

    public int getUpdateVersionCode() {
        return this.o;
    }

    public String getVersion() {
        return this.l;
    }

    public int getVersionCode() {
        return this.n;
    }

    public String getVersionMinor() {
        return this.v;
    }

    public String getZiJieCloudPkg() {
        return this.w;
    }

    public boolean isImeiEnable() {
        return this.y;
    }

    public boolean isMacEnable() {
        return this.x;
    }

    public boolean isPlayEnable() {
        return this.f1316h;
    }

    public InitConfig setAbClient(String str) {
        this.r = str;
        return this;
    }

    public InitConfig setAbFeature(String str) {
        this.u = str;
        return this;
    }

    public InitConfig setAbGroup(String str) {
        this.t = str;
        return this;
    }

    public InitConfig setAbVersion(String str) {
        this.s = str;
        return this;
    }

    public InitConfig setAliyunUdid(String str) {
        this.f1314f = str;
        return this;
    }

    public void setAppImei(String str) {
        this.z = str;
    }

    public InitConfig setAppName(String str) {
        this.f1319k = str;
        return this;
    }

    @NonNull
    public InitConfig setEnablePlay(boolean z) {
        this.f1316h = z;
        return this;
    }

    @NonNull
    public InitConfig setGoogleAid(String str) {
        this.f1311c = str;
        return this;
    }

    public void setImeiEnable(boolean z) {
        this.y = z;
    }

    @NonNull
    public InitConfig setLanguage(String str) {
        this.f1312d = str;
        return this;
    }

    public void setMacEnable(boolean z) {
        this.x = z;
    }

    public InitConfig setManifestVersion(String str) {
        this.q = str;
        return this;
    }

    public InitConfig setManifestVersionCode(int i2) {
        this.p = i2;
        return this;
    }

    @NonNull
    public InitConfig setPicker(IPicker iPicker) {
        this.f1315g = iPicker;
        return this;
    }

    @NonNull
    public InitConfig setProcess(boolean z) {
        this.f1317i = z ? 1 : 2;
        return this;
    }

    @NonNull
    public InitConfig setRegion(String str) {
        this.f1313e = str;
        return this;
    }

    @NonNull
    public InitConfig setReleaseBuild(String str) {
        this.f1318j = str;
        return this;
    }

    public InitConfig setTweakedChannel(String str) {
        this.m = str;
        return this;
    }

    public InitConfig setUpdateVersionCode(int i2) {
        this.o = i2;
        return this;
    }

    public InitConfig setUriConfig(int i2) {
        a.a(i2);
        return this;
    }

    public InitConfig setVersion(String str) {
        this.l = str;
        return this;
    }

    public InitConfig setVersionCode(int i2) {
        this.n = i2;
        return this;
    }

    public InitConfig setVersionMinor(String str) {
        this.v = str;
        return this;
    }

    public InitConfig setZiJieCloudPkg(String str) {
        this.w = str;
        return this;
    }
}
