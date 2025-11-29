package com.seven.movie.commonservice.cache;

import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.common.use.util.GsonUtils;
import com.common.use.util.PathUtils;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.api.Api;
import com.seven.movie.commonservice.api.ApiConstant.CACHE_KEY;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.entity.SessionToken;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.systemsetting.bean.ResourceDomain;
import com.seven.movie.commonservice.utils.UrlParse;
import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVHandler;
import com.tencent.mmkv.MMKVLogLevel;
import com.tencent.mmkv.MMKVRecoverStrategic;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class MMKVSessionManager extends SessionManager implements MMKVHandler {
    private static final String CRYPT_KEY = "a468ac2f233345";
    private static final String MMKV_ID = "mhl_mmkv_id";
    private static final String SESSION_KEY_BRAND = "session_key_brand";
    private static final String SESSION_KEY_HTTP = "SESSION_KEY_HTTP";
    private static final String SESSION_KEY_NOTICE = "session_key_notice";
    private static final String SESSION_KEY_RED = "session_key_red";
    private static final String SESSION_KEY_SYS_CONFIG = "session_key_sys_config";
    private static final String SESSION_KEY_TOKEN = "session_key_token";
    private static final String SESSION_KEY_USER = "session_key_user";
    protected final SessionConfig mConfig;
    private String mOAID;
    private MMKV mmkv;
    private String promotionToken;
    private ResourceDomain resourceDomain;

    public boolean getAgentPayControl() {
        return true;
    }

    public void mmkvLog(MMKVLogLevel mMKVLogLevel, String str, int i, String str2, String str3) {
    }

    public MMKVRecoverStrategic onMMKVCRCCheckFail(String str) {
        return null;
    }

    public MMKVRecoverStrategic onMMKVFileLengthError(String str) {
        return null;
    }

    public boolean wantLogRedirecting() {
        return false;
    }

    public MMKVSessionManager(SessionConfig sessionConfig) {
        this.mConfig = sessionConfig;
        if (sessionConfig.getApplication() != null) {
            sessionConfig = sessionConfig.getConfigName();
            if (TextUtils.isEmpty(sessionConfig)) {
                sessionConfig = "sys_manager.session";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PathUtils.getInternalAppCachePath());
            stringBuilder.append(File.separator);
            stringBuilder.append(sessionConfig);
            MMKV.initialize(stringBuilder.toString());
            this.mmkv = MMKV.mmkvWithID(MMKV_ID, 1, CRYPT_KEY);
            MMKV.setLogLevel(MMKVLogLevel.LevelDebug);
            MMKV.registerHandler(this);
            return;
        }
        throw new NullPointerException("默认使用的SessionManger为偏好，请初始化Context");
    }

    @Nullable
    public SessionSysConfig getSessionSysConfig() {
        Object decodeString = this.mmkv.decodeString(SESSION_KEY_SYS_CONFIG);
        if (StringUtils.isEmpty(decodeString)) {
            SessionSysConfig sessionSysConfig = new SessionSysConfig();
            Object generationUUID = sessionSysConfig.generationUUID();
            if (StringUtils.isNotEmpty(generationUUID)) {
                sessionSysConfig.setUuid(generationUUID);
            }
            setSessionSysConfig(sessionSysConfig);
        }
        try {
            SessionSysConfig sessionSysConfig2 = (SessionSysConfig) GsonUtils.fromJson(decodeString, SessionSysConfig.class);
            if (sessionSysConfig2 == null) {
                return new SessionSysConfig();
            }
            if (!StringUtils.isEmpty(sessionSysConfig2.getUuid())) {
                return sessionSysConfig2;
            }
            Object generationUUID2 = sessionSysConfig2.generationUUID();
            if (StringUtils.isNotEmpty(generationUUID2)) {
                sessionSysConfig2.setUuid(generationUUID2);
            }
            setSessionSysConfig(sessionSysConfig2);
            return sessionSysConfig2;
        } catch (Exception e) {
            e.printStackTrace();
            return new SessionSysConfig();
        }
    }

    public void setSessionSysConfig(@NotNull SessionSysConfig sessionSysConfig) {
        this.mmkv.encode(SESSION_KEY_SYS_CONFIG, GsonUtils.toJson(sessionSysConfig));
    }

    public String getUUId() {
        if (getSessionSysConfig() == null) {
            return "";
        }
        return getSessionSysConfig().getUuid();
    }

    public void setUUID(@NotNull String str) {
        if (StringUtils.isEmpty(this.mmkv.decodeString(SESSION_KEY_SYS_CONFIG))) {
            SessionSysConfig sessionSysConfig = new SessionSysConfig();
            sessionSysConfig.setUuid(str);
            setSessionSysConfig(sessionSysConfig);
        }
    }

    public void setServerTime(long j) {
        j -= System.currentTimeMillis() / 1000;
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setDiffLocalTimeAndServerTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public long getDiffServerTime() {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        if (sessionSysConfig.getDiffLocalTimeAndServerTime() == 0) {
            return System.currentTimeMillis() / 1000;
        }
        return sessionSysConfig.getDiffLocalTimeAndServerTime();
    }

    public void initUUID() {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setUuid(sessionSysConfig.getUuid());
        setSessionSysConfig(sessionSysConfig);
    }

    public ResourceDomain getResourceDomain() {
        if (this.resourceDomain == null) {
            this.resourceDomain = new ResourceDomain();
        }
        return this.resourceDomain;
    }

    public void setResourceDomain(ResourceDomain resourceDomain) {
        this.resourceDomain = resourceDomain;
    }

    @Deprecated
    public String getImgHost() {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        String str = Api.APP_DOMAIN;
        if (sessionSysConfig == null) {
            return str;
        }
        Object imgHost = sessionSysConfig.getImgHost();
        return StringUtils.isEmpty(imgHost) ? str : imgHost;
    }

    public void setImgHost(@NotNull String str) {
        if (!StringUtils.isEmpty(str)) {
            SessionSysConfig sessionSysConfig = getSessionSysConfig();
            sessionSysConfig.setImgHost(str);
            setSessionSysConfig(sessionSysConfig);
        }
    }

    public String getImgHost(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        ResourceDomain resourceDomain = getResourceDomain();
        if (resourceDomain != null) {
            if (resourceDomain.domainMap.size() != 0) {
                return resourceDomain.getFullImgUrl(str);
            }
        }
        if (!str.startsWith("http")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(SessionManager.getDefault().getImgHost());
            stringBuilder.append(str);
            str = stringBuilder.toString();
        }
        return str;
    }

    public String getFileHost(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        String replace = getImgHost(str).replace("/mback/", "/");
        Tree tag = Timber.tag("ResUrl");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fileUrl:");
        stringBuilder.append(str);
        stringBuilder.append(" -> fileUrlNoBack:");
        stringBuilder.append(replace);
        tag.i(stringBuilder.toString(), new Object[0]);
        return replace;
    }

    public String getVideoHost() {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        String str = Api.APP_DOMAIN;
        if (sessionSysConfig == null) {
            return str;
        }
        Object videoHost = sessionSysConfig.getVideoHost();
        return StringUtils.isEmpty(videoHost) ? str : videoHost;
    }

    public String getVideoHost(String str) {
        String str2 = "";
        if (StringUtils.isEmpty(str)) {
            return str2;
        }
        String str3 = "origin:";
        String str4 = "Video";
        if (UrlParse.fetchUrlNoParam(str).toLowerCase().endsWith("m3u8")) {
            ResourceDomain resourceDomain = getResourceDomain();
            if (resourceDomain != null) {
                if (resourceDomain.domainMap.size() != 0) {
                    String fullVideoUrl = resourceDomain.getFullVideoUrl(str);
                    Tree tag = Timber.tag(str4);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str3);
                    stringBuilder.append(str);
                    stringBuilder.append(" -> playVideoUrl:");
                    stringBuilder.append(fullVideoUrl);
                    tag.i(stringBuilder.toString(), new Object[0]);
                    return fullVideoUrl;
                }
            }
            if (!str.startsWith("http")) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(getVideoHost());
                stringBuilder2.append(str);
                str = stringBuilder2.toString();
            }
            return str;
        }
        Tree tag2 = Timber.tag(str4);
        stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(str);
        tag2.e(stringBuilder.toString(), new Object[0]);
        return str2;
    }

    public void setVideoHost(@NotNull String str) {
        if (!StringUtils.isEmpty(str)) {
            SessionSysConfig sessionSysConfig = getSessionSysConfig();
            sessionSysConfig.setVideoHost(str);
            setSessionSysConfig(sessionSysConfig);
        }
    }

    public void setClearCache(boolean z) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setClearCache(z);
        setSessionSysConfig(sessionSysConfig);
    }

    public boolean getClearCache() {
        return getSessionSysConfig().isClearCache();
    }

    public void setOAID(String str) {
        this.mOAID = str;
    }

    public String getOAID() {
        return this.mOAID;
    }

    public String getApiUrl() {
        return getSessionSysConfig().getApiUrl();
    }

    public void setApiUrl(String str) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setApiUrl(str);
        setSessionSysConfig(sessionSysConfig);
    }

    public String getDomainStr() {
        return getSessionSysConfig().getDomainStr();
    }

    public void setDomainStr(String str) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setDomainStr(str);
        setSessionSysConfig(sessionSysConfig);
    }

    public long getLastDomainTime() {
        return getSessionSysConfig().getLastDomainTime();
    }

    public void setLastDomainTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setLastDomainTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public long getSystemLastTime() {
        return getSessionSysConfig().getSystemLastTime();
    }

    public void setSystemLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setSystemLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public long getFeedBackLastTime() {
        return getSessionSysConfig().getFeedBackLastTime();
    }

    public void setFeedBackLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setFeedBackLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public long getUserMessageLastTime() {
        return getSessionSysConfig().getUserMessageLastTime();
    }

    public void setUserMessageLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setUserMessageLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public void putApiCache(@NotNull String str, @NotNull String str2) {
        this.mmkv.encode(str, str2);
    }

    public String getApiCache(@NotNull String str) {
        return this.mmkv.decodeString(str);
    }

    public void clearApiCache() {
        for (String str : this.mmkv.allKeys()) {
            Tree tag = Timber.tag("TTT");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cacheKey:");
            stringBuilder.append(str);
            tag.i(stringBuilder.toString(), new Object[0]);
            if (StringUtils.isNotEmpty(str) && str.startsWith("api_")) {
                this.mmkv.remove(str);
            }
        }
    }

    public void putCommonCache(String str, String str2) {
        this.mmkv.encode(str, str2);
    }

    public void putCommonCache(String str, int i) {
        this.mmkv.encode(str, i);
    }

    public void putCommonCache(String str, boolean z) {
        this.mmkv.encode(str, z);
    }

    public void putCommonCache(String str, double d) {
        this.mmkv.encode(str, d);
    }

    public void putCommonCache(String str, long j) {
        this.mmkv.encode(str, j);
    }

    public boolean putCommonCache(String str, Parcelable parcelable) {
        return this.mmkv.encode(str, parcelable);
    }

    public String getCommonCache(String str) {
        return this.mmkv.decodeString(str);
    }

    public <T extends Parcelable> T getCommonCache(String str, Class<T> cls) {
        return this.mmkv.decodeParcelable(str, cls);
    }

    public <T extends Parcelable> T getCommonCache(String str, Class<T> cls, T t) {
        return this.mmkv.decodeParcelable(str, cls, t);
    }

    public int getCommonIntegerCache(String str) {
        return this.mmkv.decodeInt(str);
    }

    public int getCommonIntegerCache(String str, int i) {
        return this.mmkv.decodeInt(str, i);
    }

    public boolean getCommonBoolCache(String str) {
        return this.mmkv.decodeBool(str);
    }

    public boolean getCommonBoolCache(String str, boolean z) {
        return this.mmkv.decodeBool(str, z);
    }

    public double getCommonDoubleCache(String str) {
        return this.mmkv.decodeDouble(str);
    }

    public long getCommonLongCache(String str) {
        return this.mmkv.decodeLong(str);
    }

    public Set<String> fetchCommonKey(String str) {
        Set<String> hashSet = new HashSet();
        if (StringUtils.isEmpty(str)) {
            return hashSet;
        }
        for (Object obj : this.mmkv.allKeys()) {
            if (StringUtils.isNotEmpty(obj) && obj.startsWith(str)) {
                hashSet.add(obj);
            }
        }
        return hashSet;
    }

    public Set<String> fetchFiftyCommonKey(String str) {
        Set<String> hashSet = new HashSet();
        if (StringUtils.isEmpty(str)) {
            return hashSet;
        }
        String[] allKeys = this.mmkv.allKeys();
        int i = 0;
        while (i < allKeys.length) {
            if (StringUtils.isNotEmpty(allKeys[i]) && allKeys[i].startsWith(str)) {
                hashSet.add(allKeys[i]);
            }
            if (hashSet.size() >= 50) {
                break;
            }
            i++;
        }
        return hashSet;
    }

    public void clearCommonKey(String str) {
        if (!StringUtils.isEmpty(str)) {
            this.mmkv.remove(str);
        }
    }

    public void clearAllCommonKey(String str) {
        if (!StringUtils.isEmpty(str)) {
            String<String> fetchCommonKey = SessionManager.getDefault().fetchCommonKey(str);
            if (fetchCommonKey != null) {
                for (String clearCommonKey : fetchCommonKey) {
                    clearCommonKey(clearCommonKey);
                }
            }
        }
    }

    public void clearAllCommonKey(Set<String> set) {
        if (set == null) {
            return;
        }
        if (set.size() != 0) {
            for (String clearCommonKey : set) {
                clearCommonKey(clearCommonKey);
            }
        }
    }

    public long getPopLastTime() {
        return getSessionSysConfig().getPopLastTime();
    }

    public void setPopLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setPopLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public long getUniversalPromotionTime() {
        return getSessionSysConfig().getUniversalPromotionTime();
    }

    public void setUniversalPromotionTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setUniversalPromotionTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public long getTopLastTime() {
        return getSessionSysConfig().getTopLastTime();
    }

    public void setTopLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setTopLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public long getAdLastTime() {
        return getSessionSysConfig().getAdLastTime();
    }

    public void setAdLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setAdLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    public Map<String, List<String>> getAddressList() {
        return getSessionSysConfig().getAddressList();
    }

    public void setAddressList(String str, String str2) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        Map addressList = sessionSysConfig.getAddressList();
        List list = (List) addressList.get(str);
        if (list == null || list.size() <= 0) {
            list = new ArrayList();
            list.add(str2);
            addressList.put(str, list);
        } else {
            list.remove(str2);
            list.add(0, str2);
            addressList.put(str, list);
        }
        sessionSysConfig.setAddressList(addressList);
        setSessionSysConfig(sessionSysConfig);
    }

    public void deleteAdress(String str, String str2) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        Map addressList = sessionSysConfig.getAddressList();
        List list = (List) addressList.get(str);
        if (list != null && list.size() > 0) {
            list.remove(str2);
            addressList.put(str, list);
        }
        sessionSysConfig.setAddressList(addressList);
        setSessionSysConfig(sessionSysConfig);
    }

    public void setModifyPayPasswordStatus(int i) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setModifyPayPasswordStatus(i);
        setSessionSysConfig(sessionSysConfig);
    }

    public String getAgentMerchantId() {
        return getSessionSysConfig().getAgentMerchantId();
    }

    public String getAgentMerchantToken() {
        return getSessionSysConfig().getAgentMerchantToken();
    }

    public String getAgentApiDomain() {
        return getSessionSysConfig().getAgentApiDomain();
    }

    @Nullable
    public SessionToken getSessionToken() {
        SessionToken sessionToken = (SessionToken) this.mmkv.decodeParcelable(SESSION_KEY_TOKEN, SessionToken.class);
        return sessionToken == null ? new SessionToken() : sessionToken;
    }

    public void setSessionToken(@NotNull SessionToken sessionToken) {
        if (sessionToken != null && !StringUtils.isEmpty(sessionToken.getAccessToken()) && !StringUtils.isEmpty(sessionToken.getRefreshToken())) {
            this.mmkv.encode(SESSION_KEY_TOKEN, sessionToken);
        }
    }

    public void clearToken() {
        this.mmkv.encode(SESSION_KEY_TOKEN, new SessionToken());
    }

    public String getPromotionToken() {
        if (StringUtils.isEmpty(this.promotionToken)) {
            return "";
        }
        return this.promotionToken;
    }

    public void setPromotionToken(String str) {
        this.promotionToken = str;
    }

    public boolean isLogin() {
        return getSessionUser().isLogin();
    }

    public void setUserId(int i) {
        SessionUser sessionUser = getSessionUser();
        if (sessionUser != null) {
            sessionUser.setUserId(i);
        } else {
            sessionUser = new SessionUser();
            sessionUser.setUserId(i);
        }
        setSessionUser(sessionUser);
    }

    public int getUserId() {
        return getSessionUser().getUserId();
    }

    public boolean isTouristUser() {
        return getSessionUser().getStatus() == 0;
    }

    public boolean isNomalUser() {
        return getSessionUser().getStatus() == 1;
    }

    public boolean isTouristAndVipUser() {
        return getSessionUser().getStatus() == 4;
    }

    public boolean isTouristAndSVipUser() {
        return getSessionUser().getStatus() == 5;
    }

    public boolean isTouristAndSSVipUser() {
        return getSessionUser().getStatus() == 7;
    }

    public boolean isSVipUser() {
        return getSessionUser().getStatus() == 6;
    }

    public boolean isVipUser() {
        return getSessionUser().getStatus() == 2;
    }

    public boolean isSSVipUser() {
        return getSessionUser().getStatus() == 8;
    }

    public boolean isPromotion() {
        return getSessionUser().getStatus() == 3;
    }

    public boolean isVipPermissions() {
        SessionUser sessionUser = getSessionUser();
        if (sessionUser.getStatus() != 2) {
            if (sessionUser.getStatus() != 4) {
                return false;
            }
        }
        return true;
    }

    public boolean isMoneyVipPermissions() {
        return getSessionUser().isMoneyVip();
    }

    public boolean isSVIP() {
        return getSessionUser().isSvip();
    }

    public boolean isForeverSVIP() {
        return getSessionUser().isForeverSVIP();
    }

    public boolean isSSVIP() {
        return getSessionUser().isSSVIP();
    }

    public boolean isFreePlayPermissions() {
        if (!(isSSVIP() || isSVIP() || isVipPermissions())) {
            if (!isPromotion()) {
                return false;
            }
        }
        return true;
    }

    public int getVipType(Integer num) {
        if (num == null) {
            return 0;
        }
        switch (num.intValue()) {
            case 1:
            case 2:
            case 3:
            case 6:
                return 1;
            case 7:
            case 8:
                return 2;
            case 9:
            case 10:
                return 3;
            default:
                return 0;
        }
    }

    public boolean isYearCardVipUser() {
        return getSessionUser().isYearCardVip();
    }

    public boolean isSVIPUP() {
        if (!isSSVIP()) {
            if (!isSVIP()) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public SessionUser getSessionUser() {
        Object decodeString = this.mmkv.decodeString(SESSION_KEY_USER);
        if (StringUtils.isEmpty(decodeString)) {
            setSessionUser(new SessionUser());
        }
        SessionUser sessionUser = (SessionUser) GsonUtils.fromJson(decodeString, SessionUser.class);
        return sessionUser == null ? new SessionUser() : sessionUser;
    }

    public void setSessionUser(SessionUser sessionUser) {
        this.mmkv.encode(SESSION_KEY_USER, GsonUtils.toJson(sessionUser));
    }

    public void setInvitationCode(String str) {
        if (!StringUtils.isEmpty(str)) {
            SessionUser sessionUser = getSessionUser();
            sessionUser.setInvitationCode(str);
            setSessionUser(sessionUser);
        }
    }

    public void cleanSessionUser() {
        this.mmkv.encode(SESSION_KEY_USER, "");
    }

    public String getInvitationCode() {
        return getSessionUser().getInvitationCode();
    }

    public void setShortVideoCount(int i) {
        SessionUser sessionUser = getSessionUser();
        sessionUser.setShortLastPlaySize(i);
        setSessionUser(sessionUser);
    }

    public void setLongVideoCount(int i) {
        SessionUser sessionUser = getSessionUser();
        sessionUser.setViewElse(i);
        setSessionUser(sessionUser);
    }

    public void clearWalletData() {
        SessionManager.getDefault().clearCommonKey(CACHE_KEY.FIND_WALLET);
    }

    public String getOpenInstallData() {
        return getSessionSysConfig().getOpenInstallData();
    }

    public void setOpenInstallData(String str) {
        if (!StringUtils.isEmpty(str)) {
            SessionSysConfig sessionSysConfig = getSessionSysConfig();
            sessionSysConfig.setOpenInstallData(str);
            setSessionSysConfig(sessionSysConfig);
        }
    }

    public void setId(int i) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setId(i);
        setSessionSysConfig(sessionSysConfig);
    }

    public int getId() {
        return getSessionSysConfig().getId();
    }

    @Nullable
    public SessionBrand getSessionBrand() {
        Object decodeString = this.mmkv.decodeString(SESSION_KEY_BRAND);
        if (StringUtils.isEmpty(decodeString)) {
            setSessionBrand(new SessionBrand());
        }
        SessionBrand sessionBrand = (SessionBrand) GsonUtils.fromJson(decodeString, SessionBrand.class);
        return sessionBrand == null ? new SessionBrand() : sessionBrand;
    }

    public void setSessionBrand(SessionBrand sessionBrand) {
        this.mmkv.encode(SESSION_KEY_BRAND, GsonUtils.toJson(sessionBrand));
    }

    public String getDownloadUrl() {
        return getSessionBrand().getH5Url();
    }

    public String getPtUrl() {
        return getSessionBrand().getPtUrl();
    }

    @Nullable
    public List<SessionNotice> getSessionNotice() {
        Object decodeString = this.mmkv.decodeString(SESSION_KEY_NOTICE);
        if (StringUtils.isEmpty(decodeString)) {
            setSessionNotice(new ArrayList());
        }
        List<SessionNotice> list = (List) GsonUtils.fromJson(decodeString, new TypeToken<List<SessionNotice>>() {
        }.getType());
        return list == null ? new ArrayList() : list;
    }

    public void setSessionNotice(List<SessionNotice> list) {
        this.mmkv.encode(SESSION_KEY_NOTICE, GsonUtils.toJson(list));
    }
}
