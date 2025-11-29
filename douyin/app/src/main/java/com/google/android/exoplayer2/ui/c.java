package com.google.android.exoplayer2.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import java.util.Locale;

/* compiled from: DefaultTrackNameProvider.java */
/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f5488a;

    public c(Resources resources) {
        this.f5488a = (Resources) a.a(resources);
    }

    private String b(Format format) {
        int i = format.G0;
        if (i == -1 || i < 1) {
            return "";
        }
        if (i == 1) {
            return this.f5488a.getString(R.string.exo_track_mono);
        }
        if (i == 2) {
            return this.f5488a.getString(R.string.exo_track_stereo);
        }
        if (i == 6 || i == 7) {
            return this.f5488a.getString(R.string.exo_track_surround_5_point_1);
        }
        if (i != 8) {
            return this.f5488a.getString(R.string.exo_track_surround);
        }
        return this.f5488a.getString(R.string.exo_track_surround_7_point_1);
    }

    private String c(Format format) {
        int i = format.p0;
        return i == -1 ? "" : this.f5488a.getString(R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    private String d(Format format) {
        String str = format.M0;
        return (TextUtils.isEmpty(str) || C.r0.equals(str)) ? "" : a(str);
    }

    private String e(Format format) {
        int i = format.y0;
        int i2 = format.z0;
        return (i == -1 || i2 == -1) ? "" : this.f5488a.getString(R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    private static int f(Format format) {
        int f = n.f(format.t0);
        if (f != -1) {
            return f;
        }
        if (n.i(format.q0) != null) {
            return 2;
        }
        if (n.a(format.q0) != null) {
            return 1;
        }
        if (format.y0 == -1 && format.z0 == -1) {
            return (format.G0 == -1 && format.H0 == -1) ? -1 : 1;
        }
        return 2;
    }

    @Override // com.google.android.exoplayer2.ui.g
    public String a(Format format) {
        String str;
        int f = f(format);
        if (f == 2) {
            str = a(e(format), c(format));
        } else if (f == 1) {
            str = a(d(format), b(format), c(format));
        } else {
            str = d(format);
        }
        return str.length() == 0 ? this.f5488a.getString(R.string.exo_track_unknown) : str;
    }

    private String a(String str) {
        return (b0.f5637a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayLanguage();
    }

    private String a(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f5488a.getString(R.string.exo_item_list, str, str2);
            }
        }
        return str;
    }
}
