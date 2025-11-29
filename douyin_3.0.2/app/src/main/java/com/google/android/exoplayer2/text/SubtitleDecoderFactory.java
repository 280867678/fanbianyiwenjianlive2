package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.p174a.Cea608Decoder;
import com.google.android.exoplayer2.text.p174a.Cea708Decoder;
import com.google.android.exoplayer2.text.p175b.DvbDecoder;
import com.google.android.exoplayer2.text.p176c.PgsDecoder;
import com.google.android.exoplayer2.text.p177d.SsaDecoder;
import com.google.android.exoplayer2.text.p178e.SubripDecoder;
import com.google.android.exoplayer2.text.p179f.Tx3gDecoder;
import com.google.android.exoplayer2.text.ttml.TtmlDecoder;
import com.google.android.exoplayer2.text.webvtt.Mp4WebvttDecoder;
import com.google.android.exoplayer2.text.webvtt.WebvttDecoder;
import com.google.android.exoplayer2.util.MimeTypes;

/* renamed from: com.google.android.exoplayer2.text.e */
/* loaded from: classes.dex */
public interface SubtitleDecoderFactory {

    /* renamed from: a */
    public static final SubtitleDecoderFactory f17322a = new SubtitleDecoderFactory() { // from class: com.google.android.exoplayer2.text.e.1
        @Override // com.google.android.exoplayer2.text.SubtitleDecoderFactory
        /* renamed from: a */
        public boolean mo21187a(Format format) {
            String str = format.f13187h;
            return MimeTypes.f18403O.equals(str) || MimeTypes.f18404P.equals(str) || MimeTypes.f18414Z.equals(str) || MimeTypes.f18417ab.equals(str) || MimeTypes.f18413Y.equals(str) || MimeTypes.f18416aa.equals(str) || MimeTypes.f18411W.equals(str) || MimeTypes.f18418ac.equals(str) || MimeTypes.f18412X.equals(str) || MimeTypes.f18425aj.equals(str) || MimeTypes.f18421af.equals(str);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.android.exoplayer2.text.SubtitleDecoderFactory
        /* renamed from: b */
        public SubtitleDecoder mo21186b(Format format) {
            char c;
            String str = format.f13187h;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals(MimeTypes.f18425aj)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -1248334819:
                    if (str.equals(MimeTypes.f18421af)) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1026075066:
                    if (str.equals(MimeTypes.f18417ab)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1004728940:
                    if (str.equals(MimeTypes.f18403O)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 691401887:
                    if (str.equals(MimeTypes.f18416aa)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 822864842:
                    if (str.equals(MimeTypes.f18404P)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 930165504:
                    if (str.equals(MimeTypes.f18418ac)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566015601:
                    if (str.equals(MimeTypes.f18411W)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566016562:
                    if (str.equals(MimeTypes.f18412X)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1668750253:
                    if (str.equals(MimeTypes.f18413Y)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1693976202:
                    if (str.equals(MimeTypes.f18414Z)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return new WebvttDecoder();
                case 1:
                    return new SsaDecoder(format.f13189j);
                case 2:
                    return new Mp4WebvttDecoder();
                case 3:
                    return new TtmlDecoder();
                case 4:
                    return new SubripDecoder();
                case 5:
                    return new Tx3gDecoder(format.f13189j);
                case 6:
                case 7:
                    return new Cea608Decoder(format.f13187h, format.f13180B);
                case '\b':
                    return new Cea708Decoder(format.f13180B);
                case '\t':
                    return new DvbDecoder(format.f13189j);
                case '\n':
                    return new PgsDecoder();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }
    };

    /* renamed from: a */
    boolean mo21187a(Format format);

    /* renamed from: b */
    SubtitleDecoder mo21186b(Format format);
}
