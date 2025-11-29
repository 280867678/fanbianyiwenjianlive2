package com.gen.p060mh.webapps.utils;

import android.os.Build;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bumptech.glide.load.Key;
import com.gen.p060mh.webapps.listener.RequestResultListener;
import com.gen.p060mh.webapps.utils.Request;
import com.gen.p060mh.webapps.utils.ResourcesLoader;
import com.gen.p060mh.webapps.utils.Utils;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.slf4j.Marker;

/* renamed from: com.gen.mh.webapps.utils.InjectJsContextUtils */
public class InjectJsContextUtils {
    boolean aem = false;
    Map<String, String> cookieMap = new HashMap();
    String defaultPath;
    final ArrayList<File> jsFiles = new ArrayList<>();
    ResourcesLoader.ResourceType resourceType;
    WACrypto waCrypto;

    public void setAem(boolean z) {
        this.aem = z;
    }

    public InjectJsContextUtils(String str, ResourcesLoader.ResourceType resourceType2) {
        this.defaultPath = str;
        this.resourceType = resourceType2;
    }

    public WebResourceResponse loadingPage(WebView webView, String str) {
        return connectPage(str, webView, null);
    }

    public WebResourceResponse loadingPage(WebView webView, WebResourceRequest webResourceRequest) {
        if (Build.VERSION.SDK_INT >= 21) {
            return connectPage(webResourceRequest.getUrl().toString(), webView, webResourceRequest);
        }
        return null;
    }

    public WebResourceResponse connectPage(String str, WebView webView, WebResourceRequest webResourceRequest) {
        Map<String, String> map;
        String str2;
        WebResourceResponse webResourceResponse;
        try {
            String str3 = this.defaultPath;
            if (webResourceRequest == null || Build.VERSION.SDK_INT < 21) {
                map = new HashMap<>();
            } else {
                map = webResourceRequest.getRequestHeaders();
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            webView.post(new Runnable(map, webView, countDownLatch) {
                /* class com.gen.p060mh.webapps.utils.$$Lambda$InjectJsContextUtils$zpbkBq5im83F_nQfKU4QG47C1c */
                private final /* synthetic */ Map f$0;
                private final /* synthetic */ WebView f$1;
                private final /* synthetic */ CountDownLatch f$2;

                {
                    this.f$0 = r1;
                    this.f$1 = r2;
                    this.f$2 = r3;
                }

                public final void run() {
                    InjectJsContextUtils.lambda$connectPage$0(this.f$0, this.f$1, this.f$2);
                }
            });
            countDownLatch.await();
            Connection connect = Jsoup.connect(str);
            connect.followRedirects(false);
            connect.headers(map);
            connect.cookies(this.cookieMap);
            Connection.Response execute = connect.execute();
            if (execute.statusCode() == 200) {
                byte[] bodyAsBytes = execute.bodyAsBytes();
                if (execute.header("Content-Type").contains("text/html")) {
                    Document parse = execute.parse();
                    if (parse.head() != null) {
                        Element head = parse.head();
                        if (this.jsFiles.size() == 0) {
                            jsFilesInit();
                        }
                        ArrayList<String> arrayList = new ArrayList();
                        ArrayList<String> arrayList2 = new ArrayList();
                        for (Iterator<File> it = this.jsFiles.iterator(); it.hasNext(); it = it) {
                            File next = it.next();
                            String str4 = "<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + next.getAbsolutePath().replace(str3, "") + "\"></script>\n";
                            if (Utils.hasSuffix(next.getAbsolutePath(), ".pre.js")) {
                                arrayList.add(str4);
                            } else {
                                arrayList2.add(str4);
                            }
                        }
                        for (String str5 : arrayList) {
                            head.appendChild(new DataNode(str5));
                        }
                        for (String str6 : arrayList2) {
                            head.appendChild(new DataNode(str6));
                        }
                    }
                    str2 = parse.charset().toString();
                    bodyAsBytes = parse.toString().getBytes();
                } else {
                    str2 = Key.STRING_CHARSET_NAME;
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    webResourceResponse = new WebResourceResponse("text/html", str2, execute.statusCode(), execute.statusMessage(), execute.headers(), new ByteArrayInputStream(bodyAsBytes));
                } else {
                    webResourceResponse = new WebResourceResponse("text/html", str2, new ByteArrayInputStream(bodyAsBytes));
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
                    if (!responseHeaders.containsKey("Access-Control-Allow-Origin")) {
                        responseHeaders.put("Access-Control-Allow-Origin", Marker.ANY_MARKER);
                    }
                    if (!responseHeaders.containsKey("Access-Control-Allow-Credentials")) {
                        responseHeaders.put("Access-Control-Allow-Credentials", "true");
                    }
                    if (!responseHeaders.containsKey("Access-Control-Max-Age")) {
                        responseHeaders.put("Access-Control-Max-Age", "1800");
                    }
                    if (!responseHeaders.containsKey("Access-Control-Allow-Methods")) {
                        responseHeaders.put("Access-Control-Allow-Methods", "GET,HEAD,OPTIONS,POST,PUT");
                    }
                    if (!responseHeaders.containsKey("Access-Control-Allow-Headers")) {
                        responseHeaders.put("Access-Control-Allow-Headers", Marker.ANY_MARKER);
                    }
                    webResourceResponse.setResponseHeaders(responseHeaders);
                }
                return webResourceResponse;
            } else if (execute.statusCode() == 302 || execute.statusCode() == 301) {
                if (execute.cookies() != null) {
                    this.cookieMap = execute.cookies();
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    return new WebResourceResponse("text/html", EncryptUtil.CHARSET, 200, "OK", execute.headers(), null);
                }
                return new WebResourceResponse(execute.contentType(), execute.charset(), null);
            } else if (Build.VERSION.SDK_INT >= 21) {
                return new WebResourceResponse(execute.contentType(), execute.charset(), execute.statusCode(), execute.statusMessage(), execute.headers(), execute.bodyStream());
            } else {
                return new WebResourceResponse(execute.contentType(), execute.charset(), execute.bodyStream());
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new WebResourceResponse("text/html", EncryptUtil.CHARSET, null);
        }
    }

    static /* synthetic */ void lambda$connectPage$0(Map map, WebView webView, CountDownLatch countDownLatch) {
        try {
            map.put("User-agent", webView.getSettings().getUserAgentString());
            countDownLatch.countDown();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void putCooke(List<String> list) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); i++) {
            stringBuffer.append(list.get(i));
            stringBuffer.append(";");
        }
    }

    public Map<String, String> getCookie() {
        return this.cookieMap;
    }

    public void resetCookie() {
        this.cookieMap = new HashMap();
    }

    public WebResourceResponse doLoadPage(WebView webView, String str, String str2, Map<String, String> map) {
        final WebResourceResponse[] webResourceResponseArr = new WebResourceResponse[1];
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            URL url = new URL(str);
            Request request = new Request();
            request.setUrl(url);
            webView.post(new Runnable(new String[1], webView, request, countDownLatch2) {
                /* class com.gen.p060mh.webapps.utils.$$Lambda$InjectJsContextUtils$_qj909sT289PZ75kHWbhI9Q6RE */
                private final /* synthetic */ String[] f$0;
                private final /* synthetic */ WebView f$1;
                private final /* synthetic */ Request f$2;
                private final /* synthetic */ CountDownLatch f$3;

                {
                    this.f$0 = r1;
                    this.f$1 = r2;
                    this.f$2 = r3;
                    this.f$3 = r4;
                }

                public final void run() {
                    InjectJsContextUtils.lambda$doLoadPage$1(this.f$0, this.f$1, this.f$2, this.f$3);
                }
            });
            countDownLatch2.await();
            request.setRequestHeaders(map);
            request.setMethod(str2);
            request.setRequestListener(new RequestResultListener() {
                /* class com.gen.p060mh.webapps.utils.InjectJsContextUtils.C18451 */

                @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
                public void onFail(int i, String str) {
                    webResourceResponseArr[0] = null;
                    countDownLatch.countDown();
                }

                /* access modifiers changed from: protected */
                @Override // com.gen.p060mh.webapps.listener.RequestResultListener
                public void onComplete(Request.Response response, byte[] bArr) {
                    String str;
                    HashMap hashMap = new HashMap();
                    for (String str2 : response.headers.keySet()) {
                        hashMap.put(str2, response.headers.get(str2).get(0).toString());
                    }
                    String str3 = (String) hashMap.get("Content-Type");
                    ArrayList arrayList = new ArrayList();
                    if (str3.contains(";")) {
                        Logger.m1709e("mimeType,uncorrect:" + str3);
                        arrayList.addAll(Arrays.asList(str3.split(";")));
                    } else {
                        arrayList.add(str3);
                    }
                    Logger.m1710e("mimeType", arrayList);
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = str3;
                            break;
                        }
                        String str4 = (String) it.next();
                        if (MimeTypeMap.getSingleton().hasMimeType(str4)) {
                            Logger.m1709e("mimeType,correct:" + str4);
                            str = str4;
                            break;
                        }
                    }
                    if (str != null && "text/html".equalsIgnoreCase(str)) {
                        bArr = InjectJsContextUtils.this.html(bArr);
                    }
                    Logger.m1710e("mimeType", str);
                    if (Build.VERSION.SDK_INT >= 21) {
                        WebResourceResponse[] webResourceResponseArr = webResourceResponseArr;
                        int i = response.statusCode;
                        if (bArr == null) {
                            bArr = new byte[0];
                        }
                        webResourceResponseArr[0] = new WebResourceResponse(str, Key.STRING_CHARSET_NAME, i, "OK", hashMap, new ByteArrayInputStream(bArr));
                    } else {
                        WebResourceResponse[] webResourceResponseArr2 = webResourceResponseArr;
                        if (bArr == null) {
                            bArr = new byte[0];
                        }
                        webResourceResponseArr2[0] = new WebResourceResponse(str, null, new ByteArrayInputStream(bArr));
                    }
                    countDownLatch.countDown();
                }
            });
            request.start();
            countDownLatch.await();
            if (webResourceResponseArr[0] != null && Build.VERSION.SDK_INT >= 21) {
                Map<String, String> responseHeaders = webResourceResponseArr[0].getResponseHeaders();
                if (!responseHeaders.containsKey("Access-Control-Allow-Origin")) {
                    responseHeaders.put("Access-Control-Allow-Origin", "http://" + ResourcesLoader.WORK_HOST);
                }
                if (!responseHeaders.containsKey("Access-Control-Allow-Credentials")) {
                    responseHeaders.put("Access-Control-Allow-Credentials", "true");
                }
                if (!responseHeaders.containsKey("Access-Control-Max-Age")) {
                    responseHeaders.put("Access-Control-Max-Age", "1800");
                }
                if (!responseHeaders.containsKey("Access-Control-Allow-Methods")) {
                    responseHeaders.put("Access-Control-Allow-Methods", "GET,HEAD,OPTIONS,POST,PUT");
                }
                if (!responseHeaders.containsKey("Access-Control-Allow-Headers")) {
                    responseHeaders.put("Access-Control-Allow-Headers", Marker.ANY_MARKER);
                }
                webResourceResponseArr[0].setResponseHeaders(responseHeaders);
            }
            return webResourceResponseArr[0];
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    static /* synthetic */ void lambda$doLoadPage$1(String[] strArr, WebView webView, Request request, CountDownLatch countDownLatch) {
        try {
            strArr[0] = webView.getOriginalUrl();
            request.setRequestHeaders("User-agent", webView.getSettings().getUserAgentString());
            countDownLatch.countDown();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public byte[] html(byte[] bArr) {
        String str = this.defaultPath;
        Document parse = Jsoup.parse(new String(bArr), EncryptUtil.CHARSET);
        if (!(parse == null || parse.head() == null)) {
            Element head = parse.head();
            if (this.jsFiles.size() == 0) {
                jsFilesInit();
            }
            Iterator<File> it = this.jsFiles.iterator();
            while (it.hasNext()) {
                head.appendChild(new DataNode("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + it.next().getAbsolutePath().replace(str, "") + "\"></script>\n"));
            }
        }
        return parse != null ? parse.toString().getBytes() : new byte[0];
    }

    private void jsFilesInit() {
        String str = this.defaultPath;
        $$Lambda$InjectJsContextUtils$64kS9RAWRQs0POOKkKe61XRuKIs r1 = new ResourcesLoader.ListHandler() {
            /* class com.gen.p060mh.webapps.utils.$$Lambda$InjectJsContextUtils$64kS9RAWRQs0POOKkKe61XRuKIs */

            @Override // com.gen.p060mh.webapps.utils.ResourcesLoader.ListHandler
            public final void onList(File file, boolean z) {
                InjectJsContextUtils.this.lambda$jsFilesInit$2$InjectJsContextUtils(file, z);
            }
        };
        ResourcesLoader.listAllFile(new File(str + "/android"), r1);
        ResourcesLoader.listAllFile(new File(str + "/web"), r1);
        ResourcesLoader.listAllFile(new File(str), r1);
        if (!this.aem) {
            ResourcesLoader.listAllFile(new File(str + "/api"), r1);
        }
        ResourcesLoader.ResourceType resourceType2 = this.resourceType;
        if (resourceType2 != null) {
            int size = resourceType2.getDirs().size();
            for (int i = 0; i < size; i++) {
                ResourcesLoader.listAllFile(new File(str + "/" + this.resourceType.getDirs().get(i)), r1);
            }
        }
        Collections.sort(this.jsFiles, $$Lambda$InjectJsContextUtils$_9OXuFXEnUv3gOfkQa8W6ZYsSkk.INSTANCE);
    }

    public /* synthetic */ void lambda$jsFilesInit$2$InjectJsContextUtils(File file, boolean z) {
        if (z) {
            this.jsFiles.add(file);
        }
    }

    public String importResource(String str) {
        String str2 = this.defaultPath + str.replace("http://" + ResourcesLoader.DEFAULTS_HOST, "");
        Logger.m1710e("importResource", str2);
        return new String(Utils.loadData(str2, Utils.ENCODE_TYPE.DEFAULT, this.waCrypto));
    }

    public String inject(String str, String str2, String str3) {
        String str4;
        int indexOf = str.indexOf("<head>") + 6;
        if (indexOf > 0) {
            str4 = str.substring(0, indexOf) + str3 + str.substring(indexOf, str.length());
        } else {
            str4 = "<head>" + str3 + "</head>" + str;
        }
        int indexOf2 = str4.indexOf("<head>") + 6;
        if (indexOf2 <= 0) {
            return str4;
        }
        return str4.substring(0, indexOf2) + "\n" + str2 + str4.substring(indexOf2, str4.length());
    }
}
