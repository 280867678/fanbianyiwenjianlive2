package com.amap.api.p213a.p214a;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.im */
/* loaded from: classes.dex */
public final class SoInfoEntity implements Parcelable {

    /* renamed from: a */
    int f10199a;

    /* renamed from: b */
    int f10200b;

    /* renamed from: c */
    String f10201c;

    /* renamed from: d */
    String f10202d;

    /* renamed from: e */
    boolean f10203e;

    /* renamed from: f */
    boolean f10204f;

    /* renamed from: g */
    List<SoFileItem> f10205g;

    /* renamed from: h */
    private String f10206h;

    /* renamed from: i */
    private String f10207i;

    /* renamed from: j */
    private String f10208j;

    /* renamed from: k */
    private String f10209k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public SoInfoEntity() {
        this.f10205g = new ArrayList();
    }

    public SoInfoEntity(SoInfoEntity imVar) {
        this();
        if (imVar != null) {
            this.f10203e = imVar.f10203e;
            this.f10202d = imVar.f10202d;
            this.f10206h = imVar.f10206h;
            this.f10207i = imVar.f10207i;
            this.f10200b = imVar.f10200b;
            this.f10199a = imVar.f10199a;
            this.f10208j = imVar.f10208j;
            this.f10201c = imVar.f10201c;
            this.f10209k = imVar.f10209k;
            this.f10205g = imVar.m14520d();
        }
    }

    public SoInfoEntity(String str, String str2, String str3, boolean z, boolean z2) {
        this.f10205g = new ArrayList();
        this.f10201c = str;
        this.f10202d = str2;
        this.f10203e = z;
        this.f10204f = z2;
        try {
            String[] split = str.split("/");
            this.f10209k = split[split.length - 1];
            String[] split2 = this.f10209k.split("_");
            this.f10206h = split2[0];
            this.f10208j = split2[1];
            this.f10207i = split2[2];
            try {
                this.f10199a = Integer.parseInt(split2[3]);
                this.f10200b = Integer.parseInt(split2[4].split("\\.")[0]);
            } catch (Throwable unused) {
            }
            this.f10205g = m14524a(this.f10206h, str3);
        } catch (Throwable unused2) {
        }
    }

    private SoInfoEntity(String str, String str2, String str3, int i, int i2, String str4, String str5, String str6, boolean z, List<SoFileItem> list) {
        this.f10205g = new ArrayList();
        this.f10206h = str;
        this.f10207i = str2;
        this.f10208j = str3;
        this.f10199a = i;
        this.f10200b = i2;
        this.f10201c = str4;
        this.f10202d = str5;
        this.f10209k = str6;
        this.f10203e = z;
        this.f10205g = list;
    }

    /* renamed from: a */
    public final String m14527a() {
        return this.f10206h;
    }

    /* renamed from: b */
    public final String m14523b() {
        return this.f10207i;
    }

    /* renamed from: c */
    public final String m14521c() {
        return this.f10208j;
    }

    /* renamed from: d */
    public final List<SoFileItem> m14520d() {
        if (this.f10205g == null) {
            this.f10205g = new ArrayList();
        }
        return this.f10205g;
    }

    /* renamed from: a */
    public final SoFileItem m14525a(String str) {
        if (this.f10205g == null || TextUtils.isEmpty(str)) {
            return null;
        }
        for (SoFileItem ikVar : this.f10205g) {
            if (ikVar.m14540f().equals(str)) {
                return ikVar;
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(m14519e());
    }

    static {
        new Parcelable.Creator() { // from class: com.amap.api.a.a.im.1
            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ Object[] newArray(int i) {
                return new SoInfoEntity[i];
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Object createFromParcel(Parcel parcel) {
                return SoInfoEntity.m14522b(parcel.readString());
            }
        };
    }

    /* renamed from: a */
    private List<SoFileItem> m14524a(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(str2);
            String uuid = UUID.randomUUID().toString();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    SoFileItem a = SoFileItem.m14549a(jSONArray.getString(i), this);
                    a.m14550a(uuid);
                    a.m14546b(str);
                    arrayList.add(a);
                } catch (JSONException unused) {
                }
            }
            return arrayList;
        } catch (JSONException unused2) {
            return new ArrayList();
        }
    }

    /* renamed from: b */
    public static SoInfoEntity m14522b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new SoInfoEntity();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new SoInfoEntity(jSONObject.optString("ak", ""), jSONObject.optString("bk", ""), jSONObject.optString("ik", ""), jSONObject.optInt("dk", -1), jSONObject.optInt("ck", -1), "", jSONObject.optString("ek", ""), "", jSONObject.optBoolean("lk", false), SoFileItem.m14544c(jSONObject.optString("jk", "")));
        } catch (Throwable th) {
            FileProvider.m14588d("SoFile#fromJson json ex " + th);
            return new SoInfoEntity();
        }
    }

    /* renamed from: e */
    public final String m14519e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ak", this.f10206h);
            jSONObject.put("bk", this.f10207i);
            jSONObject.put("ik", this.f10208j);
            jSONObject.put("ck", this.f10200b);
            jSONObject.put("dk", this.f10199a);
            jSONObject.put("ek", this.f10202d);
            jSONObject.put("lk", this.f10203e);
            jSONObject.put("jk", SoFileItem.m14548a(this.f10205g));
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public static boolean m14526a(SoInfoEntity imVar) {
        return imVar != null && !TextUtils.isEmpty(imVar.f10206h) && VersionUtil.m14561a(imVar.f10208j) && VersionUtil.m14561a(imVar.f10207i) && imVar.f10200b > 0 && imVar.f10199a > 0 && imVar.m14520d() != null && imVar.m14520d().size() != 0;
    }
}
