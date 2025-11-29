package com.niming.weipa.utils;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.App;
import com.niming.weipa.C4805a;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.work.UploadLogWork;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p315io.FilesKt;
import kotlin.text.StringsKt;
import okhttp3.C6410ab;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CustomizedExceptionHandler.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \n*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m3936d2 = {"Lcom/niming/weipa/utils/CustomizedExceptionHandler;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "()V", "FORMAT", "Ljava/text/SimpleDateFormat;", "localPath", "", "mClient", "Lokhttp3/OkHttpClient;", "mDir", "kotlin.jvm.PlatformType", "mExecutor", "Ljava/util/concurrent/ExecutorService;", "mFilename", "mGson", "Lcom/google/gson/Gson;", "mUserInfo", "Lcom/niming/weipa/model/UserInfo2;", "checkAndSend", "", "uncaughtException", "t", "Ljava/lang/Thread;", "e", "", "writeToFile", "currentStacktrace", "CrashReportResult", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.l  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class CustomizedExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: c */
    private final String f29151c;

    /* renamed from: e */
    private final String f29153e;

    /* renamed from: a */
    private final SimpleDateFormat f29149a = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");

    /* renamed from: b */
    private final UserInfo2 f29150b = (UserInfo2) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26849e, (Class<Object>) UserInfo2.class);

    /* renamed from: d */
    private final String f29152d = "Crash_Reports";

    /* renamed from: f */
    private final Gson f29154f = new Gson();

    /* renamed from: g */
    private final ExecutorService f29155g = Executors.newSingleThreadExecutor();

    /* renamed from: h */
    private final OkHttpClient f29156h = new OkHttpClient();

    public CustomizedExceptionHandler() {
        App app = App.f26814a;
        Intrinsics.checkExpressionValueIsNotNull(app, "App.instance");
        File filesDir = app.getFilesDir();
        Intrinsics.checkExpressionValueIsNotNull(filesDir, "App.instance.filesDir");
        this.f29151c = filesDir.getAbsolutePath();
        this.f29153e = this.f29151c + '/' + this.f29152d;
        this.f29155g.execute(new Runnable() { // from class: com.niming.weipa.utils.l.1
            @Override // java.lang.Runnable
            public final void run() {
                CustomizedExceptionHandler.this.m6424a();
            }
        });
        this.f29155g.execute(new Runnable() { // from class: com.niming.weipa.utils.l.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Data a = new Data.C1116a().m30911a("file_name", CustomizedExceptionHandler.this.f29153e).m30918a();
                    Intrinsics.checkExpressionValueIsNotNull(a, "Data.Builder().putString…name\", localPath).build()");
                    OneTimeWorkRequest e = new OneTimeWorkRequest.C1118a(UploadLogWork.class).m30486a(new Constraints.C1114a().m30952a(NetworkType.CONNECTED).m30955a()).m30485a(a).m30477e();
                    Intrinsics.checkExpressionValueIsNotNull(e, "OneTimeWorkRequest.Build…                 .build()");
                    WorkManager.m30518a().m30515a((WorkRequest) e);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NotNull Thread t, @NotNull Throwable e) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        Intrinsics.checkParameterIsNotNull(e, "e");
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            StringBuilder sb = new StringBuilder();
            sb.append("************* Log Head ****************\nnickname      :");
            UserInfo2 userInfo2 = this.f29150b;
            if (userInfo2 == null) {
                Intrinsics.throwNpe();
            }
            sb.append(userInfo2.getNick());
            sb.append("\nid      :");
            sb.append(this.f29150b.getCode());
            sb.append("\nname      :");
            sb.append(this.f29150b.getNick());
            sb.append("\nvip_expire      :");
            sb.append(this.f29150b.getIs_vip());
            sb.append("\nTime Of Crash      : ");
            sb.append(this.f29149a.format(new Date(System.currentTimeMillis())));
            sb.append("\nDevice Manufacturer: ");
            sb.append(Build.MANUFACTURER);
            sb.append("\nDevice Model       : ");
            sb.append(Build.MODEL);
            sb.append("\nAndroid Version    : ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("\nAndroid SDK        : ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("\nApp VersionName    : ");
            sb.append(C4805a.f26830f);
            sb.append("\nApp VersionCode    : ");
            sb.append(5);
            sb.append("\n************* Log Head ****************\n\n");
            String sb2 = sb.toString();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(sb2);
            stringBuffer.append(stringWriter.toString());
            printWriter.close();
            if (this.f29153e != null) {
                String stringBuffer2 = stringBuffer.toString();
                Intrinsics.checkExpressionValueIsNotNull(stringBuffer2, "sb.toString()");
                m6422a(stringBuffer2);
            }
        } catch (Throwable th) {
            Log.e(InternalFrame.f15448a, "--appear error: " + th.getLocalizedMessage());
        }
    }

    /* renamed from: a */
    private final void m6422a(String str) {
        try {
            File file = new File(this.f29151c);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(this.f29153e);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FilesKt.writeText$default(file2, str, null, 2, null);
        } catch (Exception e) {
            Log.e("----ExceptionHandler", e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6424a() {
        try {
            File file = new File(this.f29153e);
            if (file.exists()) {
                String readText$default = FilesKt.readText$default(file, null, 1, null);
                if (readText$default == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                } else if (!TextUtils.isEmpty(StringsKt.trim((CharSequence) readText$default).toString())) {
                    FormBody a = new FormBody.C6511a().m1075a("chat_id", "-441545353").m1075a(MimeTypes.f18429c, readText$default).m1076a();
                    Intrinsics.checkExpressionValueIsNotNull(a, "FormBody.Builder().add(\"….add(\"text\", msg).build()");
                    this.f29156h.mo908a(new C6410ab.C6411a().m1878a("https://api.telegram.org/bot743083118:AAFcQa9POAvUhMcS2_AGFR6BKBf_nj_vGbE/sendMessage").m1876a("POST", a).m1864d()).mo1744b();
                }
            }
        } catch (Exception e) {
            CommonExt.m6457a("--appera error: " + e.getMessage());
        }
    }

    /* compiled from: CustomizedExceptionHandler.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, m3936d2 = {"Lcom/niming/weipa/utils/CustomizedExceptionHandler$CrashReportResult;", "", "ok", "", "(Z)V", "getOk", "()Z", "setOk", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.l$a */
    /* loaded from: classes2.dex */
    public static final class C5517a {

        /* renamed from: a */
        private boolean f29159a;

        @NotNull
        /* renamed from: a */
        public static /* synthetic */ C5517a m6419a(C5517a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = aVar.f29159a;
            }
            return aVar.m6416b(z);
        }

        @NotNull
        /* renamed from: b */
        public final C5517a m6416b(boolean z) {
            return new C5517a(z);
        }

        /* renamed from: b */
        public final boolean m6417b() {
            return this.f29159a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof C5517a) {
                    if (this.f29159a == ((C5517a) obj).f29159a) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            boolean z = this.f29159a;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "CrashReportResult(ok=" + this.f29159a + ")";
        }

        public C5517a(boolean z) {
            this.f29159a = z;
        }

        /* renamed from: a */
        public final void m6418a(boolean z) {
            this.f29159a = z;
        }

        /* renamed from: a */
        public final boolean m6420a() {
            return this.f29159a;
        }
    }
}
