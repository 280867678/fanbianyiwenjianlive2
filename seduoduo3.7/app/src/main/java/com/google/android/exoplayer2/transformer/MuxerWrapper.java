package com.google.android.exoplayer2.transformer;

import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class MuxerWrapper {

    /* renamed from: a */
    public static final long f18598a = C2980C.m30775a(500L);

    /* renamed from: b */
    public final Muxer f18599b;

    /* renamed from: c */
    public final SparseIntArray f18600c;

    /* renamed from: d */
    public final SparseLongArray f18601d;

    /* renamed from: e */
    public int f18602e;

    /* renamed from: f */
    public int f18603f;

    /* renamed from: g */
    public boolean f18604g;

    /* renamed from: h */
    public int f18605h;

    /* renamed from: i */
    public long f18606i;

    /* renamed from: a */
    public boolean m26468a(@Nullable String str) {
        return this.f18599b.mo26474a(str);
    }

    /* renamed from: b */
    public void m26466b() {
        Assertions.m25709b(this.f18603f == 0, "Tracks cannot be registered after track formats have been added.");
        this.f18602e++;
    }

    /* renamed from: a */
    public void m26469a(Format format) {
        boolean z = false;
        Assertions.m25709b(this.f18602e > 0, "All tracks should be registered before the formats are added.");
        Assertions.m25709b(this.f18603f < this.f18602e, "All track formats have already been added.");
        String str = format.f13932l;
        boolean z2 = MimeTypes.m25567k(str) || MimeTypes.m25564n(str);
        String valueOf = String.valueOf(str);
        Assertions.m25709b(z2, valueOf.length() != 0 ? "Unsupported track format: ".concat(valueOf) : new String("Unsupported track format: "));
        int g = MimeTypes.m25571g(str);
        if (this.f18600c.get(g, -1) == -1) {
            z = true;
        }
        StringBuilder sb = new StringBuilder(44);
        sb.append("There is already a track of type ");
        sb.append(g);
        Assertions.m25709b(z, sb.toString());
        this.f18600c.put(g, this.f18599b.mo26475a(format));
        this.f18601d.put(g, 0L);
        this.f18603f++;
        if (this.f18603f == this.f18602e) {
            this.f18604g = true;
        }
    }

    /* renamed from: b */
    public void m26465b(int i) {
        this.f18600c.delete(i);
        this.f18601d.delete(i);
    }

    /* renamed from: a */
    public boolean m26470a(int i, @Nullable ByteBuffer byteBuffer, boolean z, long j) {
        int i2 = this.f18600c.get(i, -1);
        boolean z2 = i2 != -1;
        StringBuilder sb = new StringBuilder(68);
        sb.append("Could not write sample because there is no track of type ");
        sb.append(i);
        Assertions.m25709b(z2, sb.toString());
        if (!m26471a(i)) {
            return false;
        }
        if (byteBuffer == null) {
            return true;
        }
        this.f18599b.mo26476a(i2, byteBuffer, z, j);
        this.f18601d.put(i, j);
        this.f18605h = i;
        return true;
    }

    /* renamed from: a */
    public void m26467a(boolean z) {
        this.f18604g = false;
        this.f18599b.mo26473a(z);
    }

    /* renamed from: a */
    public int m26472a() {
        return this.f18602e;
    }

    /* renamed from: a */
    public final boolean m26471a(int i) {
        long j = this.f18601d.get(i, -9223372036854775807L);
        Assertions.m25710b(j != -9223372036854775807L);
        if (!this.f18604g) {
            return false;
        }
        if (this.f18601d.size() == 1) {
            return true;
        }
        if (i != this.f18605h) {
            this.f18606i = Util.m25343a(this.f18601d);
        }
        return j - this.f18606i <= f18598a;
    }
}
