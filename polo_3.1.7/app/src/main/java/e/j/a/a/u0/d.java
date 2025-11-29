package e.j.a.a.u0;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ui.R$string;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.r;
import java.util.Locale;

/* compiled from: DefaultTrackNameProvider.java */
/* loaded from: classes.dex */
public class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f10628a;

    public d(Resources resources) {
        e.a(resources);
        this.f10628a = resources;
    }

    public static int f(Format format) {
        int f2 = r.f(format.f2379h);
        if (f2 != -1) {
            return f2;
        }
        if (r.i(format.f2376e) != null) {
            return 2;
        }
        if (r.a(format.f2376e) != null) {
            return 1;
        }
        if (format.m == -1 && format.n == -1) {
            return (format.u == -1 && format.v == -1) ? -1 : 1;
        }
        return 2;
    }

    @Override // e.j.a.a.u0.g
    public String a(Format format) {
        String str;
        int f2 = f(format);
        if (f2 == 2) {
            str = a(e(format), c(format));
        } else if (f2 == 1) {
            str = a(d(format), b(format), c(format));
        } else {
            str = d(format);
        }
        return str.length() == 0 ? this.f10628a.getString(R$string.exo_track_unknown) : str;
    }

    public final String b(Format format) {
        int i2 = format.u;
        if (i2 == -1 || i2 < 1) {
            return "";
        }
        if (i2 == 1) {
            return this.f10628a.getString(R$string.exo_track_mono);
        }
        if (i2 == 2) {
            return this.f10628a.getString(R$string.exo_track_stereo);
        }
        if (i2 == 6 || i2 == 7) {
            return this.f10628a.getString(R$string.exo_track_surround_5_point_1);
        }
        if (i2 != 8) {
            return this.f10628a.getString(R$string.exo_track_surround);
        }
        return this.f10628a.getString(R$string.exo_track_surround_7_point_1);
    }

    public final String c(Format format) {
        int i2 = format.f2375d;
        return i2 == -1 ? "" : this.f10628a.getString(R$string.exo_track_bitrate, Float.valueOf(i2 / 1000000.0f));
    }

    public final String d(Format format) {
        if (!TextUtils.isEmpty(format.f2374c)) {
            return format.f2374c;
        }
        String str = format.A;
        return (TextUtils.isEmpty(str) || "und".equals(str)) ? "" : a(str);
    }

    public final String e(Format format) {
        int i2 = format.m;
        int i3 = format.n;
        return (i2 == -1 || i3 == -1) ? "" : this.f10628a.getString(R$string.exo_track_resolution, Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public final String a(String str) {
        return (i0.f10860a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayLanguage();
    }

    public final String a(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f10628a.getString(R$string.exo_item_list, str, str2);
            }
        }
        return str;
    }
}
