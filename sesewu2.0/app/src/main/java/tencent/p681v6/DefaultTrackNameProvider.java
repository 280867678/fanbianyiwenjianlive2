package tencent.p681v6;

import android.content.res.Resources;
import android.text.TextUtils;
import com.qq.ssw6.R;
import java.util.Locale;
import java.util.Objects;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;

/* renamed from: tencent.v6.g0 */
/* loaded from: classes.dex */
public class DefaultTrackNameProvider implements TrackNameProvider {

    /* renamed from: a */
    public final Resources f22357a;

    public DefaultTrackNameProvider(Resources resources) {
        Objects.requireNonNull(resources);
        this.f22357a = resources;
    }

    @Override // tencent.p681v6.TrackNameProvider
    /* renamed from: a */
    public String mo2389a(Format y0Var) {
        String str;
        int i = MimeTypes.m569i(y0Var.f22205l);
        if (i == -1) {
            if (MimeTypes.m568j(y0Var.f22202i) == null) {
                if (MimeTypes.m576b(y0Var.f22202i) == null) {
                    if (y0Var.f22210q == -1 && y0Var.f22211r == -1) {
                        if (y0Var.f22218y == -1 && y0Var.f22219z == -1) {
                            i = -1;
                        }
                    }
                }
                i = 1;
            }
            i = 2;
        }
        String str2 = "";
        if (i == 2) {
            String[] strArr = new String[3];
            strArr[0] = m2529d(y0Var);
            int i2 = y0Var.f22210q;
            int i3 = y0Var.f22211r;
            if (!(i2 == -1 || i3 == -1)) {
                str2 = this.f22357a.getString(R.string.exo_track_resolution, Integer.valueOf(i2), Integer.valueOf(i3));
            }
            strArr[1] = str2;
            strArr[2] = m2531b(y0Var);
            str = m2528e(strArr);
        } else if (i == 1) {
            String[] strArr2 = new String[3];
            strArr2[0] = m2530c(y0Var);
            int i4 = y0Var.f22218y;
            if (i4 != -1 && i4 >= 1) {
                if (i4 == 1) {
                    str2 = this.f22357a.getString(R.string.exo_track_mono);
                } else if (i4 == 2) {
                    str2 = this.f22357a.getString(R.string.exo_track_stereo);
                } else if (i4 == 6 || i4 == 7) {
                    str2 = this.f22357a.getString(R.string.exo_track_surround_5_point_1);
                } else if (i4 != 8) {
                    str2 = this.f22357a.getString(R.string.exo_track_surround);
                } else {
                    str2 = this.f22357a.getString(R.string.exo_track_surround_7_point_1);
                }
            }
            strArr2[1] = str2;
            strArr2[2] = m2531b(y0Var);
            str = m2528e(strArr2);
        } else {
            str = m2530c(y0Var);
        }
        return str.length() == 0 ? this.f22357a.getString(R.string.exo_track_unknown) : str;
    }

    /* renamed from: b */
    public final String m2531b(Format y0Var) {
        int i = y0Var.f22201h;
        return i == -1 ? "" : this.f22357a.getString(R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: c */
    public final String m2530c(Format y0Var) {
        String str;
        String[] strArr = new String[2];
        String str2 = y0Var.f22196c;
        String str3 = "";
        if (TextUtils.isEmpty(str2) || "und".equals(str2)) {
            str = str3;
        } else {
            str = (C6958m0.f26345a >= 21 ? Locale.forLanguageTag(str2) : new Locale(str2)).getDisplayName();
        }
        strArr[0] = str;
        strArr[1] = m2529d(y0Var);
        String e = m2528e(strArr);
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        if (!TextUtils.isEmpty(y0Var.f22195b)) {
            str3 = y0Var.f22195b;
        }
        return str3;
    }

    /* renamed from: d */
    public final String m2529d(Format y0Var) {
        String string = (y0Var.f22198e & 2) != 0 ? this.f22357a.getString(R.string.exo_track_role_alternate) : "";
        if ((y0Var.f22198e & 4) != 0) {
            string = m2528e(string, this.f22357a.getString(R.string.exo_track_role_supplementary));
        }
        if ((y0Var.f22198e & 8) != 0) {
            string = m2528e(string, this.f22357a.getString(R.string.exo_track_role_commentary));
        }
        return (y0Var.f22198e & 1088) != 0 ? m2528e(string, this.f22357a.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    /* renamed from: e */
    public final String m2528e(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f22357a.getString(R.string.exo_item_list, str, str2);
            }
        }
        return str;
    }
}
