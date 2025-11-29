package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

@SafeParcelable.Class(creator = "WebImageCreator")
/* loaded from: classes.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new C2790f();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19372a;
    @SafeParcelable.Field(getter = "getUrl", m18767id = 2)

    /* renamed from: b */
    private final Uri f19373b;
    @SafeParcelable.Field(getter = "getWidth", m18767id = 3)

    /* renamed from: c */
    private final int f19374c;
    @SafeParcelable.Field(getter = "getHeight", m18767id = 4)

    /* renamed from: d */
    private final int f19375d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public WebImage(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) Uri uri, @SafeParcelable.Param(m18766id = 3) int i2, @SafeParcelable.Param(m18766id = 4) int i3) {
        this.f19372a = i;
        this.f19373b = uri;
        this.f19374c = i2;
        this.f19375d = i3;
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
        this(m19100a(jSONObject), jSONObject.optInt("width", 0), jSONObject.optInt("height", 0));
    }

    /* renamed from: a */
    private static Uri m19100a(JSONObject jSONObject) {
        if (jSONObject.has("url")) {
            try {
                return Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public final Uri m19101a() {
        return this.f19373b;
    }

    /* renamed from: b */
    public final int m19099b() {
        return this.f19374c;
    }

    /* renamed from: c */
    public final int m19098c() {
        return this.f19375d;
    }

    public final String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f19374c), Integer.valueOf(this.f19375d), this.f19373b.toString());
    }

    @KeepForSdk
    /* renamed from: d */
    public final JSONObject m19097d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f19373b.toString());
            jSONObject.put("width", this.f19374c);
            jSONObject.put("height", this.f19375d);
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
        return C2899y.m18676a(this.f19373b, webImage.f19373b) && this.f19374c == webImage.f19374c && this.f19375d == webImage.f19375d;
    }

    public final int hashCode() {
        return C2899y.m18675a(this.f19373b, Integer.valueOf(this.f19374c), Integer.valueOf(this.f19375d));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19372a);
        C2890a.m18753a(parcel, 2, (Parcelable) m19101a(), i, false);
        C2890a.m18758a(parcel, 3, m19099b());
        C2890a.m18758a(parcel, 4, m19098c());
        C2890a.m18763a(parcel, a);
    }
}
