package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

@SafeParcelable.Class(creator = "WebImageCreator")
/* loaded from: classes.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new C3153f();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21398a;
    @SafeParcelable.Field(getter = "getUrl", m21352id = 2)

    /* renamed from: b */
    private final Uri f21399b;
    @SafeParcelable.Field(getter = "getWidth", m21352id = 3)

    /* renamed from: c */
    private final int f21400c;
    @SafeParcelable.Field(getter = "getHeight", m21352id = 4)

    /* renamed from: d */
    private final int f21401d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public WebImage(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) Uri uri, @SafeParcelable.Param(m21351id = 3) int i2, @SafeParcelable.Param(m21351id = 4) int i3) {
        this.f21398a = i;
        this.f21399b = uri;
        this.f21400c = i2;
        this.f21401d = i3;
    }

    public WebImage(Uri uri, int i, int i2) throws IllegalArgumentException {
        this(1, uri, i, i2);
        if (uri == null) {
            throw new IllegalArgumentException("url cannot be null");
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("width and height must not be negative");
        }
    }

    public WebImage(Uri uri) throws IllegalArgumentException {
        this(uri, 0, 0);
    }

    @KeepForSdk
    public WebImage(JSONObject jSONObject) throws IllegalArgumentException {
        this(m21685a(jSONObject), jSONObject.optInt("width", 0), jSONObject.optInt("height", 0));
    }

    /* renamed from: a */
    private static Uri m21685a(JSONObject jSONObject) {
        if (jSONObject.has("url")) {
            try {
                return Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public final Uri m21686a() {
        return this.f21399b;
    }

    /* renamed from: b */
    public final int m21684b() {
        return this.f21400c;
    }

    /* renamed from: c */
    public final int m21683c() {
        return this.f21401d;
    }

    public final String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f21400c), Integer.valueOf(this.f21401d), this.f21399b.toString());
    }

    @KeepForSdk
    /* renamed from: d */
    public final JSONObject m21682d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f21399b.toString());
            jSONObject.put("width", this.f21400c);
            jSONObject.put("height", this.f21401d);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof WebImage)) {
            return false;
        }
        WebImage webImage = (WebImage) obj;
        return C3262y.m21261a(this.f21399b, webImage.f21399b) && this.f21400c == webImage.f21400c && this.f21401d == webImage.f21401d;
    }

    public final int hashCode() {
        return C3262y.m21260a(this.f21399b, Integer.valueOf(this.f21400c), Integer.valueOf(this.f21401d));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21398a);
        C3253a.m21338a(parcel, 2, (Parcelable) m21686a(), i, false);
        C3253a.m21343a(parcel, 3, m21684b());
        C3253a.m21343a(parcel, 4, m21683c());
        C3253a.m21348a(parcel, a);
    }
}
