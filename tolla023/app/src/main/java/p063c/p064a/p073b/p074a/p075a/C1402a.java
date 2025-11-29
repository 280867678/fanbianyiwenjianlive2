package p063c.p064a.p073b.p074a.p075a;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* renamed from: c.a.b.a.a.a */
/* loaded from: classes.dex */
public class C1402a {

    /* renamed from: a */
    private static final EnumC1410d f6484a = EnumC1410d.WARN;

    /* renamed from: b */
    private static final AbstractC1409c f6485b = new C1406d(null);

    /* renamed from: d */
    private EnumC1410d f6487d;

    /* renamed from: h */
    private String f6491h;

    /* renamed from: i */
    private boolean f6492i;

    /* renamed from: c */
    private boolean f6486c = true;

    /* renamed from: e */
    private AbstractC1409c f6488e = f6485b;

    /* renamed from: f */
    private ArrayList<AbstractC1409c> f6489f = new ArrayList<>();

    /* renamed from: g */
    private C1405c f6490g = new C1405c(this, null);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.b.a.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1403a {

        /* renamed from: a */
        static final /* synthetic */ int[] f6493a;

        static {
            int[] iArr = new int[EnumC1410d.values().length];
            f6493a = iArr;
            try {
                iArr[EnumC1410d.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6493a[EnumC1410d.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6493a[EnumC1410d.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6493a[EnumC1410d.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.a.a$b */
    /* loaded from: classes.dex */
    public static class C1404b implements AbstractC1409c {

        /* renamed from: a */
        private AbstractC1409c f6494a;

        /* renamed from: b */
        private boolean f6495b;

        /* renamed from: c */
        private SimpleDateFormat f6496c;

        private C1404b(AbstractC1409c abstractC1409c, boolean z) {
            this.f6494a = abstractC1409c;
            this.f6495b = z;
            if (z) {
                this.f6496c = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss:SSS");
            }
        }

        /* synthetic */ C1404b(AbstractC1409c abstractC1409c, boolean z, C1403a c1403a) {
            this(abstractC1409c, z);
        }

        /* renamed from: b */
        private String m21854b() {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            for (int i = 1; i < stackTrace.length; i++) {
                if (!stackTrace[i].getClassName().startsWith("com.alibaba.sdk.android.logger")) {
                    return "(" + stackTrace[i].getFileName() + ":" + stackTrace[i].getLineNumber() + ")";
                }
            }
            return "";
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1409c
        /* renamed from: a */
        public void mo21852a(EnumC1410d enumC1410d, String str, String str2) {
            if (this.f6495b) {
                str2 = "[" + this.f6496c.format(new Date()) + "]" + str2 + m21854b();
            }
            this.f6494a.mo21852a(enumC1410d, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.a.a$c */
    /* loaded from: classes.dex */
    public class C1405c implements AbstractC1409c {
        private C1405c() {
            C1402a.this = r1;
        }

        /* synthetic */ C1405c(C1402a c1402a, C1403a c1403a) {
            this();
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1409c
        /* renamed from: a */
        public void mo21852a(EnumC1410d enumC1410d, String str, String str2) {
            if (C1402a.this.m21858d(enumC1410d) && C1402a.this.f6488e != null) {
                try {
                    C1402a.this.f6488e.mo21852a(enumC1410d, str, str2);
                } catch (Throwable unused) {
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C1402a.this.f6489f);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((AbstractC1409c) it.next()).mo21852a(enumC1410d, str, str2);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* renamed from: c.a.b.a.a.a$d */
    /* loaded from: classes.dex */
    private static class C1406d implements AbstractC1409c {
        private C1406d() {
        }

        /* synthetic */ C1406d(C1403a c1403a) {
            this();
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1409c
        /* renamed from: a */
        public void mo21852a(EnumC1410d enumC1410d, String str, String str2) {
            int i = C1403a.f6493a[enumC1410d.ordinal()];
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
    public static class C1407e implements AbstractC1408b {

        /* renamed from: a */
        private final String f6498a;

        /* renamed from: b */
        private AbstractC1409c f6499b;

        public C1407e(String str, AbstractC1409c abstractC1409c) {
            this.f6498a = str;
            this.f6499b = abstractC1409c;
        }

        @Override // p063c.p064a.p073b.p074a.p075a.AbstractC1408b
        /* renamed from: d */
        public void mo21853d(String str) {
            this.f6499b.mo21852a(EnumC1410d.DEBUG, this.f6498a, str);
        }
    }

    public C1402a(String str, boolean z) {
        this.f6487d = f6484a;
        this.f6491h = str;
        if (str == null) {
            this.f6491h = "default";
        }
        this.f6492i = z;
        if (z) {
            this.f6487d = EnumC1410d.DEBUG;
        }
    }

    /* renamed from: b */
    private String m21860b(Object obj) {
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
        return this.f6491h + "_" + str;
    }

    /* renamed from: d */
    public boolean m21858d(EnumC1410d enumC1410d) {
        return this.f6486c && enumC1410d.ordinal() >= this.f6487d.ordinal();
    }

    /* renamed from: f */
    public AbstractC1408b m21856f(Object obj) {
        return new C1407e(m21860b(obj), new C1404b(this.f6490g, this.f6492i, null));
    }

    /* renamed from: g */
    public void m21855g(EnumC1410d enumC1410d) {
        this.f6487d = enumC1410d;
    }
}
