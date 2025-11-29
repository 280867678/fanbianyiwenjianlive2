package com.google.android.exoplayer2.extractor.ogg;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.VorbisUtil;
import com.google.android.exoplayer2.extractor.ogg.StreamReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class VorbisReader extends StreamReader {
    @Nullable

    /* renamed from: n */
    public VorbisSetup f15621n;

    /* renamed from: o */
    public int f15622o;

    /* renamed from: p */
    public boolean f15623p;
    @Nullable

    /* renamed from: q */
    public VorbisUtil.VorbisIdHeader f15624q;
    @Nullable

    /* renamed from: r */
    public VorbisUtil.CommentHeader f15625r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class VorbisSetup {

        /* renamed from: a */
        public final VorbisUtil.VorbisIdHeader f15626a;

        /* renamed from: b */
        public final VorbisUtil.CommentHeader f15627b;

        /* renamed from: c */
        public final byte[] f15628c;

        /* renamed from: d */
        public final VorbisUtil.Mode[] f15629d;

        /* renamed from: e */
        public final int f15630e;

        public VorbisSetup(VorbisUtil.VorbisIdHeader vorbisIdHeader, VorbisUtil.CommentHeader commentHeader, byte[] bArr, VorbisUtil.Mode[] modeArr, int i) {
            this.f15626a = vorbisIdHeader;
            this.f15627b = commentHeader;
            this.f15628c = bArr;
            this.f15629d = modeArr;
            this.f15630e = i;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static int m28933a(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: c */
    public static boolean m28925c(ParsableByteArray parsableByteArray) {
        try {
            return VorbisUtil.m29306a(1, parsableByteArray, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public void mo28928a(boolean z) {
        super.mo28928a(z);
        if (z) {
            this.f15621n = null;
            this.f15624q = null;
            this.f15625r = null;
        }
        this.f15622o = 0;
        this.f15623p = false;
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: b */
    public VorbisSetup m28927b(ParsableByteArray parsableByteArray) throws IOException {
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f15624q;
        if (vorbisIdHeader == null) {
            this.f15624q = VorbisUtil.m29299b(parsableByteArray);
            return null;
        }
        VorbisUtil.CommentHeader commentHeader = this.f15625r;
        if (commentHeader == null) {
            this.f15625r = VorbisUtil.m29303a(parsableByteArray);
            return null;
        }
        byte[] bArr = new byte[parsableByteArray.m25502e()];
        System.arraycopy(parsableByteArray.m25506c(), 0, bArr, 0, parsableByteArray.m25502e());
        VorbisUtil.Mode[] a = VorbisUtil.m29302a(parsableByteArray, vorbisIdHeader.f15117b);
        return new VorbisSetup(vorbisIdHeader, commentHeader, bArr, a, VorbisUtil.m29308a(a.length - 1));
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: c */
    public void mo28926c(long j) {
        super.mo28926c(j);
        int i = 0;
        this.f15623p = j != 0;
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f15624q;
        if (vorbisIdHeader != null) {
            i = vorbisIdHeader.f15122g;
        }
        this.f15622o = i;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public long mo28931a(ParsableByteArray parsableByteArray) {
        int i = 0;
        if ((parsableByteArray.m25506c()[0] & 1) == 1) {
            return -1L;
        }
        byte b = parsableByteArray.m25506c()[0];
        VorbisSetup vorbisSetup = this.f15621n;
        Assertions.m25712b(vorbisSetup);
        int a = m28932a(b, vorbisSetup);
        if (this.f15623p) {
            i = (this.f15622o + a) / 4;
        }
        long j = i;
        m28930a(parsableByteArray, j);
        this.f15623p = true;
        this.f15622o = a;
        return j;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public boolean mo28929a(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) throws IOException {
        if (this.f15621n != null) {
            Assertions.m25717a(setupData.f15619a);
            return false;
        }
        this.f15621n = m28927b(parsableByteArray);
        VorbisSetup vorbisSetup = this.f15621n;
        if (vorbisSetup == null) {
            return true;
        }
        VorbisUtil.VorbisIdHeader vorbisIdHeader = vorbisSetup.f15626a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vorbisIdHeader.f15125j);
        arrayList.add(vorbisSetup.f15628c);
        setupData.f15619a = new Format.Builder().m30504f("audio/vorbis").m30518b(vorbisIdHeader.f15120e).m30497j(vorbisIdHeader.f15119d).m30515c(vorbisIdHeader.f15117b).m30491m(vorbisIdHeader.f15118c).m30521a(arrayList).m30531a();
        return true;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m28930a(ParsableByteArray parsableByteArray, long j) {
        if (parsableByteArray.m25508b() < parsableByteArray.m25502e() + 4) {
            parsableByteArray.m25511a(Arrays.copyOf(parsableByteArray.m25506c(), parsableByteArray.m25502e() + 4));
        } else {
            parsableByteArray.m25501e(parsableByteArray.m25502e() + 4);
        }
        byte[] c = parsableByteArray.m25506c();
        c[parsableByteArray.m25502e() - 4] = (byte) (j & 255);
        c[parsableByteArray.m25502e() - 3] = (byte) ((j >>> 8) & 255);
        c[parsableByteArray.m25502e() - 2] = (byte) ((j >>> 16) & 255);
        c[parsableByteArray.m25502e() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: a */
    public static int m28932a(byte b, VorbisSetup vorbisSetup) {
        if (!vorbisSetup.f15629d[m28933a(b, vorbisSetup.f15630e, 1)].f15112a) {
            return vorbisSetup.f15626a.f15122g;
        }
        return vorbisSetup.f15626a.f15123h;
    }
}
