package tencent.p622t9;

import androidx.recyclerview.widget.RecyclerView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p093ca.JsonDataEncoderBuilder;
import tencent.p374l9.Logger;
import tencent.p529q9.CrashlyticsReport;
import tencent.p560r9.CrashlyticsReportJsonTransform;
import tencent.p583s1.outline;
import tencent.p684v9.C5853e;
import tencent.p684v9.SettingsDataProvider;

/* renamed from: tencent.t9.e */
/* loaded from: classes.dex */
public class CrashlyticsReportPersistence {

    /* renamed from: d */
    public static final Charset f20581d = Charset.forName("UTF-8");

    /* renamed from: e */
    public static final int f20582e = 15;

    /* renamed from: f */
    public static final CrashlyticsReportJsonTransform f20583f = new CrashlyticsReportJsonTransform();

    /* renamed from: g */
    public static final Comparator<? super File> f20584g = C5438a.f20577a;

    /* renamed from: h */
    public static final FilenameFilter f20585h = C5441d.f20580a;

    /* renamed from: a */
    public final AtomicInteger f20586a = new AtomicInteger(0);

    /* renamed from: b */
    public final FileStore f20587b;

    /* renamed from: c */
    public final SettingsDataProvider f20588c;

    public CrashlyticsReportPersistence(FileStore fVar, SettingsDataProvider fVar2) {
        this.f20587b = fVar;
        this.f20588c = fVar2;
    }

    /* renamed from: e */
    public static String m3356e(File file) {
        byte[] bArr = new byte[RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), f20581d);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* renamed from: f */
    public static void m3355f(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f20581d);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: a */
    public final void m3360a(List<File> list) {
        for (File file : list) {
            file.delete();
        }
    }

    /* renamed from: b */
    public final List<File> m3359b() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f20587b.m3352c());
        arrayList.addAll(this.f20587b.m3353b());
        Comparator<? super File> comparator = f20584g;
        Collections.sort(arrayList, comparator);
        List<File> d = this.f20587b.m3351d();
        Collections.sort(d, comparator);
        arrayList.addAll(d);
        return arrayList;
    }

    /* renamed from: c */
    public SortedSet<String> m3358c() {
        return new TreeSet(FileStore.m3346i(this.f20587b.f20590b.list())).descendingSet();
    }

    /* renamed from: d */
    public void m3357d(CrashlyticsReport.AbstractC4508e.AbstractC4514d dVar, String str, boolean z) {
        int i = ((C5853e) this.f20588c).m2285b().mo1800a().f23665a;
        Objects.requireNonNull(f20583f);
        JsonDataEncoderBuilder dVar2 = (JsonDataEncoderBuilder) CrashlyticsReportJsonTransform.f19731a;
        Objects.requireNonNull(dVar2);
        StringWriter stringWriter = new StringWriter();
        try {
            dVar2.m9384a(dVar, stringWriter);
        } catch (IOException unused) {
        }
        try {
            m3355f(this.f20587b.m3349f(str, outline.m3661E("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f20586a.getAndIncrement())), z ? "_" : "")), stringWriter.toString());
        } catch (IOException e) {
            Logger.f13258a.m7182g("Could not persist event for session " + str, e);
        }
        List<File> i2 = FileStore.m3346i(this.f20587b.m3350e(str).listFiles(C5439b.f20578a));
        Collections.sort(i2, C5440c.f20579a);
        int size = i2.size();
        for (File file : i2) {
            if (size > i) {
                FileStore.m3347h(file);
                size--;
            } else {
                return;
            }
        }
    }
}
