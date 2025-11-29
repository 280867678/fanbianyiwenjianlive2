package p063c.p064a.p073b.p074a.p075a;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* renamed from: c.a.b.a.a.a */
/* loaded from: classes.dex */
public class C1394a {

    /* renamed from: a */
    private static final EnumC1402d f6497a = EnumC1402d.WARN;

    /* renamed from: b */
    private static final AbstractC1401c f6498b = new C1398d(null);

    /* renamed from: d */
    private EnumC1402d f6500d;

    /* renamed from: h */
    private String f6504h;

    /* renamed from: i */
    private boolean f6505i;

    /* renamed from: c */
    private boolean f6499c = true;

    /* renamed from: e */
    private AbstractC1401c f6501e = f6498b;

    /* renamed from: f */
    private ArrayList<AbstractC1401c> f6502f = new ArrayList<>();

    /* renamed from: g */
    private C1397c f6503g = new C1397c(this, null);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.b.a.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1395a {

        /* renamed from: a */
        static final /* synthetic */ int[] f6506a;

        static {
            int[] iArr = new int[EnumC1402d.values().length];
            f6506a = iArr;
            try {
                iArr[EnumC1402d.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6506a[EnumC1402d.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6506a[EnumC1402d.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6506a[EnumC1402d.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.a.a$b */
    /* loaded from: classes.dex */
    public static class C1396b implements AbstractC1401c {

        /* renamed from: a */
        private AbstractC1401c f6507a;

        /* renamed from: b */
        private boolean f6508b;

        /* renamed from: c */
        private SimpleDateFormat f6509c;

        private C1396b(AbstractC1401c abstractC1401c, boolean z) {
            this.f6507a = abstractC1401c;
            this.f6508b = z;
            if (z) {
                this.f6509c = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss:SSS");
            }
        }

        /* synthetic */ C1396b(AbstractC1401c abstractC1401c, boolean z, C1395a c1395a) {
            this(abstractC1401c, z);
        }

        /* renamed from: b */
        private String m20809b() {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            for (int i = 1; i < stackTrace.length; i++) {
                if (!stackTrace[i].getClassName().startsWith("com.alibaba.sdk.android.logger")) {
                    return "(" + stackTrace[i].getFileName() + ":" + stackTrace[i].getLineNumber() + ")";
                }
            }
            return "";
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1401c
        /* renamed from: a */
        public void mo20807a(EnumC1402d enumC1402d, String str, String str2) {
            if (this.f6508b) {
                str2 = "[" + this.f6509c.format(new Date()) + "]" + str2 + m20809b();
            }
            this.f6507a.mo20807a(enumC1402d, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.a.a$c */
    /* loaded from: classes.dex */
    public class C1397c implements AbstractC1401c {
        private C1397c() {
            C1394a.this = r1;
        }

        /* synthetic */ C1397c(C1394a c1394a, C1395a c1395a) {
            this();
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1401c
        /* renamed from: a */
        public void mo20807a(EnumC1402d enumC1402d, String str, String str2) {
            if (C1394a.this.m20813d(enumC1402d) && C1394a.this.f6501e != null) {
                try {
                    C1394a.this.f6501e.mo20807a(enumC1402d, str, str2);
                } catch (Throwable unused) {
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C1394a.this.f6502f);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((AbstractC1401c) it.next()).mo20807a(enumC1402d, str, str2);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* renamed from: c.a.b.a.a.a$d */
    /* loaded from: classes.dex */
    private static class C1398d implements AbstractC1401c {
        private C1398d() {
        }

        /* synthetic */ C1398d(C1395a c1395a) {
            this();
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1401c
        /* renamed from: a */
        public void mo20807a(EnumC1402d enumC1402d, String str, String str2) {
            int i = C1395a.f6506a[enumC1402d.ordinal()];
            if (i == 1) {
                Log.d(str, str2);
            } else if (i == 2) {
                Log.i(str, str2);
            } else if (i == 3) {
                Log.w(str, str2);
            } else if (i != 4) {
            } else {
                Log.e(str, str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.a.a$e */
    /* loaded from: classes.dex */
    public static class C1399e implements AbstractC1400b {

        /* renamed from: a */
        private final String f6511a;

        /* renamed from: b */
        private AbstractC1401c f6512b;

        public C1399e(String str, AbstractC1401c abstractC1401c) {
            this.f6511a = str;
            this.f6512b = abstractC1401c;
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1400b
        /* renamed from: d */
        public void mo20808d(String str) {
            this.f6512b.mo20807a(EnumC1402d.DEBUG, this.f6511a, str);
        }
    }

    public C1394a(String str, boolean z) {
        this.f6500d = f6497a;
        this.f6504h = str;
        if (str == null) {
            this.f6504h = "default";
        }
        this.f6505i = z;
        if (z) {
            this.f6500d = EnumC1402d.DEBUG;
        }
    }

    /* renamed from: b */
    private String m20815b(Object obj) {
        String str;
        if (obj == null) {
            str = "";
        } else if (obj instanceof Class) {
            str = ((Class) obj).getSimpleName();
        } else if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = obj.getClass().getSimpleName() + "@" + obj.hashCode();
        }
        return this.f6504h + "_" + str;
    }

    /* renamed from: d */
    public boolean m20813d(EnumC1402d enumC1402d) {
        return this.f6499c && enumC1402d.ordinal() >= this.f6500d.ordinal();
    }

    /* renamed from: f */
    public AbstractC1400b m20811f(Object obj) {
        return new C1399e(m20815b(obj), new C1396b(this.f6503g, this.f6505i, null));
    }

    /* renamed from: g */
    public void m20810g(EnumC1402d enumC1402d) {
        this.f6500d = enumC1402d;
    }
}
