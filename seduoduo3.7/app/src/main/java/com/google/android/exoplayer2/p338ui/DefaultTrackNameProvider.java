package com.google.android.exoplayer2.p338ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.ui.DefaultTrackNameProvider */
/* loaded from: classes.dex */
public class DefaultTrackNameProvider implements TrackNameProvider {

    /* renamed from: a */
    public final Resources f18735a;

    public DefaultTrackNameProvider(Resources resources) {
        Assertions.m25717a(resources);
        this.f18735a = resources;
    }

    /* renamed from: i */
    public static int m26387i(Format format) {
        int g = MimeTypes.m25571g(format.f13932l);
        if (g != -1) {
            return g;
        }
        if (MimeTypes.m25568j(format.f13929i) != null) {
            return 2;
        }
        if (MimeTypes.m25581a(format.f13929i) != null) {
            return 1;
        }
        if (format.f13937q == -1 && format.f13938r == -1) {
            return (format.f13945y == -1 && format.f13946z == -1) ? -1 : 1;
        }
        return 2;
    }

    @Override // com.google.android.exoplayer2.p338ui.TrackNameProvider
    /* renamed from: a */
    public String mo26049a(Format format) {
        String str;
        int i = m26387i(format);
        if (i == 2) {
            str = m26395a(m26388h(format), m26389g(format), m26393c(format));
        } else if (i == 1) {
            str = m26395a(m26391e(format), m26394b(format), m26393c(format));
        } else {
            str = m26391e(format);
        }
        return str.length() == 0 ? this.f18735a.getString(C3120R.string.exo_track_unknown) : str;
    }

    /* renamed from: b */
    public final String m26394b(Format format) {
        int i = format.f13945y;
        if (i == -1 || i < 1) {
            return "";
        }
        if (i == 1) {
            return this.f18735a.getString(C3120R.string.exo_track_mono);
        }
        if (i == 2) {
            return this.f18735a.getString(C3120R.string.exo_track_stereo);
        }
        if (i == 6 || i == 7) {
            return this.f18735a.getString(C3120R.string.exo_track_surround_5_point_1);
        }
        if (i != 8) {
            return this.f18735a.getString(C3120R.string.exo_track_surround);
        }
        return this.f18735a.getString(C3120R.string.exo_track_surround_7_point_1);
    }

    /* renamed from: c */
    public final String m26393c(Format format) {
        int i = format.f13928h;
        return i == -1 ? "" : this.f18735a.getString(C3120R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: d */
    public final String m26392d(Format format) {
        return TextUtils.isEmpty(format.f13922b) ? "" : format.f13922b;
    }

    /* renamed from: e */
    public final String m26391e(Format format) {
        String a = m26395a(m26390f(format), m26388h(format));
        return TextUtils.isEmpty(a) ? m26392d(format) : a;
    }

    /* renamed from: f */
    public final String m26390f(Format format) {
        String str = format.f13923c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        return (Util.f19577a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayName();
    }

    /* renamed from: g */
    public final String m26389g(Format format) {
        int i = format.f13937q;
        int i2 = format.f13938r;
        return (i == -1 || i2 == -1) ? "" : this.f18735a.getString(C3120R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* renamed from: h */
    public final String m26388h(Format format) {
        String string = (format.f13925e & 2) != 0 ? this.f18735a.getString(C3120R.string.exo_track_role_alternate) : "";
        if ((format.f13925e & 4) != 0) {
            string = m26395a(string, this.f18735a.getString(C3120R.string.exo_track_role_supplementary));
        }
        if ((format.f13925e & 8) != 0) {
            string = m26395a(string, this.f18735a.getString(C3120R.string.exo_track_role_commentary));
        }
        return (format.f13925e & 1088) != 0 ? m26395a(string, this.f18735a.getString(C3120R.string.exo_track_role_closed_captions)) : string;
    }

    /* renamed from: a */
    public final String m26395a(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f18735a.getString(C3120R.string.exo_item_list, str, str2);
            }
        }
        return str;
    }
}
