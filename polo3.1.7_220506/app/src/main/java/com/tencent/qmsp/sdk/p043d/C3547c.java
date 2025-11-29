package com.tencent.qmsp.sdk.p043d;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.qmsp.sdk.app.C3488b;
import com.tencent.qmsp.sdk.p040a.C3479a;
import com.tencent.qmsp.sdk.p040a.C3480b;
import com.tencent.qmsp.sdk.p040a.C3482d;
import com.tencent.qmsp.sdk.p040a.C3483e;
import com.tencent.qmsp.sdk.p040a.C3484f;
import com.tencent.qmsp.sdk.p040a.C3487g;
import com.tencent.qmsp.sdk.p041b.AbstractC3497e;
import com.tencent.qmsp.sdk.p041b.C3494b;
import com.tencent.qmsp.sdk.p041b.C3495c;
import com.tencent.qmsp.sdk.p041b.C3496d;
import com.tencent.qmsp.sdk.p041b.C3499g;
import com.tencent.qmsp.sdk.p042c.C3517f;
import com.tencent.qmsp.sdk.p043d.AbstractC3551d;
import com.tencent.qmsp.sdk.p045f.C3563a;
import com.tencent.qmsp.sdk.p045f.C3566d;
import com.tencent.qmsp.sdk.p045f.C3568f;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3573k;
import com.tencent.qmsp.sdk.p045f.C3575m;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.d.c */
/* loaded from: classes2.dex */
public class C3547c implements Handler.Callback {

    /* renamed from: h */
    public SharedPreferences f10560h;

    /* renamed from: i */
    public C3546b f10561i;

    /* renamed from: a */
    public ConcurrentHashMap<String, C3494b> f10553a = new ConcurrentHashMap<>();

    /* renamed from: c */
    public final Object f10555c = new Object();

    /* renamed from: d */
    public int f10556d = 0;

    /* renamed from: e */
    public AbstractC3551d.C3553b f10557e = null;

    /* renamed from: f */
    public String f10558f = "";

    /* renamed from: g */
    public String f10559g = "";

    /* renamed from: j */
    public int f10562j = 0;

    /* renamed from: b */
    public Handler f10554b = new Handler(C3488b.m12362e().m12365b(), this);

    /* renamed from: com.tencent.qmsp.sdk.d.c$a */
    /* loaded from: classes2.dex */
    public class RunnableC3548a implements Runnable {
        public RunnableC3548a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3547c.this.m12184a();
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.d.c$b */
    /* loaded from: classes2.dex */
    public class C3549b implements AbstractC3497e {
        public C3549b() {
        }

        @Override // com.tencent.qmsp.sdk.p041b.AbstractC3497e
        /* renamed from: a */
        public void mo12146a(int i, JSONObject jSONObject) {
            if (i == 161 && jSONObject != null) {
                C3547c.this.m12181a(i, jSONObject);
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.d.c$c */
    /* loaded from: classes2.dex */
    public static class C3550c {

        /* renamed from: a */
        public int f10565a;

        /* renamed from: b */
        public int f10566b;

        /* renamed from: c */
        public String f10567c;

        /* renamed from: d */
        public String f10568d;

        /* renamed from: e */
        public String f10569e;

        /* renamed from: f */
        public String f10570f;

        /* renamed from: g */
        public int f10571g;

        /* renamed from: h */
        public boolean f10572h;

        /* renamed from: i */
        public int f10573i;

        /* renamed from: j */
        public long f10574j;

        /* renamed from: k */
        public int f10575k;

        public C3550c(int i, int i2, String str, String str2, String str3, String str4, int i3, boolean z, int i4, long j, int i5) {
            this.f10565a = i;
            this.f10566b = i2;
            this.f10567c = str;
            this.f10568d = str2;
            this.f10569e = str3;
            this.f10570f = str4;
            this.f10571g = i3;
            this.f10572h = z;
            this.f10573i = i4;
            this.f10574j = j;
            this.f10575k = i5;
        }

        public String toString() {
            return "filePath=" + this.f10567c + ",fileName=" + this.f10568d + ",fileId=" + this.f10566b + ",fileUrl=" + this.f10569e + ",fileHash=" + this.f10570f + ",fileVersion=" + this.f10571g + ",zipFlag=" + this.f10572h + ",startTime=" + this.f10574j + ",tryTimes=" + this.f10573i + ",downloadFlag=" + this.f10575k;
        }
    }

    public C3547c(Context context) {
        this.f10560h = null;
        this.f10561i = null;
        this.f10560h = context.getSharedPreferences(m12172a(AbstractC3551d.f10577b), 0);
        this.f10561i = new C3546b();
    }

    /* renamed from: a */
    private int m12180a(int i, String str) {
        String a;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (i == 0) {
            C3569g.m12123a("Qp.QUM", 1, "No matched update from server.");
            return -1;
        } else if (this.f10560h.getInt(m12172a(AbstractC3551d.f10579d), 0) < i) {
            return 0;
        } else {
            String c = m12167c();
            if (new File(c).exists() && (a = C3545a.m12196a(c)) != null && a.equalsIgnoreCase(str)) {
                return (a == null || !a.equalsIgnoreCase(str)) ? -1 : 1;
            }
            return 0;
        }
    }

    /* renamed from: a */
    private String m12172a(byte[] bArr) {
        return C3573k.m12111a(bArr);
    }

    /* renamed from: a */
    private void m12182a(int i, int i2) {
        String appID;
        try {
            JSONObject a = C3482d.m12380a(2);
            if (a != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C3483e.m12379a(20), i);
                jSONObject.put(C3483e.m12379a(21), i2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(C3483e.m12379a(15), a);
                jSONObject2.put(C3483e.m12379a(16), jSONObject);
                StringBuilder sb = new StringBuilder();
                sb.append("[SFU] request : ");
                sb.append(jSONObject2.toString());
                C3569g.m12119d("Qp.QUM", 0, sb.toString());
                C3499g b = C3499g.m12340b();
                appID = AbstractC6080a.getAppID();
                b.m12346a(2, appID, 2, jSONObject2, new C3549b());
                m12174a("0X80078AA", i, this.f10562j, "", "");
                C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] send update query: fileid=%d, localversion=%d", Integer.valueOf(i), Integer.valueOf(i2)));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m12174a(String str, int i, int i2, String str2, String str3) {
        String format = String.format("%d", Integer.valueOf(i));
        AbstractC3551d.C3553b bVar = this.f10557e;
        int i3 = bVar != null ? (int) bVar.f10594b : 0;
        AbstractC3551d.C3553b bVar2 = this.f10557e;
        String format2 = bVar2 != null ? String.format("%d", Long.valueOf(bVar2.f10593a)) : "";
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] report: actiontype=%s, actionname=%s, actionfrom=%d, actionresult=%d, sectionId=%s, reportId=%s, fileInfo: %s", str, str, Integer.valueOf(i3), Integer.valueOf(this.f10556d), format2, format, "", ""));
        C3487g gVar = new C3487g();
        try {
            gVar.m12371a(str).m12371a(format).m12371a(format2).m12372a(this.f10556d).m12372a(i2).m12371a(str2).m12371a(str3);
            C3484f.m12376a(gVar.toString(), 2);
        } catch (Exception e) {
            e.printStackTrace();
            C3569g.m12121b(C3569g.f10629a, 0, "onReport error! <JsonObject userData>!");
        }
    }

    /* renamed from: a */
    private void m12173a(boolean z, C3494b bVar) {
        int i;
        if (!z || bVar == null) {
            m12183a(3);
            return;
        }
        File file = new File(bVar.f10425b);
        C3550c cVar = (C3550c) bVar.m12352a();
        if (!file.exists() || cVar == null) {
            m12183a(3);
            return;
        }
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] http download complete: %s, %s", bVar.f10425b, cVar.f10569e));
        int i2 = cVar.f10565a;
        if (i2 == 1) {
            File file2 = new File(m12167c());
            new File(bVar.f10425b).renameTo(file2);
            m12174a("0X80078AC", cVar.f10571g, this.f10562j, "", "");
            if (this.f10561i.m12193a(file2.toString())) {
                this.f10560h.edit().putInt(m12172a(AbstractC3551d.f10579d), cVar.f10571g).commit();
                if (this.f10561i.m12195a().isEmpty()) {
                    C3569g.m12123a("Qp.QUM", 1, "[SFU] config ok but without any sections");
                    i = 16;
                } else {
                    i = 5;
                }
            } else {
                m12174a("0X80078AD", cVar.f10571g, this.f10562j, cVar.f10568d, cVar.f10569e);
                C3569g.m12123a("Qp.QUM", 1, "[SFU] invalid config (sig not accepted)");
                m12183a(1);
                return;
            }
        } else if (i2 == 2) {
            m12174a("0X80078AE", cVar.f10571g, this.f10562j, "", "");
            i = 7;
        } else {
            return;
        }
        m12170b(i);
    }

    /* renamed from: a */
    private boolean m12177a(C3550c cVar) {
        Context context;
        if (cVar == null) {
            return false;
        }
        if (cVar.f10565a == 2 && cVar.f10575k != 1) {
            context = AbstractC6080a.getContext();
            if (!C3568f.m12124b(context)) {
                C3569g.m12123a("Qp.QUM", 1, "[SFU] donot download file because not using wifi");
                C3479a.m12393a(3, 3);
                return false;
            }
        }
        if (cVar.f10573i < 3 && this.f10553a.contains(cVar.f10570f.toLowerCase())) {
            return false;
        }
        C3494b bVar = new C3494b();
        bVar.f10424a = cVar.f10569e;
        bVar.f10425b = cVar.f10567c + cVar.f10568d;
        bVar.f10427d = cVar.f10568d;
        bVar.f10426c = cVar.f10567c;
        cVar.f10573i = cVar.f10573i + 1;
        bVar.m12351a(cVar);
        this.f10553a.put(cVar.f10570f.toLowerCase(), bVar);
        try {
            C3496d.m12349a(bVar);
        } catch (IOException e) {
            e.printStackTrace();
        }
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] begin http download %s", cVar.f10569e));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x008b, code lost:
        if (r11.f10610r == r5) goto L_0x0026;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m12176a(AbstractC3551d.C3553b bVar) {
        boolean z;
        if (bVar != null) {
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] backup: sid=%d", Long.valueOf(bVar.f10593a)));
            long j = 0;
            int i = (bVar.f10610r > 0L ? 1 : (bVar.f10610r == 0L ? 0 : -1));
            if (i == 0) {
                C3569g.m12123a("Qp.QUM", 1, "[SFU] no files need to backup");
            } else if (i > 0) {
                String f = m12159f(bVar);
                for (int i2 = 0; i2 < bVar.f10609q.size(); i2++) {
                    AbstractC3551d.C3552a aVar = bVar.f10609q.get(i2);
                    if (1 == aVar.f10592j) {
                        m12175a(new File(aVar.f10588f), new File(f + aVar.f10585c));
                        j++;
                    }
                }
                C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] backup %d files of %d", Long.valueOf(j), Integer.valueOf(bVar.f10609q.size())));
            }
            z = true;
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] backup result: %b", Boolean.valueOf(z)));
            return z;
        }
        z = false;
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] backup result: %b", Boolean.valueOf(z)));
        return z;
    }

    /* renamed from: a */
    private boolean m12175a(File file, File file2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        IOException e;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                if (!file2.exists()) {
                    File file3 = new File(file2.getParent());
                    if (!file3.exists() && !file3.mkdirs()) {
                        return false;
                    }
                } else if (!file2.delete()) {
                    return false;
                }
                fileOutputStream = new FileOutputStream(file2);
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            byte[] a = C3563a.m12134a().m12133a(4096);
            while (true) {
                int read = bufferedInputStream.read(a);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(a, 0, read);
                fileOutputStream.flush();
            }
            C3563a.m12134a().m12132a(a);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
            try {
                bufferedInputStream.close();
            } catch (IOException unused2) {
            }
            return true;
        } catch (IOException e4) {
            e = e4;
            bufferedInputStream2 = bufferedInputStream;
            e.printStackTrace();
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused4) {
                }
            }
            return false;
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream2 = bufferedInputStream;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused5) {
                }
            }
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused6) {
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    private void m12171b() {
        try {
            this.f10560h.edit().putLong(m12172a(AbstractC3551d.f10578c), System.currentTimeMillis()).commit();
            m12170b(2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x012a, code lost:
        if (m12161e(r12.f10557e) == false) goto L_0x012c;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m12170b(int i) {
        int i2 = 0;
        C3569g.m12123a("Qp.QUM", 2, String.format("[SFU] update event: %d", Integer.valueOf(i)));
        int i3 = 6;
        int i4 = 8;
        try {
            if (i != 1) {
                if (i != 2) {
                    switch (i) {
                        case 5:
                            if (m12164d() && this.f10557e != null) {
                                break;
                            }
                            i3 = 16;
                            m12170b(i3);
                        case 6:
                            if (this.f10557e == null || !m12163d(this.f10557e)) {
                                i2 = 3;
                                m12183a(i2);
                                return;
                            }
                            return;
                        case 7:
                            if (this.f10557e == null || !m12147n(this.f10557e)) {
                                m12174a("0X80078AF", 0, this.f10562j, "", "");
                                i2 = 4;
                                m12183a(i2);
                                return;
                            }
                            i3 = 8;
                            m12170b(i3);
                        case 8:
                            if (this.f10557e == null || !m12150k(this.f10557e)) {
                                m12174a("0X80078B0", 0, this.f10562j, "", "");
                                i2 = 5;
                                m12183a(i2);
                                return;
                            }
                            i3 = 9;
                            m12170b(i3);
                        case 9:
                            if (this.f10557e == null || !m12176a(this.f10557e)) {
                                m12174a("0X80078B1", 0, this.f10562j, "", "");
                                i2 = 6;
                                m12183a(i2);
                                return;
                            }
                            i3 = 10;
                            m12170b(i3);
                        case 10:
                            if (this.f10557e == null || !m12149l(this.f10557e)) {
                                i4 = 7;
                                m12166c(i4);
                                i3 = 13;
                                m12170b(i3);
                            }
                            i3 = 11;
                            m12170b(i3);
                        case 11:
                            if (this.f10557e != null && m12148m(this.f10557e)) {
                                i3 = 12;
                                m12170b(i3);
                            }
                            m12166c(i4);
                            i3 = 13;
                            m12170b(i3);
                        case 12:
                            if (this.f10557e == null || !m12165c(this.f10557e)) {
                                i2 = 9;
                            }
                            m12183a(i2);
                            return;
                        case 13:
                            if (this.f10557e == null || !m12151j(this.f10557e)) {
                                m12174a("0X80078B3", 0, this.f10562j, "", "");
                                i2 = 10;
                            }
                            m12183a(i2);
                            return;
                        case 14:
                            if (this.f10557e != null) {
                                m12168b(this.f10557e);
                            }
                            i3 = 15;
                            m12170b(i3);
                        case 15:
                            m12153i(this.f10557e);
                            this.f10557e = null;
                            if (m12160f()) {
                                i3 = 16;
                                m12170b(i3);
                            }
                            i3 = 5;
                            m12170b(i3);
                        case 16:
                            m12158g();
                            i3 = 17;
                            m12170b(i3);
                        case 17:
                            m12156h();
                            return;
                        default:
                            return;
                    }
                } else {
                    m12154i();
                }
            } else if (this.f10556d == 1) {
                i3 = 17;
                m12170b(i3);
            } else {
                i3 = 14;
                m12170b(i3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m12169b(C3495c cVar) {
        if (cVar != null) {
            int i = cVar.f10429a;
            if (i == 2) {
                C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] http download error=%d", Integer.valueOf(i)));
                return;
            }
            C3550c cVar2 = (C3550c) cVar.f10430b.m12352a();
            if (cVar2 != null) {
                boolean z = cVar.f10429a == 0;
                if (!z) {
                    try {
                        if (cVar2.f10573i < 3) {
                            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] retried to download, retry=%d, result=%b, url=%s", Integer.valueOf(cVar2.f10573i), Boolean.valueOf(z), cVar2.f10569e));
                            m12177a(cVar2);
                            return;
                        }
                        File file = new File(cVar.f10430b.f10425b);
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
                this.f10553a.remove(cVar2.f10570f.toLowerCase());
                m12173a(z, cVar.f10430b);
            }
        }
    }

    /* renamed from: b */
    private void m12168b(AbstractC3551d.C3553b bVar) {
        if (bVar != null) {
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] cleanup: sid=%d", Long.valueOf(bVar.f10593a)));
            C3566d.m12127a(m12157g(bVar), false);
        }
    }

    /* renamed from: c */
    private String m12167c() {
        return m12162e() + m12172a(AbstractC3551d.f10576a);
    }

    /* renamed from: c */
    private void m12166c(int i) {
        this.f10556d = i;
    }

    /* renamed from: c */
    private boolean m12165c(AbstractC3551d.C3553b bVar) {
        return true;
    }

    /* renamed from: d */
    private boolean m12164d() {
        boolean z;
        this.f10557e = null;
        List<AbstractC3551d.C3553b> a = this.f10561i.m12195a();
        int i = 0;
        while (true) {
            if (i >= a.size()) {
                z = false;
                break;
            }
            AbstractC3551d.C3553b bVar = a.get(i);
            if (!bVar.m12145a()) {
                if (bVar.f10605m && bVar.f10604l && bVar.f10606n) {
                    this.f10557e = bVar;
                    m12166c(0);
                    C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] next update: sid=%d", Long.valueOf(this.f10557e.f10593a)));
                    z = true;
                    break;
                }
                C3569g.m12119d("Qp.QUM", 1, String.format("[SFU] not matched section: sid=%d, os: %b, qq:%b, cpu:%b", Long.valueOf(bVar.f10593a), Boolean.valueOf(bVar.f10605m), Boolean.valueOf(bVar.f10604l), Boolean.valueOf(bVar.f10606n)));
                bVar.m12144b();
            }
            i++;
        }
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] get next section result? %b", Boolean.valueOf(z)));
        return z;
    }

    /* renamed from: d */
    private boolean m12163d(AbstractC3551d.C3553b bVar) {
        if (bVar == null) {
            return false;
        }
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] download package: sid=%d", Long.valueOf(bVar.f10593a)));
        return m12177a(new C3550c(2, 0, m12157g(bVar), bVar.f10595c, bVar.f10597e, bVar.f10596d, 0, true, 0, System.currentTimeMillis(), bVar.f10613u));
    }

    /* renamed from: e */
    private String m12162e() {
        String c = C3480b.m12390c();
        File file = new File(c);
        if (!file.exists()) {
            file.mkdirs();
        }
        return c;
    }

    /* renamed from: e */
    private boolean m12161e(AbstractC3551d.C3553b bVar) {
        if (bVar == null) {
            return false;
        }
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] get different: sid=%d", Long.valueOf(bVar.f10593a)));
        List<AbstractC3551d.C3552a> list = bVar.f10607o;
        for (int i = 0; i < list.size(); i++) {
            AbstractC3551d.C3552a aVar = list.get(i);
            if (!new File(aVar.f10588f).exists()) {
                aVar.f10592j = 2;
                bVar.f10609q.add(aVar);
            } else {
                String a = C3545a.m12196a(aVar.f10588f);
                if (a == null || !a.equalsIgnoreCase(aVar.f10584b)) {
                    aVar.f10592j = 1;
                    if (a == null) {
                        a = "";
                    }
                    aVar.f10585c = a;
                    bVar.f10609q.add(aVar);
                    bVar.f10610r++;
                }
            }
        }
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] need to update %d files of %d", Integer.valueOf(bVar.f10609q.size()), Integer.valueOf(bVar.f10607o.size())));
        return !bVar.f10609q.isEmpty();
    }

    /* renamed from: f */
    private String m12159f(AbstractC3551d.C3553b bVar) {
        String str = m12157g(bVar) + "bak" + File.separator;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    /* renamed from: f */
    private boolean m12160f() {
        boolean z;
        List<AbstractC3551d.C3553b> a = this.f10561i.m12195a();
        int i = 0;
        while (true) {
            if (i >= a.size()) {
                z = true;
                break;
            } else if (!a.get(i).m12145a()) {
                z = false;
                break;
            } else {
                i++;
            }
        }
        Object[] objArr = new Object[1];
        objArr[0] = z ? "yes" : "no";
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] all complete: %s", objArr));
        return z;
    }

    /* renamed from: g */
    private String m12157g(AbstractC3551d.C3553b bVar) {
        String str = m12162e() + bVar.f10593a + File.separator;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    /* renamed from: g */
    private void m12158g() {
        C3569g.m12123a("Qp.QUM", 1, "[SFU] all sections update complete");
        try {
            if (!TextUtils.isEmpty(this.f10558f)) {
                C3517f.m12275i().m12280e();
                this.f10560h.edit().putString(m12172a(AbstractC3551d.f10580e), this.f10558f).putString(m12172a(AbstractC3551d.f10581f), this.f10559g).commit();
                m12174a("0X80078B6", 0, this.f10562j, this.f10558f, this.f10559g);
            }
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] notify update complete: %s", this.f10558f));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: h */
    private String m12155h(AbstractC3551d.C3553b bVar) {
        return m12157g(bVar) + bVar.f10595c;
    }

    /* renamed from: h */
    private void m12156h() {
        synchronized (this.f10555c) {
            m12174a("0X80078B5", 0, this.f10562j, "", "");
            this.f10557e = null;
            C3569g.m12123a("Qp.QUM", 1, "[SFU] update ended");
        }
    }

    /* renamed from: i */
    private void m12154i() {
        m12182a(1, this.f10560h.getInt(m12172a(AbstractC3551d.f10579d), 0));
        this.f10560h.edit().remove(m12172a(AbstractC3551d.f10580e)).commit();
    }

    /* renamed from: i */
    private void m12153i(AbstractC3551d.C3553b bVar) {
        if (bVar != null) {
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] update complete: sid=%d", Long.valueOf(bVar.f10593a)));
            bVar.m12144b();
            if (m12152j()) {
                this.f10558f += String.format("#%d#", Long.valueOf(bVar.f10594b));
                this.f10559g += String.format("#%d#", Long.valueOf(bVar.f10593a));
            }
            m12174a("0X80078B4", 0, this.f10562j, "", "");
        }
    }

    /* renamed from: j */
    private boolean m12152j() {
        return this.f10556d == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
        if (r5 == r14.f10608p.size()) goto L_0x0026;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m12151j(AbstractC3551d.C3553b bVar) {
        boolean z;
        if (bVar != null) {
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] rollback: sid=%d", Long.valueOf(bVar.f10593a)));
            if (bVar.f10608p.isEmpty()) {
                C3569g.m12123a("Qp.QUM", 1, "[SFU] no files need to rollback");
            } else {
                String f = m12159f(bVar);
                long j = 0;
                for (int i = 0; i < bVar.f10608p.size(); i++) {
                    AbstractC3551d.C3552a aVar = bVar.f10608p.get(i);
                    File file = new File(aVar.f10588f);
                    File file2 = new File(aVar.f10589g);
                    if (file2.exists()) {
                        if (!file2.delete()) {
                            file2.deleteOnExit();
                        }
                        j++;
                    }
                    if (aVar.f10592j == 2 && file.exists()) {
                        if (!file.delete()) {
                            file.deleteOnExit();
                        }
                        j++;
                    }
                    File file3 = new File(f, aVar.f10585c);
                    if (file3.exists() && file3.canRead() && file.exists() && file.canWrite()) {
                        m12175a(file3, file);
                        j++;
                    }
                }
            }
            z = true;
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] rollback result: %b", Boolean.valueOf(z)));
            return z;
        }
        z = false;
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] rollback result: %b", Boolean.valueOf(z)));
        return z;
    }

    /* renamed from: k */
    private boolean m12150k(AbstractC3551d.C3553b bVar) {
        boolean z;
        if (bVar != null) {
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] unzip package: sid=%d", Long.valueOf(bVar.f10593a)));
            String g = m12157g(bVar);
            File file = new File(g);
            if (!file.exists()) {
                file.mkdir();
            }
            if (C3575m.m12108a(m12155h(bVar), g) == 0) {
                z = true;
                C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] unzip result: %b", Boolean.valueOf(z)));
                return z;
            }
        }
        z = false;
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] unzip result: %b", Boolean.valueOf(z)));
        return z;
    }

    /* renamed from: l */
    private boolean m12149l(AbstractC3551d.C3553b bVar) {
        boolean z;
        if (bVar != null && !bVar.f10609q.isEmpty()) {
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] do update files: sid=%d", Long.valueOf(bVar.f10593a)));
            String g = m12157g(bVar);
            int i = 0;
            while (true) {
                if (i >= bVar.f10609q.size()) {
                    break;
                }
                AbstractC3551d.C3552a aVar = bVar.f10609q.get(i);
                File file = new File(g, aVar.f10584b);
                File file2 = new File(aVar.f10588f);
                if (file.exists() && file.canRead()) {
                    boolean a = m12175a(file, file2);
                    if (!a) {
                        String str = aVar.f10588f + ".1";
                        File file3 = new File(str);
                        aVar.f10592j = 3;
                        aVar.f10589g = str;
                        a = m12175a(file, file3);
                        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] copied failed, renamed to: %s", aVar.f10589g));
                        if (a) {
                            this.f10560h.edit().putString(aVar.f10588f, aVar.f10589g).commit();
                        }
                    }
                    if (!a) {
                        m12174a("0X80078B2", (int) aVar.f10590h, this.f10562j, aVar.f10583a, aVar.f10584b);
                        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] failed copied: %s", aVar.f10588f));
                        break;
                    }
                    C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] success copied: %s", aVar.f10588f));
                    bVar.f10608p.add(aVar);
                    bVar.f10611s++;
                } else {
                    C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] copied failed, src not existed or cannot read: %s", file.toString()));
                }
                i++;
            }
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] update %d files of %d", Long.valueOf(bVar.f10611s), Integer.valueOf(bVar.f10609q.size())));
            if (bVar.f10611s == bVar.f10609q.size()) {
                z = true;
                C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] update result: %b", Boolean.valueOf(z)));
                return z;
            }
        }
        z = false;
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] update result: %b", Boolean.valueOf(z)));
        return z;
    }

    /* renamed from: m */
    private boolean m12148m(AbstractC3551d.C3553b bVar) {
        boolean z;
        if (bVar != null) {
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] verify: sid=%d", Long.valueOf(bVar.f10593a)));
            if (bVar.f10609q.isEmpty()) {
                C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] no diff: sid=%d", Long.valueOf(bVar.f10593a)));
            } else {
                for (int i = 0; i < bVar.f10609q.size(); i++) {
                    AbstractC3551d.C3552a aVar = bVar.f10609q.get(i);
                    String a = C3545a.m12196a(TextUtils.isEmpty(aVar.f10589g) ? aVar.f10588f : aVar.f10589g);
                    if (a == null || !a.equalsIgnoreCase(aVar.f10584b)) {
                        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] not matched: %s!=%s, sid=%d", a, aVar.f10584b, Long.valueOf(bVar.f10593a)));
                    }
                }
            }
            z = true;
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] verify result: %b", Boolean.valueOf(z)));
            return z;
        }
        z = false;
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] verify result: %b", Boolean.valueOf(z)));
        return z;
    }

    /* renamed from: n */
    private boolean m12147n(AbstractC3551d.C3553b bVar) {
        boolean z;
        if (bVar != null) {
            C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] verify package: sid=%d", Long.valueOf(bVar.f10593a)));
            String a = C3545a.m12196a(m12155h(bVar));
            if (a == null) {
                return false;
            }
            z = a.equalsIgnoreCase(bVar.f10596d);
        } else {
            z = false;
        }
        C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] verify result: %b", Boolean.valueOf(z)));
        return z;
    }

    /* renamed from: a */
    public void m12184a() {
        boolean taskStatus;
        AtomicInteger atomUpdateInterval;
        AtomicInteger atomUpdateInterval2;
        AtomicInteger atomUpdateInterval3;
        AtomicInteger atomUpdateInterval4;
        taskStatus = AbstractC6080a.getTaskStatus();
        if (!taskStatus) {
            C3569g.m12123a("Qp.QUM", 1, "[SFU] Plugin Update Task Finish！");
        } else if (!C3517f.m12275i().m12298a(1001).booleanValue()) {
            atomUpdateInterval4 = AbstractC6080a.getAtomUpdateInterval();
            m12179a(atomUpdateInterval4.get());
        } else {
            long j = 0;
            long j2 = this.f10560h.getLong(m12172a(AbstractC3551d.f10578c), 0L);
            long currentTimeMillis = System.currentTimeMillis() - j2;
            if (currentTimeMillis >= 0) {
                j = currentTimeMillis;
            }
            atomUpdateInterval = AbstractC6080a.getAtomUpdateInterval();
            long j3 = atomUpdateInterval.get();
            C3569g.m12123a("Qp.QUM", 2, String.format("[SFU] startSFU last time: %d, interval: %d", Long.valueOf(j2), Long.valueOf(j)));
            atomUpdateInterval2 = AbstractC6080a.getAtomUpdateInterval();
            if (j >= atomUpdateInterval2.get()) {
                m12171b();
            } else {
                atomUpdateInterval3 = AbstractC6080a.getAtomUpdateInterval();
                j3 = atomUpdateInterval3.get() - j;
                C3569g.m12123a("Qp.QUM", 0, "[SFU] next time: " + j3);
            }
            m12179a(j3);
        }
    }

    /* renamed from: a */
    public void m12183a(int i) {
        C3569g.m12121b("Qp.QUM", 2, String.format("[SFU] update error: %d", Integer.valueOf(i)));
        switch (i) {
            case 1:
                File file = new File(m12167c());
                if (file.exists()) {
                    file.delete();
                    break;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
                m12166c(i);
                break;
        }
        m12170b(1);
    }

    /* renamed from: a */
    public void m12181a(int i, Object obj) {
        String str;
        try {
            JSONObject jSONObject = (JSONObject) obj;
            StringBuilder sb = new StringBuilder();
            sb.append("[SFU] rcv : ");
            sb.append(obj);
            boolean z = false;
            C3569g.m12123a("Qp.QUM", 0, sb.toString());
            if (jSONObject != null) {
                int optInt = jSONObject.optInt("st");
                this.f10562j = Integer.valueOf(jSONObject.optString("tsi")).intValue();
                m12174a("0X80078B8", optInt, this.f10562j, "", "");
                if (optInt == 0) {
                    int optInt2 = jSONObject.optInt("sc");
                    int optInt3 = jSONObject.optInt("fi");
                    int optInt4 = jSONObject.optInt("fv");
                    String str2 = (String) jSONObject.opt("fh");
                    String str3 = (String) jSONObject.opt("fu");
                    int optInt5 = jSONObject.optInt("zf");
                    boolean z2 = optInt5 == 1;
                    int a = m12180a(optInt4, str2);
                    int i2 = 5;
                    C3569g.m12123a("Qp.QUM", 1, String.format("[SFU] resp: cmd=%d, status=%d, fileid=%d, fileversion=%d, md5=%s, url=%s, zipped: %d", Integer.valueOf(optInt2), Integer.valueOf(optInt), Integer.valueOf(optInt3), Integer.valueOf(optInt4), str2, str3, Integer.valueOf(optInt5)));
                    if (a == 0) {
                        m12174a("0X80078AB", optInt3, this.f10562j, "", "");
                        C3569g.m12123a("Qp.QUM", 1, String.format("Need to update config file, fileid=%d", Integer.valueOf(optInt3)));
                        z = m12177a(new C3550c(1, optInt3, m12162e(), m12172a(AbstractC3551d.f10576a), str3, str2, optInt4, z2, 0, System.currentTimeMillis(), 1));
                    } else if (a != 1) {
                        str = "[SFU] NO Need UPDATE";
                    } else if (this.f10561i.m12193a(new File(m12167c()).toString())) {
                        if (this.f10561i.m12195a().isEmpty()) {
                            i2 = 16;
                        }
                        m12170b(i2);
                        z = true;
                    }
                } else {
                    str = String.format("[SFU] Server replied with error, status=%d", Integer.valueOf(optInt));
                }
                C3569g.m12123a("Qp.QUM", 1, str);
            }
            if (!z) {
                m12170b(17);
            }
        } catch (Exception e) {
            e.printStackTrace();
            m12170b(17);
        }
    }

    /* renamed from: a */
    public void m12179a(long j) {
        C3517f.m12275i().m12285c().postDelayed(new RunnableC3548a(), j);
    }

    /* renamed from: a */
    public void m12178a(C3495c cVar) {
        Handler handler = this.f10554b;
        if (handler != null) {
            handler.obtainMessage(1052688, cVar).sendToTarget();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1052688) {
            return false;
        }
        m12169b((C3495c) message.obj);
        return false;
    }
}
