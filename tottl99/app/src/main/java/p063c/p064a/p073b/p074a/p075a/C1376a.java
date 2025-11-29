package p063c.p064a.p073b.p074a.p075a;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* renamed from: c.a.b.a.a.a */
/* loaded from: classes.dex */
public class C1376a {

    /* renamed from: a */
    private static final EnumC1384d f6491a = EnumC1384d.WARN;

    /* renamed from: b */
    private static final AbstractC1383c f6492b = new C1380d(null);

    /* renamed from: d */
    private EnumC1384d f6494d;

    /* renamed from: h */
    private String f6498h;

    /* renamed from: i */
    private boolean f6499i;

    /* renamed from: c */
    private boolean f6493c = true;

    /* renamed from: e */
    private AbstractC1383c f6495e = f6492b;

    /* renamed from: f */
    private ArrayList<AbstractC1383c> f6496f = new ArrayList<>();

    /* renamed from: g */
    private C1379c f6497g = new C1379c(this, null);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.b.a.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1377a {

        /* renamed from: a */
        static final /* synthetic */ int[] f6500a;

        static {
            int[] iArr = new int[EnumC1384d.values().length];
            f6500a = iArr;
            try {
                iArr[EnumC1384d.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6500a[EnumC1384d.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6500a[EnumC1384d.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6500a[EnumC1384d.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.a.a$b */
    /* loaded from: classes.dex */
    public static class C1378b implements AbstractC1383c {

        /* renamed from: a */
        private AbstractC1383c f6501a;

        /* renamed from: b */
        private boolean f6502b;

        /* renamed from: c */
        private SimpleDateFormat f6503c;

        private C1378b(AbstractC1383c abstractC1383c, boolean z) {
            this.f6501a = abstractC1383c;
            this.f6502b = z;
            if (z) {
                this.f6503c = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss:SSS");
            }
        }

        /* synthetic */ C1378b(AbstractC1383c abstractC1383c, boolean z, C1377a c1377a) {
            this(abstractC1383c, z);
        }

        /* renamed from: b */
        private String m7221b() {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            for (int i = 1; i < stackTrace.length; i++) {
                if (!stackTrace[i].getClassName().startsWith("com.alibaba.sdk.android.logger")) {
                    return "(" + stackTrace[i].getFileName() + ":" + stackTrace[i].getLineNumber() + ")";
                }
            }
            return "";
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1383c
        /* renamed from: a */
        public void mo6705a(EnumC1384d enumC1384d, String str, String str2) {
            if (this.f6502b) {
                str2 = "[" + this.f6503c.format(new Date()) + "]" + str2 + m7221b();
            }
            this.f6501a.mo6705a(enumC1384d, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.a.a$c */
    /* loaded from: classes.dex */
    public class C1379c implements AbstractC1383c {
        private C1379c() {
            C1376a.this = r1;
        }

        /* synthetic */ C1379c(C1376a c1376a, C1377a c1377a) {
            this();
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1383c
        /* renamed from: a */
        public void mo6705a(EnumC1384d enumC1384d, String str, String str2) {
            if (C1376a.this.m7217d(enumC1384d) && C1376a.this.f6495e != null) {
                try {
                    C1376a.this.f6495e.mo6705a(enumC1384d, str, str2);
                } catch (Throwable unused) {
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C1376a.this.f6496f);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((AbstractC1383c) it.next()).mo6705a(enumC1384d, str, str2);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* renamed from: c.a.b.a.a.a$d */
    /* loaded from: classes.dex */
    private static class C1380d implements AbstractC1383c {
        private C1380d() {
        }

        /* synthetic */ C1380d(C1377a c1377a) {
            this();
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1383c
        /* renamed from: a */
        public void mo6705a(EnumC1384d enumC1384d, String str, String str2) {
            int i = C1377a.f6500a[enumC1384d.ordinal()];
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
    public static class C1381e implements AbstractC1382b {

        /* renamed from: a */
        private final String f6505a;

        /* renamed from: b */
        private AbstractC1383c f6506b;

        public C1381e(String str, AbstractC1383c abstractC1383c) {
            this.f6505a = str;
            this.f6506b = abstractC1383c;
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1382b
        /* renamed from: d */
        public void mo6706d(String str) {
            this.f6506b.mo6705a(EnumC1384d.DEBUG, this.f6505a, str);
        }
    }

    public C1376a(String str, boolean z) {
        this.f6494d = f6491a;
        this.f6498h = str;
        if (str == null) {
            this.f6498h = "default";
        }
        this.f6499i = z;
        if (z) {
            this.f6494d = EnumC1384d.DEBUG;
        }
    }

    /* renamed from: b */
    private String m7215b(Object obj) {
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
        return this.f6498h + "_" + str;
    }

    /* renamed from: d */
    public boolean m7217d(EnumC1384d enumC1384d) {
        return this.f6493c && enumC1384d.ordinal() >= this.f6494d.ordinal();
    }

    /* renamed from: f */
    public AbstractC1382b mo6703f(Object obj) {
        return new C1381e(m7215b(obj), new C1378b(this.f6497g, this.f6499i, null));
    }

    /* renamed from: g */
    public void mo6704g(EnumC1384d enumC1384d) {
        this.f6494d = enumC1384d;
    }
}
