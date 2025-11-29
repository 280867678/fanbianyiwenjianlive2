package d.e.b.j.f;

import android.os.StatFs;
import com.ali.auth.third.login.LoginConstants;
import com.github.mjdev.libaums.e.e;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.RedirectHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.protocol.HttpContext;

/* compiled from: Utils.java */
/* loaded from: classes.dex */
public class f {

    /* compiled from: Utils.java */
    /* loaded from: classes.dex */
    static class a implements RedirectHandler {
        a() {
        }

        public URI getLocationURI(HttpResponse httpResponse, HttpContext httpContext) throws ProtocolException {
            int statusCode = httpResponse.getStatusLine().getStatusCode();
            if (statusCode == 301 || statusCode == 302 || statusCode == 303 || statusCode == 307) {
            }
            return null;
        }

        public boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Utils.java */
    /* loaded from: classes.dex */
    public static class b implements Comparator<File> {
        b() {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return Long.valueOf(file.lastModified()).compareTo(Long.valueOf(file2.lastModified()));
        }
    }

    /* compiled from: Utils.java */
    /* loaded from: classes.dex */
    static class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8192a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8193b;

        c(String str, int i2) {
            this.f8192a = str;
            this.f8193b = i2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            List c2 = f.c(this.f8192a);
            while (c2.size() > this.f8193b) {
                ((File) c2.get(0)).delete();
                c2.remove(0);
            }
        }
    }

    protected static long b(String str) {
        StatFs statFs = new StatFs(str);
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<File> c(String str) {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = new File(str).listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            Arrays.sort(listFiles, new b());
            for (File file : listFiles) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    protected static String d(String str) {
        Header firstHeader;
        DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
        HttpGet httpGet = new HttpGet(str);
        try {
            defaultHttpClient.setRedirectHandler(new a());
            HttpResponse execute = defaultHttpClient.execute(httpGet);
            int statusCode = execute.getStatusLine().getStatusCode();
            if ((statusCode == 301 || statusCode == 302 || statusCode == 303 || statusCode == 307) && (firstHeader = execute.getFirstHeader("Location")) != null) {
                String value = firstHeader.getValue();
                defaultHttpClient.getConnectionManager().shutdown();
                return d(value);
            }
        } catch (ClientProtocolException | IOException unused) {
        }
        defaultHttpClient.getConnectionManager().shutdown();
        return str;
    }

    protected static String e(String str) {
        return str.replace("\\", "").replace(e.separator, "").replace(":", "").replace(i.c.f.ANY_MARKER, "").replace("?", "").replace("\"", "").replace("<", "").replace(">", "").replace("|", "").replace(" ", LoginConstants.UNDER_LINE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String a(String str, String str2, String str3) {
        int indexOf = str.indexOf(str2) + str2.length();
        return str.substring(indexOf, str.indexOf(str3, indexOf));
    }

    protected static void a(String str, int i2) {
        new c(str, i2).start();
    }

    public static String a(Exception exc) {
        StackTraceElement[] stackTrace;
        String str = "";
        for (int i2 = 0; i2 < exc.getStackTrace().length; i2++) {
            str = str + stackTrace[i2].getClassName() + "." + stackTrace[i2].getMethodName() + "  " + stackTrace[i2].getLineNumber() + "line\r\n";
        }
        return str;
    }
}
