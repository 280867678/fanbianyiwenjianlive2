package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.EnumC3479c;

/* renamed from: com.bumptech.glide.load.o.j */
/* loaded from: classes.dex */
public abstract class AbstractC3609j {

    /* renamed from: a */
    public static final AbstractC3609j f14280a = new C3610a();

    /* renamed from: b */
    public static final AbstractC3609j f14281b = new C3611b();

    /* renamed from: c */
    public static final AbstractC3609j f14282c = new C3612c();

    /* renamed from: d */
    public static final AbstractC3609j f14283d = new C3613d();

    /* renamed from: e */
    public static final AbstractC3609j f14284e = new C3614e();

    /* renamed from: com.bumptech.glide.load.o.j$a */
    /* loaded from: classes.dex */
    class C3610a extends AbstractC3609j {
        C3610a() {
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: a */
        public boolean mo13181a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: b */
        public boolean mo13182b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: c */
        public boolean mo13183c(EnumC3477a enumC3477a) {
            return enumC3477a == EnumC3477a.REMOTE;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: d */
        public boolean mo13184d(boolean z, EnumC3477a enumC3477a, EnumC3479c enumC3479c) {
            return (enumC3477a == EnumC3477a.RESOURCE_DISK_CACHE || enumC3477a == EnumC3477a.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$b */
    /* loaded from: classes.dex */
    class C3611b extends AbstractC3609j {
        C3611b() {
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: a */
        public boolean mo13181a() {
            return false;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: b */
        public boolean mo13182b() {
            return false;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: c */
        public boolean mo13183c(EnumC3477a enumC3477a) {
            return false;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: d */
        public boolean mo13184d(boolean z, EnumC3477a enumC3477a, EnumC3479c enumC3479c) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$c */
    /* loaded from: classes.dex */
    class C3612c extends AbstractC3609j {
        C3612c() {
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: a */
        public boolean mo13181a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: b */
        public boolean mo13182b() {
            return false;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: c */
        public boolean mo13183c(EnumC3477a enumC3477a) {
            return (enumC3477a == EnumC3477a.DATA_DISK_CACHE || enumC3477a == EnumC3477a.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: d */
        public boolean mo13184d(boolean z, EnumC3477a enumC3477a, EnumC3479c enumC3479c) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$d */
    /* loaded from: classes.dex */
    class C3613d extends AbstractC3609j {
        C3613d() {
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: a */
        public boolean mo13181a() {
            return false;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: b */
        public boolean mo13182b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: c */
        public boolean mo13183c(EnumC3477a enumC3477a) {
            return false;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: d */
        public boolean mo13184d(boolean z, EnumC3477a enumC3477a, EnumC3479c enumC3479c) {
            return (enumC3477a == EnumC3477a.RESOURCE_DISK_CACHE || enumC3477a == EnumC3477a.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$e */
    /* loaded from: classes.dex */
    class C3614e extends AbstractC3609j {
        C3614e() {
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: a */
        public boolean mo13181a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: b */
        public boolean mo13182b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: c */
        public boolean mo13183c(EnumC3477a enumC3477a) {
            return enumC3477a == EnumC3477a.REMOTE;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3609j
        /* renamed from: d */
        public boolean mo13184d(boolean z, EnumC3477a enumC3477a, EnumC3479c enumC3479c) {
            return ((z && enumC3477a == EnumC3477a.DATA_DISK_CACHE) || enumC3477a == EnumC3477a.LOCAL) && enumC3479c == EnumC3479c.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo13181a();

    /* renamed from: b */
    public abstract boolean mo13182b();

    /* renamed from: c */
    public abstract boolean mo13183c(EnumC3477a enumC3477a);

    /* renamed from: d */
    public abstract boolean mo13184d(boolean z, EnumC3477a enumC3477a, EnumC3479c enumC3479c);
}
