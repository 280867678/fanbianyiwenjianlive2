package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfk {

    /* renamed from: a */
    public final String f21454a;

    /* renamed from: b */
    public final Bundle f21455b = new Bundle();

    /* renamed from: c */
    public boolean f21456c;

    /* renamed from: d */
    public Bundle f21457d;

    /* renamed from: e */
    public final /* synthetic */ zzfj f21458e;

    public zzfk(zzfj zzfjVar, String str, Bundle bundle) {
        this.f21458e = zzfjVar;
        Preconditions.m24851b(str);
        this.f21454a = str;
    }

    @WorkerThread
    /* renamed from: a */
    public final Bundle m22469a() {
        if (!this.f21456c) {
            this.f21456c = true;
            String string = this.f21458e.m22477s().getString(this.f21454a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            char c = 65535;
                            int hashCode = string3.hashCode();
                            if (hashCode != 100) {
                                if (hashCode != 108) {
                                    if (hashCode == 115 && string3.equals("s")) {
                                        c = 0;
                                    }
                                } else if (string3.equals("l")) {
                                    c = 2;
                                }
                            } else if (string3.equals("d")) {
                                c = 1;
                            }
                            if (c == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (c == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (c != 2) {
                                this.f21458e.mo22086h().m22576s().m22566a("Unrecognized persisted bundle type. Type", string3);
                            } else {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            this.f21458e.mo22086h().m22576s().m22567a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f21457d = bundle;
                } catch (JSONException unused2) {
                    this.f21458e.mo22086h().m22576s().m22567a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f21457d == null) {
                this.f21457d = this.f21455b;
            }
        }
        return this.f21457d;
    }

    /* renamed from: b */
    public final String m22467b(Bundle bundle) {
        JSONArray jSONArray = new JSONArray();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", str);
                    jSONObject.put("v", String.valueOf(obj));
                    if (obj instanceof String) {
                        jSONObject.put("t", "s");
                    } else if (obj instanceof Long) {
                        jSONObject.put("t", "l");
                    } else if (obj instanceof Double) {
                        jSONObject.put("t", "d");
                    } else {
                        this.f21458e.mo22086h().m22576s().m22566a("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                    }
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    this.f21458e.mo22086h().m22576s().m22566a("Cannot serialize bundle value to SharedPreferences", e);
                }
            }
        }
        return jSONArray.toString();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22468a(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor edit = this.f21458e.m22477s().edit();
        if (bundle.size() == 0) {
            edit.remove(this.f21454a);
        } else {
            edit.putString(this.f21454a, m22467b(bundle));
        }
        edit.apply();
        this.f21457d = bundle;
    }
}
