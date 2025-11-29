package d.c.c.c.a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import d.c.c.c.e.a;
import d.c.c.c.f;
import d.c.c.c.i.a.e;
import d.c.c.c.m.d;
import d.c.c.c.m.j;
import d.c.c.c.m.m;
import d.c.c.c.o;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ANRManager.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: g  reason: collision with root package name */
    static volatile boolean f7496g = true;

    /* renamed from: a  reason: collision with root package name */
    private a f7497a;

    /* renamed from: b  reason: collision with root package name */
    private d f7498b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f7499c;

    /* renamed from: d  reason: collision with root package name */
    private volatile long f7500d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f7501e = false;

    /* renamed from: f  reason: collision with root package name */
    private final SharedPreferences f7502f;

    public c(Context context) {
        if (context == null || !(context instanceof Application)) {
            throw new IllegalArgumentException("context must not be null or not application");
        }
        this.f7499c = context;
        this.f7502f = this.f7499c.getSharedPreferences("anr_monitor_table", 0);
        this.f7500d = this.f7502f.getLong("trace_anr_happen_time", 0L);
        g.a(100, 100);
    }

    public void a() {
        if (!this.f7501e) {
            if (Build.VERSION.SDK_INT < 21) {
                this.f7497a = new a(this, "/data/anr/", 8);
                this.f7497a.startWatching();
            } else {
                this.f7498b = new d(this);
            }
            this.f7501e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i2, String str, int i3) {
        JSONObject jSONObject;
        JSONArray b2 = g.b();
        long uptimeMillis = SystemClock.uptimeMillis();
        JSONObject a2 = g.a(uptimeMillis);
        JSONArray a3 = g.a(100, uptimeMillis);
        try {
            jSONObject = e.a(f7496g);
        } catch (JSONException e2) {
            e2.printStackTrace();
            jSONObject = null;
        }
        String a4 = e.a(this.f7499c, i3);
        if (TextUtils.isEmpty(a4)) {
            return false;
        }
        if (i2 != 200 || (jSONObject = a(str, Process.myPid(), this.f7499c.getPackageName())) == null || jSONObject.length() <= 0) {
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                jSONObject.put("pid", Process.myPid());
                jSONObject.put("package", this.f7499c.getPackageName());
                jSONObject.put("is_remote_process", 0);
                a aVar = new a(new JSONObject());
                aVar.a("data", jSONObject.toString());
                aVar.a("is_anr", (Object) 1);
                aVar.a(LoginConstants.KEY_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
                aVar.a("event_type", "anr");
                aVar.a("history_message", b2);
                aVar.a("current_message", a2);
                aVar.a("pending_messages", a3);
                aVar.a("anr_time", Long.valueOf(System.currentTimeMillis()));
                aVar.a("crash_time", Long.valueOf(System.currentTimeMillis()));
                aVar.a("anr_info", a4);
                aVar.a("all_thread_stacks", m.a((String) null));
                a a5 = e.a().a(f.ANR, aVar);
                d.a(this.f7499c, f.ANR.a(), (String) null);
                com.bytedance.tea.crash.upload.a.a().b(a5.a());
                a(a4);
            } catch (Throwable th) {
                j.b(th);
            }
        }
        return true;
    }

    private static void a(String str) {
        for (d.c.c.c.j jVar : o.b().c()) {
            jVar.a(f.ANR, str, null);
        }
    }

    public JSONObject a(String str, int i2, String str2) {
        BufferedReader bufferedReader;
        Throwable th;
        Exception e2;
        int i3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.canRead()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    Pattern compile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern compile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern compile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern compile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                    boolean z = false;
                    Object[] a2 = a(bufferedReader, compile);
                    if (a2 == null) {
                        d.c.c.c.m.f.a(bufferedReader);
                        return null;
                    }
                    long parseLong = Long.parseLong(a2[1].toString().split("\\s")[2]);
                    long time = simpleDateFormat.parse(a2[1].toString().split("\\s")[4] + " " + a2[1].toString().split("\\s")[5]).getTime();
                    Object[] a3 = a(bufferedReader, compile3);
                    if (a3 == null) {
                        d.c.c.c.m.f.a(bufferedReader);
                        return null;
                    }
                    String str3 = a3[1].toString().split("\\s")[2];
                    if (parseLong == i2 && str3.equalsIgnoreCase(str2)) {
                        if (this.f7500d == 0 || Math.abs(this.f7500d - time) >= 20000) {
                            this.f7500d = time;
                            if (this.f7502f != null) {
                                this.f7502f.edit().putLong("trace_anr_happen_time", this.f7500d).apply();
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("anrTime", time);
                            while (true) {
                                Object[] a4 = a(bufferedReader, compile2, compile4);
                                if (a4 == null || a4[0] != compile4) {
                                    break;
                                }
                                String str4 = "";
                                Matcher matcher = Pattern.compile("\".+\"").matcher(a4[1].toString());
                                if (matcher.find()) {
                                    str4 = matcher.group().substring(1, matcher.group().length() - 1);
                                }
                                Matcher matcher2 = Pattern.compile("tid=\\d+").matcher(a4[1].toString());
                                if (matcher2.find()) {
                                    String group = matcher2.group();
                                    i3 = Integer.parseInt(group.substring(group.indexOf(LoginConstants.EQUAL) + 1));
                                } else {
                                    i3 = -1;
                                }
                                String a5 = a(bufferedReader);
                                if (i3 != -1 && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(a5) && str4.equalsIgnoreCase("main")) {
                                    jSONObject.put("mainStackFromTrace", a5);
                                    z = true;
                                    break;
                                }
                            }
                            if (!z) {
                                d.c.c.c.m.f.a(bufferedReader);
                                return null;
                            }
                            jSONObject.put("thread_number", 1);
                            d.c.c.c.m.f.a(bufferedReader);
                            return jSONObject;
                        }
                        d.c.c.c.m.f.a(bufferedReader);
                        return null;
                    }
                    d.c.c.c.m.f.a(bufferedReader);
                    return null;
                } catch (Exception e3) {
                    e2 = e3;
                    e2.printStackTrace();
                    d.c.c.c.m.f.a(bufferedReader);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                d.c.c.c.m.f.a(bufferedReader);
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            d.c.c.c.m.f.a(bufferedReader);
            throw th;
        }
    }

    private Object[] a(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        if (bufferedReader != null && patternArr != null && patternArr.length > 0) {
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    int length = patternArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            Pattern pattern = patternArr[i2];
                            if (pattern.matcher(readLine).matches()) {
                                return new Object[]{pattern, readLine};
                            }
                            i2++;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    private String a(BufferedReader bufferedReader) throws IOException {
        if (bufferedReader == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null || readLine.trim().length() <= 0) {
                break;
            }
            sb.append(readLine);
            sb.append("\n");
        }
        return sb.toString();
    }
}
