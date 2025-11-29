package com.p042a.p043a.p046c;

import com.p042a.p043a.p046c.C2249f;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.c.e */
/* loaded from: classes2.dex */
public final class C2245e {
    private C2245e() {
    }

    /* renamed from: com.a.a.c.e$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC2247b extends C2249f.AbstractC2251b {

        /* renamed from: a */
        protected int f4186a;

        /* renamed from: b */
        protected boolean f4187b;

        /* renamed from: c */
        protected boolean f4188c;

        /* renamed from: b */
        protected abstract void mo68123b();

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.f4188c) {
                mo68123b();
                this.f4188c = true;
            }
            return this.f4187b;
        }

        @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
        /* renamed from: a */
        public int mo68056a() {
            if (!this.f4188c) {
                hasNext();
            }
            if (this.f4187b) {
                int i = this.f4186a;
                mo68123b();
                return i;
            }
            throw new NoSuchElementException();
        }
    }

    /* renamed from: com.a.a.c.e$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC2248c extends C2249f.AbstractC2252c {

        /* renamed from: a */
        protected long f4189a;

        /* renamed from: b */
        protected boolean f4190b;

        /* renamed from: c */
        protected boolean f4191c;

        /* renamed from: b */
        protected abstract void mo68130b();

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.f4191c) {
                mo68130b();
                this.f4191c = true;
            }
            return this.f4190b;
        }

        @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
        /* renamed from: a */
        public long mo68005a() {
            if (!this.f4191c) {
                hasNext();
            }
            if (this.f4190b) {
                long j = this.f4189a;
                mo68130b();
                return j;
            }
            throw new NoSuchElementException();
        }
    }

    /* renamed from: com.a.a.c.e$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC2246a extends C2249f.AbstractC2250a {

        /* renamed from: a */
        protected double f4183a;

        /* renamed from: b */
        protected boolean f4184b;

        /* renamed from: c */
        protected boolean f4185c;

        /* renamed from: b */
        protected abstract void mo68124b();

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.f4185c) {
                mo68124b();
                this.f4185c = true;
            }
            return this.f4184b;
        }

        @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
        /* renamed from: a */
        public double mo68125a() {
            if (!this.f4185c) {
                hasNext();
            }
            if (this.f4184b) {
                double d = this.f4183a;
                mo68124b();
                return d;
            }
            throw new NoSuchElementException();
        }
    }
}
