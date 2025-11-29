package com.crashlytics.android.answers;

import android.app.Activity;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes2.dex */
final class SessionEvent {

    /* renamed from: a */
    static final String f12003a = "activity";

    /* renamed from: b */
    static final String f12004b = "sessionId";

    /* renamed from: c */
    static final String f12005c = "installedAt";

    /* renamed from: d */
    static final String f12006d = "exceptionName";

    /* renamed from: e */
    public final C4138an f12007e;

    /* renamed from: f */
    public final long f12008f;

    /* renamed from: g */
    public final Type f12009g;

    /* renamed from: h */
    public final Map<String, String> f12010h;

    /* renamed from: i */
    public final String f12011i;

    /* renamed from: j */
    public final Map<String, Object> f12012j;

    /* renamed from: k */
    public final String f12013k;

    /* renamed from: l */
    public final Map<String, Object> f12014l;

    /* renamed from: m */
    private String f12015m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum Type {
        START,
        RESUME,
        PAUSE,
        STOP,
        CRASH,
        INSTALL,
        CUSTOM,
        PREDEFINED
    }

    /* renamed from: a */
    public static C4123a m56879a(Type type, Activity activity) {
        return new C4123a(type).m56872a(Collections.singletonMap("activity", activity.getClass().getName()));
    }

    /* renamed from: a */
    public static C4123a m56880a(long j) {
        return new C4123a(Type.INSTALL).m56872a(Collections.singletonMap(f12005c, String.valueOf(j)));
    }

    /* renamed from: a */
    public static C4123a m56876a(String str) {
        return new C4123a(Type.CRASH).m56872a(Collections.singletonMap(f12004b, str));
    }

    /* renamed from: a */
    public static C4123a m56875a(String str, String str2) {
        return m56876a(str).m56870b(Collections.singletonMap(f12006d, str2));
    }

    /* renamed from: a */
    public static C4123a m56877a(C4165o oVar) {
        return new C4123a(Type.CUSTOM).m56873a(oVar.m56754a()).m56870b(oVar.m56794b());
    }

    /* renamed from: a */
    public static C4123a m56878a(AbstractC4126ab<?> abVar) {
        return new C4123a(Type.PREDEFINED).m56871b(abVar.mo56724a()).m56869c(abVar.m56860c()).m56870b(abVar.m56794b());
    }

    private SessionEvent(C4138an anVar, long j, Type type, Map<String, String> map, String str, Map<String, Object> map2, String str2, Map<String, Object> map3) {
        this.f12007e = anVar;
        this.f12008f = j;
        this.f12009g = type;
        this.f12010h = map;
        this.f12011i = str;
        this.f12012j = map2;
        this.f12013k = str2;
        this.f12014l = map3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.answers.SessionEvent$a */
    /* loaded from: classes2.dex */
    public static class C4123a {

        /* renamed from: a */
        final Type f12017a;

        /* renamed from: b */
        final long f12018b = System.currentTimeMillis();

        /* renamed from: c */
        Map<String, String> f12019c = null;

        /* renamed from: d */
        String f12020d = null;

        /* renamed from: e */
        Map<String, Object> f12021e = null;

        /* renamed from: f */
        String f12022f = null;

        /* renamed from: g */
        Map<String, Object> f12023g = null;

        public C4123a(Type type) {
            this.f12017a = type;
        }

        /* renamed from: a */
        public C4123a m56872a(Map<String, String> map) {
            this.f12019c = map;
            return this;
        }

        /* renamed from: a */
        public C4123a m56873a(String str) {
            this.f12020d = str;
            return this;
        }

        /* renamed from: b */
        public C4123a m56870b(Map<String, Object> map) {
            this.f12021e = map;
            return this;
        }

        /* renamed from: b */
        public C4123a m56871b(String str) {
            this.f12022f = str;
            return this;
        }

        /* renamed from: c */
        public C4123a m56869c(Map<String, Object> map) {
            this.f12023g = map;
            return this;
        }

        /* renamed from: a */
        public SessionEvent m56874a(C4138an anVar) {
            return new SessionEvent(anVar, this.f12018b, this.f12017a, this.f12019c, this.f12020d, this.f12021e, this.f12022f, this.f12023g);
        }
    }

    public String toString() {
        if (this.f12015m == null) {
            this.f12015m = "[" + getClass().getSimpleName() + ": timestamp=" + this.f12008f + ", type=" + this.f12009g + ", details=" + this.f12010h + ", customType=" + this.f12011i + ", customAttributes=" + this.f12012j + ", predefinedType=" + this.f12013k + ", predefinedAttributes=" + this.f12014l + ", metadata=[" + this.f12007e + "]]";
        }
        return this.f12015m;
    }
}
