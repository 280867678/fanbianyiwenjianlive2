package com.crashlytics.android.core;

import android.content.Context;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.File;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.core.ab */
/* loaded from: classes2.dex */
public class C4187ab {

    /* renamed from: a */
    static final int f12267a = 65536;

    /* renamed from: b */
    private static final String f12268b = "com.crashlytics.CollectCustomLogs";

    /* renamed from: c */
    private static final String f12269c = ".temp";

    /* renamed from: d */
    private static final String f12270d = "crashlytics-userlog-";

    /* renamed from: e */
    private static final C4190b f12271e = new C4190b();

    /* renamed from: f */
    private final Context f12272f;

    /* renamed from: g */
    private final AbstractC4189a f12273g;

    /* renamed from: h */
    private AbstractC4311z f12274h;

    /* renamed from: com.crashlytics.android.core.ab$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4189a {
        /* renamed from: a */
        File mo56334a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4187ab(Context context, AbstractC4189a aVar) {
        this(context, aVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4187ab(Context context, AbstractC4189a aVar, String str) {
        this.f12272f = context;
        this.f12273g = aVar;
        this.f12274h = f12271e;
        m56592a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m56592a(String str) {
        this.f12274h.mo56241c();
        this.f12274h = f12271e;
        if (str != null) {
            if (!CommonUtils.m17911a(this.f12272f, f12268b, true)) {
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Preferences requested no custom logs. Aborting log file creation.");
            } else {
                m56593a(m56589b(str), 65536);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56595a(long j, String str) {
        this.f12274h.mo56243a(j, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C4227e m56596a() {
        return this.f12274h.mo56244a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m56590b() {
        return this.f12274h.mo56242b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m56588c() {
        this.f12274h.mo56240d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56591a(Set<String> set) {
        File[] listFiles = this.f12273g.mo56334a().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!set.contains(m56594a(file))) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    void m56593a(File file, int i) {
        this.f12274h = new C4203an(file, i);
    }

    /* renamed from: b */
    private File m56589b(String str) {
        return new File(this.f12273g.mo56334a(), f12270d + str + f12269c);
    }

    /* renamed from: a */
    private String m56594a(File file) {
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(f12269c);
        return lastIndexOf == -1 ? name : name.substring(20, lastIndexOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.crashlytics.android.core.ab$b */
    /* loaded from: classes2.dex */
    public static final class C4190b implements AbstractC4311z {
        @Override // com.crashlytics.android.core.AbstractC4311z
        /* renamed from: a */
        public C4227e mo56244a() {
            return null;
        }

        @Override // com.crashlytics.android.core.AbstractC4311z
        /* renamed from: a */
        public void mo56243a(long j, String str) {
        }

        @Override // com.crashlytics.android.core.AbstractC4311z
        /* renamed from: b */
        public byte[] mo56242b() {
            return null;
        }

        @Override // com.crashlytics.android.core.AbstractC4311z
        /* renamed from: c */
        public void mo56241c() {
        }

        @Override // com.crashlytics.android.core.AbstractC4311z
        /* renamed from: d */
        public void mo56240d() {
        }

        private C4190b() {
        }
    }
}
