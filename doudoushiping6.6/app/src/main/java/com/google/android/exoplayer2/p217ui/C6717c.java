package com.google.android.exoplayer2.p217ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.ui.c */
/* loaded from: classes4.dex */
public class C6717c implements AbstractC6733h {

    /* renamed from: a */
    private final Resources f22042a;

    public C6717c(Resources resources) {
        this.f22042a = (Resources) C6808a.m47828a(resources);
    }

    @Override // com.google.android.exoplayer2.p217ui.AbstractC6733h
    /* renamed from: a */
    public String mo48091a(Format format) {
        String str;
        int f = m48160f(format);
        if (f == 2) {
            str = m48165a(m48164b(format), m48163c(format));
        } else if (f == 1) {
            str = m48165a(m48161e(format), m48162d(format), m48163c(format));
        } else {
            str = m48161e(format);
        }
        return str.length() == 0 ? this.f22042a.getString(C6709R.string.exo_track_unknown) : str;
    }

    /* renamed from: b */
    private String m48164b(Format format) {
        int i = format.f17204m;
        int i2 = format.f17205n;
        return (i == -1 || i2 == -1) ? "" : this.f22042a.getString(C6709R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* renamed from: c */
    private String m48163c(Format format) {
        int i = format.f17195d;
        return i == -1 ? "" : this.f22042a.getString(C6709R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: d */
    private String m48162d(Format format) {
        int i = format.f17212u;
        if (i == -1 || i < 1) {
            return "";
        }
        if (i == 1) {
            return this.f22042a.getString(C6709R.string.exo_track_mono);
        }
        if (i == 2) {
            return this.f22042a.getString(C6709R.string.exo_track_stereo);
        }
        if (i == 6 || i == 7) {
            return this.f22042a.getString(C6709R.string.exo_track_surround_5_point_1);
        }
        if (i != 8) {
            return this.f22042a.getString(C6709R.string.exo_track_surround);
        }
        return this.f22042a.getString(C6709R.string.exo_track_surround_7_point_1);
    }

    /* renamed from: e */
    private String m48161e(Format format) {
        String str = format.f17191A;
        return (TextUtils.isEmpty(str) || C6011c.f17734ar.equals(str)) ? "" : m48166a(str);
    }

    /* renamed from: a */
    private String m48166a(String str) {
        return (C6812ad.f22479a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayLanguage();
    }

    /* renamed from: a */
    private String m48165a(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f22042a.getString(C6709R.string.exo_item_list, str, str2);
            }
        }
        return str;
    }

    /* renamed from: f */
    private static int m48160f(Format format) {
        int h = C6828n.m47648h(format.f17199h);
        if (h != -1) {
            return h;
        }
        if (C6828n.m47651e(format.f17196e) != null) {
            return 2;
        }
        if (C6828n.m47650f(format.f17196e) != null) {
            return 1;
        }
        if (format.f17204m == -1 && format.f17205n == -1) {
            return (format.f17212u == -1 && format.f17213v == -1) ? -1 : 1;
        }
        return 2;
    }
}
