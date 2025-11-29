package com.google.android.exoplayer2.p180ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.ui.c */
/* loaded from: classes.dex */
public class DefaultTrackNameProvider implements TrackNameProvider {

    /* renamed from: a */
    private final Resources f17945a;

    public DefaultTrackNameProvider(Resources resources) {
        this.f17945a = (Resources) Assertions.m20406a(resources);
    }

    @Override // com.google.android.exoplayer2.p180ui.TrackNameProvider
    /* renamed from: a */
    public String mo20664a(Format format) {
        String str;
        int f = m20682f(format);
        if (f == 2) {
            str = m20687a(m20686b(format), m20685c(format));
        } else if (f == 1) {
            str = m20687a(m20683e(format), m20684d(format), m20685c(format));
        } else {
            str = m20683e(format);
        }
        return str.length() == 0 ? this.f17945a.getString(C2462R.string.exo_track_unknown) : str;
    }

    /* renamed from: b */
    private String m20686b(Format format) {
        int i = format.f13192m;
        int i2 = format.f13193n;
        return (i == -1 || i2 == -1) ? "" : this.f17945a.getString(C2462R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* renamed from: c */
    private String m20685c(Format format) {
        int i = format.f13183d;
        return i == -1 ? "" : this.f17945a.getString(C2462R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: d */
    private String m20684d(Format format) {
        int i = format.f13200u;
        if (i == -1 || i < 1) {
            return "";
        }
        switch (i) {
            case 1:
                return this.f17945a.getString(C2462R.string.exo_track_mono);
            case 2:
                return this.f17945a.getString(C2462R.string.exo_track_stereo);
            case 3:
            case 4:
            case 5:
            default:
                return this.f17945a.getString(C2462R.string.exo_track_surround);
            case 6:
            case 7:
                return this.f17945a.getString(C2462R.string.exo_track_surround_5_point_1);
            case 8:
                return this.f17945a.getString(C2462R.string.exo_track_surround_7_point_1);
        }
    }

    /* renamed from: e */
    private String m20683e(Format format) {
        String str = format.f13179A;
        return (TextUtils.isEmpty(str) || C2061C.f13102ar.equals(str)) ? "" : m20688a(str);
    }

    /* renamed from: a */
    private String m20688a(String str) {
        return (C2493ab.f18334a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayLanguage();
    }

    /* renamed from: a */
    private String m20687a(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f17945a.getString(C2462R.string.exo_item_list, str, str2);
            }
        }
        return str;
    }

    /* renamed from: f */
    private static int m20682f(Format format) {
        int h = MimeTypes.m20240h(format.f13187h);
        if (h != -1) {
            return h;
        }
        if (MimeTypes.m20243e(format.f13184e) != null) {
            return 2;
        }
        if (MimeTypes.m20242f(format.f13184e) != null) {
            return 1;
        }
        if (format.f13192m == -1 && format.f13193n == -1) {
            return (format.f13200u == -1 && format.f13201v == -1) ? -1 : 1;
        }
        return 2;
    }
}
