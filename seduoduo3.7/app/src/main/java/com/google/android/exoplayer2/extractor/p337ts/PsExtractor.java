package com.google.android.exoplayer2.extractor.p337ts;

import android.support.p004v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import p013c.p017b.p018a.p019a.p024e.p032h.C0888d;

/* renamed from: com.google.android.exoplayer2.extractor.ts.PsExtractor */
/* loaded from: classes.dex */
public final class PsExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15919a = C0888d.f6771a;

    /* renamed from: b */
    public final TimestampAdjuster f15920b;

    /* renamed from: c */
    public final SparseArray<PesReader> f15921c;

    /* renamed from: d */
    public final ParsableByteArray f15922d;

    /* renamed from: e */
    public final PsDurationReader f15923e;

    /* renamed from: f */
    public boolean f15924f;

    /* renamed from: g */
    public boolean f15925g;

    /* renamed from: h */
    public boolean f15926h;

    /* renamed from: i */
    public long f15927i;
    @Nullable

    /* renamed from: j */
    public PsBinarySearchSeeker f15928j;

    /* renamed from: k */
    public ExtractorOutput f15929k;

    /* renamed from: l */
    public boolean f15930l;

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m28794a() {
        return new Extractor[]{new PsExtractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public PsExtractor(TimestampAdjuster timestampAdjuster) {
        this.f15920b = timestampAdjuster;
        this.f15922d = new ParsableByteArray(4096);
        this.f15921c = new SparseArray<>();
        this.f15923e = new PsDurationReader();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        byte[] bArr = new byte[14];
        extractorInput.mo29322b(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        extractorInput.mo29327a(bArr[13] & 7);
        extractorInput.mo29322b(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader */
    /* loaded from: classes.dex */
    private static final class PesReader {

        /* renamed from: a */
        public final ElementaryStreamReader f15931a;

        /* renamed from: b */
        public final TimestampAdjuster f15932b;

        /* renamed from: c */
        public final ParsableBitArray f15933c = new ParsableBitArray(new byte[64]);

        /* renamed from: d */
        public boolean f15934d;

        /* renamed from: e */
        public boolean f15935e;

        /* renamed from: f */
        public boolean f15936f;

        /* renamed from: g */
        public int f15937g;

        /* renamed from: h */
        public long f15938h;

        public PesReader(ElementaryStreamReader elementaryStreamReader, TimestampAdjuster timestampAdjuster) {
            this.f15931a = elementaryStreamReader;
            this.f15932b = timestampAdjuster;
        }

        /* renamed from: a */
        public void m28791a(ParsableByteArray parsableByteArray) throws ParserException {
            parsableByteArray.m25509a(this.f15933c.f19520a, 0, 3);
            this.f15933c.m25527c(0);
            m28792a();
            parsableByteArray.m25509a(this.f15933c.f19520a, 0, this.f15937g);
            this.f15933c.m25527c(0);
            m28790b();
            this.f15931a.mo28828a(this.f15938h, 4);
            this.f15931a.mo28826a(parsableByteArray);
            this.f15931a.mo28825b();
        }

        /* renamed from: b */
        public final void m28790b() {
            this.f15938h = 0L;
            if (this.f15934d) {
                this.f15933c.m25525d(4);
                this.f15933c.m25525d(1);
                this.f15933c.m25525d(1);
                long a = (this.f15933c.m25538a(3) << 30) | (this.f15933c.m25538a(15) << 15) | this.f15933c.m25538a(15);
                this.f15933c.m25525d(1);
                if (!this.f15936f && this.f15935e) {
                    this.f15933c.m25525d(4);
                    this.f15933c.m25525d(1);
                    this.f15933c.m25525d(1);
                    this.f15933c.m25525d(1);
                    this.f15932b.m25379b((this.f15933c.m25538a(3) << 30) | (this.f15933c.m25538a(15) << 15) | this.f15933c.m25538a(15));
                    this.f15936f = true;
                }
                this.f15938h = this.f15932b.m25379b(a);
            }
        }

        /* renamed from: c */
        public void m28789c() {
            this.f15936f = false;
            this.f15931a.mo28829a();
        }

        /* renamed from: a */
        public final void m28792a() {
            this.f15933c.m25525d(8);
            this.f15934d = this.f15933c.m25522f();
            this.f15935e = this.f15933c.m25522f();
            this.f15933c.m25525d(6);
            this.f15937g = this.f15933c.m25538a(8);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15929k = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        if ((this.f15920b.m25378c() == -9223372036854775807L) || !(this.f15920b.m25383a() == 0 || this.f15920b.m25383a() == j2)) {
            this.f15920b.m25376d(j2);
        }
        PsBinarySearchSeeker psBinarySearchSeeker = this.f15928j;
        if (psBinarySearchSeeker != null) {
            psBinarySearchSeeker.m29412b(j2);
        }
        for (int i = 0; i < this.f15921c.size(); i++) {
            this.f15921c.valueAt(i).m28789c();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.m25712b(this.f15929k);
        long length = extractorInput.getLength();
        int i = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if ((i != 0) && !this.f15923e.m28797c()) {
            return this.f15923e.m28805a(extractorInput, positionHolder);
        }
        m28793a(length);
        PsBinarySearchSeeker psBinarySearchSeeker = this.f15928j;
        if (psBinarySearchSeeker != null && psBinarySearchSeeker.m29413b()) {
            return this.f15928j.m29415a(extractorInput, positionHolder);
        }
        extractorInput.mo29319e();
        long f = i != 0 ? length - extractorInput.mo29237f() : -1L;
        if ((f != -1 && f < 4) || !extractorInput.mo29324a(this.f15922d.m25506c(), 0, 4, true)) {
            return -1;
        }
        this.f15922d.m25499f(0);
        int j = this.f15922d.m25494j();
        if (j == 441) {
            return -1;
        }
        if (j == 442) {
            extractorInput.mo29322b(this.f15922d.m25506c(), 0, 10);
            this.f15922d.m25499f(9);
            extractorInput.mo29320c((this.f15922d.m25481w() & 7) + 14);
            return 0;
        } else if (j == 443) {
            extractorInput.mo29322b(this.f15922d.m25506c(), 0, 2);
            this.f15922d.m25499f(0);
            extractorInput.mo29320c(this.f15922d.m25518C() + 6);
            return 0;
        } else if (((j & (-256)) >> 8) != 1) {
            extractorInput.mo29320c(1);
            return 0;
        } else {
            int i2 = j & 255;
            PesReader pesReader = this.f15921c.get(i2);
            if (!this.f15924f) {
                if (pesReader == null) {
                    ElementaryStreamReader elementaryStreamReader = null;
                    if (i2 == 189) {
                        elementaryStreamReader = new Ac3Reader();
                        this.f15925g = true;
                        this.f15927i = extractorInput.getPosition();
                    } else if ((i2 & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) == 192) {
                        elementaryStreamReader = new MpegAudioReader();
                        this.f15925g = true;
                        this.f15927i = extractorInput.getPosition();
                    } else if ((i2 & TbsListener.ErrorCode.TPATCH_VERSION_FAILED) == 224) {
                        elementaryStreamReader = new H262Reader();
                        this.f15926h = true;
                        this.f15927i = extractorInput.getPosition();
                    }
                    if (elementaryStreamReader != null) {
                        elementaryStreamReader.mo28827a(this.f15929k, new TsPayloadReader.TrackIdGenerator(i2, 256));
                        pesReader = new PesReader(elementaryStreamReader, this.f15920b);
                        this.f15921c.put(i2, pesReader);
                    }
                }
                if (extractorInput.getPosition() > ((!this.f15925g || !this.f15926h) ? PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED : this.f15927i + 8192)) {
                    this.f15924f = true;
                    this.f15929k.mo27186a();
                }
            }
            extractorInput.mo29322b(this.f15922d.m25506c(), 0, 2);
            this.f15922d.m25499f(0);
            int C = this.f15922d.m25518C() + 6;
            if (pesReader == null) {
                extractorInput.mo29320c(C);
            } else {
                this.f15922d.m25503d(C);
                extractorInput.readFully(this.f15922d.m25506c(), 0, C);
                this.f15922d.m25499f(6);
                pesReader.m28791a(this.f15922d);
                ParsableByteArray parsableByteArray = this.f15922d;
                parsableByteArray.m25501e(parsableByteArray.m25508b());
            }
            return 0;
        }
    }

    /* renamed from: a */
    public final void m28793a(long j) {
        if (!this.f15930l) {
            this.f15930l = true;
            if (this.f15923e.m28807a() != -9223372036854775807L) {
                this.f15928j = new PsBinarySearchSeeker(this.f15923e.m28801b(), this.f15923e.m28807a(), j);
                this.f15929k.mo27182a(this.f15928j.m29419a());
                return;
            }
            this.f15929k.mo27182a(new SeekMap.Unseekable(this.f15923e.m28807a()));
        }
    }
}
