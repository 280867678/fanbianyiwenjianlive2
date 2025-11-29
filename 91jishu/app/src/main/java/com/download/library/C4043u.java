package com.download.library;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.download.library.AbstractC4039r;
import com.download.library.AbstractC4046w;
import com.download.library.C4002b;
import com.download.library.C4004c;
import java.io.File;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.download.library.u */
/* loaded from: classes.dex */
public final class C4043u {

    /* renamed from: a */
    private static final C4043u f15127a = new C4043u();

    /* renamed from: b */
    private static Pattern f15128b = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");

    /* renamed from: c */
    private static final Pattern f15129c = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");

    /* renamed from: d */
    private C4023k f15130d;

    /* renamed from: i */
    private String f15135i;

    /* renamed from: j */
    private AbstractC4046w f15136j;

    /* renamed from: k */
    private AbstractC4046w.AbstractC4047a f15137k;

    /* renamed from: l */
    private AbstractC4039r.AbstractC4040a f15138l;

    /* renamed from: m */
    private AbstractC4039r f15139m;

    /* renamed from: g */
    private File f15133g = null;

    /* renamed from: h */
    boolean f15134h = false;

    /* renamed from: e */
    private AtomicInteger f15131e = new AtomicInteger(1);

    /* renamed from: f */
    private AtomicInteger f15132f = new AtomicInteger(1);

    private C4043u() {
    }

    /* renamed from: c */
    private synchronized void m12722c() {
        C4023k c4023k = new C4023k();
        this.f15130d = c4023k;
        c4023k.m12830b0(true).m12816p0(17301633).m12829c0(6000L).m12831a0(600000L).m12822j0(Long.MAX_VALUE).m12813s0(true).m12820l0(false).m12805x().m12817o0(true);
    }

    /* renamed from: j */
    private String m12715j(Context context) {
        if (TextUtils.isEmpty(this.f15135i)) {
            String str = context.getPackageName() + ".DownloadFileProvider";
            this.f15135i = str;
            return str;
        }
        return this.f15135i;
    }

    /* renamed from: r */
    public static C4043u m12707r() {
        return f15127a;
    }

    /* renamed from: A */
    public String m12728A(File file) {
        byte[] bArr = new byte[1024];
        try {
            if (!file.isFile()) {
                return "";
            }
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int read = fileInputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    fileInputStream.close();
                    return String.format("%1$032x", new BigInteger(1, messageDigest.digest()));
                }
                messageDigest.update(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: B */
    public String m12727B(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception e) {
            if (!m12701x()) {
                return "";
            }
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: C */
    public void m12726C(Context context, Intent intent, String str, File file, boolean z, String str2) {
        if (Build.VERSION.SDK_INT < 24) {
            intent.setDataAndType(Uri.fromFile(file), str);
            return;
        }
        intent.setDataAndType(m12703v(context, file, str2), str);
        intent.addFlags(1);
        if (!z) {
            return;
        }
        intent.addFlags(2);
    }

    /* renamed from: D */
    public File m12725D(C4023k c4023k, File file) {
        String m12727B = m12707r().m12727B(c4023k.m12750m());
        if (file == null || !file.isDirectory()) {
            file = m12707r().m12712m(c4023k.m12850D(), c4023k.m12746q());
        }
        File file2 = new File(file, m12727B);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (!file2.isDirectory()) {
            file2.delete();
            file2.mkdirs();
        }
        return m12720e(c4023k.m12850D(), c4023k, file2);
    }

    /* renamed from: a */
    public boolean m12724a(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    /* renamed from: b */
    public boolean m12723b(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1;
    }

    /* renamed from: d */
    public File m12721d(Context context, AbstractC4038q abstractC4038q) {
        return m12720e(context, abstractC4038q, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0002, B:5:0x0011, B:7:0x001b, B:8:0x0036, B:10:0x003c, B:12:0x0044, B:13:0x0051, B:15:0x0057, B:16:0x005f, B:18:0x0065, B:20:0x006d, B:23:0x0074, B:24:0x0085, B:26:0x0090, B:27:0x0093, B:30:0x009b, B:35:0x0079), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File m12720e(Context context, AbstractC4038q abstractC4038q, File file) {
        String path;
        File file2;
        try {
            String m12709p = m12709p(abstractC4038q.m12758d());
            boolean z = true;
            if (TextUtils.isEmpty(m12709p) && !TextUtils.isEmpty(abstractC4038q.m12750m())) {
                Uri parse = Uri.parse(abstractC4038q.m12750m());
                m12709p = parse.getPath().substring(parse.getPath().lastIndexOf(47) + 1);
            }
            if (!TextUtils.isEmpty(m12709p) && m12709p.length() > 64) {
                m12709p = m12709p.substring(m12709p.length() - 64, m12709p.length());
            }
            if (TextUtils.isEmpty(m12709p)) {
                m12709p = m12727B(abstractC4038q.m12750m());
            }
            if (m12709p.contains("\"")) {
                m12709p = m12709p.replace("\"", "");
            }
            if (file != null && file.isDirectory()) {
                path = file.getAbsolutePath();
                file2 = new File(path);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!abstractC4038q.m12747p()) {
                    z = false;
                }
                return m12719f(file2, context, m12709p, z);
            }
            path = m12712m(context, abstractC4038q.m12746q()).getPath();
            file2 = new File(path);
            if (!file2.exists()) {
            }
            if (!abstractC4038q.m12747p()) {
            }
            return m12719f(file2, context, m12709p, z);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    File m12719f(File file, Context context, String str, boolean z) {
        if (!file.isDirectory()) {
            return null;
        }
        File file2 = new File(file, str);
        if (file2.exists()) {
            if (z) {
                file2.delete();
            }
            return file2;
        }
        file2.createNewFile();
        return file2;
    }

    /* renamed from: g */
    public int m12718g() {
        return this.f15131e.getAndIncrement();
    }

    /* renamed from: h */
    public int m12717h() {
        return this.f15132f.getAndIncrement();
    }

    /* renamed from: i */
    public String m12716i(Context context) {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = context.getApplicationContext().getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return (String) packageManager.getApplicationLabel(applicationInfo);
    }

    /* renamed from: k */
    public Intent m12714k(Context context, C4023k c4023k) {
        Intent action = new Intent().setAction("android.intent.action.VIEW");
        m12726C(context, action, m12706s(c4023k.m12847G()), c4023k.m12847G(), false, c4023k.m12840N() ? c4023k.m12852C() : m12715j(c4023k.m12850D()));
        return action;
    }

    /* renamed from: l */
    public synchronized C4023k m12713l() {
        if (this.f15130d == null) {
            m12722c();
        }
        return this.f15130d.clone();
    }

    /* renamed from: m */
    File m12712m(Context context, boolean z) {
        File file = this.f15133g;
        File cacheDir = (file == null || !file.isDirectory()) ? context.getCacheDir() : this.f15133g;
        StringBuilder sb = new StringBuilder();
        sb.append("download");
        sb.append(File.separator);
        sb.append(z ? "public" : "private");
        File file2 = new File(cacheDir, sb.toString());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    /* renamed from: n */
    public AbstractC4039r m12711n() {
        AbstractC4039r abstractC4039r = this.f15139m;
        if (abstractC4039r == null) {
            AbstractC4039r mo12741a = m12710o().mo12741a();
            this.f15139m = mo12741a;
            return mo12741a;
        }
        return abstractC4039r;
    }

    /* renamed from: o */
    AbstractC4039r.AbstractC4040a m12710o() {
        AbstractC4039r.AbstractC4040a abstractC4040a = this.f15138l;
        return abstractC4040a == null ? new C4002b.C4003a() : abstractC4040a;
    }

    /* renamed from: p */
    public String m12709p(String str) {
        Matcher matcher;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            matcher = f15128b.matcher(str);
        } catch (UnsupportedEncodingException | IllegalStateException unused) {
        }
        if (matcher.find()) {
            return URLDecoder.decode(matcher.group(2), matcher.group(1));
        }
        Matcher matcher2 = f15129c.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return "";
    }

    /* renamed from: q */
    public String m12708q() {
        return "Downloader";
    }

    /* renamed from: s */
    public String m12706s(File file) {
        String name = file.getName();
        String lowerCase = name.substring(name.lastIndexOf(".") + 1, name.length()).toLowerCase();
        return lowerCase.equals("pdf") ? "application/pdf" : (lowerCase.equals("m4a") || lowerCase.equals("mp3") || lowerCase.equals("mid") || lowerCase.equals("xmf") || lowerCase.equals("ogg") || lowerCase.equals("wav")) ? "audio/*" : (lowerCase.equals("3gp") || lowerCase.equals("mp4")) ? "video/*" : (lowerCase.equals("jpg") || lowerCase.equals("gif") || lowerCase.equals("png") || lowerCase.equals("jpeg") || lowerCase.equals("bmp")) ? "image/*" : lowerCase.equals("apk") ? "application/vnd.android.package-archive" : (lowerCase.equals("pptx") || lowerCase.equals("ppt")) ? "application/vnd.ms-powerpoint" : (lowerCase.equals("docx") || lowerCase.equals("doc")) ? "application/vnd.ms-word" : (lowerCase.equals("xlsx") || lowerCase.equals("xls")) ? "application/vnd.ms-excel" : "*/*";
    }

    /* renamed from: t */
    public AbstractC4046w m12705t(Context context) {
        AbstractC4046w abstractC4046w = this.f15136j;
        if (abstractC4046w == null) {
            AbstractC4046w mo12695a = m12704u().mo12695a(context);
            this.f15136j = mo12695a;
            return mo12695a;
        }
        return abstractC4046w;
    }

    /* renamed from: u */
    AbstractC4046w.AbstractC4047a m12704u() {
        AbstractC4046w.AbstractC4047a abstractC4047a = this.f15137k;
        if (abstractC4047a == null) {
            C4004c.C4005a c4005a = new C4004c.C4005a();
            this.f15137k = c4005a;
            return c4005a;
        }
        return abstractC4047a;
    }

    /* renamed from: v */
    public Uri m12703v(Context context, File file, String str) {
        return Build.VERSION.SDK_INT >= 24 ? FileProvider.getUriForFile(context, str, file) : Uri.fromFile(file);
    }

    /* renamed from: w */
    public String m12702w() {
        return "4.1.3";
    }

    /* renamed from: x */
    public boolean m12701x() {
        return this.f15134h;
    }

    /* renamed from: y */
    public void m12700y(String str, String str2) {
        if (this.f15134h) {
            Log.i(str, str2);
        }
    }

    /* renamed from: z */
    public void m12699z(String str, String str2) {
        if (this.f15134h) {
            Log.e(str, str2);
        }
    }
}
