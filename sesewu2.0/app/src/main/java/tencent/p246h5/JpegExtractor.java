package tencent.p246h5;

import android.util.Log;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p246h5.MotionPhotoDescription;
import tencent.p339k5.Mp4Extractor;
import tencent.p525q5.Metadata;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p711w5.MotionPhotoMetadata;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.h5.a */
/* loaded from: classes.dex */
public final class JpegExtractor implements Extractor {

    /* renamed from: b */
    public ExtractorOutput f10099b;

    /* renamed from: c */
    public int f10100c;

    /* renamed from: d */
    public int f10101d;

    /* renamed from: e */
    public int f10102e;

    /* renamed from: g */
    public MotionPhotoMetadata f10104g;

    /* renamed from: h */
    public ExtractorInput f10105h;

    /* renamed from: i */
    public StartOffsetExtractorInput f10106i;

    /* renamed from: j */
    public Mp4Extractor f10107j;

    /* renamed from: a */
    public final ParsableByteArray f10098a = new ParsableByteArray(6);

    /* renamed from: f */
    public long f10103f = -1;

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        if (j == 0) {
            this.f10100c = 0;
            this.f10107j = null;
        } else if (this.f10100c == 5) {
            Mp4Extractor iVar = this.f10107j;
            Objects.requireNonNull(iVar);
            iVar.mo6425a(j, j2);
        }
    }

    /* renamed from: b */
    public final void m8346b() {
        m8345d(new Metadata.AbstractC4477b[0]);
        ExtractorOutput iVar = this.f10099b;
        Objects.requireNonNull(iVar);
        iVar.mo332g();
        this.f10099b.mo333a(new SeekMap.C1491b(-9223372036854775807L, 0L));
        this.f10100c = 6;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f10099b = iVar;
    }

    /* renamed from: d */
    public final void m8345d(Metadata.AbstractC4477b... bVarArr) {
        ExtractorOutput iVar = this.f10099b;
        Objects.requireNonNull(iVar);
        TrackOutput q = iVar.mo328q(1024, 4);
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22232i = new Metadata(bVarArr);
        q.mo297d(bVar.m2579a());
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        if (m8344f(hVar) != 65496) {
            return false;
        }
        int f = m8344f(hVar);
        this.f10101d = f;
        if (f == 65504) {
            this.f10098a.m736A(2);
            hVar.mo8335r(this.f10098a.f26283a, 0, 2);
            hVar.mo8334s(this.f10098a.m706y() - 2);
            this.f10101d = m8344f(hVar);
        }
        if (this.f10101d != 65505) {
            return false;
        }
        hVar.mo8334s(2);
        this.f10098a.m736A(6);
        hVar.mo8335r(this.f10098a.f26283a, 0, 6);
        return this.f10098a.m710u() == 1165519206 && this.f10098a.m706y() == 0;
    }

    /* renamed from: f */
    public final int m8344f(ExtractorInput hVar) {
        this.f10098a.m736A(2);
        hVar.mo8335r(this.f10098a.f26283a, 0, 2);
        return this.f10098a.m706y();
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        String str;
        int i;
        String str2;
        MotionPhotoDescription bVar;
        long j;
        int i2 = this.f10100c;
        if (i2 == 0) {
            this.f10098a.m736A(2);
            hVar.readFully(this.f10098a.f26283a, 0, 2);
            int y = this.f10098a.m706y();
            this.f10101d = y;
            if (y == 65498) {
                if (this.f10103f != -1) {
                    this.f10100c = 4;
                } else {
                    m8346b();
                }
            } else if ((y < 65488 || y > 65497) && y != 65281) {
                this.f10100c = 1;
            }
            return 0;
        } else if (i2 == 1) {
            this.f10098a.m736A(2);
            hVar.readFully(this.f10098a.f26283a, 0, 2);
            this.f10102e = this.f10098a.m706y() - 2;
            this.f10100c = 2;
            return 0;
        } else if (i2 == 2) {
            if (this.f10101d == 65505) {
                int i3 = this.f10102e;
                byte[] bArr = new byte[i3];
                hVar.readFully(bArr, 0, i3);
                if (this.f10104g == null) {
                    MotionPhotoMetadata bVar2 = null;
                    if (i3 + 0 == 0) {
                        str = null;
                        i = 0;
                    } else {
                        i = 0;
                        while (i < i3 && bArr[i] != 0) {
                            i++;
                        }
                        str = C6958m0.m613p(bArr, 0, i + 0);
                        if (i < i3) {
                            i++;
                        }
                    }
                    if ("http://ns.adobe.com/xap/1.0/".equals(str)) {
                        if (i3 - i == 0) {
                            str2 = null;
                        } else {
                            int i4 = i;
                            while (i4 < i3 && bArr[i4] != 0) {
                                i4++;
                            }
                            str2 = C6958m0.m613p(bArr, i, i4 - i);
                        }
                        if (str2 != null) {
                            long b = hVar.mo8343b();
                            if (b != -1) {
                                try {
                                    bVar = XmpMotionPhotoDescriptionParser.m8332a(str2);
                                } catch (NumberFormatException | XmlPullParserException | ParserException unused) {
                                    Log.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                                    bVar = null;
                                }
                                if (bVar != null && bVar.f10109b.size() >= 2) {
                                    long j2 = -1;
                                    long j3 = -1;
                                    long j4 = -1;
                                    long j5 = -1;
                                    boolean z = false;
                                    for (int size = bVar.f10109b.size() - 1; size >= 0; size--) {
                                        MotionPhotoDescription.C2234a aVar = bVar.f10109b.get(size);
                                        z |= "video/mp4".equals(aVar.f10110a);
                                        if (size == 0) {
                                            b = 0;
                                            j = b - aVar.f10112c;
                                        } else {
                                            b -= aVar.f10111b;
                                            j = b;
                                        }
                                        if (z && b != j) {
                                            j5 = j - b;
                                            z = false;
                                            j4 = b;
                                        }
                                        if (size == 0) {
                                            j3 = j;
                                            j2 = b;
                                        }
                                    }
                                    if (!(j4 == -1 || j5 == -1 || j2 == -1 || j3 == -1)) {
                                        bVar2 = new MotionPhotoMetadata(j2, j3, bVar.f10108a, j4, j5);
                                    }
                                }
                            }
                            this.f10104g = bVar2;
                            if (bVar2 != null) {
                                this.f10103f = bVar2.f23411d;
                            }
                        }
                    }
                }
            } else {
                hVar.mo8338k(this.f10102e);
            }
            this.f10100c = 0;
            return 0;
        } else if (i2 == 4) {
            long t = hVar.mo8333t();
            long j6 = this.f10103f;
            if (t != j6) {
                qVar.f7289a = j6;
                return 1;
            }
            if (!hVar.mo8337o(this.f10098a.f26283a, 0, 1, true)) {
                m8346b();
            } else {
                hVar.mo8339j();
                if (this.f10107j == null) {
                    this.f10107j = new Mp4Extractor(0);
                }
                StartOffsetExtractorInput cVar = new StartOffsetExtractorInput(hVar, this.f10103f);
                this.f10106i = cVar;
                if (this.f10107j.mo6423e(cVar)) {
                    Mp4Extractor iVar = this.f10107j;
                    long j7 = this.f10103f;
                    ExtractorOutput iVar2 = this.f10099b;
                    Objects.requireNonNull(iVar2);
                    iVar.f12498r = new StartOffsetExtractorOutput(j7, iVar2);
                    MotionPhotoMetadata bVar3 = this.f10104g;
                    Objects.requireNonNull(bVar3);
                    m8345d(bVar3);
                    this.f10100c = 5;
                } else {
                    m8346b();
                }
            }
            return 0;
        } else if (i2 == 5) {
            if (this.f10106i == null || hVar != this.f10105h) {
                this.f10105h = hVar;
                this.f10106i = new StartOffsetExtractorInput(hVar, this.f10103f);
            }
            Mp4Extractor iVar3 = this.f10107j;
            Objects.requireNonNull(iVar3);
            int h = iVar3.mo6422h(this.f10106i, qVar);
            if (h == 1) {
                qVar.f7289a += this.f10103f;
            }
            return h;
        } else if (i2 == 6) {
            return -1;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
        Mp4Extractor iVar = this.f10107j;
        if (iVar != null) {
            Objects.requireNonNull(iVar);
        }
    }
}
