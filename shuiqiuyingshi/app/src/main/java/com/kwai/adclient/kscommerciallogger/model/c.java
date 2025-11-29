package com.kwai.adclient.kscommerciallogger.model;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    private final String f3819a;

    /* renamed from: b */
    private final BusinessType f3820b;
    private final SubBusinessType c;
    private final String d;
    private final d e;
    private final JSONObject f;
    private final JSONObject g;
    private final String h;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private final String f3821a;

        /* renamed from: b */
        private BusinessType f3822b;
        private SubBusinessType c;
        private String d;
        private d e;
        private JSONObject f;
        private JSONObject g;
        private String h;

        private a(String str) {
            this.f3821a = str;
        }

        public static a a() {
            return new a(ILoggerReporter.Category.ERROR_LOG);
        }

        public static a b() {
            return new a(ILoggerReporter.Category.APM_LOG);
        }

        public final a a(BusinessType businessType) {
            this.f3822b = businessType;
            return this;
        }

        public final a a(d dVar) {
            this.e = dVar;
            return this;
        }

        public final a a(String str) {
            this.d = str;
            return this;
        }

        public final a a(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public final a b(String str) {
            this.h = str;
            return this;
        }

        public final c c() {
            if (com.kwai.adclient.kscommerciallogger.a.a().c()) {
                if (TextUtils.isEmpty(this.f3821a) || TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.h)) {
                    throw new IllegalArgumentException("param is error, please check it");
                }
                if (com.kwai.adclient.kscommerciallogger.a.a().d() && !com.kwai.adclient.kscommerciallogger.b.a(this.h)) {
                    throw new IllegalArgumentException("event_id format error, please check it");
                }
            } else if (TextUtils.isEmpty(this.f3821a) || TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.h)) {
                return null;
            } else {
                if (com.kwai.adclient.kscommerciallogger.a.a().d() && !com.kwai.adclient.kscommerciallogger.b.a(this.h)) {
                    return null;
                }
            }
            if (com.kwai.adclient.kscommerciallogger.a.a().b() != null) {
                this.g = com.kwai.adclient.kscommerciallogger.a.a().b();
            }
            return new c(this, (byte) 0);
        }
    }

    private c(a aVar) {
        this.f3819a = aVar.f3821a;
        this.f3820b = aVar.f3822b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
    }

    /* synthetic */ c(a aVar, byte b2) {
        this(aVar);
    }

    public final String a() {
        return this.f3819a;
    }

    public final BusinessType b() {
        return this.f3820b;
    }

    public final SubBusinessType c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final d e() {
        return this.e;
    }

    public final JSONObject f() {
        return this.f;
    }

    public final JSONObject g() {
        return this.g;
    }

    public final String h() {
        return this.h;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            BusinessType businessType = this.f3820b;
            if (businessType != null) {
                jSONObject.put("biz", businessType.value);
            }
            SubBusinessType subBusinessType = this.c;
            if (subBusinessType != null) {
                jSONObject.put("sub_biz", subBusinessType.value);
            }
            jSONObject.put("tag", this.d);
            d dVar = this.e;
            if (dVar != null) {
                jSONObject.put("type", dVar.a());
            }
            JSONObject jSONObject2 = this.f;
            if (jSONObject2 != null) {
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, jSONObject2);
            }
            JSONObject jSONObject3 = this.g;
            if (jSONObject3 != null) {
                jSONObject.put("extra_param", jSONObject3);
            }
            jSONObject.put("event_id", this.h);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}
