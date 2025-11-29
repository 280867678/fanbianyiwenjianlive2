package com.gen.mh.webapps.utils;

import android.os.Build;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.gen.mh.webapps.listener.RequestResultListener;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.Utils;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

public class InjectJsContextUtils {
    String defaultPath;
    final ArrayList<File> jsFiles = new ArrayList<>();
    ResourcesLoader.ResourceType resourceType;
    final StringBuilder sbBody = new StringBuilder();
    final StringBuilder sbHeader = new StringBuilder();
    WACrypto waCrypto;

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
                /* class com.gen.mh.webapps.utils.$$Lambda$InjectJsContextUtils$zpbkBq5im83F_nQfKU4QG47C1c */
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
            Connection.Response execute = Jsoup.connect(str).headers(map).execute();
            byte[] bodyAsBytes = execute.bodyAsBytes();
            if (execute.header("Content-Type").contains("text/html")) {
                Document parse = execute.parse();
                if (parse.head() != null) {
                    Element head = parse.head();
                    if (this.jsFiles.size() == 0) {
                        jsFilesInit();
                    }
                    Iterator<File> it2 = this.jsFiles.iterator();
                    while (it2.hasNext()) {
                        head.appendChild(new DataNode("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + it2.next().getAbsolutePath().replace(str3, "") + "\"></script>\n"));
                    }
                }
                str2 = parse.charset().toString();
                bodyAsBytes = parse.toString().getBytes();
            } else {
                str2 = "UTF-8";
            }
            if (Build.VERSION.SDK_INT >= 21) {
                webResourceResponse = new WebResourceResponse("text/html", str2, execute.statusCode(), execute.statusMessage(), execute.headers(), new ByteArrayInputStream(bodyAsBytes));
            } else {
                webResourceResponse = new WebResourceResponse("text/html", str2, new ByteArrayInputStream(bodyAsBytes));
            }
            if (Build.VERSION.SDK_INT >= 21) {
                Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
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
                    responseHeaders.put("Access-Control-Allow-Headers", "*");
                }
                webResourceResponse.setResponseHeaders(map);
            }
            return webResourceResponse;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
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

    public WebResourceResponse doLoadPage(WebView webView, String str, String str2, Map<String, String> map) {
        final WebResourceResponse[] webResourceResponseArr = new WebResourceResponse[1];
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            URL url = new URL(str);
            Request request = new Request();
            request.setUrl(url);
            webView.post(new Runnable(new String[1], webView, request, countDownLatch2) {
                /* class com.gen.mh.webapps.utils.$$Lambda$InjectJsContextUtils$_qj909sT289PZ75kHWbhI9Q6RE */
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
                /* class com.gen.mh.webapps.utils.InjectJsContextUtils.AnonymousClass1 */

                @Override // com.gen.mh.webapps.utils.Request.RequestListener
                public void onFail(int i, String str) {
                    webResourceResponseArr[0] = null;
                    countDownLatch.countDown();
                }

                /* access modifiers changed from: protected */
                @Override // com.gen.mh.webapps.listener.RequestResultListener
                public void onComplete(Request.Response response, byte[] bArr) {
                    String str;
                    HashMap hashMap = new HashMap();
                    for (String str2 : response.headers.keySet()) {
                        hashMap.put(str2, response.headers.get(str2).get(0).toString());
                    }
                    String str3 = (String) hashMap.get("Content-Type");
                    ArrayList arrayList = new ArrayList();
                    if (str3.contains(";")) {
                        Logger.e("mimeType,uncorrect:" + str3);
                        arrayList.addAll(Arrays.asList(str3.split(";")));
                    } else {
                        arrayList.add(str3);
                    }
                    Logger.e("mimeType", arrayList);
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            str = str3;
                            break;
                        }
                        String str4 = (String) it2.next();
                        if (MimeTypeMap.getSingleton().hasMimeType(str4)) {
                            Logger.e("mimeType,correct:" + str4);
                            str = str4;
                            break;
                        }
                    }
                    if (str != null && "text/html".equalsIgnoreCase(str)) {
                        bArr = InjectJsContextUtils.this.html(bArr);
                    }
                    Logger.e("mimeType", str);
                    if (Build.VERSION.SDK_INT >= 21) {
                        WebResourceResponse[] webResourceResponseArr = webResourceResponseArr;
                        int i = response.statusCode;
                        if (bArr == null) {
                            bArr = new byte[0];
                        }
                        webResourceResponseArr[0] = new WebResourceResponse(str, "UTF-8", i, "OK", hashMap, new ByteArrayInputStream(bArr));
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
                    responseHeaders.put("Access-Control-Allow-Headers", "*");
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
            Iterator<File> it2 = this.jsFiles.iterator();
            while (it2.hasNext()) {
                head.appendChild(new DataNode("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + it2.next().getAbsolutePath().replace(str, "") + "\"></script>\n"));
            }
        }
        return parse != null ? parse.toString().getBytes() : new byte[0];
    }

    public byte[] html1(byte[] bArr) {
        if (this.jsFiles.size() == 0) {
            jsFilesInit();
        }
        return inject1(new String(bArr), this.sbHeader.toString(), this.sbBody.toString()).getBytes();
    }

    private void jsFilesInit() {
        String str = this.defaultPath;
        AnonymousClass2 r1 = new ResourcesLoader.ListHandler() {
            /* class com.gen.mh.webapps.utils.InjectJsContextUtils.AnonymousClass2 */

            @Override // com.gen.mh.webapps.utils.ResourcesLoader.ListHandler
            public void onList(File file, boolean z) {
                if (z) {
                    InjectJsContextUtils.this.jsFiles.add(file);
                }
            }
        };
        ResourcesLoader.listAllFile(new File(str + "/android"), r1);
        ResourcesLoader.listAllFile(new File(str), r1);
        ResourcesLoader.listAllFile(new File(str + "/api"), r1);
        ResourcesLoader.ResourceType resourceType2 = this.resourceType;
        if (resourceType2 != null) {
            int size = resourceType2.getDirs().size();
            for (int i = 0; i < size; i++) {
                ResourcesLoader.listAllFile(new File(str + "/" + this.resourceType.getDirs().get(i)), r1);
            }
        }
        Collections.sort(this.jsFiles, new Comparator<File>() {
            /* class com.gen.mh.webapps.utils.InjectJsContextUtils.AnonymousClass3 */

            public int compare(File file, File file2) {
                return file.getName().compareTo(file2.getName());
            }
        });
        Iterator<File> it2 = this.jsFiles.iterator();
        while (it2.hasNext()) {
            File next = it2.next();
            if (Utils.hasSuffix(next.getAbsolutePath(), ".pre.js")) {
                StringBuilder sb = this.sbHeader;
                sb.append("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + next.getAbsolutePath().replace(str, "") + "\"></script>\n");
            } else {
                StringBuilder sb2 = this.sbBody;
                sb2.append("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + next.getAbsolutePath().replace(str, "") + "\"></script>\n");
            }
        }
    }

    public String importResource(String str) {
        String str2 = this.defaultPath + str.replace("http://" + ResourcesLoader.DEFAULTS_HOST, "");
        Logger.e("importResource", str2);
        return new String(Utils.loadData(str2, Utils.ENCODE_TYPE.DEFAULT, this.waCrypto));
    }

    public String inject1(String str, String str2, String str3) {
        String str4;
        int indexOf = str.indexOf("</head>");
        if (indexOf > 0) {
            str4 = str.substring(0, indexOf) + str3 + str.substring(indexOf, str.length());
        } else {
            str4 = "<head>" + str3 + "</head>" + str;
        }
        int indexOf2 = str4.indexOf("</head>");
        if (indexOf2 <= 0) {
            return str4;
        }
        return str4.substring(0, indexOf2) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str2 + str4.substring(indexOf2, str4.length());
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
        return str4.substring(0, indexOf2) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str2 + str4.substring(indexOf2, str4.length());
    }
}
