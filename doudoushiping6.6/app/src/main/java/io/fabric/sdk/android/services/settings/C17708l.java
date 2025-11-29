package io.fabric.sdk.android.services.settings;

import io.fabric.sdk.android.services.common.AbstractC17622j;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: io.fabric.sdk.android.services.settings.l */
/* loaded from: classes.dex */
class C17708l implements AbstractC17721v {
    @Override // io.fabric.sdk.android.services.settings.AbstractC17721v
    /* renamed from: a */
    public C17719t mo17427a(AbstractC17622j jVar, JSONObject jSONObject) throws JSONException {
        int optInt = jSONObject.optInt(C17720u.f56334g, 0);
        int optInt2 = jSONObject.optInt(C17720u.f56336i, 3600);
        return new C17719t(m17463a(jVar, optInt2, jSONObject), m17455a(jSONObject.getJSONObject(C17720u.f56329b)), m17451e(jSONObject.getJSONObject(C17720u.f56332e)), m17450f(jSONObject.getJSONObject(C17720u.f56333f)), m17453c(jSONObject.getJSONObject(C17720u.f56335h)), m17452d(jSONObject.getJSONObject("analytics")), m17449g(jSONObject.getJSONObject("beta")), optInt, optInt2);
    }

    @Override // io.fabric.sdk.android.services.settings.AbstractC17721v
    /* renamed from: a */
    public JSONObject mo17426a(C17719t tVar) throws JSONException {
        return new JSONObject().put(C17720u.f56293a, tVar.f56264g).put(C17720u.f56336i, tVar.f56266i).put(C17720u.f56334g, tVar.f56265h).put(C17720u.f56335h, m17458a(tVar.f56261d)).put("analytics", m17462a(tVar.f56262e)).put("beta", m17459a(tVar.f56263f)).put(C17720u.f56329b, m17460a(tVar.f56258a)).put(C17720u.f56332e, m17456a(tVar.f56259b)).put(C17720u.f56333f, m17457a(tVar.f56260c));
    }

    /* renamed from: a */
    private C17701e m17455a(JSONObject jSONObject) throws JSONException {
        return new C17701e(jSONObject.getString(C17720u.f56287U), jSONObject.getString("status"), jSONObject.getString("url"), jSONObject.getString(C17720u.f56290X), jSONObject.getString(C17720u.f56291Y), jSONObject.optBoolean(C17720u.f56292Z, false), (!jSONObject.has(C17720u.f56303aa) || !jSONObject.getJSONObject(C17720u.f56303aa).has(C17720u.f56305ac)) ? null : m17454b(jSONObject.getJSONObject(C17720u.f56303aa)));
    }

    /* renamed from: b */
    private C17699c m17454b(JSONObject jSONObject) throws JSONException {
        return new C17699c(jSONObject.getString(C17720u.f56305ac), jSONObject.getInt("width"), jSONObject.getInt("height"));
    }

    /* renamed from: c */
    private C17710n m17453c(JSONObject jSONObject) {
        return new C17710n(jSONObject.optBoolean(C17720u.f56277K, false), jSONObject.optBoolean(C17720u.f56279M, true), jSONObject.optBoolean(C17720u.f56278L, true), jSONObject.optBoolean(C17720u.f56280N, false), jSONObject.optBoolean(C17720u.f56281O, false));
    }

    /* renamed from: d */
    private C17698b m17452d(JSONObject jSONObject) {
        return new C17698b(jSONObject.optString("url", C17720u.f56349v), jSONObject.optInt(C17720u.f56339l, 600), jSONObject.optInt(C17720u.f56340m, 8000), jSONObject.optInt(C17720u.f56341n, 1), jSONObject.optInt(C17720u.f56342o, 100), jSONObject.optBoolean(C17720u.f56343p, false), jSONObject.optBoolean(C17720u.f56344q, false), jSONObject.optBoolean(C17720u.f56345r, true), jSONObject.optBoolean(C17720u.f56346s, true), jSONObject.optInt(C17720u.f56347t, 1), jSONObject.optBoolean(C17720u.f56348u, true));
    }

    /* renamed from: e */
    private C17713q m17451e(JSONObject jSONObject) throws JSONException {
        return new C17713q(jSONObject.optInt(C17720u.f56309ag, C17720u.f56317ao), jSONObject.optInt(C17720u.f56310ah, 8), jSONObject.optInt(C17720u.f56311ai, 64), jSONObject.optInt(C17720u.f56312aj, 64), jSONObject.optInt(C17720u.f56313ak, 255), jSONObject.optBoolean(C17720u.f56314al, false), jSONObject.optInt(C17720u.f56315am, 4));
    }

    /* renamed from: f */
    private C17712p m17450f(JSONObject jSONObject) throws JSONException {
        return new C17712p(jSONObject.optString("title", C17720u.f56296aC), jSONObject.optString(C17720u.f56325aw, C17720u.f56297aD), jSONObject.optString(C17720u.f56326ax, C17720u.f56300aG), jSONObject.optBoolean(C17720u.f56327ay, true), jSONObject.optString(C17720u.f56328az, C17720u.f56302aI), jSONObject.optBoolean(C17720u.f56294aA, true), jSONObject.optString(C17720u.f56295aB, C17720u.f56301aH));
    }

    /* renamed from: g */
    private C17703g m17449g(JSONObject jSONObject) throws JSONException {
        return new C17703g(jSONObject.optString(C17720u.f56273G, C17720u.f56275I), jSONObject.optInt(C17720u.f56274H, 3600));
    }

    /* renamed from: a */
    private long m17463a(AbstractC17622j jVar, long j, JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(C17720u.f56293a)) {
            return jSONObject.getLong(C17720u.f56293a);
        }
        return (j * 1000) + jVar.mo17756a();
    }

    /* renamed from: a */
    private JSONObject m17460a(C17701e eVar) throws JSONException {
        JSONObject put = new JSONObject().put(C17720u.f56287U, eVar.f56200d).put("status", eVar.f56201e).put("url", eVar.f56202f).put(C17720u.f56290X, eVar.f56203g).put(C17720u.f56291Y, eVar.f56204h).put(C17720u.f56292Z, eVar.f56205i);
        if (eVar.f56206j != null) {
            put.put(C17720u.f56303aa, m17461a(eVar.f56206j));
        }
        return put;
    }

    /* renamed from: a */
    private JSONObject m17461a(C17699c cVar) throws JSONException {
        return new JSONObject().put(C17720u.f56305ac, cVar.f56183a).put("width", cVar.f56184b).put("height", cVar.f56185c);
    }

    /* renamed from: a */
    private JSONObject m17458a(C17710n nVar) throws JSONException {
        return new JSONObject().put(C17720u.f56279M, nVar.f56229b).put(C17720u.f56278L, nVar.f56230c).put(C17720u.f56280N, nVar.f56231d);
    }

    /* renamed from: a */
    private JSONObject m17456a(C17713q qVar) throws JSONException {
        return new JSONObject().put(C17720u.f56309ag, qVar.f56244a).put(C17720u.f56310ah, qVar.f56245b).put(C17720u.f56311ai, qVar.f56246c).put(C17720u.f56312aj, qVar.f56247d).put(C17720u.f56313ak, qVar.f56248e).put(C17720u.f56314al, qVar.f56249f);
    }

    /* renamed from: a */
    private JSONObject m17462a(C17698b bVar) throws JSONException {
        return new JSONObject().put("url", bVar.f56172a).put(C17720u.f56339l, bVar.f56173b).put(C17720u.f56340m, bVar.f56174c).put(C17720u.f56341n, bVar.f56175d).put(C17720u.f56342o, bVar.f56176e);
    }

    /* renamed from: a */
    private JSONObject m17459a(C17703g gVar) throws JSONException {
        return new JSONObject().put(C17720u.f56273G, gVar.f56207a).put(C17720u.f56274H, gVar.f56208b);
    }

    /* renamed from: a */
    private JSONObject m17457a(C17712p pVar) throws JSONException {
        return new JSONObject().put("title", pVar.f56237a).put(C17720u.f56325aw, pVar.f56238b).put(C17720u.f56326ax, pVar.f56239c).put(C17720u.f56327ay, pVar.f56240d).put(C17720u.f56328az, pVar.f56241e).put(C17720u.f56294aA, pVar.f56242f).put(C17720u.f56295aB, pVar.f56243g);
    }
}
