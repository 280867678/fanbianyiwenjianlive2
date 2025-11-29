package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.p194a.Cea608Decoder;
import com.google.android.exoplayer2.text.p194a.Cea708Decoder;
import com.google.android.exoplayer2.text.p195b.DvbDecoder;
import com.google.android.exoplayer2.text.p196c.PgsDecoder;
import com.google.android.exoplayer2.text.p197d.SsaDecoder;
import com.google.android.exoplayer2.text.p198e.SubripDecoder;
import com.google.android.exoplayer2.text.p199f.Tx3gDecoder;
import com.google.android.exoplayer2.text.ttml.TtmlDecoder;
import com.google.android.exoplayer2.text.webvtt.Mp4WebvttDecoder;
import com.google.android.exoplayer2.text.webvtt.WebvttDecoder;
import com.google.android.exoplayer2.util.MimeTypes;

/* renamed from: com.google.android.exoplayer2.text.e */
/* loaded from: classes.dex */
public interface SubtitleDecoderFactory {

    /* renamed from: a */
    public static final SubtitleDecoderFactory f19348a = new SubtitleDecoderFactory() { // from class: com.google.android.exoplayer2.text.e.1
        @Override // com.google.android.exoplayer2.text.SubtitleDecoderFactory
        /* renamed from: a */
        public boolean mo23772a(Format format) {
            String str = format.f15213h;
            return MimeTypes.f20429O.equals(str) || MimeTypes.f20430P.equals(str) || MimeTypes.f20440Z.equals(str) || MimeTypes.f20443ab.equals(str) || MimeTypes.f20439Y.equals(str) || MimeTypes.f20442aa.equals(str) || MimeTypes.f20437W.equals(str) || MimeTypes.f20444ac.equals(str) || MimeTypes.f20438X.equals(str) || MimeTypes.f20451aj.equals(str) || MimeTypes.f20447af.equals(str);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.android.exoplayer2.text.SubtitleDecoderFactory
        /* renamed from: b */
        public SubtitleDecoder mo23771b(Format format) {
            char c;
            String str = format.f15213h;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals(MimeTypes.f20451aj)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -1248334819:
                    if (str.equals(MimeTypes.f20447af)) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1026075066:
                    if (str.equals(MimeTypes.f20443ab)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1004728940:
                    if (str.equals(MimeTypes.f20429O)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 691401887:
                    if (str.equals(MimeTypes.f20442aa)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 822864842:
                    if (str.equals(MimeTypes.f20430P)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 930165504:
                    if (str.equals(MimeTypes.f20444ac)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566015601:
                    if (str.equals(MimeTypes.f20437W)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566016562:
                    if (str.equals(MimeTypes.f20438X)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1668750253:
                    if (str.equals(MimeTypes.f20439Y)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1693976202:
                    if (str.equals(MimeTypes.f20440Z)) {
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
                    return new SsaDecoder(format.f15215j);
                case 2:
                    return new Mp4WebvttDecoder();
                case 3:
                    return new TtmlDecoder();
                case 4:
                    return new SubripDecoder();
                case 5:
                    return new Tx3gDecoder(format.f15215j);
                case 6:
                case 7:
                    return new Cea608Decoder(format.f15213h, format.f15206B);
                case '\b':
                    return new Cea708Decoder(format.f15206B);
                case '\t':
                    return new DvbDecoder(format.f15215j);
                case '\n':
                    return new PgsDecoder();
                default:
                    throw new IllegalArgumentException("Attempted to create decoder for unsupported format");
            }
        }
    };

    /* renamed from: a */
    boolean mo23772a(Format format);

    /* renamed from: b */
    SubtitleDecoder mo23771b(Format format);
}
