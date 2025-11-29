package com.ali.auth.third.login;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import com.ali.auth.third.core.config.AuthOption;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.cookies.LoginCookieUtils;
import com.ali.auth.third.core.history.AccountHistoryManager;
import com.ali.auth.third.core.model.HistoryAccount;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.RpcRequest;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.rpc.protocol.RpcException;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.service.StorageService;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.service.impl.CredentialManager;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.core.util.ResourceUtils;
import com.ali.auth.third.core.util.SystemUtils;
import com.ali.auth.third.login.a.a;
import com.ali.auth.third.ui.LoginWebViewActivity;
import com.ali.auth.third.ui.QrLoginActivity;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LoginComponent {
    public static final LoginComponent INSTANCE = new LoginComponent();

    private LoginComponent() {
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str2 = keys.next().toString();
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(jSONObject.getString(str2))) {
                    sb.append(m235("ꌪ").intern());
                    sb.append(str2);
                    sb.append(m235("ꌱ").intern());
                    sb.append(jSONObject.getString(str2));
                }
            }
        } catch (JSONException unused) {
        }
        return sb.toString();
    }

    private String a(TreeMap<String, String> treeMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : treeMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append(value);
            }
        }
        return sb.toString();
    }

    public static void addKey(Map<String, String> map, String str, String str2) {
        map.put(str, str2);
    }

    public static RpcResponse<LoginReturnData> loginByRefreshToken() {
        String intern;
        String deviceId;
        HistoryAccount findHistoryAccount;
        String intern2 = m235("ꍩᙵ阘").intern();
        String intern3 = m235("ꍡᙤ阅ﾛ").intern();
        String intern4 = m235("ꍿᙩ阇ﾩꍩᙿ队ﾖꍣᙣ").intern();
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.target = m235("ꍯᙢ阁\uffd1ꍸᙬ阃ﾝꍭᙢ陂ﾒꍸᙢ阜\uffd1ꍡᙁ阃ﾘꍥᙣ阹ﾑꍥᙹ阿ﾚꍾᙻ阅ﾜꍩᘣ阍ﾊꍸᙢ阠ﾐꍫᙤ阂").intern();
        rpcRequest.version = m235("ꌽᘣ陜").intern();
        try {
            String str = CredentialManager.INSTANCE.getInternalSession().user.userId;
            rpcRequest.addParam(m235("ꍹᙾ阉ﾍꍅᙩ").intern(), Long.valueOf(Long.parseLong(str)));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m235("ꍭᙽ阜ﾱꍭᙠ阉").intern(), KernelContext.getAppKey());
            jSONObject.put(m235("ꍸᙢ阇ﾚꍢ").intern(), CredentialManager.INSTANCE.getInternalSession().autoLoginToken);
            jSONObject.put(intern4, KernelContext.sdkVersion);
            long currentTimeMillis = System.currentTimeMillis();
            jSONObject.put(m235("ꍸ").intern(), "" + currentTimeMillis);
            jSONObject.put(m235("ꍯᙡ阅ﾚꍢᙹ阥ﾏ").intern(), CommonUtils.getLocalIPAddress());
            if (KernelContext.isMini) {
                intern = m235("ꍭᙽ阜ﾠꍥᙩ").intern();
                deviceId = KernelContext.getApplicationContext().getPackageName() + m235("ꍰ").intern() + SystemUtils.getApkPublicKeyDigest();
            } else {
                intern = m235("ꍹᙹ阈ﾖꍨ").intern();
                deviceId = ((RpcService) KernelContext.getService(RpcService.class)).getDeviceId();
            }
            jSONObject.put(intern, deviceId);
            if (!TextUtils.isEmpty(str) && (findHistoryAccount = AccountHistoryManager.getInstance().findHistoryAccount(str)) != null) {
                String str2 = findHistoryAccount.tokenKey;
                if (!TextUtils.isEmpty(str2)) {
                    TreeMap<String, String> treeMap = new TreeMap<>();
                    addKey(treeMap, m235("ꍭᙽ阜ﾴꍩᙴ").intern(), KernelContext.getAppKey());
                    addKey(treeMap, m235("ꍤᙬ阚ﾞꍢᙬ阥ﾛ").intern(), findHistoryAccount.userId);
                    addKey(treeMap, m235("ꍸᙤ阁ﾚꍿᙹ阍ﾒꍼ").intern(), String.valueOf(currentTimeMillis));
                    addKey(treeMap, m235("ꍭᙽ阜ﾩꍩᙿ队ﾖꍣᙣ").intern(), CommonUtils.getAndroidAppVersion());
                    addKey(treeMap, intern4, KernelContext.sdkVersion);
                    String signMap = ((StorageService) KernelContext.getService(StorageService.class)).signMap(str2, treeMap);
                    if (!TextUtils.isEmpty(signMap)) {
                        jSONObject.put(m235("ꍨᙨ阚ﾖꍯᙨ阸ﾐꍧᙨ阂ﾬꍥᙪ阂").intern(), signMap);
                        jSONObject.put(m235("ꍨᙨ阚ﾖꍯᙨ阸ﾐꍧᙨ阂ﾴꍩᙴ").intern(), str2);
                        jSONObject.put(m235("ꍤᙤ阈").intern(), findHistoryAccount.userId);
                    }
                }
            }
            try {
                JSONObject keyValues = LoginCookieUtils.getKeyValues(m235("ꍭᙡ阅ﾒꍡᙒ").intern());
                keyValues.put(intern3, LoginCookieUtils.getValue(intern3));
                keyValues.put(m235("ꍿᙩ阇ﾯꍠᙬ阘ﾙꍣᙿ阁").intern(), m235("ꍮᙬ阅ﾜꍤᙸ阍ﾑꍓᙠ阜").intern());
                jSONObject.put(intern2, keyValues);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            rpcRequest.addParam(m235("ꍸᙢ阇ﾚꍢᙄ阂ﾙꍣ").intern(), jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m235("ꍹᙠ阅ﾛꍘᙢ阇ﾚꍢ").intern(), ((StorageService) KernelContext.getService(StorageService.class)).getUmid());
            rpcRequest.addParam(m235("ꍾᙤ队ﾔꍏᙢ阂ﾋꍾᙢ阀ﾶꍢᙫ阃").intern(), jSONObject2);
            rpcRequest.addParam(intern2, new JSONObject());
        } catch (JSONException e3) {
            e3.printStackTrace();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return ((RpcService) KernelContext.getService(RpcService.class)).invoke(rpcRequest, LoginReturnData.class);
    }

    public static RpcResponse<String> logout() {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.target = m235("ꍡᙹ阃ﾏꌢᙹ阍ﾐꍮᙬ阃\uffd1ꍤᙬ阚ﾞꍢᙬ陂ﾒꍠᙢ阋ﾖꍢᘣ阀ﾐꍫᙢ阙ﾋ").intern();
        rpcRequest.version = m235("ꌽᘣ陜").intern();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m235("ꍭᙽ阜ﾴꍩᙴ").intern(), KernelContext.getAppKey());
            jSONObject.put(m235("ꍿᙤ阈").intern(), CredentialManager.INSTANCE.getInternalSession().sid);
            jSONObject.put(m235("ꍥᙽ").intern(), CommonUtils.getLocalIPAddress());
            rpcRequest.addParam(m235("ꍹᙾ阉ﾍꍅᙩ").intern(), Long.valueOf(Long.parseLong(CredentialManager.INSTANCE.getInternalSession().user.userId)));
            rpcRequest.addParam(m235("ꍾᙨ阝ﾊꍩᙾ阘").intern(), jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return ((RpcService) KernelContext.getService(RpcService.class)).invoke(rpcRequest, String.class);
    }

    /* renamed from: ًًٌٍٍٍٍٍٍُُُُِّْْٖٜٕٟٜٖٖٕٕٝٗٗٚٙٞٚٗٔ٘ٛٙٝٝ  reason: not valid java name and contains not printable characters */
    private static int m234(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-331200477);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍَُُُُُِْٟٕٕٕٟٖٟٖٜٔٗٚٙٝٚٛٞٞٗٝٗٞ٘ٔٔ  reason: not valid java name and contains not printable characters */
    private static String m235(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41740));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5645));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38508));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String generateTopAppLinkToken(String str) {
        ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(m235("ꍋᙈ阢ﾺꍞᙌ阸ﾺꍓᙙ阣ﾯꍍᙝ阼ﾳꍅᙃ阧ﾠꍘᙂ阧ﾺꍂ").intern(), null);
        TreeMap<String, String> treeMap = new TreeMap<>();
        treeMap.put(m235("ꍭᙽ阜ﾴꍩᙴ").intern(), KernelContext.getAppKey());
        treeMap.put(m235("ꍭᙽ阇ﾬꍥᙪ阂").intern(), str);
        treeMap.put(m235("ꍭᙽ阅ﾱꍭᙠ阉").intern(), m235("ꍸᙬ阃ﾝꍭᙢ陂ﾐꍭᙸ阘ﾗꌢ᙮阃ﾛꍩᘣ阏ﾍꍩᙬ阘ﾚ").intern());
        String a2 = a(treeMap);
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.target = m235("ꍯᙢ阁\uffd1ꍭᙡ阅ﾝꍭᙯ阍\uffd1ꍤᙬ阚ﾞꍢᙬ陂ﾓꍣᙪ阅ﾑꌢᙬ阜ﾏꍠᙤ阂ﾔꌢᙪ阉ﾑꍩᙿ阍ﾋꍩᙙ阃ﾏꍍᙽ阜ﾳꍥᙣ阇ﾫꍣᙦ阉ﾑ").intern();
        rpcRequest.version = m235("ꌽᘣ陜").intern();
        String appKey = KernelContext.getAppKey();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m235("ꍭᙽ阜ﾱꍭᙠ阉").intern(), appKey);
            String intern = m235("ꍸ").intern();
            jSONObject.put(intern, "" + System.currentTimeMillis());
            jSONObject.put(m235("ꍯᙡ阅ﾚꍢᙹ阥ﾏ").intern(), CommonUtils.getLocalIPAddress());
            if (KernelContext.isMini) {
                String intern2 = m235("ꍭᙽ阜ﾠꍥᙩ").intern();
                jSONObject.put(intern2, KernelContext.getApplicationContext().getPackageName() + m235("ꍰ").intern() + SystemUtils.getApkPublicKeyDigest());
            }
            jSONObject.put(m235("ꍿᙩ阇ﾩꍩᙿ队ﾖꍣᙣ").intern(), KernelContext.sdkVersion);
            rpcRequest.addParam(m235("ꍮᙬ队ﾚꍅᙣ阊ﾐ").intern(), jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        rpcRequest.addParam(m235("ꍯᙢ阂ﾋꍩᙣ阘").intern(), a2);
        try {
            RpcResponse invoke = ((RpcService) KernelContext.getService(RpcService.class)).invoke(rpcRequest, String.class);
            if (invoke != null) {
                return (String) invoke.returnValue;
            }
            return null;
        } catch (RpcException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public void goQrCodeLogin(Activity activity, Map<String, Object> map) {
        SDKLogger.d(m235("ꍠᙢ阋ﾖꍢ").intern(), m235("ꍫᙢ阽ﾍꍏᙢ阈ﾚꍀᙢ阋ﾖꍢᘭ队ﾋꍭᙿ阘").intern());
        Class cls = QrLoginActivity.class;
        if (map != null) {
            String intern = m235("ꍹᙾ阉ﾍꍈᙨ阊ﾾꍯᙹ阅ﾉꍥᙹ阕").intern();
            if (!TextUtils.isEmpty(map.get(intern) == null ? "" : (String) map.get(intern))) {
                try {
                    cls = Class.forName((String) map.get(intern));
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        Intent intent = new Intent(activity, cls);
        StringBuilder sb = new StringBuilder(String.format(ConfigManager.qrCodeLoginUrl, KernelContext.getAppKey()));
        if (map != null) {
            String intern2 = m235("ꍨᙢ阁ﾞꍥᙣ").intern();
            if (!TextUtils.isEmpty(map.get(intern2) == null ? "" : (String) map.get(intern2))) {
                sb.append(m235("ꍓ").intern());
                sb.append(map.get(intern2));
            }
        }
        if (map != null) {
            String intern3 = m235("ꍯᙢ阂ﾙꍥᙪ").intern();
            if (!TextUtils.isEmpty(map.get(intern3) == null ? "" : (String) map.get(intern3))) {
                String a2 = a((String) map.get(intern3));
                if (TextUtils.isEmpty(a2)) {
                    a2 = "";
                }
                sb.append(a2);
            }
        }
        intent.putExtra(m235("ꍽᙿ阯ﾐꍨᙨ阠ﾐꍫᙤ阂ﾪꍾᙡ").intern(), sb.toString());
        intent.putExtra(m235("ꍼᙬ队ﾌꍻᙢ阞ﾛꍀᙢ阋ﾖꍢᙘ阞ﾓ").intern(), ConfigManager.LOGIN_HOST);
        activity.startActivityForResult(intent, RequestCode.OPEN_QR_LOGIN);
    }

    public RpcResponse<LoginReturnData> loginByCode(String str) {
        String intern;
        String deviceId;
        String intern2 = m235("ꍩᙵ阘").intern();
        String intern3 = m235("ꍡᙤ阅ﾛ").intern();
        try {
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(m235("ꍘᙂ阼ﾠꍘᙂ阧ﾺꍂᙒ阠ﾰꍋᙄ阢").intern(), null);
            RpcRequest rpcRequest = new RpcRequest();
            rpcRequest.target = m235("ꍯᙢ阁\uffd1ꍸᙬ阃ﾝꍭᙢ陂ﾒꍸᙢ阜\uffd1ꍡᙡ阃ﾘꍥᙣ阿ﾚꍾᙻ阅ﾜꍩᘣ阘ﾐꍼᙙ阃ﾔꍩᙣ阠ﾐꍫᙤ阂").intern();
            rpcRequest.version = m235("ꌽᘣ陜").intern();
            try {
                JSONObject jSONObject = new JSONObject();
                if (KernelContext.isMini) {
                    intern = m235("ꍭᙽ阜ﾠꍥᙩ").intern();
                    deviceId = KernelContext.getApplicationContext().getPackageName() + m235("ꍰ").intern() + SystemUtils.getApkPublicKeyDigest();
                } else {
                    intern = m235("ꍹᙹ阈ﾖꍨ").intern();
                    deviceId = ((RpcService) KernelContext.getService(RpcService.class)).getDeviceId();
                }
                jSONObject.put(intern, deviceId);
                jSONObject.put(m235("ꍭᙽ阜ﾱꍭᙠ阉").intern(), KernelContext.getAppKey());
                jSONObject.put(m235("ꍸᙢ阇ﾚꍢ").intern(), str);
                jSONObject.put(m235("ꍸ").intern(), "" + System.currentTimeMillis());
                jSONObject.put(m235("ꍿᙩ阇ﾩꍩᙿ队ﾖꍣᙣ").intern(), KernelContext.sdkVersion);
                jSONObject.put(m235("ꍯᙡ阅ﾚꍢᙹ阥ﾏ").intern(), CommonUtils.getLocalIPAddress());
                try {
                    JSONObject keyValues = LoginCookieUtils.getKeyValues(m235("ꍭᙡ阅ﾒꍡᙒ").intern());
                    keyValues.put(intern3, LoginCookieUtils.getValue(intern3));
                    keyValues.put(m235("ꍿᙩ阇ﾯꍠᙬ阘ﾙꍣᙿ阁").intern(), m235("ꍮᙬ阅ﾜꍤᙸ阍ﾑꍓᙠ阜").intern());
                    jSONObject.put(intern2, keyValues);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                rpcRequest.addParam(m235("ꍸᙢ阇ﾚꍢᙄ阂ﾙꍣ").intern(), jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(m235("ꍹᙠ阅ﾛꍘᙢ阇ﾚꍢ").intern(), ((StorageService) KernelContext.getService(StorageService.class)).getUmid());
                rpcRequest.addParam(m235("ꍾᙤ队ﾔꍏᙢ阂ﾋꍾᙢ阀ﾶꍢᙫ阃").intern(), jSONObject2);
                rpcRequest.addParam(intern2, new JSONObject());
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
            return ((RpcService) KernelContext.getService(RpcService.class)).invoke(rpcRequest, LoginReturnData.class);
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public RpcResponse<LoginReturnData> loginByIVToken(String str, String str2, String str3) {
        String intern;
        String deviceId;
        String intern2 = m235("ꍩᙵ阘").intern();
        String intern3 = m235("ꍡᙤ阅ﾛ").intern();
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.target = m235("ꍯᙢ阁\uffd1ꍸᙬ阃ﾝꍭᙢ陂ﾒꍸᙢ阜\uffd1ꍡᙡ阃ﾘꍥᙣ阿ﾚꍾᙻ阅ﾜꍩᘣ阁ﾓꍣᙪ阅ﾑꍘᙢ阇ﾚꍢᙁ阃ﾘꍥᙣ").intern();
        rpcRequest.version = m235("ꌽᘣ陜").intern();
        try {
            JSONObject jSONObject = new JSONObject();
            if (KernelContext.isMini) {
                intern = m235("ꍭᙽ阜ﾠꍥᙩ").intern();
                deviceId = KernelContext.getApplicationContext().getPackageName() + m235("ꍰ").intern() + SystemUtils.getApkPublicKeyDigest();
            } else {
                intern = m235("ꍹᙹ阈ﾖꍨ").intern();
                deviceId = ((RpcService) KernelContext.getService(RpcService.class)).getDeviceId();
            }
            jSONObject.put(intern, deviceId);
            jSONObject.put(m235("ꍭᙽ阜ﾱꍭᙠ阉").intern(), KernelContext.getAppKey());
            jSONObject.put(m235("ꍸᙢ阇ﾚꍢ").intern(), str);
            jSONObject.put(m235("ꍸ").intern(), "" + System.currentTimeMillis());
            jSONObject.put(m235("ꍿ᙮阉ﾑꍩ").intern(), str2);
            jSONObject.put(m235("ꍿᙩ阇ﾩꍩᙿ队ﾖꍣᙣ").intern(), KernelContext.sdkVersion);
            jSONObject.put(m235("ꍯᙡ阅ﾚꍢᙹ阥ﾏ").intern(), CommonUtils.getLocalIPAddress());
            try {
                JSONObject keyValues = LoginCookieUtils.getKeyValues(m235("ꍭᙡ阅ﾒꍡᙒ").intern());
                keyValues.put(intern3, LoginCookieUtils.getValue(intern3));
                keyValues.put(m235("ꍭᙡ阅ﾊꍿᙨ阞ﾌꍨᙦ阳ﾗꌹᙼ阙ﾚꍾᙴ队ﾋꍾᙤ阂ﾘ").intern(), str3);
                keyValues.put(m235("ꍿᙩ阇ﾯꍠᙬ阘ﾙꍣᙿ阁").intern(), m235("ꍮᙬ阅ﾜꍤᙸ阍ﾑꍓᙠ阜").intern());
                jSONObject.put(intern2, keyValues);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            rpcRequest.addParam(m235("ꍸᙢ阇ﾚꍢᙄ阂ﾙꍣ").intern(), jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m235("ꍹᙠ阅ﾛꍘᙢ阇ﾚꍢ").intern(), ((StorageService) KernelContext.getService(StorageService.class)).getUmid());
            rpcRequest.addParam(m235("ꍾᙤ队ﾔꍏᙢ阂ﾋꍾᙢ阀ﾶꍢᙫ阃").intern(), jSONObject2);
            rpcRequest.addParam(intern2, JSONUtils.toJsonObject(new HashMap()));
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return a.f1044d.invoke(rpcRequest, LoginReturnData.class);
    }

    public RpcResponse<LoginReturnData> loginByQRCode(String str, long j2, boolean z) {
        String intern;
        String deviceId;
        try {
            RpcRequest rpcRequest = new RpcRequest();
            rpcRequest.target = m235("ꍡᙹ阃ﾏꌢᙹ阍ﾐꍮᙬ阃\uffd1ꍤᙬ阚ﾞꍢᙬ陂ﾒꍠᙢ阋ﾖꍢᘣ阝ﾍꍯᙢ阈ﾚꍠᙢ阋ﾖꍢ").intern();
            rpcRequest.version = m235("ꌽᘣ陜").intern();
            try {
                JSONObject jSONObject = new JSONObject();
                if (KernelContext.isMini) {
                    intern = m235("ꍭᙽ阜ﾠꍥᙩ").intern();
                    deviceId = KernelContext.getApplicationContext().getPackageName() + m235("ꍰ").intern() + SystemUtils.getApkPublicKeyDigest();
                } else {
                    intern = m235("ꍹᙹ阈ﾖꍨ").intern();
                    deviceId = ((RpcService) KernelContext.getService(RpcService.class)).getDeviceId();
                }
                jSONObject.put(intern, deviceId);
                jSONObject.put(m235("ꍭᙽ阜ﾱꍭᙠ阉").intern(), KernelContext.getAppKey());
                jSONObject.put(m235("ꍸᙢ阇ﾚꍢ").intern(), str);
                jSONObject.put(m235("ꍸ").intern(), "" + j2);
                jSONObject.put(m235("ꍿᙩ阇ﾩꍩᙿ队ﾖꍣᙣ").intern(), KernelContext.sdkVersion);
                jSONObject.put(m235("ꍯᙡ阅ﾚꍢᙹ阥ﾏ").intern(), CommonUtils.getLocalIPAddress());
                rpcRequest.addParam(m235("ꍸᙢ阇ﾚꍢᙄ阂ﾙꍣ").intern(), jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(m235("ꍹᙠ阅ﾛꍘᙢ阇ﾚꍢ").intern(), ((StorageService) KernelContext.getService(StorageService.class)).getUmid());
                rpcRequest.addParam(m235("ꍾᙤ队ﾔꍏᙢ阂ﾋꍾᙢ阀ﾶꍢᙫ阃").intern(), jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(m235("ꍿᙸ阜ﾏꍣᙿ阘ﾱꍭᙹ阅ﾉꍩᙄ阚ﾰꍢᙡ阕").intern(), z);
                jSONObject3.put(m235("ꍿᙩ阇ﾯꍠᙬ阘ﾙꍣᙿ阁").intern(), m235("ꍮᙬ阅ﾜꍤᙸ阍ﾑꍓᙠ阜").intern());
                rpcRequest.addParam(m235("ꍩᙵ阘").intern(), jSONObject3);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return ((RpcService) KernelContext.getService(RpcService.class)).invoke(rpcRequest, LoginReturnData.class);
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public RpcResponse<LoginReturnData> loginBySsoToken(String str) {
        String intern;
        String deviceId;
        String intern2 = m235("ꍩᙵ阘").intern();
        try {
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(m235("ꍟᙞ阣ﾠꍘᙂ阧ﾺꍂᙒ阠ﾰꍋᙄ阢").intern(), null);
            RpcRequest rpcRequest = new RpcRequest();
            rpcRequest.target = m235("ꍯᙢ阁\uffd1ꍸᙬ阃ﾝꍭᙢ陂ﾒꍸᙢ阜\uffd1ꍡᙡ阃ﾘꍥᙣ阿ﾚꍾᙻ阅ﾜꍩᘣ队ﾌꍣᙁ阃ﾘꍥᙣ").intern();
            rpcRequest.version = m235("ꌽᘣ陜").intern();
            try {
                JSONObject jSONObject = new JSONObject();
                if (KernelContext.isMini) {
                    intern = m235("ꍭᙽ阜ﾠꍥᙩ").intern();
                    deviceId = KernelContext.getApplicationContext().getPackageName() + m235("ꍰ").intern() + SystemUtils.getApkPublicKeyDigest();
                } else {
                    intern = m235("ꍹᙹ阈ﾖꍨ").intern();
                    deviceId = ((RpcService) KernelContext.getService(RpcService.class)).getDeviceId();
                }
                jSONObject.put(intern, deviceId);
                jSONObject.put(m235("ꍭᙽ阜ﾱꍭᙠ阉").intern(), KernelContext.getAppKey());
                jSONObject.put(m235("ꍸᙢ阇ﾚꍢ").intern(), str);
                jSONObject.put(m235("ꍿᙩ阇ﾩꍩᙿ队ﾖꍣᙣ").intern(), KernelContext.sdkVersion);
                jSONObject.put(m235("ꍸᙢ阇ﾚꍢᙙ阕ﾏꍩ").intern(), m235("ꍿᙾ阃ﾫꍣᙦ阉ﾑ").intern());
                jSONObject.put(m235("ꍿ᙮阉ﾑꍩ").intern(), "");
                jSONObject.put(m235("ꍸᙹ阅ﾛ").intern(), "");
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(m235("ꍨᙨ阚ﾖꍯᙨ阢ﾞꍡᙨ").intern(), Build.MODEL);
                    jSONObject2.put(m235("ꍿᙩ阇ﾯꍠᙬ阘ﾙꍣᙿ阁").intern(), m235("ꍮᙬ阅ﾜꍤᙸ阍ﾑꍓᙠ阜").intern());
                    jSONObject.put(intern2, jSONObject2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                rpcRequest.addParam(m235("ꍸᙢ阇ﾚꍢᙄ阂ﾙꍣ").intern(), jSONObject);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(m235("ꍹᙠ阅ﾛꍘᙢ阇ﾚꍢ").intern(), ((StorageService) KernelContext.getService(StorageService.class)).getUmid());
                rpcRequest.addParam(m235("ꍾᙤ队ﾔꍏᙢ阂ﾋꍾᙢ阀ﾶꍢᙫ阃").intern(), jSONObject3);
                rpcRequest.addParam(intern2, new JSONObject());
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
            return ((RpcService) KernelContext.getService(RpcService.class)).invoke(rpcRequest, LoginReturnData.class);
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:2|(9:57|3|4|(1:6)|7|(1:9)(1:11)|10|12|13)|(2:17|(19:19|51|20|21|55|22|(1:24)|28|53|29|32|33|49|34|35|(1:37)(1:38)|39|47|48))|27|28|53|29|32|33|49|34|35|(0)(0)|39|47|48|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0249, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x024a, code lost:
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x02b6, code lost:
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x026f A[Catch: JSONException -> 0x02b6, TRY_ENTER, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:34:0x0259, B:37:0x026f, B:38:0x028a, B:39:0x0297), top: B:49:0x0259 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x028a A[Catch: JSONException -> 0x02b6, TryCatch #0 {JSONException -> 0x02b6, blocks: (B:34:0x0259, B:37:0x026f, B:38:0x028a, B:39:0x0297), top: B:49:0x0259 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ali.auth.third.core.model.RpcResponse<com.ali.auth.third.core.model.LoginReturnData> loginByUserName(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.login.LoginComponent.loginByUserName(java.lang.String):com.ali.auth.third.core.model.RpcResponse");
    }

    public void showH5Login(Activity activity) {
        SDKLogger.d(m235("ꍠᙢ阋ﾖꍢ").intern(), m235("ꍣᙽ阉ﾑꌬᙅ陙\uffdfꍠᙢ阋ﾖꍢ").intern());
        Intent intent = new Intent(activity, LoginWebViewActivity.class);
        intent.putExtra(m235("ꍹᙿ阀").intern(), ConfigManager.LOGIN_HOST);
        intent.putExtra(m235("ꍸᙤ阘ﾓꍩ").intern(), ResourceUtils.getString(StubApp.getOrigApplicationContext(activity.getApplicationContext()), m235("ꍯᙢ阁ﾠꍸᙬ阃ﾝꍭᙢ阳ﾋꍭᙨ阳ﾌꍨᙦ阳ﾞꍹᙹ阄ﾐꍾᙤ阖ﾚꍓᙹ阅ﾋꍠᙨ").intern()));
        activity.startActivityForResult(intent, RequestCode.OPEN_H5_LOGIN);
    }

    public void showLogin(final Activity activity) {
        SDKLogger.d(m235("ꍠᙢ阋ﾖꍢ").intern(), m235("ꍿᙥ阃ﾈꍀᙢ阋ﾖꍢ").intern());
        if (KernelContext.sOneTimeAuthOption == AuthOption.H5ONLY) {
            showH5Login(activity);
        } else if (KernelContext.authOption == AuthOption.H5ONLY) {
            showH5Login(activity);
        } else {
            final String apkSignNumber = SystemUtils.getApkSignNumber();
            new AsyncTask<Object, Void, String>() { // from class: com.ali.auth.third.login.LoginComponent.1
                /* renamed from: ًًًٌٌٌٌٌٌٍُُُّّْْٜٜٜٕٙٓٓ٘ٗٛٙٓٛ٘ٙٓٛٞٓٓ٘٘ٚ  reason: not valid java name and contains not printable characters */
                private static int m236(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-866673856);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌٍٍَُُُِِِّْٖٖٟٖٕٜٖٝٓٛٙٔٗٗٓٙ٘٘ٔٔٙٞ٘ٚٛٙ  reason: not valid java name and contains not printable characters */
                private static String m237(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 'c'));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 38049));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 53446));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public String doInBackground(Object... objArr) {
                    SDKLogger.d(m237("\u000f铎킡ﾖ\r").intern(), m237("\u0010铉킩ﾈ/铎킡ﾖ\r钁킢ﾐ*铏킄ﾞ\u0000铊킡ﾍ\f铔킨ﾛ").intern());
                    if (TextUtils.isEmpty(apkSignNumber)) {
                        return "";
                    }
                    try {
                        return LoginComponent.this.generateTopAppLinkToken(apkSignNumber);
                    } catch (Exception unused) {
                        return "";
                    }
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public void onPostExecute(String str) {
                    String intern = m237("\u000f铎킡ﾖ\r").intern();
                    SDKLogger.d(intern, m237("\u0010铉킩ﾈ/铎킡ﾖ\r钁킩ﾑ3铎킵ﾋ&铙킣ﾜ\u0016铕킣\uffdf\u0010铈킡ﾑ1铄킵ﾊ\u000f铕탦ￂC").intern() + str);
                    if (!TextUtils.isEmpty(str)) {
                        Intent intent = new Intent();
                        intent.setAction(m237("\u0000铎킫\uffd1\u0017铀킩ﾝ\u0002铎탨ﾐ\u0013铄킨\uffd1\n铏킲ﾚ\r铕탨ﾞ\u0000铕킯ﾐ\r钏킁ﾺ7银킇ﾦ").intern());
                        intent.setData(Uri.parse(m237("\u0017铃킩ﾏ\u0006铏탼\uffd0L铌탨ﾋ\u0002铎키ﾞ\f钏킥ﾐ\u000e钎킡ﾚ\u0017铖킧ﾆL铎킧ﾊ\u0017铉탹").intern() + m237("E铀킶ﾏ\b铄킿ￂ").intern() + KernelContext.getAppKey() + m237("E铑킪ﾊ\u0004铈킨ﾱ\u0002铌킣ￂ").intern() + m237("\u0017铀킩ﾝ\u0002铎탨ﾐ\u0002铔킲ﾗM铂킩ﾛ\u0006钏킥ﾍ\u0006铀킲ﾚ").intern() + m237("E铀킶ﾔ0铈킡ﾑ^").intern() + apkSignNumber + m237("E铒킯ﾘ\r钜").intern() + str));
                        if (activity.getPackageManager().queryIntentActivities(intent, 0).size() > 0) {
                            try {
                                activity.startActivityForResult(intent, RequestCode.OPEN_TAOBAO);
                                return;
                            } catch (Throwable th) {
                                SDKLogger.d(intern, m237("\u0010铕킧ﾍ\u0017铠킥ﾋ\n铗킯ﾋ\u001a铧킩ﾍ1铄킵ﾊ\u000f铕탦ﾙ\u0002铈킪\uffdf^钜탦").intern() + th.getMessage());
                            }
                        }
                    }
                    LoginComponent.this.showH5Login(activity);
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
        }
    }
}
