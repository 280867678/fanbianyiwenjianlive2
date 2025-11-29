package com.google.android.exoplayer2.extractor;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.o */
/* loaded from: classes4.dex */
public interface AbstractC6234o {
    /* renamed from: a */
    int mo48805a(AbstractC6140f fVar, int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo48812a(long j, int i, int i2, int i3, C6235a aVar);

    /* renamed from: a */
    void mo48808a(Format format);

    /* renamed from: a */
    void mo48801a(C6836r rVar, int i);

    /* renamed from: com.google.android.exoplayer2.extractor.o$a */
    /* loaded from: classes4.dex */
    public static final class C6235a {

        /* renamed from: a */
        public final int f19295a;

        /* renamed from: b */
        public final byte[] f19296b;

        /* renamed from: c */
        public final int f19297c;

        /* renamed from: d */
        public final int f19298d;

        public C6235a(int i, byte[] bArr, int i2, int i3) {
            this.f19295a = i;
            this.f19296b = bArr;
            this.f19297c = i2;
            this.f19298d = i3;
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C6235a aVar = (C6235a) obj;
            return this.f19295a == aVar.f19295a && this.f19297c == aVar.f19297c && this.f19298d == aVar.f19298d && Arrays.equals(this.f19296b, aVar.f19296b);
        }

        public int hashCode() {
            return (((((this.f19295a * 31) + Arrays.hashCode(this.f19296b)) * 31) + this.f19297c) * 31) + this.f19298d;
        }
    }
}
