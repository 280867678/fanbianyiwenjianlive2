package com.ali.auth.third.core.service.impl;

import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.cookies.CookieManagerWrapper;
import com.ali.auth.third.core.history.AccountHistoryManager;
import com.ali.auth.third.core.model.AccountContract;
import com.ali.auth.third.core.model.Constants;
import com.ali.auth.third.core.model.HistoryAccount;
import com.ali.auth.third.core.model.InternalSession;
import com.ali.auth.third.core.model.LoginDataModel;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.Session;
import com.ali.auth.third.core.model.User;
import com.ali.auth.third.core.registry.a;
import com.ali.auth.third.core.service.CredentialService;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.service.StorageService;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.core.util.ReflectionUtils;
import com.ali.auth.third.core.util.SystemUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.net.URLDecoder;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class CredentialManager implements CredentialService {
    public static final CredentialManager INSTANCE = new CredentialManager();

    /* renamed from: a  reason: collision with root package name */
    private static final String f983a = "CredentialManager";

    /* renamed from: b  reason: collision with root package name */
    private volatile InternalSession f984b;
    public String internalSessionStoreKey = m148("惭䅐\uf623ﾚ惶䅐\uf636ﾓ惛䅍\uf632ﾌ惷䅗\uf638ﾑ").intern();

    public CredentialManager() {
        try {
            a();
        } catch (Throwable unused) {
            this.f984b = new InternalSession();
            this.f984b.user = new User();
        }
    }

    private Object a(String str, String[] strArr, Object[] objArr) {
        try {
            return ReflectionUtils.newInstance(str, strArr, objArr);
        } catch (NoSuchMethodError e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private void a() {
        if (KernelContext.storageService == null) {
            a(KernelContext.serviceRegistry);
        }
        SDKLogger.d(f983a, m148("惇䅌\uf632ﾛ惡䅐\uf623ﾖ惥䅒\uf61aﾞ惪䅟\uf630ﾚ惶䄞\uf63eﾑ惭䅊\uf677ﾌ惰䅛\uf627\uffdf悵").intern());
        StorageService storageService = KernelContext.storageService;
        String intern = m148("惨䅑\uf630ﾖ惪䅻\uf639ﾉ惭䅌\uf638ﾑ惩䅛\uf639ﾋ惍䅐\uf633ﾚ惼").intern();
        String value = storageService.getValue(intern, true);
        SDKLogger.d(f983a, m148("惇䅌\uf632ﾛ惡䅐\uf623ﾖ惥䅒\uf61aﾞ惪䅟\uf630ﾚ惶䄞\uf63eﾑ惭䅊\uf677ﾌ惰䅛\uf627\uffdf悶").intern());
        String valueOf = String.valueOf(KernelContext.getEnvironment().ordinal());
        if (value == null || value.equals(valueOf)) {
            SDKLogger.d(f983a, m148("惇䅌\uf632ﾛ惡䅐\uf623ﾖ惥䅒\uf61aﾞ惪䅟\uf630ﾚ惶䄞\uf63eﾑ惭䅊\uf677ﾌ惰䅛\uf627\uffdf悷").intern());
            String value2 = KernelContext.storageService.getValue(this.internalSessionStoreKey, true);
            SDKLogger.d(f983a, m148("惇䅌\uf632ﾛ惡䅐\uf623ﾖ惥䅒\uf61aﾞ惪䅟\uf630ﾚ惶䄞\uf63eﾑ惭䅊\uf677ﾌ惰䅛\uf627\uffdf悰").intern());
            if (TextUtils.isEmpty(value2)) {
                value2 = KernelContext.storageService.getValue(this.internalSessionStoreKey, true);
            }
            if (!TextUtils.isEmpty(value2)) {
                this.f984b = createInternalSession(value2);
            } else {
                this.f984b = new InternalSession();
                this.f984b.user = new User();
            }
            SDKLogger.d(f983a, m148("惇䅌\uf632ﾛ惡䅐\uf623ﾖ惥䅒\uf61aﾞ惪䅟\uf630ﾚ惶䄞\uf63eﾑ惭䅊\uf677ﾌ惰䅛\uf627\uffdf悱").intern());
            return;
        }
        KernelContext.storageService.putValue(intern, valueOf, true);
        KernelContext.storageService.removeValue(this.internalSessionStoreKey, true);
        this.f984b = new InternalSession();
        this.f984b.user = new User();
    }

    private void a(InternalSession internalSession) {
        this.f984b = internalSession;
        KernelContext.storageService.putValue(this.internalSessionStoreKey, SystemUtils.toInternalSessionJSON(internalSession), true);
    }

    private void a(a aVar) {
        boolean z;
        try {
            Class.forName(m148("惧䅑\uf63a\uffd1惥䅒\uf63e\uffd1惥䅋\uf623ﾗ悪䅊\uf63fﾖ惶䅚\uf679ﾌ惡䅝\uf622ﾍ惭䅊\uf62eﾘ惱䅟\uf625ﾛ悪䅭\uf632ﾜ惱䅌\uf63eﾋ惽䅹\uf622ﾞ惶䅚\uf600ﾍ惥䅎\uf627ﾚ惶").intern());
            try {
                KernelContext.isMini = false;
                KernelContext.sdkVersion = KernelContext.SDK_VERSION_STD;
            } catch (Throwable unused) {
            }
            z = true;
        } catch (Throwable unused2) {
            z = false;
        }
        try {
            aVar.a(new Class[]{StorageService.class}, a(z ? m148("惧䅑\uf63a\uffd1惥䅒\uf63e\uffd1惥䅋\uf623ﾗ悪䅊\uf63fﾖ惶䅚\uf679ﾌ惡䅝\uf622ﾍ惭䅊\uf62eﾘ惱䅟\uf625ﾛ悪䅭\uf632ﾜ惱䅌\uf63eﾋ惽䅹\uf622ﾞ惶䅚\uf600ﾍ惥䅎\uf627ﾚ惶").intern() : m148("惧䅑\uf63a\uffd1惥䅒\uf63e\uffd1惥䅋\uf623ﾗ悪䅊\uf63fﾖ惶䅚\uf679ﾜ惫䅌\uf632\uffd1惷䅊\uf638ﾍ惥䅙\uf632\uffd1惇䅑\uf63aﾒ惫䅐\uf604ﾋ惫䅌\uf636ﾘ惡䅭\uf632ﾍ惲䅗\uf634ﾚ惍䅓\uf627ﾓ").intern(), null, null), null);
            KernelContext.storageService = (StorageService) aVar.a(StorageService.class, null);
        } catch (NoSuchMethodError e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: ًًًًٌٍٍٍَُِِِِِّّّْْْْٜٟٟٕٟٚٞٛٙٔٝٔٓٞٓٗٝٝ  reason: not valid java name and contains not printable characters */
    private static String m148(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24708));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16702));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63063));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍٍٍََّْٖٖٜٟٟٖٕٕٖٟٞٙٙٙٔٝ٘ٚٝٙٚٞٗ٘ٚٓٓٙ  reason: not valid java name and contains not printable characters */
    private static int m149(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1662769344);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public long adjustSessionExpireTime(long j2, long j3) {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        return currentTimeMillis > j3 ? j2 > 0 ? j2 + (currentTimeMillis - j3) : 86400 + currentTimeMillis : j2;
    }

    public InternalSession createInternalSession(String str) {
        InternalSession internalSession = new InternalSession();
        try {
            JSONObject jSONObject = new JSONObject(str);
            internalSession.sid = JSONUtils.optString(jSONObject, m148("惷䅗\uf633").intern());
            internalSession.expireIn = JSONUtils.optInteger(jSONObject, m148("惡䅆\uf627ﾖ惶䅛\uf61eﾑ").intern()).intValue();
            User user = new User();
            JSONObject optJSONObject = jSONObject.optJSONObject(m148("惱䅍\uf632ﾍ").intern());
            if (optJSONObject != null) {
                user.avatarUrl = optJSONObject.optString(m148("惥䅈\uf636ﾋ惥䅌\uf602ﾍ惨").intern());
                user.userId = optJSONObject.optString(m148("惱䅍\uf632ﾍ惍䅚").intern());
                user.nick = optJSONObject.optString(m148("惪䅗\uf634ﾔ").intern());
                user.openId = optJSONObject.optString(m148("惫䅎\uf632ﾑ惍䅚").intern());
                user.openSid = optJSONObject.optString(m148("惫䅎\uf632ﾑ惗䅗\uf633").intern());
                user.deviceTokenKey = optJSONObject.optString(m148("惠䅛\uf621ﾖ惧䅛\uf603ﾐ惯䅛\uf639ﾴ惡䅇").intern());
                user.deviceTokenSalt = optJSONObject.optString(m148("惠䅛\uf621ﾖ惧䅛\uf603ﾐ惯䅛\uf639ﾬ惥䅒\uf623").intern());
                if (!TextUtils.isEmpty(internalSession.sid) && !TextUtils.isEmpty(user.userId)) {
                    ((RpcService) KernelContext.getService(RpcService.class)).registerSessionInfo(internalSession.sid, user.userId);
                }
            }
            internalSession.user = user;
            internalSession.loginTime = JSONUtils.optLong(jSONObject, m148("惨䅑\uf630ﾖ惪䅪\uf63eﾒ惡").intern()).longValue();
            internalSession.mobile = JSONUtils.optString(jSONObject, m148("惩䅑\uf635ﾖ惨䅛").intern());
            internalSession.loginId = JSONUtils.optString(jSONObject, m148("惨䅑\uf630ﾖ惪䅷\uf633").intern());
            internalSession.autoLoginToken = JSONUtils.optString(jSONObject, m148("惥䅋\uf623ﾐ惈䅑\uf630ﾖ惪䅪\uf638ﾔ惡䅐").intern());
            internalSession.topAccessToken = JSONUtils.optString(jSONObject, m148("惰䅑\uf627ﾾ惧䅝\uf632ﾌ惷䅪\uf638ﾔ惡䅐").intern());
            internalSession.topExpireTime = JSONUtils.optString(jSONObject, m148("惰䅑\uf627ﾺ惼䅎\uf63eﾍ惡䅪\uf63eﾒ惡").intern());
            internalSession.topAuthCode = JSONUtils.optString(jSONObject, m148("惰䅑\uf627ﾾ惱䅊\uf63fﾼ惫䅚\uf632").intern());
            internalSession.otherInfo = JSONUtils.toMap(jSONObject.optJSONObject(m148("惫䅊\uf63fﾚ惶䅷\uf639ﾙ惫").intern()));
            internalSession.ssoToken = JSONUtils.optString(jSONObject, m148("惷䅍\uf638ﾫ惫䅕\uf632ﾑ").intern());
            internalSession.havanaSsoToken = JSONUtils.optString(jSONObject, m148("惬䅟\uf621ﾞ惪䅟\uf604ﾌ惫䅪\uf638ﾔ惡䅐").intern());
        } catch (Exception e2) {
            SDKLogger.e(f983a, e2.getMessage(), e2);
        }
        return internalSession;
    }

    public InternalSession getInternalSession() {
        return this.f984b;
    }

    @Override // com.ali.auth.third.core.service.CredentialService
    public Session getSession() {
        Session session = new Session();
        String str = "";
        session.userid = (this.f984b == null || this.f984b.user == null) ? str : this.f984b.user.userId;
        session.nick = (this.f984b == null || this.f984b.user == null) ? str : this.f984b.user.nick;
        session.avatarUrl = (this.f984b == null || this.f984b.user == null) ? str : this.f984b.user.avatarUrl;
        session.openId = (this.f984b == null || this.f984b.user == null) ? str : this.f984b.user.openId;
        session.openSid = (this.f984b == null || this.f984b.user == null) ? str : this.f984b.user.openSid;
        session.topAccessToken = this.f984b == null ? str : this.f984b.topAccessToken;
        session.topAuthCode = this.f984b == null ? str : this.f984b.topAuthCode;
        session.topExpireTime = this.f984b == null ? str : this.f984b.topExpireTime;
        session.ssoToken = this.f984b == null ? str : this.f984b.ssoToken;
        if (this.f984b != null) {
            str = this.f984b.havanaSsoToken;
        }
        session.havanaSsoToken = str;
        return session;
    }

    @Override // com.ali.auth.third.core.service.CredentialService
    public boolean isSessionValid() {
        String str;
        String intern;
        SDKLogger.d(f983a, m148("惢䅋\uf639ﾜ悤䅗\uf624ﾬ惡䅍\uf624ﾖ惫䅐\uf601ﾞ惨䅗\uf633").intern());
        if (this.f984b == null) {
            str = f983a;
            intern = m148("惭䅍\uf604ﾚ惷䅍\uf63eﾐ惪䅨\uf636ﾓ惭䅚\uf67fￖ悤䄞\uf63eﾑ惰䅛\uf625ﾑ惥䅒\uf604ﾚ惷䅍\uf63eﾐ惪䄞\uf63eﾌ悤䅐\uf622ﾓ惨").intern();
        } else if (this.f984b.loginTime == 0 || this.f984b.expireIn == 0) {
            str = f983a;
            intern = m148("惭䅍\uf604ﾚ惷䅍\uf63eﾐ惪䅨\uf636ﾓ惭䅚\uf67fￖ悤䄞\uf63bﾐ惣䅗\uf639ﾫ惭䅓\uf632\uffdf惭䅍\uf677ￏ悤䅑\uf625\uffdf惡䅆\uf627ﾖ惶䅛\uf61eﾑ悤䅗\uf624\uffdf悴").intern();
        } else {
            String str2 = f983a;
            StringBuilder sb = new StringBuilder();
            sb.append(m148("惭䅍\uf604ﾚ惷䅍\uf63eﾐ惪䅨\uf636ﾓ惭䅚\uf67fￖ悤䄞").intern());
            sb.append(System.currentTimeMillis() / 1000 < this.f984b.expireIn);
            SDKLogger.d(str2, sb.toString());
            return System.currentTimeMillis() / 1000 < this.f984b.expireIn;
        }
        SDKLogger.d(str, intern);
        return false;
    }

    @Override // com.ali.auth.third.core.service.CredentialService
    public ResultCode logout() {
        CookieManagerWrapper.INSTANCE.clearCookies();
        InternalSession internalSession = new InternalSession();
        internalSession.user = new User();
        a(internalSession);
        return ResultCode.SUCCESS;
    }

    @Override // com.ali.auth.third.core.service.CredentialService
    public void refreshWhenLogin(LoginReturnData loginReturnData) {
        String intern = m148("悵䄈\uf66fￇ惡䅆\uf623").intern();
        if (loginReturnData != null && !TextUtils.isEmpty(loginReturnData.data)) {
            Constants.mBusyControl = System.currentTimeMillis();
            InternalSession internalSession = new InternalSession();
            try {
                LoginDataModel loginDataModel = (LoginDataModel) JSONUtils.toPOJO(new JSONObject(loginReturnData.data), LoginDataModel.class);
                internalSession.externalCookies = loginDataModel.externalCookies;
                User user = new User();
                user.userId = loginDataModel.userId;
                if (loginDataModel.nick != null) {
                    try {
                        user.nick = URLDecoder.decode(loginDataModel.nick, m148("惑䅪\uf611ￒ悼").intern());
                    } catch (Exception e2) {
                        SDKLogger.e(f983a, e2.getMessage(), e2);
                    }
                }
                user.openId = loginDataModel.openId;
                user.openSid = loginDataModel.openSid;
                user.avatarUrl = loginDataModel.headPicLink;
                user.email = loginDataModel.email;
                if (loginDataModel.loginServiceExt != null && !TextUtils.isEmpty(loginDataModel.loginServiceExt.get(intern))) {
                    try {
                        JSONObject jSONObject = new JSONObject(loginDataModel.loginServiceExt.get(intern));
                        user.cbuLoginId = jSONObject.optString(m148("惨䅑\uf630ﾖ惪䅷\uf633").intern());
                        user.memberId = jSONObject.optString(m148("惩䅛\uf63aﾝ惡䅌\uf61eﾛ").intern());
                    } catch (Exception unused) {
                    }
                }
                if (loginReturnData.deviceToken != null) {
                    user.deviceTokenSalt = loginReturnData.deviceToken.salt;
                    user.deviceTokenKey = loginReturnData.deviceToken.key;
                }
                AccountHistoryManager.getInstance().putLoginHistory(new HistoryAccount(loginDataModel.userId, user.deviceTokenKey, loginDataModel.nick, loginDataModel.phone, loginDataModel.email), user.deviceTokenSalt);
                internalSession.user = user;
                internalSession.loginTime = loginDataModel.loginTime;
                internalSession.sid = loginDataModel.sid;
                internalSession.expireIn = adjustSessionExpireTime(loginDataModel.expires, loginDataModel.loginTime);
                internalSession.mobile = loginDataModel.loginPhone;
                internalSession.loginId = loginReturnData.showLoginId;
                internalSession.autoLoginToken = loginDataModel.autoLoginToken;
                internalSession.topAccessToken = loginDataModel.topAccessToken;
                internalSession.topAuthCode = loginDataModel.topAuthCode;
                internalSession.topExpireTime = loginDataModel.topExpireTime;
                internalSession.otherInfo = loginDataModel.extendAttribute;
                internalSession.ssoToken = loginReturnData.ssoToken;
                internalSession.havanaSsoToken = loginDataModel.havanaSsoToken;
                ((RpcService) KernelContext.getService(RpcService.class)).registerSessionInfo(loginDataModel.sid, loginDataModel.userId);
                String[] strArr = null;
                try {
                    Object obj = loginDataModel.extendAttribute.get(m148("惷䅍\uf638ﾻ惫䅓\uf636ﾖ惪䅲\uf63eﾌ惰").intern());
                    if (obj != null && (obj instanceof ArrayList)) {
                        strArr = (String[]) ((ArrayList) obj).toArray(new String[0]);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                CookieManagerWrapper.INSTANCE.injectCookie(loginDataModel.cookies, strArr);
            } catch (Exception unused2) {
            }
            SDKLogger.e(m148("惷䅛\uf624ﾌ惭䅑\uf639").intern(), m148("惷䅛\uf624ﾌ惭䅑\uf639\uffdf悹䄞").intern() + internalSession.toString());
            a(internalSession);
        }
    }

    @Override // com.ali.auth.third.core.service.CredentialService
    public void refreshWhenOfflineLogin(AccountContract accountContract) {
        InternalSession internalSession = new InternalSession();
        User user = new User();
        user.nick = KernelContext.storageService.decrypt(accountContract.getNick());
        user.openId = accountContract.getOpenid();
        user.userId = KernelContext.storageService.decrypt(accountContract.getUserid());
        internalSession.user = user;
        if (this.f984b == null || this.f984b.user == null || !TextUtils.equals(user.userId, this.f984b.user.userId)) {
            ((RpcService) KernelContext.getService(RpcService.class)).logout();
        } else {
            internalSession.autoLoginToken = this.f984b.autoLoginToken;
        }
        a(internalSession);
    }
}
