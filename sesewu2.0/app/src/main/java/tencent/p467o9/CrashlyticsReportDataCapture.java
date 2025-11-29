package tencent.p467o9;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame;
import tencent.p529q9.C4532b0;
import tencent.p529q9.CrashlyticsReport;
import tencent.p583s1.outline;
import tencent.p777y9.StackTraceTrimmingStrategy;
import tencent.p777y9.TrimmedThrowableData;

/* renamed from: tencent.o9.d0 */
/* loaded from: classes.dex */
public class CrashlyticsReportDataCapture {

    /* renamed from: e */
    public static final Map<String, Integer> f16226e;

    /* renamed from: f */
    public static final String f16227f = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.2.9");

    /* renamed from: a */
    public final Context f16228a;

    /* renamed from: b */
    public final IdManager f16229b;

    /* renamed from: c */
    public final AppData f16230c;

    /* renamed from: d */
    public final StackTraceTrimmingStrategy f16231d;

    static {
        HashMap hashMap = new HashMap();
        f16226e = hashMap;
        outline.m3622i0(5, hashMap, "armeabi", 6, "armeabi-v7a", 9, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
    }

    public CrashlyticsReportDataCapture(Context context, IdManager k0Var, AppData hVar, StackTraceTrimmingStrategy dVar) {
        this.f16228a = context;
        this.f16229b = k0Var;
        this.f16230c = hVar;
        this.f16231d = dVar;
    }

    /* renamed from: a */
    public final C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a> m5426a() {
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a[] aVarArr = new CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a[1];
        Long l = 0L;
        Long l2 = 0L;
        String str = this.f16230c.f16250d;
        Objects.requireNonNull(str, "Null name");
        String str2 = this.f16230c.f16248b;
        String str3 = l == null ? " baseAddress" : "";
        if (l2 == null) {
            str3 = outline.m3662D(str3, " size");
        }
        if (str3.isEmpty()) {
            aVarArr[0] = new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage(l.longValue(), l2.longValue(), str, str2, null);
            return new C4532b0<>(Arrays.asList(aVarArr));
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str3));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p529q9.CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c m5425b(int r14) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p467o9.CrashlyticsReportDataCapture.m5425b(int):tencent.q9.a0$e$d$c");
    }

    /* renamed from: c */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b m5424c(TrimmedThrowableData eVar, int i, int i2, int i3) {
        String str = eVar.f26430b;
        String str2 = eVar.f26429a;
        StackTraceElement[] stackTraceElementArr = eVar.f26431c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        TrimmedThrowableData eVar2 = eVar.f26432d;
        if (i3 >= i2) {
            TrimmedThrowableData eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.f26432d;
                i4++;
            }
        }
        CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar = null;
        Objects.requireNonNull(str, "Null type");
        C4532b0 b0Var = new C4532b0(m5423d(stackTraceElementArr, i));
        Integer valueOf = Integer.valueOf(i4);
        if (eVar2 != null && i4 == 0) {
            bVar = m5424c(eVar2, i, i2, i3 + 1);
        }
        String str3 = valueOf == null ? " overflowCount" : "";
        if (str3.isEmpty()) {
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception(str, str2, b0Var, bVar, valueOf.intValue(), null);
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str3));
    }

    /* renamed from: d */
    public final C4532b0<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a> m5423d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.C4556b bVar = new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.C4556b();
            bVar.f18021e = Integer.valueOf(i);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            bVar.f18017a = Long.valueOf(max);
            Objects.requireNonNull(str, "Null symbol");
            bVar.f18018b = str;
            bVar.f18019c = fileName;
            bVar.f18020d = Long.valueOf(j);
            arrayList.add(bVar.m4607a());
        }
        return new C4532b0<>(arrayList);
    }

    /* renamed from: e */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c m5422e() {
        Long l = 0L;
        String str = l == null ? " address" : "";
        if (str.isEmpty()) {
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal("0", "0", l.longValue(), null);
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
    }

    /* renamed from: f */
    public final CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d m5421f(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        String name = thread.getName();
        Objects.requireNonNull(name, "Null name");
        Integer valueOf = Integer.valueOf(i);
        C4532b0 b0Var = new C4532b0(m5423d(stackTraceElementArr, i));
        String str = valueOf == null ? " importance" : "";
        if (str.isEmpty()) {
            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread(name, valueOf.intValue(), b0Var, null);
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
    }
}
