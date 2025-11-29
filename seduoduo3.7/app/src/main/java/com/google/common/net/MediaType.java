package com.google.common.net;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Charsets;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class MediaType {

    /* renamed from: db */
    public final String f26210db;

    /* renamed from: eb */
    public final String f26211eb;

    /* renamed from: fb */
    public final ImmutableListMultimap<String, String> f26212fb;

    /* renamed from: gb */
    public String f26213gb;

    /* renamed from: hb */
    public int f26214hb;

    /* renamed from: ib */
    public Optional<Charset> f26215ib;

    /* renamed from: a */
    public static final ImmutableListMultimap<String, String> f26155a = ImmutableListMultimap.m18406b("charset", Ascii.m19140a(Charsets.f24390c.name()));

    /* renamed from: b */
    public static final CharMatcher f26158b = CharMatcher.m19123b().mo19110a(CharMatcher.m19120c().mo19104e()).mo19110a(CharMatcher.m19119c(' ')).mo19110a(CharMatcher.m19116e("()<>@,;:\\\"/[]?="));

    /* renamed from: c */
    public static final CharMatcher f26161c = CharMatcher.m19123b().mo19110a(CharMatcher.m19116e("\"\\\r"));

    /* renamed from: d */
    public static final CharMatcher f26164d = CharMatcher.m19124a(" \t\r\n");

    /* renamed from: e */
    public static final Map<MediaType, MediaType> f26166e = Maps.m18032c();

    /* renamed from: f */
    public static final MediaType f26168f = m17211a("*", "*");

    /* renamed from: g */
    public static final MediaType f26170g = m17211a("text", "*");

    /* renamed from: h */
    public static final MediaType f26172h = m17211a("image", "*");

    /* renamed from: i */
    public static final MediaType f26174i = m17211a("audio", "*");

    /* renamed from: j */
    public static final MediaType f26176j = m17211a("video", "*");

    /* renamed from: k */
    public static final MediaType f26178k = m17211a("application", "*");

    /* renamed from: l */
    public static final MediaType f26180l = m17208b("text", "cache-manifest");

    /* renamed from: m */
    public static final MediaType f26182m = m17208b("text", "css");

    /* renamed from: n */
    public static final MediaType f26184n = m17208b("text", "csv");

    /* renamed from: o */
    public static final MediaType f26186o = m17208b("text", "html");

    /* renamed from: p */
    public static final MediaType f26188p = m17208b("text", "calendar");

    /* renamed from: q */
    public static final MediaType f26190q = m17208b("text", "plain");

    /* renamed from: r */
    public static final MediaType f26192r = m17208b("text", "javascript");

    /* renamed from: s */
    public static final MediaType f26194s = m17208b("text", "tab-separated-values");

    /* renamed from: t */
    public static final MediaType f26196t = m17208b("text", "vcard");

    /* renamed from: u */
    public static final MediaType f26198u = m17208b("text", "vnd.wap.wml");

    /* renamed from: v */
    public static final MediaType f26200v = m17208b("text", "xml");

    /* renamed from: w */
    public static final MediaType f26202w = m17208b("text", "vtt");

    /* renamed from: x */
    public static final MediaType f26204x = m17211a("image", "bmp");

    /* renamed from: y */
    public static final MediaType f26206y = m17211a("image", "x-canon-crw");

    /* renamed from: z */
    public static final MediaType f26208z = m17211a("image", "gif");

    /* renamed from: A */
    public static final MediaType f26102A = m17211a("image", "vnd.microsoft.icon");

    /* renamed from: B */
    public static final MediaType f26104B = m17211a("image", "jpeg");

    /* renamed from: C */
    public static final MediaType f26106C = m17211a("image", "png");

    /* renamed from: D */
    public static final MediaType f26108D = m17211a("image", "vnd.adobe.photoshop");

    /* renamed from: E */
    public static final MediaType f26110E = m17208b("image", "svg+xml");

    /* renamed from: F */
    public static final MediaType f26112F = m17211a("image", "tiff");

    /* renamed from: G */
    public static final MediaType f26114G = m17211a("image", "webp");

    /* renamed from: H */
    public static final MediaType f26116H = m17211a("audio", "mp4");

    /* renamed from: I */
    public static final MediaType f26118I = m17211a("audio", "mpeg");

    /* renamed from: J */
    public static final MediaType f26120J = m17211a("audio", "ogg");

    /* renamed from: K */
    public static final MediaType f26122K = m17211a("audio", "webm");

    /* renamed from: L */
    public static final MediaType f26124L = m17211a("audio", "l16");

    /* renamed from: M */
    public static final MediaType f26126M = m17211a("audio", "l24");

    /* renamed from: N */
    public static final MediaType f26128N = m17211a("audio", "basic");

    /* renamed from: O */
    public static final MediaType f26130O = m17211a("audio", "aac");

    /* renamed from: P */
    public static final MediaType f26132P = m17211a("audio", "vorbis");

    /* renamed from: Q */
    public static final MediaType f26134Q = m17211a("audio", "x-ms-wma");

    /* renamed from: R */
    public static final MediaType f26136R = m17211a("audio", "x-ms-wax");

    /* renamed from: S */
    public static final MediaType f26138S = m17211a("audio", "vnd.rn-realaudio");

    /* renamed from: T */
    public static final MediaType f26140T = m17211a("audio", "vnd.wave");

    /* renamed from: U */
    public static final MediaType f26142U = m17211a("video", "mp4");

    /* renamed from: V */
    public static final MediaType f26144V = m17211a("video", "mpeg");

    /* renamed from: W */
    public static final MediaType f26146W = m17211a("video", "ogg");

    /* renamed from: X */
    public static final MediaType f26148X = m17211a("video", "quicktime");

    /* renamed from: Y */
    public static final MediaType f26150Y = m17211a("video", "webm");

    /* renamed from: Z */
    public static final MediaType f26152Z = m17211a("video", "x-ms-wmv");

    /* renamed from: aa */
    public static final MediaType f26156aa = m17211a("video", "x-flv");

    /* renamed from: ba */
    public static final MediaType f26159ba = m17211a("video", "3gpp");

    /* renamed from: ca */
    public static final MediaType f26162ca = m17211a("video", "3gpp2");

    /* renamed from: da */
    public static final MediaType f26165da = m17208b("application", "xml");

    /* renamed from: ea */
    public static final MediaType f26167ea = m17208b("application", "atom+xml");

    /* renamed from: fa */
    public static final MediaType f26169fa = m17211a("application", "x-bzip2");

    /* renamed from: ga */
    public static final MediaType f26171ga = m17208b("application", "dart");

    /* renamed from: ha */
    public static final MediaType f26173ha = m17211a("application", "vnd.apple.pkpass");

    /* renamed from: ia */
    public static final MediaType f26175ia = m17211a("application", "vnd.ms-fontobject");

    /* renamed from: ja */
    public static final MediaType f26177ja = m17211a("application", "epub+zip");

    /* renamed from: ka */
    public static final MediaType f26179ka = m17211a("application", "x-www-form-urlencoded");

    /* renamed from: la */
    public static final MediaType f26181la = m17211a("application", "pkcs12");

    /* renamed from: ma */
    public static final MediaType f26183ma = m17211a("application", "binary");

    /* renamed from: na */
    public static final MediaType f26185na = m17211a("application", "x-gzip");

    /* renamed from: oa */
    public static final MediaType f26187oa = m17211a("application", "hal+json");

    /* renamed from: pa */
    public static final MediaType f26189pa = m17208b("application", "javascript");

    /* renamed from: qa */
    public static final MediaType f26191qa = m17211a("application", "jose");

    /* renamed from: ra */
    public static final MediaType f26193ra = m17211a("application", "jose+json");

    /* renamed from: sa */
    public static final MediaType f26195sa = m17208b("application", "json");

    /* renamed from: ta */
    public static final MediaType f26197ta = m17208b("application", "manifest+json");

    /* renamed from: ua */
    public static final MediaType f26199ua = m17211a("application", "vnd.google-earth.kml+xml");

    /* renamed from: va */
    public static final MediaType f26201va = m17211a("application", "vnd.google-earth.kmz");

    /* renamed from: wa */
    public static final MediaType f26203wa = m17211a("application", "mbox");

    /* renamed from: xa */
    public static final MediaType f26205xa = m17211a("application", "x-apple-aspen-config");

    /* renamed from: ya */
    public static final MediaType f26207ya = m17211a("application", "vnd.ms-excel");

    /* renamed from: za */
    public static final MediaType f26209za = m17211a("application", "vnd.ms-outlook");

    /* renamed from: Aa */
    public static final MediaType f26103Aa = m17211a("application", "vnd.ms-powerpoint");

    /* renamed from: Ba */
    public static final MediaType f26105Ba = m17211a("application", "msword");

    /* renamed from: Ca */
    public static final MediaType f26107Ca = m17211a("application", "wasm");

    /* renamed from: Da */
    public static final MediaType f26109Da = m17211a("application", "x-nacl");

    /* renamed from: Ea */
    public static final MediaType f26111Ea = m17211a("application", "x-pnacl");

    /* renamed from: Fa */
    public static final MediaType f26113Fa = m17211a("application", "octet-stream");

    /* renamed from: Ga */
    public static final MediaType f26115Ga = m17211a("application", "ogg");

    /* renamed from: Ha */
    public static final MediaType f26117Ha = m17211a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");

    /* renamed from: Ia */
    public static final MediaType f26119Ia = m17211a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");

    /* renamed from: Ja */
    public static final MediaType f26121Ja = m17211a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    /* renamed from: Ka */
    public static final MediaType f26123Ka = m17211a("application", "vnd.oasis.opendocument.graphics");

    /* renamed from: La */
    public static final MediaType f26125La = m17211a("application", "vnd.oasis.opendocument.presentation");

    /* renamed from: Ma */
    public static final MediaType f26127Ma = m17211a("application", "vnd.oasis.opendocument.spreadsheet");

    /* renamed from: Na */
    public static final MediaType f26129Na = m17211a("application", "vnd.oasis.opendocument.text");

    /* renamed from: Oa */
    public static final MediaType f26131Oa = m17211a("application", "pdf");

    /* renamed from: Pa */
    public static final MediaType f26133Pa = m17211a("application", "postscript");

    /* renamed from: Qa */
    public static final MediaType f26135Qa = m17211a("application", "protobuf");

    /* renamed from: Ra */
    public static final MediaType f26137Ra = m17208b("application", "rdf+xml");

    /* renamed from: Sa */
    public static final MediaType f26139Sa = m17208b("application", "rtf");

    /* renamed from: Ta */
    public static final MediaType f26141Ta = m17211a("application", "font-sfnt");

    /* renamed from: Ua */
    public static final MediaType f26143Ua = m17211a("application", "x-shockwave-flash");

    /* renamed from: Va */
    public static final MediaType f26145Va = m17211a("application", "vnd.sketchup.skp");

    /* renamed from: Wa */
    public static final MediaType f26147Wa = m17208b("application", "soap+xml");

    /* renamed from: Xa */
    public static final MediaType f26149Xa = m17211a("application", "x-tar");

    /* renamed from: Ya */
    public static final MediaType f26151Ya = m17211a("application", "font-woff");

    /* renamed from: Za */
    public static final MediaType f26153Za = m17211a("application", "font-woff2");

    /* renamed from: _a */
    public static final MediaType f26154_a = m17208b("application", "xhtml+xml");

    /* renamed from: ab */
    public static final MediaType f26157ab = m17208b("application", "xrd+xml");

    /* renamed from: bb */
    public static final MediaType f26160bb = m17211a("application", "zip");

    /* renamed from: cb */
    public static final Joiner.MapJoiner f26163cb = Joiner.m19075a("; ").mo19067c("=");

    /* loaded from: classes2.dex */
    private static final class Tokenizer {
    }

    public MediaType(String str, String str2, ImmutableListMultimap<String, String> immutableListMultimap) {
        this.f26210db = str;
        this.f26211eb = str2;
        this.f26212fb = immutableListMultimap;
    }

    /* renamed from: b */
    public static MediaType m17208b(String str, String str2) {
        MediaType mediaType = new MediaType(str, str2, f26155a);
        m17213a(mediaType);
        mediaType.f26215ib = Optional.m19048b(Charsets.f24390c);
        return mediaType;
    }

    /* renamed from: c */
    public final Map<String, ImmutableMultiset<String>> m17207c() {
        return Maps.m18059a((Map) this.f26212fb.mo17630i(), (Function) new Function<Collection<String>, ImmutableMultiset<String>>() { // from class: com.google.common.net.MediaType.1
            /* renamed from: a */
            public ImmutableMultiset<String> apply(Collection<String> collection) {
                return ImmutableMultiset.m18386a((Iterable) collection);
            }
        });
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaType)) {
            return false;
        }
        MediaType mediaType = (MediaType) obj;
        return this.f26210db.equals(mediaType.f26210db) && this.f26211eb.equals(mediaType.f26211eb) && m17207c().equals(mediaType.m17207c());
    }

    public int hashCode() {
        int i = this.f26214hb;
        if (i != 0) {
            return i;
        }
        int a = Objects.m19051a(this.f26210db, this.f26211eb, m17207c());
        this.f26214hb = a;
        return a;
    }

    public String toString() {
        String str = this.f26213gb;
        if (str != null) {
            return str;
        }
        String b = m17210b();
        this.f26213gb = b;
        return b;
    }

    /* renamed from: a */
    public static MediaType m17211a(String str, String str2) {
        MediaType mediaType = new MediaType(str, str2, ImmutableListMultimap.m18404n());
        m17213a(mediaType);
        mediaType.f26215ib = Optional.m19049b();
        return mediaType;
    }

    /* renamed from: b */
    public final String m17210b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f26210db);
        sb.append('/');
        sb.append(this.f26211eb);
        if (!this.f26212fb.isEmpty()) {
            sb.append("; ");
            f26163cb.m19065a(sb, Multimaps.m17945a((ListMultimap) this.f26212fb, (Function) new Function<String, String>() { // from class: com.google.common.net.MediaType.2
                /* renamed from: a */
                public String apply(String str) {
                    return MediaType.f26158b.mo19106c(str) ? str : MediaType.m17209b(str);
                }
            }).entries());
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static MediaType m17213a(MediaType mediaType) {
        f26166e.put(mediaType, mediaType);
        return mediaType;
    }

    /* renamed from: b */
    public static String m17209b(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\r' || charAt == '\\' || charAt == '\"') {
                sb.append('\\');
            }
            sb.append(charAt);
        }
        sb.append('\"');
        return sb.toString();
    }
}
