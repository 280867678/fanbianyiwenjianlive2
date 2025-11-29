package com.amazonaws.services.p092s3;

/* renamed from: com.amazonaws.services.s3.S3ClientOptions */
/* loaded from: classes2.dex */
public class S3ClientOptions {

    /* renamed from: a */
    public static final boolean f8303a = false;

    /* renamed from: b */
    public static final boolean f8304b = false;

    /* renamed from: c */
    public static final boolean f8305c = false;

    /* renamed from: d */
    public static final boolean f8306d = false;

    /* renamed from: e */
    public static final boolean f8307e = false;

    /* renamed from: f */
    public static final boolean f8308f = false;

    /* renamed from: g */
    private boolean f8309g;

    /* renamed from: h */
    private boolean f8310h;

    /* renamed from: i */
    private final boolean f8311i;

    /* renamed from: j */
    private final boolean f8312j;

    /* renamed from: k */
    private final boolean f8313k;

    /* renamed from: l */
    private final boolean f8314l;

    /* renamed from: a */
    public static Builder m63375a() {
        return new Builder();
    }

    /* renamed from: com.amazonaws.services.s3.S3ClientOptions$Builder */
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a */
        private boolean f8315a;

        /* renamed from: b */
        private boolean f8316b;

        /* renamed from: c */
        private boolean f8317c;

        /* renamed from: d */
        private boolean f8318d;

        /* renamed from: e */
        private boolean f8319e;

        /* renamed from: f */
        private boolean f8320f;

        private Builder() {
            this.f8315a = false;
            this.f8316b = false;
            this.f8317c = false;
            this.f8318d = false;
            this.f8319e = false;
            this.f8320f = false;
        }

        /* renamed from: a */
        public S3ClientOptions m63365a() {
            return new S3ClientOptions(this.f8315a, this.f8316b, this.f8317c, this.f8318d, this.f8319e, this.f8320f);
        }

        /* renamed from: a */
        public Builder m63364a(boolean z) {
            this.f8315a = z;
            return this;
        }

        /* renamed from: b */
        public Builder m63362b(boolean z) {
            this.f8316b = z;
            return this;
        }

        /* renamed from: c */
        public Builder m63360c(boolean z) {
            this.f8318d = z;
            return this;
        }

        /* renamed from: d */
        public Builder m63359d(boolean z) {
            this.f8319e = z;
            return this;
        }

        /* renamed from: b */
        public Builder m63363b() {
            this.f8317c = true;
            return this;
        }

        /* renamed from: c */
        public Builder m63361c() {
            this.f8320f = true;
            return this;
        }
    }

    @Deprecated
    public S3ClientOptions() {
        this.f8309g = false;
        this.f8310h = false;
        this.f8311i = false;
        this.f8312j = false;
        this.f8313k = false;
        this.f8314l = false;
    }

    @Deprecated
    public S3ClientOptions(S3ClientOptions s3ClientOptions) {
        this.f8309g = s3ClientOptions.f8309g;
        this.f8310h = s3ClientOptions.f8310h;
        this.f8311i = s3ClientOptions.f8311i;
        this.f8312j = s3ClientOptions.f8312j;
        this.f8313k = s3ClientOptions.f8313k;
        this.f8314l = s3ClientOptions.f8314l;
    }

    private S3ClientOptions(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.f8309g = z;
        this.f8310h = z2;
        this.f8311i = z3;
        this.f8312j = z4;
        this.f8313k = z5;
        this.f8314l = z6;
    }

    /* renamed from: b */
    public boolean m63373b() {
        return this.f8309g;
    }

    /* renamed from: c */
    public boolean m63371c() {
        return this.f8310h;
    }

    /* renamed from: d */
    public boolean m63369d() {
        return this.f8311i;
    }

    /* renamed from: e */
    public boolean m63368e() {
        return this.f8312j;
    }

    /* renamed from: f */
    public boolean m63367f() {
        return this.f8313k;
    }

    /* renamed from: a */
    public void m63374a(boolean z) {
        this.f8309g = z;
    }

    @Deprecated
    /* renamed from: b */
    public void m63372b(boolean z) {
        this.f8310h = z;
    }

    /* renamed from: g */
    public boolean m63366g() {
        return this.f8314l;
    }

    @Deprecated
    /* renamed from: c */
    public S3ClientOptions m63370c(boolean z) {
        m63372b(z);
        return this;
    }
}
