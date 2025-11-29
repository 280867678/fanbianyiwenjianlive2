package io.fabric.sdk.android.services.common;

/* renamed from: io.fabric.sdk.android.services.common.i */
/* loaded from: classes.dex */
public abstract class AbstractC17619i {

    /* renamed from: a */
    private static final String f55952a = "<unknown>";

    /* renamed from: b */
    private final String f55953b;

    /* renamed from: c */
    private final String f55954c;

    public AbstractC17619i(String str) {
        this(str, f55952a);
    }

    public AbstractC17619i(String str, String str2) {
        this.f55953b = str;
        this.f55954c = str2;
    }

    /* renamed from: a */
    public String m17810a() {
        return this.f55953b;
    }

    /* renamed from: b */
    public String m17809b() {
        return this.f55954c;
    }

    /* renamed from: io.fabric.sdk.android.services.common.i$b */
    /* loaded from: classes.dex */
    public static class C17621b extends AbstractC17619i {
        public C17621b(String str) {
            super(str);
        }

        public C17621b(String str, String str2) {
            super(str, str2);
        }
    }

    /* renamed from: io.fabric.sdk.android.services.common.i$a */
    /* loaded from: classes.dex */
    public static class C17620a extends AbstractC17619i {
        public C17620a(String str) {
            super(str);
        }

        public C17620a(String str, String str2) {
            super(str, str2);
        }
    }
}
