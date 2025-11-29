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
import com.download.library.AbstractC4018r;
import com.download.library.AbstractC4025w;
import com.download.library.C3981b;
import com.download.library.C3983c;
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
public final class C4022u {

    /* renamed from: a */
    private static final C4022u f15116a = new C4022u();

    /* renamed from: b */
    private static Pattern f15117b = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");

    /* renamed from: c */
    private static final Pattern f15118c = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");

    /* renamed from: d */
    private C4002k f15119d;

    /* renamed from: i */
    private String f15124i;

    /* renamed from: j */
    private AbstractC4025w f15125j;

    /* renamed from: k */
    private AbstractC4025w.AbstractC4026a f15126k;

    /* renamed from: l */
    private AbstractC4018r.AbstractC4019a f15127l;

    /* renamed from: m */
    private AbstractC4018r f15128m;

    /* renamed from: g */
    private File f15122g = null;

    /* renamed from: h */
    boolean f15123h = false;

    /* renamed from: e */
    private AtomicInteger f15120e = new AtomicInteger(1);

    /* renamed from: f */
    private AtomicInteger f15121f = new AtomicInteger(1);

    private C4022u() {
    }

    /* renamed from: c */
    private synchronized void m17687c() {
        C4002k c4002k = new C4002k();
        this.f15119d = c4002k;
        c4002k.mo14272b0(true).mo14289p0(17301633).mo14273c0(6000L).mo14271a0(600000L).mo14283j0(Long.MAX_VALUE).mo14292s0(true).mo14285l0(false).mo14300x().mo14288o0(true);
    }

    /* renamed from: j */
    private String m17688j(Context context) {
        if (TextUtils.isEmpty(this.f15124i)) {
            String str = context.getPackageName() + ".DownloadFileProvider";
            this.f15124i = str;
            return str;
        }
        return this.f15124i;
    }

    /* renamed from: r */
    public static C4022u m17689r() {
        return f15116a;
    }

    /* renamed from: A */
    public String mo14350A(File file) {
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
    public String mo14351B(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception e) {
            if (!mo14374x()) {
                return "";
            }
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: C */
    public void mo14352C(Context context, Intent intent, String str, File file, boolean z, String str2) {
        if (Build.VERSION.SDK_INT < 24) {
            intent.setDataAndType(Uri.fromFile(file), str);
            return;
        }
        intent.setDataAndType(mo14372v(context, file, str2), str);
        intent.addFlags(1);
        if (!z) {
            return;
        }
        intent.addFlags(2);
    }

    /* renamed from: D */
    public File mo14353D(C4002k c4002k, File file) {
        String mo14351B = m17689r().mo14351B(c4002k.mo14331m());
        if (file == null || !file.isDirectory()) {
            file = m17689r().mo14364m(c4002k.mo14252D(), c4002k.mo14335q());
        }
        File file2 = new File(file, mo14351B);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (!file2.isDirectory()) {
            file2.delete();
            file2.mkdirs();
        }
        return mo14357e(c4002k.mo14252D(), c4002k, file2);
    }

    /* renamed from: a */
    public boolean mo14354a(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    /* renamed from: b */
    public boolean mo14355b(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1;
    }

    /* renamed from: d */
    public File mo14356d(Context context, AbstractC4017q abstractC4017q) {
        return mo14357e(context, abstractC4017q, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0002, B:5:0x0011, B:7:0x001b, B:8:0x0036, B:10:0x003c, B:12:0x0044, B:13:0x0051, B:15:0x0057, B:16:0x005f, B:18:0x0065, B:20:0x006d, B:23:0x0074, B:24:0x0085, B:26:0x0090, B:27:0x0093, B:30:0x009b, B:35:0x0079), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File mo14357e(Context context, AbstractC4017q abstractC4017q, File file) {
        String path;
        File file2;
        try {
            String mo14367p = mo14367p(abstractC4017q.mo14324d());
            boolean z = true;
            if (TextUtils.isEmpty(mo14367p) && !TextUtils.isEmpty(abstractC4017q.mo14331m())) {
                Uri parse = Uri.parse(abstractC4017q.mo14331m());
                mo14367p = parse.getPath().substring(parse.getPath().lastIndexOf(47) + 1);
            }
            if (!TextUtils.isEmpty(mo14367p) && mo14367p.length() > 64) {
                mo14367p = mo14367p.substring(mo14367p.length() - 64, mo14367p.length());
            }
            if (TextUtils.isEmpty(mo14367p)) {
                mo14367p = mo14351B(abstractC4017q.mo14331m());
            }
            if (mo14367p.contains("\"")) {
                mo14367p = mo14367p.replace("\"", "");
            }
            if (file != null && file.isDirectory()) {
                path = file.getAbsolutePath();
                file2 = new File(path);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!abstractC4017q.mo14334p()) {
                    z = false;
                }
                return mo14358f(file2, context, mo14367p, z);
            }
            path = mo14364m(context, abstractC4017q.mo14335q()).getPath();
            file2 = new File(path);
            if (!file2.exists()) {
            }
            if (!abstractC4017q.mo14334p()) {
            }
            return mo14358f(file2, context, mo14367p, z);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    File mo14358f(File file, Context context, String str, boolean z) {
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
    public int mo14359g() {
        return this.f15120e.getAndIncrement();
    }

    /* renamed from: h */
    public int mo14360h() {
        return this.f15121f.getAndIncrement();
    }

    /* renamed from: i */
    public String mo14361i(Context context) {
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
    public Intent mo14362k(Context context, C4002k c4002k) {
        Intent action = new Intent().setAction("android.intent.action.VIEW");
        mo14352C(context, action, mo14369s(c4002k.mo14255G()), c4002k.mo14255G(), false, c4002k.mo14262N() ? c4002k.mo14250C() : m17688j(c4002k.mo14252D()));
        return action;
    }

    /* renamed from: l */
    public synchronized C4002k mo14363l() {
        if (this.f15119d == null) {
            m17687c();
        }
        return this.f15119d.clone();
    }

    /* renamed from: m */
    File mo14364m(Context context, boolean z) {
        File file = this.f15122g;
        File cacheDir = (file == null || !file.isDirectory()) ? context.getCacheDir() : this.f15122g;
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
    public AbstractC4018r mo14365n() {
        AbstractC4018r abstractC4018r = this.f15128m;
        if (abstractC4018r == null) {
            AbstractC4018r mo14210a = mo14366o().mo14210a();
            this.f15128m = mo14210a;
            return mo14210a;
        }
        return abstractC4018r;
    }

    /* renamed from: o */
    AbstractC4018r.AbstractC4019a mo14366o() {
        AbstractC4018r.AbstractC4019a abstractC4019a = this.f15127l;
        return abstractC4019a == null ? new C3981b.C3982a() : abstractC4019a;
    }

    /* renamed from: p */
    public String mo14367p(String str) {
        Matcher matcher;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            matcher = f15117b.matcher(str);
        } catch (UnsupportedEncodingException | IllegalStateException unused) {
        }
        if (matcher.find()) {
            return URLDecoder.decode(matcher.group(2), matcher.group(1));
        }
        Matcher matcher2 = f15118c.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return "";
    }

    /* renamed from: q */
    public String mo14368q() {
        return "Downloader";
    }

    /* renamed from: s */
    public String mo14369s(File file) {
        String name = file.getName();
        String lowerCase = name.substring(name.lastIndexOf(".") + 1, name.length()).toLowerCase();
        return lowerCase.equals("pdf") ? "application/pdf" : (lowerCase.equals("m4a") || lowerCase.equals("mp3") || lowerCase.equals("mid") || lowerCase.equals("xmf") || lowerCase.equals("ogg") || lowerCase.equals("wav")) ? "audio/*" : (lowerCase.equals("3gp") || lowerCase.equals("mp4")) ? "video/*" : (lowerCase.equals("jpg") || lowerCase.equals("gif") || lowerCase.equals("png") || lowerCase.equals("jpeg") || lowerCase.equals("bmp")) ? "image/*" : lowerCase.equals("apk") ? "application/vnd.android.package-archive" : (lowerCase.equals("pptx") || lowerCase.equals("ppt")) ? "application/vnd.ms-powerpoint" : (lowerCase.equals("docx") || lowerCase.equals("doc")) ? "application/vnd.ms-word" : (lowerCase.equals("xlsx") || lowerCase.equals("xls")) ? "application/vnd.ms-excel" : "*/*";
    }

    /* renamed from: t */
    public AbstractC4025w mo14370t(Context context) {
        AbstractC4025w abstractC4025w = this.f15125j;
        if (abstractC4025w == null) {
            AbstractC4025w mo14213a = mo14371u().mo14213a(context);
            this.f15125j = mo14213a;
            return mo14213a;
        }
        return abstractC4025w;
    }

    /* renamed from: u */
    AbstractC4025w.AbstractC4026a mo14371u() {
        AbstractC4025w.AbstractC4026a abstractC4026a = this.f15126k;
        if (abstractC4026a == null) {
            C3983c.C3984a c3984a = new C3983c.C3984a();
            this.f15126k = c3984a;
            return c3984a;
        }
        return abstractC4026a;
    }

    /* renamed from: v */
    public Uri mo14372v(Context context, File file, String str) {
        return Build.VERSION.SDK_INT >= 24 ? FileProvider.getUriForFile(context, str, file) : Uri.fromFile(file);
    }

    /* renamed from: w */
    public String mo14373w() {
        return "4.1.3";
    }

    /* renamed from: x */
    public boolean mo14374x() {
        return this.f15123h;
    }

    /* renamed from: y */
    public void mo14375y(String str, String str2) {
        if (this.f15123h) {
            Log.i(str, str2);
        }
    }

    /* renamed from: z */
    public void mo14376z(String str, String str2) {
        if (this.f15123h) {
            Log.e(str, str2);
        }
    }
}
