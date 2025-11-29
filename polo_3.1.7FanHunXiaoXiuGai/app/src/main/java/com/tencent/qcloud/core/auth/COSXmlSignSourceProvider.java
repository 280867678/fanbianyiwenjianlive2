package com.tencent.qcloud.core.auth;

import android.text.TextUtils;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.http.HttpConfiguration;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.http.HttpRequest;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.qcloud.core.util.QCloudHttpUtils;
import com.tencent.qcloud.core.util.QCloudStringUtils;
import java.io.IOException;
import java.net.URL;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes2.dex */
public class COSXmlSignSourceProvider implements QCloudSignSourceProvider {
    public Map<String, List<String>> headerPairs;
    public String signTime;
    public Set<String> headerKeysRequiredToSign = new HashSet();
    public Set<String> parametersRequiredToSign = new HashSet();
    public Set<String> headerKeysSigned = new HashSet();
    public Set<String> parametersSigned = new HashSet();

    /* renamed from: com.tencent.qcloud.core.auth.COSXmlSignSourceProvider$a */
    /* loaded from: classes2.dex */
    public class C3428a implements Comparator<String> {
        public C3428a(COSXmlSignSourceProvider cOSXmlSignSourceProvider) {
        }

        /* renamed from: a */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    }

    /* renamed from: com.tencent.qcloud.core.auth.COSXmlSignSourceProvider$b */
    /* loaded from: classes2.dex */
    public class C3429b implements Comparator<String> {
        public C3429b(COSXmlSignSourceProvider cOSXmlSignSourceProvider) {
        }

        /* renamed from: a */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    }

    private String headersStringForKeys(Map<String, List<String>> map, Set<String> set, Set<String> set2) {
        StringBuilder sb = new StringBuilder();
        LinkedList<String> linkedList = new LinkedList();
        for (String str : set) {
            linkedList.add(QCloudHttpUtils.urlEncodeString(str).toLowerCase());
        }
        Collections.sort(linkedList, new C3429b(this));
        Set<String> keySet = map.keySet();
        HashMap hashMap = new HashMap();
        for (String str2 : keySet) {
            hashMap.put(str2.toLowerCase(), str2);
        }
        boolean z = true;
        for (String str3 : linkedList) {
            List<String> list = map.get(hashMap.get(str3));
            if (list != null) {
                for (String str4 : list) {
                    if (!z) {
                        sb.append('&');
                    }
                    z = false;
                    set2.add(str3.toLowerCase());
                    sb.append(str3.toLowerCase());
                    sb.append('=');
                    if (!TextUtils.isEmpty(str4)) {
                        sb.append(QCloudHttpUtils.urlEncodeString(str4));
                    }
                }
            }
        }
        return sb.toString();
    }

    private String queryStringForKeys(URL url, Set<String> set, Set<String> set2) {
        StringBuilder sb = new StringBuilder();
        LinkedList<String> linkedList = new LinkedList();
        for (String str : set) {
            linkedList.add(QCloudHttpUtils.urlEncodeString(str).toLowerCase());
        }
        Collections.sort(linkedList, new C3428a(this));
        Map<String, List<String>> decodedQueryPair = QCloudHttpUtils.getDecodedQueryPair(url);
        Set<String> keySet = decodedQueryPair.keySet();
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
                    sb.append('=');
                    if (!TextUtils.isEmpty(str4)) {
                        sb.append(QCloudHttpUtils.urlEncodeString(str4));
                    }
                }
            }
        }
        return sb.toString();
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

    public String getRealHeaderList() {
        return sortAndJoinSemicolon(this.headerKeysSigned);
    }

    public String getRealParameterList() {
        return sortAndJoinSemicolon(this.parametersSigned);
    }

    public void header(String str) {
        this.headerKeysRequiredToSign.add(str);
    }

    public void headers(Set<String> set) {
        if (set != null) {
            this.headerKeysRequiredToSign.addAll(set);
        }
    }

    @Override // com.tencent.qcloud.core.auth.QCloudSignSourceProvider
    public <T> void onSignRequestSuccess(HttpRequest<T> httpRequest, QCloudCredentials qCloudCredentials, String str) {
    }

    public void parameter(String str) {
        this.parametersRequiredToSign.add(str);
    }

    public void parameters(Set<String> set) {
        if (set != null) {
            this.parametersRequiredToSign.addAll(set);
        }
    }

    public void setHeaderPairsForSign(Map<String, List<String>> map) {
        this.headerPairs = map;
    }

    public void setSignTime(String str) {
        this.signTime = str;
    }

    @Override // com.tencent.qcloud.core.auth.QCloudSignSourceProvider
    public <T> String source(HttpRequest<T> httpRequest) throws QCloudClientException {
        String contentType;
        if (httpRequest == null) {
            return null;
        }
        LinkedList<String> linkedList = new LinkedList(httpRequest.headers().keySet());
        linkedList.remove("User-Agent");
        linkedList.add("Content-Type");
        linkedList.add("Content-Length");
        if (this.headerKeysRequiredToSign.size() < 1) {
            for (String str : linkedList) {
                if (!httpRequest.getNoSignHeaders().contains(str)) {
                    this.headerKeysRequiredToSign.add(str);
                }
            }
        }
        if (this.parametersRequiredToSign.size() < 1) {
            this.parametersRequiredToSign.addAll(QCloudHttpUtils.getQueryPair(httpRequest.url()).keySet());
        }
        if (this.headerKeysRequiredToSign.size() > 0) {
            Set<String> lowerCase = toLowerCase(this.headerKeysRequiredToSign);
            if (!(lowerCase == null || !lowerCase.contains("Content-Type".toLowerCase()) || httpRequest.getRequestBody() == null || (contentType = httpRequest.contentType()) == null)) {
                httpRequest.addHeader("Content-Type", contentType);
            }
            if (!(lowerCase == null || !lowerCase.contains("Content-Length".toLowerCase()) || httpRequest.getRequestBody() == null)) {
                try {
                    long contentLength = httpRequest.contentLength();
                    if (contentLength != -1) {
                        httpRequest.addHeader("Content-Length", Long.toString(contentLength));
                        httpRequest.removeHeader(HttpConstants.Header.TRANSFER_ENCODING);
                    } else {
                        httpRequest.addHeader(HttpConstants.Header.TRANSFER_ENCODING, "chunked");
                        httpRequest.removeHeader("Content-Length");
                    }
                } catch (IOException e) {
                    throw new QCloudClientException("read content length fails", e);
                }
            }
            if (lowerCase != null && lowerCase.contains("Date".toLowerCase())) {
                httpRequest.addHeader("Date", HttpConfiguration.getGMTDate(new Date()));
            }
        }
        StringBuilder sb = new StringBuilder(httpRequest.method().toLowerCase());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(QCloudHttpUtils.urlDecodeString(httpRequest.url().getPath()));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(queryStringForKeys(httpRequest.url(), this.parametersRequiredToSign, this.parametersSigned));
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        Map<String, List<String>> map = this.headerPairs;
        if (map == null) {
            map = httpRequest.headers();
        }
        this.headerPairs = map;
        Map<String, List<String>> map2 = this.headerPairs;
        sb.append(map2 != null ? headersStringForKeys(map2, this.headerKeysRequiredToSign, this.headerKeysSigned) : "");
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        return AuthConstants.SHA1 + IOUtils.LINE_SEPARATOR_UNIX + this.signTime + IOUtils.LINE_SEPARATOR_UNIX + Utils.encodeHexString(Utils.sha1(sb.toString())) + IOUtils.LINE_SEPARATOR_UNIX;
    }
}
