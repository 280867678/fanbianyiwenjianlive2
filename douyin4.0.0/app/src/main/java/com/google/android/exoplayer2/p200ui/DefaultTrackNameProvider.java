package com.google.android.exoplayer2.p200ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.ui.c */
/* loaded from: classes.dex */
public class DefaultTrackNameProvider implements TrackNameProvider {

    /* renamed from: a */
    private final Resources f19971a;

    public DefaultTrackNameProvider(Resources resources) {
        this.f19971a = (Resources) Assertions.m22991a(resources);
    }

    @Override // com.google.android.exoplayer2.p200ui.TrackNameProvider
    /* renamed from: a */
    public String mo23249a(Format format) {
        String str;
        int f = m23267f(format);
        if (f == 2) {
            str = m23272a(m23271b(format), m23270c(format));
        } else if (f == 1) {
            str = m23272a(m23268e(format), m23269d(format), m23270c(format));
        } else {
            str = m23268e(format);
        }
        return str.length() == 0 ? this.f19971a.getString(C2824R.string.exo_track_unknown) : str;
    }

    /* renamed from: b */
    private String m23271b(Format format) {
        int i = format.f15218m;
        int i2 = format.f15219n;
        return (i == -1 || i2 == -1) ? "" : this.f19971a.getString(C2824R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* renamed from: c */
    private String m23270c(Format format) {
        int i = format.f15209d;
        return i == -1 ? "" : this.f19971a.getString(C2824R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: d */
    private String m23269d(Format format) {
        int i = format.f15226u;
        if (i == -1 || i < 1) {
            return "";
        }
        switch (i) {
            case 1:
                return this.f19971a.getString(C2824R.string.exo_track_mono);
            case 2:
                return this.f19971a.getString(C2824R.string.exo_track_stereo);
            case 3:
            case 4:
            case 5:
            default:
                return this.f19971a.getString(C2824R.string.exo_track_surround);
            case 6:
            case 7:
                return this.f19971a.getString(C2824R.string.exo_track_surround_5_point_1);
            case 8:
                return this.f19971a.getString(C2824R.string.exo_track_surround_7_point_1);
        }
    }

    /* renamed from: e */
    private String m23268e(Format format) {
        String str = format.f15205A;
        return (TextUtils.isEmpty(str) || C2423C.f15128ar.equals(str)) ? "" : m23273a(str);
    }

    /* renamed from: a */
    private String m23273a(String str) {
        return (C2855ab.f20360a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayLanguage();
    }

    /* renamed from: a */
    private String m23272a(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f19971a.getString(C2824R.string.exo_item_list, str, str2);
            }
        }
        return str;
    }

    /* renamed from: f */
    private static int m23267f(Format format) {
        int h = MimeTypes.m22825h(format.f15213h);
        if (h != -1) {
            return h;
        }
        if (MimeTypes.m22828e(format.f15210e) != null) {
            return 2;
        }
        if (MimeTypes.m22827f(format.f15210e) != null) {
            return 1;
        }
        if (format.f15218m == -1 && format.f15219n == -1) {
            return (format.f15226u == -1 && format.f15227v == -1) ? -1 : 1;
        }
        return 2;
    }
}
