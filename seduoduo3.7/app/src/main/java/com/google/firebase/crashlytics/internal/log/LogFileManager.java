package com.google.firebase.crashlytics.internal.log;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.util.Set;

/* loaded from: classes2.dex */
public class LogFileManager {

    /* renamed from: a */
    public static final NoopLogStore f27060a = new NoopLogStore();

    /* renamed from: b */
    public final Context f27061b;

    /* renamed from: c */
    public final DirectoryProvider f27062c;

    /* renamed from: d */
    public FileLogStore f27063d;

    /* loaded from: classes2.dex */
    public interface DirectoryProvider {
        /* renamed from: a */
        File mo16211a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class NoopLogStore implements FileLogStore {
        public NoopLogStore() {
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        /* renamed from: a */
        public void mo16184a() {
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        /* renamed from: a */
        public void mo16183a(long j, String str) {
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        /* renamed from: b */
        public String mo16182b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        /* renamed from: c */
        public byte[] mo16180c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.log.FileLogStore
        /* renamed from: d */
        public void mo16179d() {
        }
    }

    public LogFileManager(Context context, DirectoryProvider directoryProvider) {
        this(context, directoryProvider, null);
    }

    /* renamed from: a */
    public void m16219a(long j, String str) {
        this.f27063d.mo16183a(j, str);
    }

    /* renamed from: b */
    public final void m16213b(String str) {
        this.f27063d.mo16184a();
        this.f27063d = f27060a;
        if (str != null) {
            if (!CommonUtils.m16484a(this.f27061b, "com.crashlytics.CollectCustomLogs", true)) {
                Logger.m16548a().m16546a("Preferences requested no custom logs. Aborting log file creation.");
            } else {
                m16217a(m16216a(str), 65536);
            }
        }
    }

    @Nullable
    /* renamed from: c */
    public String m16212c() {
        return this.f27063d.mo16182b();
    }

    public LogFileManager(Context context, DirectoryProvider directoryProvider, String str) {
        this.f27061b = context;
        this.f27062c = directoryProvider;
        this.f27063d = f27060a;
        m16213b(str);
    }

    /* renamed from: a */
    public void m16220a() {
        this.f27063d.mo16179d();
    }

    /* renamed from: a */
    public void m16215a(Set<String> set) {
        File[] listFiles = this.f27062c.mo16211a().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!set.contains(m16218a(file))) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public void m16217a(File file, int i) {
        this.f27063d = new QueueFileLogStore(file, i);
    }

    /* renamed from: b */
    public byte[] m16214b() {
        return this.f27063d.mo16180c();
    }

    /* renamed from: a */
    public final File m16216a(String str) {
        return new File(this.f27062c.mo16211a(), "crashlytics-userlog-" + str + ".temp");
    }

    /* renamed from: a */
    public final String m16218a(File file) {
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(".temp");
        return lastIndexOf == -1 ? name : name.substring(20, lastIndexOf);
    }
}
