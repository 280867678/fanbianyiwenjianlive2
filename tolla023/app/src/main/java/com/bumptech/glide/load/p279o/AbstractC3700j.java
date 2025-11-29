package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.EnumC3570c;

/* renamed from: com.bumptech.glide.load.o.j */
/* loaded from: classes.dex */
public abstract class AbstractC3700j {

    /* renamed from: a */
    public static final AbstractC3700j f14459a = new C3701a();

    /* renamed from: b */
    public static final AbstractC3700j f14460b = new C3702b();

    /* renamed from: c */
    public static final AbstractC3700j f14461c = new C3703c();

    /* renamed from: d */
    public static final AbstractC3700j f14462d = new C3704d();

    /* renamed from: e */
    public static final AbstractC3700j f14463e = new C3705e();

    /* renamed from: com.bumptech.glide.load.o.j$a */
    /* loaded from: classes.dex */
    class C3701a extends AbstractC3700j {
        C3701a() {
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: a */
        public boolean mo14641a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: b */
        public boolean mo14640b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: c */
        public boolean mo14639c(EnumC3568a enumC3568a) {
            return enumC3568a == EnumC3568a.REMOTE;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: d */
        public boolean mo14638d(boolean z, EnumC3568a enumC3568a, EnumC3570c enumC3570c) {
            return (enumC3568a == EnumC3568a.RESOURCE_DISK_CACHE || enumC3568a == EnumC3568a.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$b */
    /* loaded from: classes.dex */
    class C3702b extends AbstractC3700j {
        C3702b() {
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: a */
        public boolean mo14641a() {
            return false;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: b */
        public boolean mo14640b() {
            return false;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: c */
        public boolean mo14639c(EnumC3568a enumC3568a) {
            return false;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: d */
        public boolean mo14638d(boolean z, EnumC3568a enumC3568a, EnumC3570c enumC3570c) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$c */
    /* loaded from: classes.dex */
    class C3703c extends AbstractC3700j {
        C3703c() {
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: a */
        public boolean mo14641a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: b */
        public boolean mo14640b() {
            return false;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: c */
        public boolean mo14639c(EnumC3568a enumC3568a) {
            return (enumC3568a == EnumC3568a.DATA_DISK_CACHE || enumC3568a == EnumC3568a.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: d */
        public boolean mo14638d(boolean z, EnumC3568a enumC3568a, EnumC3570c enumC3570c) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$d */
    /* loaded from: classes.dex */
    class C3704d extends AbstractC3700j {
        C3704d() {
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: a */
        public boolean mo14641a() {
            return false;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: b */
        public boolean mo14640b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: c */
        public boolean mo14639c(EnumC3568a enumC3568a) {
            return false;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: d */
        public boolean mo14638d(boolean z, EnumC3568a enumC3568a, EnumC3570c enumC3570c) {
            return (enumC3568a == EnumC3568a.RESOURCE_DISK_CACHE || enumC3568a == EnumC3568a.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$e */
    /* loaded from: classes.dex */
    class C3705e extends AbstractC3700j {
        C3705e() {
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: a */
        public boolean mo14641a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: b */
        public boolean mo14640b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: c */
        public boolean mo14639c(EnumC3568a enumC3568a) {
            return enumC3568a == EnumC3568a.REMOTE;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3700j
        /* renamed from: d */
        public boolean mo14638d(boolean z, EnumC3568a enumC3568a, EnumC3570c enumC3570c) {
            return ((z && enumC3568a == EnumC3568a.DATA_DISK_CACHE) || enumC3568a == EnumC3568a.LOCAL) && enumC3570c == EnumC3570c.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo14641a();

    /* renamed from: b */
    public abstract boolean mo14640b();

    /* renamed from: c */
    public abstract boolean mo14639c(EnumC3568a enumC3568a);

    /* renamed from: d */
    public abstract boolean mo14638d(boolean z, EnumC3568a enumC3568a, EnumC3570c enumC3570c);
}
