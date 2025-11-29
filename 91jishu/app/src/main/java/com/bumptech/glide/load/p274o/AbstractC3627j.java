package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.EnumC3497c;

/* renamed from: com.bumptech.glide.load.o.j */
/* loaded from: classes.dex */
public abstract class AbstractC3627j {

    /* renamed from: a */
    public static final AbstractC3627j f14286a = new C3628a();

    /* renamed from: b */
    public static final AbstractC3627j f14287b = new C3629b();

    /* renamed from: c */
    public static final AbstractC3627j f14288c = new C3630c();

    /* renamed from: d */
    public static final AbstractC3627j f14289d = new C3631d();

    /* renamed from: e */
    public static final AbstractC3627j f14290e = new C3632e();

    /* renamed from: com.bumptech.glide.load.o.j$a */
    /* loaded from: classes.dex */
    class C3628a extends AbstractC3627j {
        C3628a() {
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: a */
        public boolean mo13730a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: b */
        public boolean mo13729b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: c */
        public boolean mo13728c(EnumC3495a enumC3495a) {
            return enumC3495a == EnumC3495a.REMOTE;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: d */
        public boolean mo13727d(boolean z, EnumC3495a enumC3495a, EnumC3497c enumC3497c) {
            return (enumC3495a == EnumC3495a.RESOURCE_DISK_CACHE || enumC3495a == EnumC3495a.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$b */
    /* loaded from: classes.dex */
    class C3629b extends AbstractC3627j {
        C3629b() {
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: a */
        public boolean mo13730a() {
            return false;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: b */
        public boolean mo13729b() {
            return false;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: c */
        public boolean mo13728c(EnumC3495a enumC3495a) {
            return false;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: d */
        public boolean mo13727d(boolean z, EnumC3495a enumC3495a, EnumC3497c enumC3497c) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$c */
    /* loaded from: classes.dex */
    class C3630c extends AbstractC3627j {
        C3630c() {
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: a */
        public boolean mo13730a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: b */
        public boolean mo13729b() {
            return false;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: c */
        public boolean mo13728c(EnumC3495a enumC3495a) {
            return (enumC3495a == EnumC3495a.DATA_DISK_CACHE || enumC3495a == EnumC3495a.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: d */
        public boolean mo13727d(boolean z, EnumC3495a enumC3495a, EnumC3497c enumC3497c) {
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$d */
    /* loaded from: classes.dex */
    class C3631d extends AbstractC3627j {
        C3631d() {
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: a */
        public boolean mo13730a() {
            return false;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: b */
        public boolean mo13729b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: c */
        public boolean mo13728c(EnumC3495a enumC3495a) {
            return false;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: d */
        public boolean mo13727d(boolean z, EnumC3495a enumC3495a, EnumC3497c enumC3497c) {
            return (enumC3495a == EnumC3495a.RESOURCE_DISK_CACHE || enumC3495a == EnumC3495a.MEMORY_CACHE) ? false : true;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.j$e */
    /* loaded from: classes.dex */
    class C3632e extends AbstractC3627j {
        C3632e() {
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: a */
        public boolean mo13730a() {
            return true;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: b */
        public boolean mo13729b() {
            return true;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: c */
        public boolean mo13728c(EnumC3495a enumC3495a) {
            return enumC3495a == EnumC3495a.REMOTE;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3627j
        /* renamed from: d */
        public boolean mo13727d(boolean z, EnumC3495a enumC3495a, EnumC3497c enumC3497c) {
            return ((z && enumC3495a == EnumC3495a.DATA_DISK_CACHE) || enumC3495a == EnumC3495a.LOCAL) && enumC3497c == EnumC3497c.TRANSFORMED;
        }
    }

    /* renamed from: a */
    public abstract boolean mo13730a();

    /* renamed from: b */
    public abstract boolean mo13729b();

    /* renamed from: c */
    public abstract boolean mo13728c(EnumC3495a enumC3495a);

    /* renamed from: d */
    public abstract boolean mo13727d(boolean z, EnumC3495a enumC3495a, EnumC3497c enumC3497c);
}
