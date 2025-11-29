package f.e;

import a.b.a.g0;
import com.ali.auth.third.login.LoginConstants;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent;
import com.alibaba.wireless.security.open.middletier.fc.IFCComponent;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import com.taobao.tao.remotebusiness.b;
import f.b.c.e;
import f.c.f.a;
import f.e.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: OpenSignImpl.java */
/* loaded from: classes.dex */
public final class d extends b {

    /* renamed from: c  reason: collision with root package name */
    private SecurityGuardManager f11687c = null;

    /* renamed from: d  reason: collision with root package name */
    private IUnifiedSecurityComponent f11688d;

    @Override // f.e.b, f.e.a
    public final void a(@g0 a aVar) {
        super.a(aVar);
        String c2 = c();
        try {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                this.f11687c = SecurityGuardManager.getInstance(this.f11684a.f11558e);
                if (aVar != null) {
                    try {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        HashMap hashMap = new HashMap();
                        hashMap.put("authCode", b());
                        if (this.f11688d == null) {
                            this.f11688d = (IUnifiedSecurityComponent) SecurityGuardManager.getInstance(aVar.f11558e).getInterface(IUnifiedSecurityComponent.class);
                            if (this.f11688d != null) {
                                this.f11688d.init(hashMap);
                            } else if (e.a(e.a.InfoEnable)) {
                                e.b("mtopsdk.OpenSignImpl", c() + " [initMiddleTier]init sign failed");
                            }
                        }
                        HashMap hashMap2 = new HashMap();
                        boolean z = false;
                        try {
                            Class.forName("com.ali.auth.third.core.MemberSDK");
                            z = true;
                        } catch (Throwable unused) {
                        }
                        hashMap2.put("key_login_module", Boolean.valueOf(z));
                        IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(aVar.f11558e).getInterface(IFCComponent.class);
                        if (iFCComponent != null) {
                            iFCComponent.setUp(aVar.f11558e, hashMap2);
                            aVar.G.put("x-bx-version", iFCComponent.getFCPluginVersion());
                        }
                        e.b("mtopsdk.OpenSignImpl", "[initMiddleTier] execute initMiddleTier cost time ", String.valueOf(System.currentTimeMillis() - currentTimeMillis2));
                    } catch (Exception e2) {
                        e.a("mtopsdk.OpenSignImpl", c() + " [initMiddleTier]init middleTier failed with unknown exception, appKeyIndex=" + aVar.f11564k + ",authCode=" + aVar.f11561h, e2);
                    } catch (SecException e3) {
                        e.a("mtopsdk.OpenSignImpl", c() + " [initMiddleTier]init middleTier failed with errorCode " + e3.getErrorCode() + ",appKeyIndex=" + aVar.f11564k + ",authCode=" + aVar.f11561h, (Throwable) e3);
                    }
                }
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.OpenSignImpl", c2 + " [init]ISign init succeed.init time=" + (System.currentTimeMillis() - currentTimeMillis));
                }
            } catch (SecException e4) {
                e.a("mtopsdk.OpenSignImpl", c2 + " [init]init securityguard error.errorCode=" + e4.getErrorCode(), (Throwable) e4);
            }
        } catch (Throwable th) {
            e.a("mtopsdk.OpenSignImpl", c2 + " [init]init securityguard error.", th);
        }
    }

    @Override // f.e.a
    public final String a(a.C0330a aVar) {
        String str = null;
        if (aVar == null) {
            return null;
        }
        String c2 = c();
        try {
            str = this.f11687c.getStaticDataStoreComp().getAppKeyByIndex(aVar.f11682a, aVar.f11683b);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.OpenSignImpl", c2 + " [getAppKey]ISign getAppKey.index=" + aVar.f11682a + ",authCode=" + aVar.f11683b + ",appKey=" + str);
            }
        } catch (Exception e2) {
            e.a("mtopsdk.OpenSignImpl", c2 + " [getAppKey]ISign getAppKey error.index=" + aVar.f11682a + ",authCode=" + aVar.f11683b, e2);
        } catch (SecException e3) {
            e.a("mtopsdk.OpenSignImpl", c2 + " [getAppKey]ISign getAppKey error.errorCode=" + e3.getErrorCode() + ",index=" + aVar.f11682a + ",authCode=" + aVar.f11683b, (Throwable) e3);
        }
        return str;
    }

    @Override // f.e.a
    public final String a(HashMap<String, String> hashMap, String str, String str2) {
        String c2 = c();
        if (hashMap == null) {
            e.b("mtopsdk.OpenSignImpl", c2 + " [getMtopApiSign] params is null.appkey=" + str);
            return null;
        } else if (str == null) {
            hashMap.put("SG_ERROR_CODE", "AppKey is null");
            e.b("mtopsdk.OpenSignImpl", c2 + " [getMtopApiSign] AppKey is null.");
            return null;
        } else if (this.f11687c == null) {
            hashMap.put("SG_ERROR_CODE", "SGManager is null");
            e.b("mtopsdk.OpenSignImpl", c2 + " [getMtopApiSign]SecurityGuardManager is null,please call ISign init()");
            return null;
        } else {
            try {
                SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                securityGuardParamContext.appKey = str;
                securityGuardParamContext.requestType = 7;
                Map<String, String> a2 = a((Map<String, String>) hashMap, str);
                a2.put("ATLAS", com.ali.auth.third.login.a.a.f1041a);
                securityGuardParamContext.paramMap = a2;
                return this.f11687c.getSecureSignatureComp().signRequest(securityGuardParamContext, b());
            } catch (SecException e2) {
                int errorCode = e2.getErrorCode();
                hashMap.put("SG_ERROR_CODE", String.valueOf(errorCode));
                e.a("mtopsdk.OpenSignImpl", c2 + " [getMtopApiSign] ISecureSignatureComponent signRequest error,errorCode=" + errorCode, (Throwable) e2);
                return null;
            } catch (Throwable th) {
                e.a("mtopsdk.OpenSignImpl", c2 + " [getMtopApiSign] ISecureSignatureComponent signRequest error", th);
                return null;
            }
        }
    }

    private static Map<String, String> a(Map<String, String> map, String str) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder(64);
        sb.append(map.get("api"));
        sb.append(LoginConstants.AND);
        sb.append(map.get("v"));
        sb.append(LoginConstants.AND);
        sb.append(b.c(map.get("data")));
        sb.append(LoginConstants.AND);
        sb.append(str);
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("accessToken")));
        sb.append(LoginConstants.AND);
        sb.append(map.get(LoginConstants.TIMESTAMP));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get(LoginConstants.UTDID)));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("pv")));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("x-features")));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("ttid")));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get(LoginConstants.SID)));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("wua")));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("open-biz")));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("mini-appkey")));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("req-appkey")));
        sb.append(LoginConstants.AND);
        sb.append(b.b(map.get("open-biz-data")));
        HashMap hashMap = new HashMap(2);
        hashMap.put("INPUT", sb.toString());
        return hashMap;
    }

    @Override // f.e.a
    public final String a(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String c2 = c();
        if (this.f11687c == null) {
            e.b("mtopsdk.OpenSignImpl", c2 + " [getCommonHmacSha1Sign]SecurityGuardManager is null,please call ISign init()");
            return null;
        }
        try {
            HashMap hashMap = new HashMap(1);
            hashMap.put("INPUT", str);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.appKey = str2;
            securityGuardParamContext.requestType = 3;
            securityGuardParamContext.paramMap = hashMap;
            return this.f11687c.getSecureSignatureComp().signRequest(securityGuardParamContext, b());
        } catch (Throwable th) {
            e.a("mtopsdk.OpenSignImpl", c2 + " [getCommonHmacSha1Sign] ISecureSignatureComponent signRequest error", th);
            return null;
        }
    }

    @Override // f.e.b, f.e.a
    public final String a(String str, String str2, String str3, HashMap<String, String> hashMap, int i2) {
        if (f.b.c.d.a(str2) || f.b.c.d.a(str)) {
            return null;
        }
        try {
            return ((ISecurityBodyComponent) this.f11687c.getInterface(ISecurityBodyComponent.class)).getSecurityBodyDataEx(str, str2, str3, (HashMap) null, i2, a());
        } catch (Throwable th) {
            e.a("mtopsdk.OpenSignImpl", c() + "[getSecBodyDataEx] ISecurityBodyComponent getSecurityBodyDataEx  error,flag=" + i2, th);
            return null;
        }
    }

    @Override // f.e.b, f.e.a
    public final HashMap<String, String> a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2, String str, String str2, boolean z) {
        String c2 = c();
        if (str == null) {
            hashMap.put("SG_ERROR_CODE", "AppKey is null");
            e.b("mtopsdk.OpenSignImpl", c2 + " [getUnifiedSign] AppKey is null.");
            return null;
        } else if (hashMap == null) {
            e.b("mtopsdk.OpenSignImpl", c2 + " [getUnifiedSign] params is null.appKey=" + str);
            return null;
        } else if (this.f11688d == null) {
            hashMap.put("SG_ERROR_CODE", "unified is null");
            e.b("mtopsdk.OpenSignImpl", c2 + " [getUnifiedSign]sg unified sign is null, please call ISign init()");
            return null;
        } else {
            try {
                HashMap hashMap3 = new HashMap();
                String str3 = a((Map<String, String>) hashMap, str).get("INPUT");
                if (f.b.c.d.a(str3)) {
                    e.b("mtopsdk.OpenSignImpl", c() + " [getUnifiedSign]get sign failed with sign data empty ", "appKeyIndex=" + this.f11684a.f11564k + ",authCode=" + this.f11684a.f11561h);
                    return null;
                }
                hashMap3.put("appkey", str);
                hashMap3.put("data", str3);
                hashMap3.put("useWua", Boolean.valueOf(z));
                int i2 = 0;
                if (a() == f.c.d.d.PREPARE.a()) {
                    i2 = 1;
                } else if (a() == f.c.d.d.TEST.a() || a() == f.c.d.d.TEST_SANDBOX.a()) {
                    i2 = 2;
                }
                hashMap3.put("env", Integer.valueOf(i2));
                hashMap3.put("authCode", str2);
                hashMap3.put("extendParas", hashMap2);
                hashMap3.put("api", hashMap.get("api"));
                HashMap<String, String> securityFactors = this.f11688d.getSecurityFactors(hashMap3);
                if (securityFactors != null && !securityFactors.isEmpty()) {
                    return securityFactors;
                }
                e.b("mtopsdk.OpenSignImpl", c() + " [getUnifiedSign]get sign failed with no output ", "appKeyIndex=" + this.f11684a.f11564k + ",authCode=" + this.f11684a.f11561h);
                return null;
            } catch (SecException e2) {
                e.a("mtopsdk.OpenSignImpl", c() + " [getUnifiedSign]get sign failed and SecException errorCode " + e2.getErrorCode() + ",appKeyIndex=" + this.f11684a.f11564k + ",authCode=" + this.f11684a.f11561h, (Throwable) e2);
                return null;
            } catch (Throwable th) {
                e.a("mtopsdk.OpenSignImpl", c() + " [getUnifiedSign]get sign failed exception ,appKeyIndex=" + this.f11684a.f11564k + ",authCode=" + this.f11684a.f11561h, th);
                return null;
            }
        }
    }
}
