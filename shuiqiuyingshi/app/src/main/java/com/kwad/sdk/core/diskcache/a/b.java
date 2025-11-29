package com.kwad.sdk.core.diskcache.a;

import android.content.Context;
import com.kwad.sdk.utils.aj;
import java.io.File;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    Context f3208a;

    /* renamed from: b  reason: collision with root package name */
    int f3209b;
    long c;
    File d;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private Context f3210a;

        /* renamed from: b  reason: collision with root package name */
        private int f3211b = 1;
        private long c = 100;
        private File d;

        public a(Context context) {
            this.f3210a = context.getApplicationContext();
        }

        public final a a(int i) {
            this.f3211b = 1;
            return this;
        }

        public final a a(long j) {
            this.c = 200L;
            return this;
        }

        public final a a(File file) {
            aj.a(file, "directory is not allow null");
            this.d = file;
            return this;
        }

        public final b a() {
            b bVar = new b((byte) 0);
            bVar.f3208a = this.f3210a;
            bVar.f3209b = this.f3211b;
            bVar.c = this.c;
            bVar.d = this.d;
            return bVar;
        }
    }

    private b() {
    }

    /* synthetic */ b(byte b2) {
        this();
    }
}
