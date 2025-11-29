package com.seven.movie.commonservice.net.domain;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.utils.AesUtil;
import com.seven.movie.commonsdk.utils.HttpUtil;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.apache.commons.cli.HelpFormatter;

public class CheckDomainUtils {
    private static int BLOG_COUNT;
    private static int DOMAIN_INDEX;
    private static HttpUtil httpUtil;
    private static boolean isChecking;

    static /* synthetic */ int access$004() {
        int i = BLOG_COUNT + 1;
        BLOG_COUNT = i;
        return i;
    }

    static /* synthetic */ int access$304() {
        int i = DOMAIN_INDEX + 1;
        DOMAIN_INDEX = i;
        return i;
    }

    public static boolean needCheckDomain() {
        return PackInfoManager.getDomainFromNative() != null;
    }

    public static void replaceApiDomain() {
        if (needCheckDomain()) {
            List api_url = PackInfoManager.getDomainFromNative().getAPI_URL();
            CharSequence lastDomain = PackInfoManager.getLastDomain();
            int i = 0;
            while (i < api_url.size()) {
                if (TextUtils.equals(lastDomain, (CharSequence) api_url.get(i))) {
                    break;
                }
                i++;
            }
            i = -1;
            if (i != -1) {
                if (i != api_url.size() - 1) {
                    PackInfoManager.setGlobalDomain((String) api_url.get(i + 1));
                }
            }
            Domain domainFromNative = PackInfoManager.getDomainFromNative();
            PackInfoManager.setGlobalDomain((String) domainFromNative.getAPI_URL().get(0));
            pullDomainAfter10M(domainFromNative.getDOMAIN_URL());
        }
    }

    public static boolean getAskDomain(boolean z) {
        CharSequence lastDomain = PackInfoManager.getLastDomain();
        if (!z) {
            return true;
        }
        if (lastDomain == null) {
            return false;
        }
        List api_url = PackInfoManager.getDomainFromNative().getAPI_URL();
        int i = 0;
        while (i < api_url.size()) {
            if (TextUtils.equals(lastDomain, (CharSequence) api_url.get(i))) {
                break;
            }
            i++;
        }
        i = -1;
        if (i == -1) {
            PackInfoManager.setGlobalDomain((String) api_url.get(0));
            return true;
        } else if (i == api_url.size() - 1) {
            return false;
        } else {
            PackInfoManager.setGlobalDomain((String) api_url.get(i + 1));
            return true;
        }
    }

    public static boolean getAskDomain() {
        CharSequence lastDomain = PackInfoManager.getLastDomain();
        if (lastDomain == null) {
            return false;
        }
        List api_url = PackInfoManager.getDomainFromNative().getAPI_URL();
        int i = 0;
        while (i < api_url.size()) {
            if (TextUtils.equals(lastDomain, (CharSequence) api_url.get(i))) {
                break;
            }
            i++;
        }
        i = -1;
        if (i == -1) {
            PackInfoManager.setGlobalDomain((String) api_url.get(0));
            return true;
        } else if (i == api_url.size() - 1) {
            return false;
        } else {
            PackInfoManager.setGlobalDomain((String) api_url.get(i + 1));
            return true;
        }
    }

    public static void replaceApi(List<String> list) {
        if (list != null) {
            Domain domainFromNative = PackInfoManager.getDomainFromNative();
            if (domainFromNative != null) {
                domainFromNative.setAPI_URL(list);
                SessionManager.getDefault().setDomainStr(new Gson().toJson(domainFromNative));
            }
        }
    }

    public static void pullDomainAfter10M(List<String> list) {
        if (!isChecking && canRetry()) {
            Initialize();
            pullDomainFromDomain(list);
        }
    }

    public static boolean canRetry() {
        long lastDomainTime = SessionManager.getDefault().getLastDomainTime();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - lastDomainTime <= 600000) {
            return false;
        }
        SessionManager.getDefault().setLastDomainTime(currentTimeMillis);
        return true;
    }

    public static void pullDomainFromBlog(final List<String> list) {
        if (needCheckDomain()) {
            for (int i = 0; i < list.size(); i++) {
                String trim = ((String) list.get(i)).trim();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(list.size());
                stringBuilder.append("----初始化获取全局domain---->");
                stringBuilder.append(trim);
                Log.e("blog==", stringBuilder.toString());
                httpUtil.downFile(trim, new Callback() {
                    public void onFailure(Call call, IOException iOException) {
                        if (CheckDomainUtils.access$004() == list.size()) {
                            CheckDomainUtils.BLOG_COUNT = null;
                            CheckDomainUtils.createDomain();
                        }
                    }

                    public void onResponse(Call call, Response response) {
                        if (response.isSuccessful() != null) {
                            CheckDomainUtils.setGloableDomain(response);
                        } else {
                            onFailure(null, null);
                        }
                    }
                });
            }
        }
    }

    public static void pullDomainFromDomain(final List<String> list) {
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            isChecking = true;
            httpUtil = HttpUtil.getInstance();
            final int size = list.size();
            String str = (String) list.get(DOMAIN_INDEX);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(list.size());
            stringBuilder.append("----初始化获取全局domain---->");
            stringBuilder.append(str);
            Log.e("blog==domain", stringBuilder.toString());
            httpUtil.downFile(str, new Callback() {
                public void onFailure(Call call, IOException iOException) {
                    if (CheckDomainUtils.access$304() < size) {
                        CheckDomainUtils.pullDomainFromDomain(list);
                        return;
                    }
                    CheckDomainUtils.DOMAIN_INDEX = null;
                    CheckDomainUtils.pullDomainFromBlog(PackInfoManager.getDomainFromNative().getBLOG_URL());
                }

                public void onResponse(Call call, Response response) {
                    if (response.isSuccessful() != null) {
                        CheckDomainUtils.setGloableDomain(response);
                    } else {
                        onFailure(null, null);
                    }
                }
            });
        }
    }

    private static void createDomain() {
        StringBuilder stringBuilder;
        String[] split = new SimpleDateFormat("yyyy-MM-dd").format(new Date()).toString().split(HelpFormatter.DEFAULT_OPT_PREFIX);
        Integer valueOf = Integer.valueOf(Integer.parseInt(split[0]));
        Integer valueOf2 = Integer.valueOf(Integer.parseInt(split[1]));
        Integer valueOf3 = Integer.valueOf(Integer.parseInt(split[2]));
        String str = "0";
        String str2 = "";
        if (valueOf3.intValue() > 10) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
        }
        stringBuilder.append(valueOf3);
        String stringBuilder2 = stringBuilder.toString();
        if (valueOf2.intValue() > 10) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
        }
        stringBuilder.append(valueOf2);
        String stringBuilder3 = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append("mahua_android");
        stringBuilder.append(valueOf);
        stringBuilder.append(str2);
        stringBuilder.append(stringBuilder3);
        stringBuilder.append(str2);
        stringBuilder.append(stringBuilder2);
        stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("http://www.");
        stringBuilder4.append(AesUtil.encryptToHex(stringBuilder2, AesUtil.getKey()).substring(0, 32));
        stringBuilder4.append(".com");
        stringBuilder2 = stringBuilder4.toString();
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("----初始化获取全局domain---->");
        stringBuilder5.append(stringBuilder2);
        Log.e("blog==createDomain ", stringBuilder5.toString());
        HttpUtil.getInstance().downFile(stringBuilder2, new Callback() {
            public void onFailure(Call call, IOException iOException) {
                CheckDomainUtils.Initialize();
            }

            public void onResponse(Call call, Response response) {
                if (response.isSuccessful() != null) {
                    CheckDomainUtils.setGloableDomain(response);
                } else {
                    onFailure(null, null);
                }
            }
        });
    }

    private static void setGloableDomain(Response response) {
        Initialize();
        try {
            response = response.body().string();
        } catch (Response response2) {
            response2.printStackTrace();
            response2 = null;
        }
        response2 = RunEnv.getInstance().isMd() ? AesUtil.getSubUtilSimple(response2, "==madouBegin==([0-9a-f]+)==madouEnd==") : RunEnv.getInstance().isYt() ? AesUtil.getSubUtilSimple(response2, "==yingtaoBegin==([0-9a-f]+)==yingtaoEnd==") : RunEnv.getInstance().isHlw() ? AesUtil.getSubUtilSimple(response2, "==huluwaBegin==([0-9a-f]+)==huluwaEnd==") : "";
        response2 = AesUtil.decryptHex(response2, AesUtil.getKey());
        Domain convert2Domain = PackInfoManager.convert2Domain(response2);
        if (convert2Domain != null) {
            SessionManager.getDefault().setDomainStr(response2);
            PackInfoManager.setGlobalDomain((String) convert2Domain.getAPI_URL().get(0));
        }
    }

    private static void Initialize() {
        isChecking = false;
        httpUtil = null;
        BLOG_COUNT = 0;
        DOMAIN_INDEX = 0;
    }
}
