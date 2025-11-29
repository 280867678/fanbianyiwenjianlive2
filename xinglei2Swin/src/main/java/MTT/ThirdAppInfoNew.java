package MTT;

public final class ThirdAppInfoNew implements Cloneable {
    public boolean bIsSandboxMode;
    public int iCoreType;
    public long iPv;
    public int localCoreVersion;
    public String sAndroidID;
    public String sAppName;
    public String sAppSignature;
    public String sAppVersionName;
    public String sCpu;
    public String sGuid;
    public String sImei;
    public String sImsi;
    public String sLc;
    public String sMac;
    public String sMetaData;
    public String sQua2;
    public String sTime;
    public int sVersionCode = 0;
    public long sWifiConnectedTime;

    public ThirdAppInfoNew() {
        String str = "";
        this.sAppName = str;
        this.sTime = str;
        this.sQua2 = str;
        this.sLc = str;
        this.sGuid = str;
        this.sImei = str;
        this.sImsi = str;
        this.sMac = str;
        this.sMetaData = str;
        this.sCpu = str;
        this.iPv = 0;
        this.iCoreType = 0;
        this.bIsSandboxMode = false;
        this.sAppVersionName = str;
        this.sAppSignature = str;
        this.sAndroidID = str;
        this.sWifiConnectedTime = 0;
        this.localCoreVersion = 0;
    }
}
