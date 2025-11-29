package com.ali.auth.third.core.history;

import android.text.TextUtils;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.HistoryAccount;
import com.ali.auth.third.core.service.StorageService;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AccountHistoryManager {

    /* renamed from: a  reason: collision with root package name */
    private static volatile AccountHistoryManager f950a;

    private AccountHistoryManager() {
    }

    private String a(List<HistoryAccount> list) {
        if (list == null || list.size() <= 0) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        for (HistoryAccount historyAccount : list) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m58("熲ﳵ팍ﾍ熎ﳢ").intern(), historyAccount.userId);
                jSONObject.put(m58("熳ﳩ팃ﾚ熩ﳍ팍ﾆ").intern(), historyAccount.tokenKey);
                jSONObject.put(m58("熩ﳯ팋ﾔ").intern(), historyAccount.nick);
                jSONObject.put(m58("熢ﳫ팉ﾖ熫").intern(), historyAccount.email);
                jSONObject.put(m58("熪ﳩ팊ﾖ熫ﳣ").intern(), historyAccount.mobile);
                jSONArray.put(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
                return "";
            }
        }
        return jSONArray.toString();
    }

    private List<HistoryAccount> a(String str) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray(str);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            if (jSONObject != null) {
                HistoryAccount historyAccount = new HistoryAccount();
                historyAccount.userId = jSONObject.optString(m58("熲ﳵ팍ﾍ熎ﳢ").intern());
                historyAccount.tokenKey = jSONObject.optString(m58("熳ﳩ팃ﾚ熩ﳍ팍ﾆ").intern());
                historyAccount.mobile = jSONObject.optString(m58("熪ﳩ팊ﾖ熫ﳣ").intern());
                historyAccount.nick = jSONObject.optString(m58("熩ﳯ팋ﾔ").intern());
                historyAccount.email = jSONObject.optString(m58("熢ﳫ팉ﾖ熫").intern());
                arrayList.add(historyAccount);
            }
        }
        return arrayList;
    }

    public static AccountHistoryManager getInstance() {
        if (f950a == null) {
            synchronized (AccountHistoryManager.class) {
                if (f950a == null) {
                    f950a = new AccountHistoryManager();
                }
            }
        }
        return f950a;
    }

    /* renamed from: ًًٌٌٌٍٍَََُُِِِّّْْٖٖٕٕٕٕٖٔٙٓٗٛٓٞٔٔٛٔٙٗٚ  reason: not valid java name and contains not printable characters */
    private static String m58(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29127));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64646));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54120));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍَََُّْْْْٕٖٕٕٟٕٖٜٕٖٖٛٙٛٓٗٞٞٗ٘ٓٗٔٚ  reason: not valid java name and contains not printable characters */
    private static int m59(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 9528361;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public HistoryAccount findHistoryAccount(String str) {
        try {
            List<HistoryAccount> historyAccounts = getHistoryAccounts();
            if (historyAccounts != null) {
                for (HistoryAccount historyAccount : historyAccounts) {
                    if (historyAccount.userId != null && historyAccount.userId.equals(str)) {
                        return historyAccount;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public List<HistoryAccount> getHistoryAccounts() {
        String intern = m58("熳ﳧ팍ﾌ熣ﳭ팷ﾗ熮ﳵ팜ﾐ熵ﳿ팷ﾞ熤ﳩ팝ﾑ熳ﳵ").intern();
        String dDpExValue = ((StorageService) KernelContext.getService(StorageService.class)).getDDpExValue(intern);
        if (TextUtils.isEmpty(dDpExValue)) {
            return new ArrayList();
        }
        try {
            return a(dDpExValue);
        } catch (JSONException unused) {
            ArrayList arrayList = new ArrayList();
            ((StorageService) KernelContext.getService(StorageService.class)).removeDDpExValue(intern);
            return arrayList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ali.auth.third.core.model.HistoryAccount matchHistoryAccount(java.lang.String r4) {
        /*
            r3 = this;
            java.util.List r0 = r3.getHistoryAccounts()
            if (r0 == 0) goto L_0x002f
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x002f
            java.lang.Object r1 = r0.next()
            com.ali.auth.third.core.model.HistoryAccount r1 = (com.ali.auth.third.core.model.HistoryAccount) r1
            java.lang.String r2 = r1.nick
            boolean r2 = android.text.TextUtils.equals(r4, r2)
            if (r2 != 0) goto L_0x002e
            java.lang.String r2 = r1.email
            boolean r2 = android.text.TextUtils.equals(r4, r2)
            if (r2 != 0) goto L_0x002e
            java.lang.String r2 = r1.mobile
            boolean r2 = android.text.TextUtils.equals(r4, r2)
            if (r2 == 0) goto L_0x000a
        L_0x002e:
            return r1
        L_0x002f:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.core.history.AccountHistoryManager.matchHistoryAccount(java.lang.String):com.ali.auth.third.core.model.HistoryAccount");
    }

    public void putLoginHistory(HistoryAccount historyAccount, String str) {
        String str2;
        if (!ConfigManager.getInstance().isSaveHistoryWithSalt() || ((StorageService) KernelContext.getService(StorageService.class)).saveSafeToken(historyAccount.tokenKey, str)) {
            List<HistoryAccount> historyAccounts = getHistoryAccounts();
            String intern = m58("熳ﳧ팍ﾌ熣ﳭ팷ﾗ熮ﳵ팜ﾐ熵ﳿ팷ﾞ熤ﳩ팝ﾑ熳ﳵ").intern();
            if (historyAccounts != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(historyAccount);
                for (HistoryAccount historyAccount2 : historyAccounts) {
                    if (arrayList.size() >= ConfigManager.getInstance().getMaxHistoryAccount()) {
                        break;
                    } else if (TextUtils.isEmpty(historyAccount2.userId) || !historyAccount2.userId.equals(historyAccount.userId)) {
                        arrayList.add(historyAccount2);
                    }
                }
                str2 = a(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(historyAccount);
                str2 = a(arrayList2);
            }
            ((StorageService) KernelContext.getService(StorageService.class)).putDDpExValue(intern, str2);
        }
    }

    public void removeHistoryAccount(HistoryAccount historyAccount) {
        List<HistoryAccount> list;
        List<HistoryAccount> list2;
        String dDpExValue;
        String intern = m58("熤ﳧ팝ﾌ熢").intern();
        String intern2 = m58("燿ﲶ퍘ￏ燲").intern();
        String intern3 = m58("熢ﳴ팚ﾐ熵ﳅ팇ﾛ熢").intern();
        String intern4 = m58("熳ﳧ팍ﾌ熣ﳭ팷ﾗ熮ﳵ팜ﾐ熵ﳿ팷ﾞ熤ﳩ팝ﾑ熳ﳵ").intern();
        if (historyAccount != null) {
            try {
                ((StorageService) KernelContext.getService(StorageService.class)).removeSafeToken(historyAccount.tokenKey);
                try {
                    dDpExValue = ((StorageService) KernelContext.getService(StorageService.class)).getDDpExValue(intern4);
                } catch (Exception unused) {
                }
                try {
                    list = TextUtils.isEmpty(dDpExValue) ? new ArrayList<>() : a(dDpExValue);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    try {
                        Properties properties = new Properties();
                        properties.setProperty(intern3, intern2);
                        properties.setProperty(intern, m58("熍ﳕ팧ﾱ熂ﳾ팋ﾚ熷ﳲ팁ﾐ熩ﲼ퍈").intern() + dDpExValue);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    list = new ArrayList<>();
                    ((StorageService) KernelContext.getService(StorageService.class)).removeDDpExValue(intern4);
                }
                if (list != null) {
                    list2 = new ArrayList<>();
                    for (HistoryAccount historyAccount2 : list) {
                        if (!historyAccount2.userId.equals(historyAccount.userId)) {
                            list2.add(historyAccount2);
                        }
                    }
                } else {
                    list2 = list;
                }
                if (list2 != null) {
                    if (list2 != null && !list2.isEmpty()) {
                        ((StorageService) KernelContext.getService(StorageService.class)).putDDpExValue(intern4, a(list2));
                        return;
                    }
                    ((StorageService) KernelContext.getService(StorageService.class)).removeDDpExValue(intern4);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                try {
                    Properties properties2 = new Properties();
                    properties2.setProperty(intern3, intern2);
                    properties2.setProperty(intern, m58("熓ﳮ팚ﾐ熰ﳧ팊ﾓ熢ﲼ퍈").intern() + th);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        }
    }
}
