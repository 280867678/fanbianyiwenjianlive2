package fi.iki.elonen;

import android.support.v4.media.session.PlaybackStateCompat;
import com.amazonaws.http.HttpHeader;
import com.amazonaws.services.s3.Headers;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.liulishuo.okdownload.core.Util;
import com.microsoft.appcenter.Constants;
import com.slzhibo.library.utils.ConstantUtils;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.util.ServerRunner;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.StringTokenizer;

public class SimpleWebServer extends NanoHTTPD {
    public static final String ACCESS_CONTROL_ALLOW_HEADER_PROPERTY_NAME = "AccessControlAllowHeader";
    private static final String ALLOWED_METHODS = "GET, POST, PUT, DELETE, OPTIONS, HEAD";
    static final String DEFAULT_ALLOWED_HEADERS = "origin,accept,content-type";
    public static final List<String> INDEX_FILE_NAMES = new ArrayList<String>() {
        /* class fi.iki.elonen.SimpleWebServer.AnonymousClass1 */

        {
            add("index.html");
            add("index.htm");
        }
    };
    private static final String LICENCE;
    private static final int MAX_AGE = 151200;
    private static Map<String, WebServerPlugin> mimeTypeHandlers = new HashMap();
    private final String cors;
    private final boolean quiet;
    protected List<File> rootDirs;

    public void init() {
    }

    static {
        String str;
        mimeTypes();
        try {
            InputStream resourceAsStream = SimpleWebServer.class.getResourceAsStream("/LICENSE.txt");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = resourceAsStream.read(bArr);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            str = byteArrayOutputStream.toString("UTF-8");
        } catch (Exception unused) {
            str = "unknown";
        }
        LICENCE = str;
    }

    public static void main(String[] strArr) {
        Iterator it2;
        int indexOf;
        ArrayList<File> arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        String str = null;
        String str2 = null;
        int i = 8080;
        boolean z = false;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if ("-h".equalsIgnoreCase(strArr[i2]) || "--host".equalsIgnoreCase(strArr[i2])) {
                str = strArr[i2 + 1];
            } else if ("-p".equalsIgnoreCase(strArr[i2]) || "--port".equalsIgnoreCase(strArr[i2])) {
                i = Integer.parseInt(strArr[i2 + 1]);
            } else if ("-q".equalsIgnoreCase(strArr[i2]) || "--quiet".equalsIgnoreCase(strArr[i2])) {
                z = true;
            } else if ("-d".equalsIgnoreCase(strArr[i2]) || "--dir".equalsIgnoreCase(strArr[i2])) {
                arrayList.add(new File(strArr[i2 + 1]).getAbsoluteFile());
            } else if (strArr[i2].startsWith("--cors")) {
                int indexOf2 = strArr[i2].indexOf(61);
                str2 = indexOf2 > 0 ? strArr[i2].substring(indexOf2 + 1) : "*";
            } else if ("--licence".equalsIgnoreCase(strArr[i2])) {
                System.out.println(LICENCE + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            } else if (strArr[i2].startsWith("-X:") && (indexOf = strArr[i2].indexOf(61)) > 0) {
                hashMap.put(strArr[i2].substring(0, indexOf), strArr[i2].substring(indexOf + 1, strArr[i2].length()));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new File(".").getAbsoluteFile());
        }
        hashMap.put("host", str);
        hashMap.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT, "" + i);
        hashMap.put("quiet", String.valueOf(z));
        StringBuilder sb = new StringBuilder();
        for (File file : arrayList) {
            if (sb.length() > 0) {
                sb.append(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR);
            }
            try {
                sb.append(file.getCanonicalPath());
            } catch (IOException unused) {
            }
        }
        hashMap.put("home", sb.toString());
        Iterator it3 = ServiceLoader.load(WebServerPluginInfo.class).iterator();
        while (it3.hasNext()) {
            WebServerPluginInfo webServerPluginInfo = (WebServerPluginInfo) it3.next();
            String[] mimeTypes = webServerPluginInfo.getMimeTypes();
            int length = mimeTypes.length;
            int i3 = 0;
            while (i3 < length) {
                String str3 = mimeTypes[i3];
                String[] indexFilesForMimeType = webServerPluginInfo.getIndexFilesForMimeType(str3);
                if (!z) {
                    System.out.print("# Found plugin for Mime type: \"" + str3 + "\"");
                    if (indexFilesForMimeType != null) {
                        System.out.print(" (serving index files: ");
                        int i4 = 0;
                        for (int length2 = indexFilesForMimeType.length; i4 < length2; length2 = length2) {
                            String str4 = indexFilesForMimeType[i4];
                            System.out.print(str4 + ConstantUtils.PLACEHOLDER_STR_ONE);
                            i4++;
                            it3 = it3;
                        }
                    }
                    it2 = it3;
                    System.out.println(").");
                } else {
                    it2 = it3;
                }
                registerPluginForMimeType(indexFilesForMimeType, str3, webServerPluginInfo.getWebServerPlugin(str3), hashMap);
                i3++;
                it3 = it2;
            }
        }
        ServerRunner.executeInstance(new SimpleWebServer(str, i, arrayList, z, str2));
    }

    protected static void registerPluginForMimeType(String[] strArr, String str, WebServerPlugin webServerPlugin, Map<String, String> map) {
        if (!(str == null || webServerPlugin == null)) {
            if (strArr != null) {
                for (String str2 : strArr) {
                    int lastIndexOf = str2.lastIndexOf(46);
                    if (lastIndexOf >= 0) {
                        mimeTypes().put(str2.substring(lastIndexOf + 1).toLowerCase(), str);
                    }
                }
                INDEX_FILE_NAMES.addAll(Arrays.asList(strArr));
            }
            mimeTypeHandlers.put(str, webServerPlugin);
            webServerPlugin.initialize(map);
        }
    }

    public SimpleWebServer(String str, int i, File file, boolean z, String str2) {
        this(str, i, Collections.singletonList(file), z, str2);
    }

    public SimpleWebServer(String str, int i, File file, boolean z) {
        this(str, i, Collections.singletonList(file), z, (String) null);
    }

    public SimpleWebServer(String str, int i, List<File> list, boolean z) {
        this(str, i, list, z, (String) null);
    }

    public SimpleWebServer(String str, int i, List<File> list, boolean z, String str2) {
        super(str, i);
        this.quiet = z;
        this.cors = str2;
        this.rootDirs = new ArrayList(list);
        init();
    }

    private boolean canServeUri(String str, File file) {
        WebServerPlugin webServerPlugin;
        boolean exists = new File(file, str).exists();
        return (exists || (webServerPlugin = mimeTypeHandlers.get(getMimeTypeForFile(str))) == null) ? exists : webServerPlugin.canServeUri(str, file);
    }

    private String encodeUri(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "/ ", true);
        String str2 = "";
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if ("/".equals(nextToken)) {
                str2 = str2 + "/";
            } else if (ConstantUtils.PLACEHOLDER_STR_ONE.equals(nextToken)) {
                str2 = str2 + "%20";
            } else {
                try {
                    str2 = str2 + URLEncoder.encode(nextToken, "UTF-8");
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
        return str2;
    }

    private String findIndexFileInDirectory(File file) {
        for (String str : INDEX_FILE_NAMES) {
            if (new File(file, str).isFile()) {
                return str;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public NanoHTTPD.Response getForbiddenResponse(String str) {
        NanoHTTPD.Response.Status status = NanoHTTPD.Response.Status.FORBIDDEN;
        return newFixedLengthResponse(status, "text/plain", "FORBIDDEN: " + str);
    }

    /* access modifiers changed from: protected */
    public NanoHTTPD.Response getInternalErrorResponse(String str) {
        NanoHTTPD.Response.Status status = NanoHTTPD.Response.Status.INTERNAL_ERROR;
        return newFixedLengthResponse(status, "text/plain", "INTERNAL ERROR: " + str);
    }

    /* access modifiers changed from: protected */
    public NanoHTTPD.Response getNotFoundResponse() {
        return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "text/plain", "Error 404, file not found.");
    }

    /* access modifiers changed from: protected */
    public String listDirectory(String str, File file) {
        String substring;
        int lastIndexOf;
        String str2 = "Directory " + str;
        StringBuilder sb = new StringBuilder("<html><head><title>" + str2 + "</title><style><!--\n" + "span.dirname { font-weight: bold; }\n" + "span.filesize { font-size: 75%; }\n" + "// -->\n" + "</style>" + "</head><body><h1>" + str2 + "</h1>");
        String substring2 = (str.length() <= 1 || (lastIndexOf = (substring = str.substring(0, str.length() - 1)).lastIndexOf(47)) < 0 || lastIndexOf >= substring.length()) ? null : str.substring(0, lastIndexOf + 1);
        List<String> asList = Arrays.asList(file.list(new FilenameFilter() {
            /* class fi.iki.elonen.SimpleWebServer.AnonymousClass2 */

            public boolean accept(File file, String str) {
                return new File(file, str).isFile();
            }
        }));
        Collections.sort(asList);
        List asList2 = Arrays.asList(file.list(new FilenameFilter() {
            /* class fi.iki.elonen.SimpleWebServer.AnonymousClass3 */

            public boolean accept(File file, String str) {
                return new File(file, str).isDirectory();
            }
        }));
        Collections.sort(asList2);
        if (substring2 != null || asList2.size() + asList.size() > 0) {
            sb.append("<ul>");
            if (substring2 != null || asList2.size() > 0) {
                sb.append("<section class=\"directories\">");
                if (substring2 != null) {
                    sb.append("<li><a rel=\"directory\" href=\"");
                    sb.append(substring2);
                    sb.append("\"><span class=\"dirname\">..</span></a></li>");
                }
                Iterator it2 = asList2.iterator();
                while (it2.hasNext()) {
                    String str3 = ((String) it2.next()) + "/";
                    sb.append("<li><a rel=\"directory\" href=\"");
                    sb.append(encodeUri(str + str3));
                    sb.append("\"><span class=\"dirname\">");
                    sb.append(str3);
                    sb.append("</span></a></li>");
                }
                sb.append("</section>");
            }
            if (asList.size() > 0) {
                sb.append("<section class=\"files\">");
                for (String str4 : asList) {
                    sb.append("<li><a href=\"");
                    sb.append(encodeUri(str + str4));
                    sb.append("\"><span class=\"filename\">");
                    sb.append(str4);
                    sb.append("</span></a>");
                    long length = new File(file, str4).length();
                    sb.append("&nbsp;<span class=\"filesize\">(");
                    if (length < 1024) {
                        sb.append(length);
                        sb.append(" bytes");
                    } else if (length < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                        sb.append(length / 1024);
                        sb.append(".");
                        sb.append(((length % 1024) / 10) % 100);
                        sb.append(" KB");
                    } else {
                        sb.append(length / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                        sb.append(".");
                        sb.append(((length % PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 10000) % 100);
                        sb.append(" MB");
                    }
                    sb.append(")</span></li>");
                }
                sb.append("</section>");
            }
            sb.append("</ul>");
        }
        sb.append("</body></html>");
        return sb.toString();
    }

    public static NanoHTTPD.Response newFixedLengthResponse(NanoHTTPD.Response.IStatus iStatus, String str, String str2) {
        NanoHTTPD.Response newFixedLengthResponse = NanoHTTPD.newFixedLengthResponse(iStatus, str, str2);
        newFixedLengthResponse.addHeader(Util.ACCEPT_RANGES, "bytes");
        return newFixedLengthResponse;
    }

    private NanoHTTPD.Response respond(Map<String, String> map, NanoHTTPD.IHTTPSession iHTTPSession, String str) {
        NanoHTTPD.Response response;
        if (this.cors == null || !NanoHTTPD.Method.OPTIONS.equals(iHTTPSession.getMethod())) {
            response = defaultRespond(map, iHTTPSession, str);
        } else {
            response = new NanoHTTPD.Response(NanoHTTPD.Response.Status.OK, "text/plain", null, 0);
        }
        String str2 = this.cors;
        return str2 != null ? addCORSHeaders(map, response, str2) : response;
    }

    private NanoHTTPD.Response defaultRespond(Map<String, String> map, NanoHTTPD.IHTTPSession iHTTPSession, String str) {
        NanoHTTPD.Response response;
        String replace = str.trim().replace(File.separatorChar, '/');
        boolean z = false;
        if (replace.indexOf(63) >= 0) {
            replace = replace.substring(0, replace.indexOf(63));
        }
        if (replace.contains("../")) {
            return getForbiddenResponse("Won't serve ../ for security reasons.");
        }
        File file = null;
        int i = 0;
        while (!z && i < this.rootDirs.size()) {
            file = this.rootDirs.get(i);
            z = canServeUri(replace, file);
            i++;
        }
        if (!z) {
            return getNotFoundResponse();
        }
        File file2 = new File(file, replace);
        if (file2.isDirectory() && !replace.endsWith("/")) {
            String str2 = replace + "/";
            NanoHTTPD.Response newFixedLengthResponse = newFixedLengthResponse(NanoHTTPD.Response.Status.REDIRECT, "text/html", "<html><body>Redirected: <a href=\"" + str2 + "\">" + str2 + "</a></body></html>");
            newFixedLengthResponse.addHeader(HttpHeader.LOCATION, str2);
            return newFixedLengthResponse;
        } else if (file2.isDirectory()) {
            String findIndexFileInDirectory = findIndexFileInDirectory(file2);
            if (findIndexFileInDirectory != null) {
                return respond(map, iHTTPSession, replace + findIndexFileInDirectory);
            } else if (file2.canRead()) {
                return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "text/html", listDirectory(replace, file2));
            } else {
                return getForbiddenResponse("No directory listing.");
            }
        } else {
            String mimeTypeForFile = getMimeTypeForFile(replace);
            WebServerPlugin webServerPlugin = mimeTypeHandlers.get(mimeTypeForFile);
            if (webServerPlugin == null || !webServerPlugin.canServeUri(replace, file)) {
                response = serveFile(replace, map, file2, mimeTypeForFile);
            } else {
                response = webServerPlugin.serveFile(replace, map, iHTTPSession, file2, mimeTypeForFile);
                if (response != null && (response instanceof InternalRewrite)) {
                    InternalRewrite internalRewrite = (InternalRewrite) response;
                    return respond(internalRewrite.getHeaders(), iHTTPSession, internalRewrite.getUri());
                }
            }
            return response != null ? response : getNotFoundResponse();
        }
    }

    @Override // fi.iki.elonen.NanoHTTPD
    public NanoHTTPD.Response serve(NanoHTTPD.IHTTPSession iHTTPSession) {
        Map<String, String> headers = iHTTPSession.getHeaders();
        Map<String, String> parms = iHTTPSession.getParms();
        String uri = iHTTPSession.getUri();
        if (!this.quiet) {
            PrintStream printStream = System.out;
            printStream.println(iHTTPSession.getMethod() + " '" + uri + "' ");
            for (String str : headers.keySet()) {
                PrintStream printStream2 = System.out;
                printStream2.println("  HDR: '" + str + "' = '" + headers.get(str) + "'");
            }
            for (String str2 : parms.keySet()) {
                PrintStream printStream3 = System.out;
                printStream3.println("  PRM: '" + str2 + "' = '" + parms.get(str2) + "'");
            }
        }
        for (File file : this.rootDirs) {
            if (!file.isDirectory()) {
                return getInternalErrorResponse("given path is not a directory (" + file + ").");
            }
        }
        return respond(Collections.unmodifiableMap(headers), iHTTPSession, uri);
    }

    /* access modifiers changed from: package-private */
    public NanoHTTPD.Response serveFile(String str, Map<String, String> map, File file, String str2) {
        long j;
        boolean z;
        long length;
        NanoHTTPD.Response response;
        NanoHTTPD.Response response2;
        String str3;
        String str4;
        long j2;
        int indexOf;
        SimpleWebServer simpleWebServer = this;
        try {
            String hexString = Integer.toHexString((file.getAbsolutePath() + file.lastModified() + "" + file.length()).hashCode());
            long j3 = -1;
            String str5 = map.get("range");
            boolean z2 = true;
            if (str5 != null && str5.startsWith("bytes=") && (indexOf = (str5 = str5.substring(6)).indexOf(45)) > 0) {
                try {
                    j = Long.parseLong(str5.substring(0, indexOf));
                    try {
                        j3 = Long.parseLong(str5.substring(indexOf + 1));
                    } catch (NumberFormatException unused) {
                    }
                } catch (NumberFormatException unused2) {
                }
                String str6 = map.get("if-range");
                z = str6 != null || hexString.equals(str6);
                String str7 = map.get("if-none-match");
                if (str7 == null || (!"*".equals(str7) && !str7.equals(hexString))) {
                    z2 = false;
                }
                length = file.length();
                if (z || str5 == null || j < 0 || j >= length) {
                    if (!z && str5 != null && j >= length) {
                        response = newFixedLengthResponse(NanoHTTPD.Response.Status.RANGE_NOT_SATISFIABLE, "text/plain", "");
                        response.addHeader("Content-Range", "bytes */" + length);
                        response.addHeader(Headers.ETAG, hexString);
                    } else if (str5 != null && z2) {
                        response2 = newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_MODIFIED, str2, "");
                        response2.addHeader(Headers.ETAG, hexString);
                        return response2;
                    } else if (!z || !z2) {
                        response = newFixedFileResponse(file, str2);
                        response.addHeader("Content-Length", "" + length);
                        response.addHeader(Headers.ETAG, hexString);
                        return response;
                    } else {
                        response2 = newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_MODIFIED, str2, "");
                        response2.addHeader(Headers.ETAG, hexString);
                        return response2;
                    }
                } else if (z2) {
                    try {
                        response2 = newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_MODIFIED, str2, "");
                        response2.addHeader(Headers.ETAG, hexString);
                        return response2;
                    } catch (IOException unused3) {
                        simpleWebServer = this;
                        return simpleWebServer.getForbiddenResponse("Reading file failed.");
                    }
                } else {
                    if (j3 < 0) {
                        j3 = length - 1;
                    }
                    long j4 = (j3 - j) + 1;
                    if (j4 < 0) {
                        str4 = Headers.ETAG;
                        str3 = "Content-Range";
                        j2 = 0;
                    } else {
                        str4 = Headers.ETAG;
                        str3 = "Content-Range";
                        j2 = j4;
                    }
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.skip(j);
                    response = newFixedLengthResponse(NanoHTTPD.Response.Status.PARTIAL_CONTENT, str2, fileInputStream, j2);
                    response.addHeader(Util.ACCEPT_RANGES, "bytes");
                    response.addHeader("Content-Length", "" + j2);
                    response.addHeader(str3, "bytes " + j + "-" + j3 + "/" + length);
                    response.addHeader(str4, hexString);
                }
                return response;
            }
            j = 0;
            String str62 = map.get("if-range");
            if (str62 != null) {
            }
            String str72 = map.get("if-none-match");
            z2 = false;
            length = file.length();
            if (z) {
            }
            if (!z) {
            }
            if (str5 != null) {
            }
            if (!z) {
            }
            response = newFixedFileResponse(file, str2);
            response.addHeader("Content-Length", "" + length);
            response.addHeader(Headers.ETAG, hexString);
            return response;
        } catch (IOException unused4) {
            return simpleWebServer.getForbiddenResponse("Reading file failed.");
        }
    }

    private NanoHTTPD.Response newFixedFileResponse(File file, String str) throws FileNotFoundException {
        NanoHTTPD.Response newFixedLengthResponse = newFixedLengthResponse(NanoHTTPD.Response.Status.OK, str, new FileInputStream(file), (long) ((int) file.length()));
        newFixedLengthResponse.addHeader(Util.ACCEPT_RANGES, "bytes");
        return newFixedLengthResponse;
    }

    /* access modifiers changed from: protected */
    public NanoHTTPD.Response addCORSHeaders(Map<String, String> map, NanoHTTPD.Response response, String str) {
        response.addHeader("Access-Control-Allow-Origin", str);
        response.addHeader("Access-Control-Allow-Headers", calculateAllowHeaders(map));
        response.addHeader("Access-Control-Allow-Credentials", "true");
        response.addHeader("Access-Control-Allow-Methods", ALLOWED_METHODS);
        response.addHeader("Access-Control-Max-Age", "151200");
        return response;
    }

    private String calculateAllowHeaders(Map<String, String> map) {
        return System.getProperty(ACCESS_CONTROL_ALLOW_HEADER_PROPERTY_NAME, DEFAULT_ALLOWED_HEADERS);
    }
}
