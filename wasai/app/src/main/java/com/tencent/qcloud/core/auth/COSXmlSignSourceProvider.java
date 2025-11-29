package com.tencent.qcloud.core.auth;

import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.http.HttpRequest;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.qcloud.core.util.QCloudHttpUtils;
import com.tencent.qcloud.core.util.QCloudStringUtils;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class COSXmlSignSourceProvider implements QCloudSignSourceProvider {
    private long beginTime;
    private long duration;
    private long expiredTime;
    private Set<String> headers = new HashSet();
    private Set<String> paras = new HashSet();
    private Set<String> realSignHeader = new HashSet();
    private Set<String> realSignParas = new HashSet();
    private String signTime;

    public COSXmlSignSourceProvider setSignBeginTime(long j) {
        this.beginTime = Utils.handleTimeAccuracy(j);
        return this;
    }

    public COSXmlSignSourceProvider setSignExpiredTime(long j) {
        this.expiredTime = Utils.handleTimeAccuracy(j);
        return this;
    }

    public COSXmlSignSourceProvider setDuration(long j) {
        this.duration = j;
        return this;
    }

    public void parameter(String str) {
        this.paras.add(str);
    }

    public void parameters(Set<String> set) {
        if (set != null) {
            this.paras.addAll(set);
        }
    }

    public void header(String str) {
        this.headers.add(str);
    }

    public void headers(Set<String> set) {
        if (set != null) {
            this.headers.addAll(set);
        }
    }

    @Override // com.tencent.qcloud.core.auth.QCloudSignSourceProvider
    public <T> String source(HttpRequest<T> httpRequest) throws QCloudClientException {
        String contentType;
        if (httpRequest == null) {
            return null;
        }
        if (this.headers.size() > 0) {
            Set<String> lowerCase = toLowerCase(this.headers);
            if (!(lowerCase == null || !lowerCase.contains(HttpConstants.Header.CONTENT_TYPE.toLowerCase()) || (contentType = httpRequest.contentType()) == null)) {
                httpRequest.addHeader(HttpConstants.Header.CONTENT_TYPE, contentType);
            }
            if (lowerCase != null && lowerCase.contains(HttpConstants.Header.CONTENT_LENGTH.toLowerCase())) {
                try {
                    long contentLength = httpRequest.contentLength();
                    if (contentLength != -1) {
                        httpRequest.addHeader(HttpConstants.Header.CONTENT_LENGTH, Long.toString(contentLength));
                        httpRequest.removeHeader(HttpConstants.Header.TRANSFER_ENCODING);
                    } else {
                        httpRequest.addHeader(HttpConstants.Header.TRANSFER_ENCODING, "chunked");
                        httpRequest.removeHeader(HttpConstants.Header.CONTENT_LENGTH);
                    }
                } catch (IOException e) {
                    throw new QCloudClientException("read content length fails", e);
                }
            }
            if (lowerCase != null && lowerCase.contains(HttpConstants.Header.DATE.toLowerCase())) {
                Date date = new Date();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                httpRequest.addHeader(HttpConstants.Header.DATE, simpleDateFormat.format(date));
            }
        }
        StringBuilder sb = new StringBuilder(httpRequest.method().toLowerCase());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(QCloudHttpUtils.urlDecodeString(httpRequest.url().getPath()));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        String queryStringForKeys = queryStringForKeys(httpRequest.url(), this.paras, this.realSignParas);
        if (queryStringForKeys == null) {
            queryStringForKeys = "";
        }
        sb.append(queryStringForKeys);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        String str = "";
        if (httpRequest.headers() != null) {
            str = headersStringForKeys(httpRequest.headers(), this.headers, this.realSignHeader);
        }
        sb.append(str);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AuthConstants.SHA1);
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        if (this.beginTime == 0) {
            this.beginTime = System.currentTimeMillis() / 1000;
        }
        if (this.expiredTime == 0) {
            this.expiredTime = this.beginTime + this.duration;
        }
        this.signTime = this.beginTime + ";" + this.expiredTime;
        sb2.append(this.signTime);
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb2.append(Utils.encodeHexString(Utils.sha1(sb.toString())));
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getRealHeaderList() {
        return sortAndJoinSemicolon(this.realSignHeader);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getRealParameterList() {
        return sortAndJoinSemicolon(this.realSignParas);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getSignTime() {
        return this.signTime;
    }

    private String sortAndJoinSemicolon(Set<String> set) {
        if (set == null) {
            return "";
        }
        TreeSet<String> treeSet = new TreeSet(set);
        StringBuilder sb = new StringBuilder();
        for (String str : treeSet) {
            if (!QCloudStringUtils.isEmpty(sb.toString())) {
                sb.append(";");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    private Set<String> toLowerCase(Set<String> set) {
        if (set == null || set.size() <= 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if (str != null) {
                hashSet.add(str.toLowerCase());
            }
        }
        return hashSet;
    }

    private String queryStringForKeys(URL url, Set<String> set, Set<String> set2) {
        StringBuilder sb = new StringBuilder();
        LinkedList<String> linkedList = new LinkedList();
        for (String str : set) {
            linkedList.add(str.toLowerCase());
        }
        Collections.sort(linkedList, new Comparator<String>() { // from class: com.tencent.qcloud.core.auth.COSXmlSignSourceProvider.1
            public int compare(String str2, String str3) {
                return str2.compareTo(str3);
            }
        });
        Map<String, List<String>> decodedQueryPair = QCloudHttpUtils.getDecodedQueryPair(url);
        Set<String> keySet = decodedQueryPair.keySet();
        if (keySet == null) {
            return "";
        }
        HashMap hashMap = new HashMap();
        for (String str2 : keySet) {
            hashMap.put(str2.toLowerCase(), str2);
        }
        boolean z = true;
        for (String str3 : linkedList) {
            List<String> list = decodedQueryPair.get(hashMap.get(str3));
            if (list != null) {
                for (String str4 : list) {
                    if (!z) {
                        sb.append('&');
                    }
                    z = false;
                    set2.add(str3.toLowerCase());
                    sb.append(str3.toLowerCase());
                    if (str4 != null) {
                        sb.append('=');
                        sb.append(str4.toLowerCase());
                    }
                }
            }
        }
        return sb.toString();
    }

    private String headersStringForKeys(Map<String, List<String>> map, Set<String> set, Set<String> set2) {
        StringBuilder sb = new StringBuilder();
        LinkedList<String> linkedList = new LinkedList();
        for (String str : set) {
            linkedList.add(str.toLowerCase());
        }
        Collections.sort(linkedList, new Comparator<String>() { // from class: com.tencent.qcloud.core.auth.COSXmlSignSourceProvider.2
            public int compare(String str2, String str3) {
                return str2.compareTo(str3);
            }
        });
        Set<String> keySet = map.keySet();
        if (keySet == null) {
            return "";
        }
        HashMap hashMap = new HashMap();
        for (String str2 : keySet) {
            hashMap.put(str2.toLowerCase(), str2);
        }
        boolean z = true;
        for (String str3 : linkedList) {
            List<String> list = map.get(str3);
            if (list != null) {
                for (String str4 : list) {
                    if (!z) {
                        sb.append('&');
                    }
                    z = false;
                    sb.append(str3.toLowerCase());
                    set2.add(str3);
                    if (str4 != null) {
                        sb.append('=');
                        sb.append(QCloudHttpUtils.urlEncodeString(str4));
                    }
                }
            }
        }
        return sb.toString();
    }
}
