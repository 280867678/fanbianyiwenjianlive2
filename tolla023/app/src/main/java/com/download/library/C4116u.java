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
import com.download.library.AbstractC4112r;
import com.download.library.AbstractC4119w;
import com.download.library.C4075b;
import com.download.library.C4077c;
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
public final class C4116u {

    /* renamed from: a */
    private static final C4116u f15300a = new C4116u();

    /* renamed from: b */
    private static Pattern f15301b = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");

    /* renamed from: c */
    private static final Pattern f15302c = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");

    /* renamed from: d */
    private C4096k f15303d;

    /* renamed from: i */
    private String f15308i;

    /* renamed from: j */
    private AbstractC4119w f15309j;

    /* renamed from: k */
    private AbstractC4119w.AbstractC4120a f15310k;

    /* renamed from: l */
    private AbstractC4112r.AbstractC4113a f15311l;

    /* renamed from: m */
    private AbstractC4112r f15312m;

    /* renamed from: g */
    private File f15306g = null;

    /* renamed from: h */
    boolean f15307h = false;

    /* renamed from: e */
    private AtomicInteger f15304e = new AtomicInteger(1);

    /* renamed from: f */
    private AtomicInteger f15305f = new AtomicInteger(1);

    private C4116u() {
    }

    /* renamed from: c */
    private synchronized void m13633c() {
        C4096k c4096k = new C4096k();
        this.f15303d = c4096k;
        c4096k.m13741b0(true).m13727p0(17301633).m13740c0(6000L).m13742a0(600000L).m13733j0(Long.MAX_VALUE).m13724s0(true).m13731l0(false).m13716x().m13728o0(true);
    }

    /* renamed from: j */
    private String m13626j(Context context) {
        if (TextUtils.isEmpty(this.f15308i)) {
            String str = context.getPackageName() + ".DownloadFileProvider";
            this.f15308i = str;
            return str;
        }
        return this.f15308i;
    }

    /* renamed from: r */
    public static C4116u m13618r() {
        return f15300a;
    }

    /* renamed from: A */
    public String m13639A(File file) {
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
    public String m13638B(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception e) {
            if (!m13612x()) {
                return "";
            }
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: C */
    public void m13637C(Context context, Intent intent, String str, File file, boolean z, String str2) {
        if (Build.VERSION.SDK_INT < 24) {
            intent.setDataAndType(Uri.fromFile(file), str);
            return;
        }
        intent.setDataAndType(m13614v(context, file, str2), str);
        intent.addFlags(1);
        if (!z) {
            return;
        }
        intent.addFlags(2);
    }

    /* renamed from: D */
    public File m13636D(C4096k c4096k, File file) {
        String m13638B = m13618r().m13638B(c4096k.m13661l());
        if (file == null || !file.isDirectory()) {
            file = m13618r().m13623m(c4096k.m13761D(), c4096k.m13657q());
        }
        File file2 = new File(file, m13638B);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (!file2.isDirectory()) {
            file2.delete();
            file2.mkdirs();
        }
        return m13631e(c4096k.m13761D(), c4096k, file2);
    }

    /* renamed from: a */
    public boolean m13635a(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    /* renamed from: b */
    public boolean m13634b(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1;
    }

    /* renamed from: d */
    public File m13632d(Context context, AbstractC4111q abstractC4111q) {
        return m13631e(context, abstractC4111q, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0002, B:5:0x0011, B:7:0x001b, B:8:0x0036, B:10:0x003c, B:12:0x0044, B:13:0x0051, B:15:0x0057, B:16:0x005f, B:18:0x0065, B:20:0x006d, B:23:0x0074, B:24:0x0085, B:26:0x0090, B:27:0x0093, B:30:0x009b, B:35:0x0079), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File m13631e(Context context, AbstractC4111q abstractC4111q, File file) {
        String path;
        File file2;
        try {
            String m13620p = m13620p(abstractC4111q.m13669d());
            boolean z = true;
            if (TextUtils.isEmpty(m13620p) && !TextUtils.isEmpty(abstractC4111q.m13661l())) {
                Uri parse = Uri.parse(abstractC4111q.m13661l());
                m13620p = parse.getPath().substring(parse.getPath().lastIndexOf(47) + 1);
            }
            if (!TextUtils.isEmpty(m13620p) && m13620p.length() > 64) {
                m13620p = m13620p.substring(m13620p.length() - 64, m13620p.length());
            }
            if (TextUtils.isEmpty(m13620p)) {
                m13620p = m13638B(abstractC4111q.m13661l());
            }
            if (m13620p.contains("\"")) {
                m13620p = m13620p.replace("\"", "");
            }
            if (file != null && file.isDirectory()) {
                path = file.getAbsolutePath();
                file2 = new File(path);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!abstractC4111q.m13658p()) {
                    z = false;
                }
                return m13630f(file2, context, m13620p, z);
            }
            path = m13623m(context, abstractC4111q.m13657q()).getPath();
            file2 = new File(path);
            if (!file2.exists()) {
            }
            if (!abstractC4111q.m13658p()) {
            }
            return m13630f(file2, context, m13620p, z);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    File m13630f(File file, Context context, String str, boolean z) {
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
    public int m13629g() {
        return this.f15304e.getAndIncrement();
    }

    /* renamed from: h */
    public int m13628h() {
        return this.f15305f.getAndIncrement();
    }

    /* renamed from: i */
    public String m13627i(Context context) {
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
    public Intent m13625k(Context context, C4096k c4096k) {
        Intent action = new Intent().setAction("android.intent.action.VIEW");
        m13637C(context, action, m13617s(c4096k.m13758G()), c4096k.m13758G(), false, c4096k.m13751N() ? c4096k.m13763C() : m13626j(c4096k.m13761D()));
        return action;
    }

    /* renamed from: l */
    public synchronized C4096k m13624l() {
        if (this.f15303d == null) {
            m13633c();
        }
        return this.f15303d.clone();
    }

    /* renamed from: m */
    File m13623m(Context context, boolean z) {
        File file = this.f15306g;
        File cacheDir = (file == null || !file.isDirectory()) ? context.getCacheDir() : this.f15306g;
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
    public AbstractC4112r m13622n() {
        AbstractC4112r abstractC4112r = this.f15312m;
        if (abstractC4112r == null) {
            AbstractC4112r mo13652a = m13621o().mo13652a();
            this.f15312m = mo13652a;
            return mo13652a;
        }
        return abstractC4112r;
    }

    /* renamed from: o */
    AbstractC4112r.AbstractC4113a m13621o() {
        AbstractC4112r.AbstractC4113a abstractC4113a = this.f15311l;
        return abstractC4113a == null ? new C4075b.C4076a() : abstractC4113a;
    }

    /* renamed from: p */
    public String m13620p(String str) {
        Matcher matcher;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            matcher = f15301b.matcher(str);
        } catch (UnsupportedEncodingException | IllegalStateException unused) {
        }
        if (matcher.find()) {
            return URLDecoder.decode(matcher.group(2), matcher.group(1));
        }
        Matcher matcher2 = f15302c.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return "";
    }

    /* renamed from: q */
    public String m13619q() {
        return "Downloader";
    }

    /* renamed from: s */
    public String m13617s(File file) {
        String name = file.getName();
        String lowerCase = name.substring(name.lastIndexOf(".") + 1, name.length()).toLowerCase();
        return lowerCase.equals("pdf") ? "application/pdf" : (lowerCase.equals("m4a") || lowerCase.equals("mp3") || lowerCase.equals("mid") || lowerCase.equals("xmf") || lowerCase.equals("ogg") || lowerCase.equals("wav")) ? "audio/*" : (lowerCase.equals("3gp") || lowerCase.equals("mp4")) ? "video/*" : (lowerCase.equals("jpg") || lowerCase.equals("gif") || lowerCase.equals("png") || lowerCase.equals("jpeg") || lowerCase.equals("bmp")) ? "image/*" : lowerCase.equals("apk") ? "application/vnd.android.package-archive" : (lowerCase.equals("pptx") || lowerCase.equals("ppt")) ? "application/vnd.ms-powerpoint" : (lowerCase.equals("docx") || lowerCase.equals("doc")) ? "application/vnd.ms-word" : (lowerCase.equals("xlsx") || lowerCase.equals("xls")) ? "application/vnd.ms-excel" : "*/*";
    }

    /* renamed from: t */
    public AbstractC4119w m13616t(Context context) {
        AbstractC4119w abstractC4119w = this.f15309j;
        if (abstractC4119w == null) {
            AbstractC4119w mo13606a = m13615u().mo13606a(context);
            this.f15309j = mo13606a;
            return mo13606a;
        }
        return abstractC4119w;
    }

    /* renamed from: u */
    AbstractC4119w.AbstractC4120a m13615u() {
        AbstractC4119w.AbstractC4120a abstractC4120a = this.f15310k;
        if (abstractC4120a == null) {
            C4077c.C4078a c4078a = new C4077c.C4078a();
            this.f15310k = c4078a;
            return c4078a;
        }
        return abstractC4120a;
    }

    /* renamed from: v */
    public Uri m13614v(Context context, File file, String str) {
        return Build.VERSION.SDK_INT >= 24 ? FileProvider.getUriForFile(context, str, file) : Uri.fromFile(file);
    }

    /* renamed from: w */
    public String m13613w() {
        return "4.1.3";
    }

    /* renamed from: x */
    public boolean m13612x() {
        return this.f15307h;
    }

    /* renamed from: y */
    public void m13611y(String str, String str2) {
        if (this.f15307h) {
            Log.i(str, str2);
        }
    }

    /* renamed from: z */
    public void m13610z(String str, String str2) {
        if (this.f15307h) {
            Log.e(str, str2);
        }
    }
}
