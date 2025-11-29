package com.kwad.components.core.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f implements g, Comparable<f> {

    /* renamed from: a  reason: collision with root package name */
    private final String f2515a;

    /* renamed from: b  reason: collision with root package name */
    private final String f2516b;
    private final String c;
    private final int d;
    private final String e;
    private final long f;
    private final long g;
    private String h = null;

    private f(String str, String str2, String str3, int i, String str4, long j, long j2) {
        this.f2515a = str;
        this.f2516b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = j;
        this.g = j2;
    }

    private static AdResultData a(f fVar) {
        if (fVar == null) {
            return null;
        }
        if (fVar.c() == null || fVar.g() == null) {
            com.kwad.sdk.core.d.b.d("CachedAd", "createAdResultData cachedAd data illegal");
            return null;
        }
        try {
            String g = fVar.g();
            SceneImpl sceneImpl = new SceneImpl();
            sceneImpl.parseJson(new JSONObject(g));
            AdResultData createFromResponseJson = AdResultData.createFromResponseJson(fVar.c(), sceneImpl);
            String h = fVar.h();
            if (!TextUtils.isEmpty(h)) {
                AdTemplate firstAdTemplate = createFromResponseJson.getFirstAdTemplate();
                AdResultData createFromResponseJson2 = AdResultData.createFromResponseJson(h, sceneImpl);
                for (AdTemplate adTemplate : createFromResponseJson2.getProceedTemplateList()) {
                    adTemplate.fromCache = true;
                }
                firstAdTemplate.setPlayAgain(createFromResponseJson2.getFirstAdTemplate());
            }
            for (AdTemplate adTemplate2 : createFromResponseJson.getProceedTemplateList()) {
                adTemplate2.fromCache = true;
            }
            return createFromResponseJson;
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }

    public static AdResultData a(List<f> list) {
        ArrayList arrayList = new ArrayList();
        AdResultData adResultData = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        SceneImpl sceneImpl = null;
        for (f fVar : list) {
            adResultData = a(fVar);
            if (sceneImpl == null) {
                sceneImpl = adResultData.getDefaultAdScene();
            }
            arrayList.addAll(adResultData.getProceedTemplateList());
        }
        return new AdResultData(adResultData, sceneImpl, arrayList);
    }

    public static List<f> a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            try {
                arrayList.add(b(cursor));
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.a(e);
            }
        }
        return arrayList;
    }

    public static List<f> a(e eVar, AdResultData adResultData) {
        AdResultData adResultData2;
        AdResultData adResultData3 = adResultData;
        List<AdTemplate> proceedTemplateList = adResultData.getProceedTemplateList();
        int size = proceedTemplateList.size();
        long currentTimeMillis = System.currentTimeMillis();
        long c = (currentTimeMillis / 1000) + eVar.c();
        ArrayList arrayList = new ArrayList();
        SceneImpl defaultAdScene = adResultData.getDefaultAdScene();
        Iterator<AdTemplate> it = proceedTemplateList.iterator();
        while (it.hasNext()) {
            AdTemplate next = it.next();
            Iterator<AdTemplate> it2 = it;
            ArrayList arrayList2 = arrayList;
            f fVar = new f(String.valueOf(com.kwad.sdk.core.response.a.d.t(next)), String.valueOf(adResultData.getPosId()), new AdResultData(adResultData3, defaultAdScene, Collections.singletonList(next)).getResponseJson(), com.kwad.sdk.core.response.a.d.y(next), adResultData.getDefaultAdScene().toJson().toString(), size + currentTimeMillis, c);
            if (next.hasPlayAgain()) {
                adResultData2 = adResultData;
                fVar.a(new AdResultData(adResultData2, defaultAdScene, Collections.singletonList(next.mPlayAgain)).getResponseJson());
            } else {
                adResultData2 = adResultData;
            }
            arrayList2.add(fVar);
            size--;
            it = it2;
            arrayList = arrayList2;
            adResultData3 = adResultData2;
        }
        return arrayList;
    }

    private void a(String str) {
        this.h = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(f fVar) {
        return fVar.d() == d() ? (int) (fVar.e() - e()) : fVar.d() - d();
    }

    private static synchronized f b(Cursor cursor) {
        f fVar;
        synchronized (f.class) {
            String string = cursor.getString(cursor.getColumnIndex("creativeId"));
            String string2 = cursor.getString(cursor.getColumnIndex("posId"));
            String string3 = cursor.getString(cursor.getColumnIndex("adJson"));
            int i = cursor.getInt(cursor.getColumnIndex("ecpm"));
            String string4 = cursor.getString(cursor.getColumnIndex("adSenseJson"));
            long j = cursor.getLong(cursor.getColumnIndex("createTime"));
            long j2 = cursor.getLong(cursor.getColumnIndex("expireTime"));
            String string5 = cursor.getString(cursor.getColumnIndex("playAgainJson"));
            fVar = new f(string, string2, string3, i, string4, j, j2);
            fVar.a(string5);
        }
        return fVar;
    }

    private String c() {
        return this.c;
    }

    private int d() {
        return this.d;
    }

    private long e() {
        return this.f;
    }

    private String g() {
        return this.e;
    }

    private String h() {
        return this.h;
    }

    public final long a() {
        return this.g;
    }

    public final String b() {
        return this.f2515a;
    }

    @Override // com.kwad.components.core.a.g
    public final ContentValues f() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("creativeId", this.f2515a);
        contentValues.put("posId", this.f2516b);
        contentValues.put("adJson", this.c);
        contentValues.put("ecpm", Integer.valueOf(this.d));
        contentValues.put("adSenseJson", this.e);
        contentValues.put("createTime", Long.valueOf(this.f));
        contentValues.put("expireTime", Long.valueOf(this.g));
        contentValues.put("playAgainJson", this.h);
        return contentValues;
    }
}
