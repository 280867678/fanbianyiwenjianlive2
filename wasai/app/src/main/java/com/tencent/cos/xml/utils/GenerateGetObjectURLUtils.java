package com.tencent.cos.xml.utils;

import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.qcloud.core.auth.AuthConstants;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class GenerateGetObjectURLUtils {

    /* loaded from: classes.dex */
    public interface QCloudAPI {
        long getKeyDuration();

        String getSecretId();

        String getSecretKey();

        String getSessionToken();
    }

    public static String getObjectUrl(boolean z, String str, String str2, String str3, String str4) throws CosXmlClientException {
        StringBuilder sb = new StringBuilder();
        if (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2) || StringUtils.isEmpty(str3) || StringUtils.isEmpty(str4)) {
            throw new CosXmlClientException("appid or bucket or or region or cosPath must not be null");
        }
        if (z) {
            sb.append(HttpConstants.Scheme.HTTPS);
            sb.append("://");
        } else {
            sb.append("http");
            sb.append("://");
        }
        sb.append(str2);
        sb.append("-");
        sb.append(str);
        sb.append(".");
        sb.append("cos");
        sb.append(".");
        sb.append(str3);
        sb.append(".");
        sb.append("myqcloud.com");
        if (!str4.startsWith("/")) {
            str4 = "/" + str4;
        }
        sb.append(URLEncodeUtils.cosPathEncode(str4));
        return sb.toString();
    }

    public static String getRequestUrlWithSign(boolean z, String str, Map<String, String> map, Map<String, String> map2, String str2, String str3, String str4, String str5, long j, QCloudAPI qCloudAPI) throws CosXmlClientException {
        return getObjectUrl(z, str2, str3, str4, str5) + "?" + getSign(str, map, map2, str5, j, qCloudAPI);
    }

    public static String getObjectUrlWithSign(boolean z, Map<String, String> map, Map<String, String> map2, String str, String str2, String str3, String str4, long j, QCloudAPI qCloudAPI) throws CosXmlClientException {
        return getObjectUrl(z, str, str2, str3, str4) + "?sign=" + URLEncodeUtils.cosPathEncode(getSign("get", map, map2, str4, j, qCloudAPI));
    }

    private static String getSign(String str, Map<String, String> map, Map<String, String> map2, String str2, long j, QCloudAPI qCloudAPI) throws CosXmlClientException {
        long currentTimeMillis;
        long currentTimeMillis2;
        String secretId = qCloudAPI.getSecretId();
        String secretKey = qCloudAPI.getSecretKey();
        long keyDuration = qCloudAPI.getKeyDuration();
        if (keyDuration <= 0) {
            keyDuration = j;
        }
        String str3 = (System.currentTimeMillis() / 1000) + ";" + (keyDuration + currentTimeMillis);
        String hmacSha1 = DigestUtils.getHmacSha1(str3, secretKey);
        StringBuilder sb = new StringBuilder(str.trim().toLowerCase());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        if (!str2.startsWith("/")) {
            str2 = "/" + str2;
        }
        sb.append(str2);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        String[] sort = sort(map2);
        if (sort != null) {
            sb.append(sort[1]);
        }
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        String[] sort2 = sort(map);
        if (map != null) {
            sb.append(sort2[1]);
        }
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sha1");
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        String str4 = (System.currentTimeMillis() / 1000) + ";" + (j + currentTimeMillis2);
        sb2.append(str4);
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb2.append(DigestUtils.getSha1(sb.toString()));
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        return AuthConstants.Q_SIGN_ALGORITHM + ContainerUtils.KEY_VALUE_DELIMITER + AuthConstants.SHA1 + ContainerUtils.FIELD_DELIMITER + AuthConstants.Q_AK + ContainerUtils.KEY_VALUE_DELIMITER + secretId + ContainerUtils.FIELD_DELIMITER + AuthConstants.Q_SIGN_TIME + ContainerUtils.KEY_VALUE_DELIMITER + str4 + ContainerUtils.FIELD_DELIMITER + AuthConstants.Q_KEY_TIME + ContainerUtils.KEY_VALUE_DELIMITER + str3 + ContainerUtils.FIELD_DELIMITER + AuthConstants.Q_HEADER_LIST + ContainerUtils.KEY_VALUE_DELIMITER + ContainerUtils.FIELD_DELIMITER + AuthConstants.Q_URL_PARAM_LIST + ContainerUtils.KEY_VALUE_DELIMITER + ContainerUtils.FIELD_DELIMITER + AuthConstants.Q_SIGNATURE + ContainerUtils.KEY_VALUE_DELIMITER + DigestUtils.getHmacSha1(sb2.toString(), hmacSha1);
    }

    private static String[] sort(Map<String, String> map) throws CosXmlClientException {
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey().toLowerCase().trim(), URLEncodeUtils.cosPathEncode(entry.getValue().trim()));
        }
        ArrayList<Map.Entry> arrayList = new ArrayList(linkedHashMap.entrySet());
        Collections.sort(arrayList, new Comparator<Map.Entry<String, Object>>() { // from class: com.tencent.cos.xml.utils.GenerateGetObjectURLUtils.1
            public int compare(Map.Entry<String, Object> entry2, Map.Entry<String, Object> entry3) {
                return entry2.getKey().compareTo(entry3.getKey());
            }
        });
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry2 : arrayList) {
            sb.append((String) entry2.getKey());
            sb.append(";");
            sb2.append((String) entry2.getKey());
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb2.append(entry2.getValue());
            sb2.append(ContainerUtils.FIELD_DELIMITER);
        }
        sb.deleteCharAt(sb.length() - 1);
        sb2.deleteCharAt(sb2.length() - 1);
        return new String[]{sb.toString(), sb2.toString()};
    }
}
