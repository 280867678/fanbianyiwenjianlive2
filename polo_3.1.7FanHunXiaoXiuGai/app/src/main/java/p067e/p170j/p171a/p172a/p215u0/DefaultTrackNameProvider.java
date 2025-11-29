package p067e.p170j.p171a.p172a.p215u0;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.p013ui.R$string;
import java.util.Locale;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* renamed from: e.j.a.a.u0.d */
/* loaded from: classes.dex */
public class DefaultTrackNameProvider implements TrackNameProvider {

    /* renamed from: a */
    public final Resources f16120a;

    public DefaultTrackNameProvider(Resources resources) {
        Assertions.m6345a(resources);
        this.f16120a = resources;
    }

    /* renamed from: f */
    public static int m6620f(Format format) {
        int f = MimeTypes.m6168f(format.f3250h);
        if (f != -1) {
            return f;
        }
        if (MimeTypes.m6165i(format.f3247e) != null) {
            return 2;
        }
        if (MimeTypes.m6173a(format.f3247e) != null) {
            return 1;
        }
        if (format.f3255m == -1 && format.f3256n == -1) {
            return (format.f3263u == -1 && format.f3264v == -1) ? -1 : 1;
        }
        return 2;
    }

    @Override // p067e.p170j.p171a.p172a.p215u0.TrackNameProvider
    /* renamed from: a */
    public String mo6609a(Format format) {
        String str;
        int f = m6620f(format);
        if (f == 2) {
            str = m6625a(m6621e(format), m6623c(format));
        } else if (f == 1) {
            str = m6625a(m6622d(format), m6624b(format), m6623c(format));
        } else {
            str = m6622d(format);
        }
        return str.length() == 0 ? this.f16120a.getString(R$string.exo_track_unknown) : str;
    }

    /* renamed from: b */
    public final String m6624b(Format format) {
        int i = format.f3263u;
        if (i == -1 || i < 1) {
            return "";
        }
        if (i == 1) {
            return this.f16120a.getString(R$string.exo_track_mono);
        }
        if (i == 2) {
            return this.f16120a.getString(R$string.exo_track_stereo);
        }
        if (i == 6 || i == 7) {
            return this.f16120a.getString(R$string.exo_track_surround_5_point_1);
        }
        if (i != 8) {
            return this.f16120a.getString(R$string.exo_track_surround);
        }
        return this.f16120a.getString(R$string.exo_track_surround_7_point_1);
    }

    /* renamed from: c */
    public final String m6623c(Format format) {
        int i = format.f3246d;
        return i == -1 ? "" : this.f16120a.getString(R$string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: d */
    public final String m6622d(Format format) {
        if (!TextUtils.isEmpty(format.f3245c)) {
            return format.f3245c;
        }
        String str = format.f3241A;
        return (TextUtils.isEmpty(str) || "und".equals(str)) ? "" : m6626a(str);
    }

    /* renamed from: e */
    public final String m6621e(Format format) {
        int i = format.f3255m;
        int i2 = format.f3256n;
        return (i == -1 || i2 == -1) ? "" : this.f16120a.getString(R$string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* renamed from: a */
    public final String m6626a(String str) {
        return (C4643i0.f16423a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayLanguage();
    }

    /* renamed from: a */
    public final String m6625a(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f16120a.getString(R$string.exo_item_list, str, str2);
            }
        }
        return str;
    }
}
