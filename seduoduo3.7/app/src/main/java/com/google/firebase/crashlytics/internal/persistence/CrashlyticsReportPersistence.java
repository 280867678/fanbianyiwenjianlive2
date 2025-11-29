package com.google.firebase.crashlytics.internal.persistence;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.ImmutableList;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class CrashlyticsReportPersistence {

    /* renamed from: a */
    public static final Charset f27311a = Charset.forName("UTF-8");

    /* renamed from: b */
    public static final int f27312b = 15;

    /* renamed from: c */
    public static final CrashlyticsReportJsonTransform f27313c = new CrashlyticsReportJsonTransform();

    /* renamed from: d */
    public static final Comparator<? super File> f27314d = CrashlyticsReportPersistence$$Lambda$5.m15826a();

    /* renamed from: e */
    public static final FilenameFilter f27315e = CrashlyticsReportPersistence$$Lambda$6.m15825a();
    @NonNull

    /* renamed from: f */
    public final AtomicInteger f27316f = new AtomicInteger(0);
    @NonNull

    /* renamed from: g */
    public final File f27317g;
    @NonNull

    /* renamed from: h */
    public final File f27318h;
    @NonNull

    /* renamed from: i */
    public final File f27319i;
    @NonNull

    /* renamed from: j */
    public final File f27320j;
    @NonNull

    /* renamed from: k */
    public final SettingsDataProvider f27321k;

    public CrashlyticsReportPersistence(@NonNull File file, @NonNull SettingsDataProvider settingsDataProvider) {
        File file2 = new File(file, "report-persistence");
        this.f27317g = new File(file2, "sessions");
        this.f27318h = new File(file2, "priority-reports");
        this.f27319i = new File(file2, "reports");
        this.f27320j = new File(file2, "native-reports");
        this.f27321k = settingsDataProvider;
    }

    /* renamed from: e */
    public static boolean m15831e(@NonNull String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* renamed from: a */
    public void m15865a(@NonNull CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.Session j = crashlyticsReport.mo16143j();
        if (j == null) {
            Logger.m16548a().m16546a("Could not get session for report");
            return;
        }
        String h = j.mo16104h();
        try {
            File d = m15833d(h);
            m15840c(d);
            m15834d(new File(d, "report"), f27313c.m15929a(crashlyticsReport));
        } catch (IOException e) {
            Logger a = Logger.m16548a();
            a.m16545a("Could not persist report for session " + h, e);
        }
    }

    @NonNull
    /* renamed from: d */
    public List<CrashlyticsReportWithSessionId> m15836d() {
        List<File> c = m15841c();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(c.size());
        for (File file : m15841c()) {
            try {
                arrayList.add(CrashlyticsReportWithSessionId.m16300a(f27313c.m15926b(m15835d(file)), file.getName()));
            } catch (IOException e) {
                Logger a = Logger.m16548a();
                a.m16545a("Could not load report file " + file + "; deleting", e);
                file.delete();
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static void m15832e(@Nullable File file) {
        if (file != null) {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    m15832e(file2);
                }
            }
            file.delete();
        }
    }

    /* renamed from: b */
    public void m15847b() {
        for (File file : m15841c()) {
            file.delete();
        }
    }

    @NonNull
    /* renamed from: c */
    public final List<File> m15841c() {
        return m15842b(m15848a(m15864a(this.f27318h), m15864a(this.f27320j)), m15864a(this.f27319i));
    }

    /* renamed from: b */
    public void m15843b(String str) {
        FilenameFilter a = CrashlyticsReportPersistence$$Lambda$1.m15830a(str);
        for (File file : m15848a(m15857a(this.f27318h, a), m15857a(this.f27320j, a), m15857a(this.f27319i, a))) {
            file.delete();
        }
    }

    @NonNull
    /* renamed from: c */
    public static String m15837c(@NonNull String str) {
        return str.substring(0, f27312b);
    }

    /* renamed from: a */
    public void m15866a(@NonNull CrashlyticsReport.Session.Event event, @NonNull String str, boolean z) {
        int i = this.f27321k.getSettings().mo15668b().f27450a;
        File d = m15833d(str);
        try {
            m15834d(new File(d, m15867a(this.f27316f.getAndIncrement(), z)), f27313c.m15930a(event));
        } catch (IOException e) {
            Logger a = Logger.m16548a();
            a.m16545a("Could not persist event for session " + str, e);
        }
        m15863a(d, i);
    }

    /* renamed from: c */
    public static int m15839c(@NonNull File file, @NonNull File file2) {
        return m15837c(file.getName()).compareTo(m15837c(file2.getName()));
    }

    @NonNull
    /* renamed from: d */
    public final File m15833d(@NonNull String str) {
        return new File(this.f27317g, str);
    }

    /* renamed from: d */
    public static void m15834d(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f27311a);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    @NonNull
    /* renamed from: b */
    public static List<File> m15842b(@NonNull List<File>... listArr) {
        for (List<File> list : listArr) {
            Collections.sort(list, f27314d);
        }
        return m15848a(listArr);
    }

    @NonNull
    /* renamed from: c */
    public static File m15840c(@NonNull File file) throws IOException {
        if (m15846b(file)) {
            return file;
        }
        throw new IOException("Could not create directory " + file);
    }

    @NonNull
    /* renamed from: d */
    public static String m15835d(@NonNull File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), f27311a);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
    }

    /* renamed from: b */
    public static boolean m15844b(@NonNull File file, @NonNull String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* renamed from: b */
    public static boolean m15846b(@NonNull File file) {
        return file.exists() || file.mkdirs();
    }

    /* renamed from: a */
    public void m15850a(@NonNull String str, @NonNull String str2) {
        try {
            m15834d(new File(m15833d(str2), "user"), str);
        } catch (IOException e) {
            Logger a = Logger.m16548a();
            a.m16545a("Could not persist user ID for session " + str2, e);
        }
    }

    /* renamed from: a */
    public void m15854a(@Nullable String str, long j) {
        for (File file : m15855a(str)) {
            m15862a(file, j);
            m15832e(file);
        }
        m15868a();
    }

    /* renamed from: a */
    public void m15853a(@NonNull String str, @NonNull CrashlyticsReport.FilesPayload filesPayload) {
        m15860a(new File(m15833d(str), "report"), this.f27320j, filesPayload, str);
    }

    @NonNull
    /* renamed from: a */
    public final List<File> m15855a(@Nullable String str) {
        List<File> a = m15858a(this.f27317g, CrashlyticsReportPersistence$$Lambda$2.m15829a(str));
        Collections.sort(a, f27314d);
        if (a.size() <= 8) {
            return a;
        }
        for (File file : a.subList(8, a.size())) {
            m15832e(file);
        }
        return a.subList(0, 8);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m15852a(String str, File file) {
        return file.isDirectory() && !file.getName().equals(str);
    }

    /* renamed from: a */
    public final void m15868a() {
        int i = this.f27321k.getSettings().mo15668b().f27451b;
        List<File> c = m15841c();
        int size = c.size();
        if (size > i) {
            for (File file : c.subList(i, size)) {
                file.delete();
            }
        }
    }

    /* renamed from: a */
    public final void m15862a(@NonNull File file, long j) {
        boolean z;
        List<File> a = m15857a(file, f27315e);
        if (!a.isEmpty()) {
            Collections.sort(a);
            ArrayList arrayList = new ArrayList();
            loop0: while (true) {
                z = false;
                for (File file2 : a) {
                    try {
                        arrayList.add(f27313c.m15928a(m15835d(file2)));
                    } catch (IOException e) {
                        Logger a2 = Logger.m16548a();
                        a2.m16545a("Could not add event to report for " + file2, e);
                    }
                    if (z || m15831e(file2.getName())) {
                        z = true;
                    }
                }
            }
            String str = null;
            File file3 = new File(file, "user");
            if (file3.isFile()) {
                try {
                    str = m15835d(file3);
                } catch (IOException e2) {
                    Logger a3 = Logger.m16548a();
                    a3.m16545a("Could not read user ID file in " + file.getName(), e2);
                }
            }
            m15859a(new File(file, "report"), z ? this.f27318h : this.f27319i, arrayList, j, z, str);
        }
    }

    /* renamed from: a */
    public static void m15860a(@NonNull File file, @NonNull File file2, @NonNull CrashlyticsReport.FilesPayload filesPayload, @NonNull String str) {
        try {
            CrashlyticsReport a = f27313c.m15926b(m15835d(file)).m16153a(filesPayload);
            m15840c(file2);
            m15834d(new File(file2, str), f27313c.m15929a(a));
        } catch (IOException e) {
            Logger a2 = Logger.m16548a();
            a2.m16545a("Could not synthesize final native report file for " + file, e);
        }
    }

    /* renamed from: a */
    public static void m15859a(@NonNull File file, @NonNull File file2, @NonNull List<CrashlyticsReport.Session.Event> list, long j, boolean z, @Nullable String str) {
        try {
            CrashlyticsReport a = f27313c.m15926b(m15835d(file)).m16154a(j, z, str).m16152a(ImmutableList.m15934a(list));
            CrashlyticsReport.Session j2 = a.mo16143j();
            if (j2 != null) {
                m15840c(file2);
                m15834d(new File(file2, j2.mo16104h()), f27313c.m15929a(a));
            }
        } catch (IOException e) {
            Logger a2 = Logger.m16548a();
            a2.m16545a("Could not synthesize final report file for " + file, e);
        }
    }

    @NonNull
    /* renamed from: a */
    public static List<File> m15848a(@NonNull List<File>... listArr) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (List<File> list : listArr) {
            i += list.size();
        }
        arrayList.ensureCapacity(i);
        for (List<File> list2 : listArr) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: a */
    public static String m15867a(int i, boolean z) {
        String format = String.format(Locale.US, "%010d", Integer.valueOf(i));
        String str = z ? "_" : "";
        return "event" + format + str;
    }

    /* renamed from: a */
    public static int m15863a(@NonNull File file, int i) {
        List<File> a = m15857a(file, CrashlyticsReportPersistence$$Lambda$3.m15828a());
        Collections.sort(a, CrashlyticsReportPersistence$$Lambda$4.m15827a());
        return m15849a(a, i);
    }

    @NonNull
    /* renamed from: a */
    public static List<File> m15864a(@NonNull File file) {
        return m15858a(file, (FileFilter) null);
    }

    @NonNull
    /* renamed from: a */
    public static List<File> m15857a(@NonNull File file, @Nullable FilenameFilter filenameFilter) {
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] listFiles = filenameFilter == null ? file.listFiles() : file.listFiles(filenameFilter);
        return listFiles != null ? Arrays.asList(listFiles) : Collections.emptyList();
    }

    @NonNull
    /* renamed from: a */
    public static List<File> m15858a(@NonNull File file, @Nullable FileFilter fileFilter) {
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] listFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        return listFiles != null ? Arrays.asList(listFiles) : Collections.emptyList();
    }

    /* renamed from: a */
    public static int m15849a(List<File> list, int i) {
        int size = list.size();
        for (File file : list) {
            if (size <= i) {
                return size;
            }
            m15832e(file);
            size--;
        }
        return size;
    }
}
