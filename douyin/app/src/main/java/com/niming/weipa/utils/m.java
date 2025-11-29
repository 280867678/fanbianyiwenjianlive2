package com.niming.weipa.utils;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.NetworkType;
import androidx.work.b;
import androidx.work.d;
import androidx.work.k;
import androidx.work.q;
import androidx.work.s;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.gson.e;
import com.niming.framework.basedb.h;
import com.niming.weipa.App;
import com.niming.weipa.model.UserInfo2;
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
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.b0;
import okhttp3.s;
import okhttp3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CustomizedExceptionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \n*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/niming/weipa/utils/CustomizedExceptionHandler;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "()V", "FORMAT", "Ljava/text/SimpleDateFormat;", "localPath", "", "mClient", "Lokhttp3/OkHttpClient;", "mDir", "kotlin.jvm.PlatformType", "mExecutor", "Ljava/util/concurrent/ExecutorService;", "mFilename", "mGson", "Lcom/google/gson/Gson;", "mUserInfo", "Lcom/niming/weipa/model/UserInfo2;", "checkAndSend", "", "uncaughtException", "t", "Ljava/lang/Thread;", "e", "", "writeToFile", "currentStacktrace", "CrashReportResult", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class m implements Thread.UncaughtExceptionHandler {

    /* renamed from: c  reason: collision with root package name */
    private final String f9319c;
    private final String e;

    /* renamed from: a  reason: collision with root package name */
    private final SimpleDateFormat f9317a = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");

    /* renamed from: b  reason: collision with root package name */
    private final UserInfo2 f9318b = (UserInfo2) h.a().a(com.niming.weipa.b.a.e, (Class<Object>) UserInfo2.class);

    /* renamed from: d  reason: collision with root package name */
    private final String f9320d = "Crash_Reports";
    private final e f = new e();
    private final ExecutorService g = Executors.newSingleThreadExecutor();
    private final z h = new z();

    /* compiled from: CustomizedExceptionHandler.kt */
    /* loaded from: classes2.dex */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.this.a();
        }
    }

    /* compiled from: CustomizedExceptionHandler.kt */
    /* loaded from: classes2.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                d a2 = new d.a().a("file_name", m.this.e).a();
                Intrinsics.checkExpressionValueIsNotNull(a2, "Data.Builder().putString…name\", localPath).build()");
                k a3 = new k.a(UploadLogWork.class).a(new b.a().a(NetworkType.CONNECTED).a()).a(a2).a();
                Intrinsics.checkExpressionValueIsNotNull(a3, "OneTimeWorkRequest.Build…                 .build()");
                q.e().a((s) a3);
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: CustomizedExceptionHandler.kt */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private boolean f9321a;

        public c(boolean z) {
            this.f9321a = z;
        }

        public static /* synthetic */ c a(c cVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = cVar.f9321a;
            }
            return cVar.a(z);
        }

        @NotNull
        public final c a(boolean z) {
            return new c(z);
        }

        public final boolean a() {
            return this.f9321a;
        }

        public final boolean b() {
            return this.f9321a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof c) {
                    if (this.f9321a == ((c) obj).f9321a) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            boolean z = this.f9321a;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "CrashReportResult(ok=" + this.f9321a + ")";
        }

        public final void b(boolean z) {
            this.f9321a = z;
        }
    }

    public m() {
        App app = App.u0;
        Intrinsics.checkExpressionValueIsNotNull(app, "App.instance");
        File filesDir = app.getFilesDir();
        Intrinsics.checkExpressionValueIsNotNull(filesDir, "App.instance.filesDir");
        this.f9319c = filesDir.getAbsolutePath();
        this.e = this.f9319c + '/' + this.f9320d;
        this.g.execute(new a());
        this.g.execute(new b());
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
            UserInfo2 userInfo2 = this.f9318b;
            if (userInfo2 == null) {
                Intrinsics.throwNpe();
            }
            sb.append(userInfo2.getNick());
            sb.append("\nid      :");
            sb.append(this.f9318b.getCode());
            sb.append("\nname      :");
            sb.append(this.f9318b.getNick());
            sb.append("\nvip_expire      :");
            sb.append(this.f9318b.getIs_vip());
            sb.append("\nTime Of Crash      : ");
            sb.append(this.f9317a.format(new Date(System.currentTimeMillis())));
            sb.append("\nDevice Manufacturer: ");
            sb.append(Build.MANUFACTURER);
            sb.append("\nDevice Model       : ");
            sb.append(Build.MODEL);
            sb.append("\nAndroid Version    : ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("\nAndroid SDK        : ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("\nApp VersionName    : ");
            sb.append(com.niming.weipa.a.f);
            sb.append("\nApp VersionCode    : ");
            sb.append(14);
            sb.append("\n************* Log Head ****************\n\n");
            String sb2 = sb.toString();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(sb2);
            stringBuffer.append(stringWriter.toString());
            printWriter.close();
            if (this.e != null) {
                String stringBuffer2 = stringBuffer.toString();
                Intrinsics.checkExpressionValueIsNotNull(stringBuffer2, "sb.toString()");
                a(stringBuffer2);
            }
        } catch (Throwable th) {
            Log.e(InternalFrame.s0, "--appear error: " + th.getLocalizedMessage());
        }
    }

    private final void a(String str) {
        try {
            File file = new File(this.f9319c);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(this.e);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FilesKt__FileReadWriteKt.writeText$default(file2, str, null, 2, null);
        } catch (Exception e) {
            Log.e("----ExceptionHandler", e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        String readText$default;
        CharSequence trim;
        try {
            File file = new File(this.e);
            if (file.exists()) {
                readText$default = FilesKt__FileReadWriteKt.readText$default(file, null, 1, null);
                if (readText$default != null) {
                    trim = StringsKt__StringsKt.trim((CharSequence) readText$default);
                    if (!TextUtils.isEmpty(trim.toString())) {
                        s.a a2 = new s.a().a("chat_id", "-441545353");
                        okhttp3.s a3 = a2.a("text", "抖阴:" + readText$default).a();
                        Intrinsics.checkExpressionValueIsNotNull(a3, "FormBody.Builder().add(\"…text\", \"抖阴:$msg\").build()");
                        this.h.a(new b0.a().b("https://api.telegram.org/bot743083118:AAFcQa9POAvUhMcS2_AGFR6BKBf_nj_vGbE/sendMessage").a("POST", a3).a()).b();
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        } catch (Exception e) {
            j.a("--appera error: " + e.getMessage());
        }
    }
}
