package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.opensource.svgaplayer.p391a.MovieEntity;
import com.opensource.svgaplayer.p391a.MovieParams;
import com.opensource.svgaplayer.p391a.SpriteEntity;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p044b.Unit;
import p044b.p045a.C0805f;
import p044b.p047c.p049b.Intrinsics;
import p044b.p050d.C0815d;
import p044b.p050d.Ranges;
import p462d.ByteString;

/* renamed from: com.opensource.svgaplayer.n */
/* loaded from: classes.dex */
public final class SVGAVideoEntity {

    /* renamed from: a */
    private boolean f17243a;

    /* renamed from: b */
    private C3712m f17244b;

    /* renamed from: c */
    private int f17245c;

    /* renamed from: d */
    private int f17246d;

    /* renamed from: e */
    private List<SVGAVideoSpriteEntity> f17247e = C0805f.m21652a();

    /* renamed from: f */
    private HashMap<String, Bitmap> f17248f = new HashMap<>();

    /* renamed from: g */
    private File f17249g;

    /* renamed from: a */
    public final void m6840a(boolean z) {
        this.f17243a = z;
    }

    /* renamed from: a */
    public final boolean m6843a() {
        return this.f17243a;
    }

    /* renamed from: b */
    public final C3712m m6839b() {
        return this.f17244b;
    }

    /* renamed from: c */
    public final int m6836c() {
        return this.f17245c;
    }

    /* renamed from: d */
    public final int m6835d() {
        return this.f17246d;
    }

    /* renamed from: e */
    public final List<SVGAVideoSpriteEntity> m6834e() {
        return this.f17247e;
    }

    /* renamed from: f */
    public final HashMap<String, Bitmap> m6833f() {
        return this.f17248f;
    }

    public SVGAVideoEntity(JSONObject jSONObject, File file) {
        Intrinsics.m21617b(jSONObject, "obj");
        Intrinsics.m21617b(file, "cacheDir");
        this.f17244b = new C3712m(0.0d, 0.0d, 0.0d, 0.0d);
        this.f17245c = 15;
        this.f17249g = file;
        JSONObject optJSONObject = jSONObject.optJSONObject("movie");
        if (optJSONObject != null) {
            JSONObject jSONObject2 = optJSONObject;
            JSONObject optJSONObject2 = jSONObject2.optJSONObject("viewBox");
            if (optJSONObject2 != null) {
                JSONObject jSONObject3 = optJSONObject2;
                this.f17244b = new C3712m(0.0d, 0.0d, jSONObject3.optDouble("width", 0.0d), jSONObject3.optDouble("height", 0.0d));
                Unit cVar = Unit.f4363a;
            }
            this.f17245c = jSONObject2.optInt("fps", 20);
            this.f17246d = jSONObject2.optInt("frames", 0);
            Unit cVar2 = Unit.f4363a;
        }
        m6841a(jSONObject);
        m6837b(jSONObject);
    }

    public SVGAVideoEntity(MovieEntity cVar, File file) {
        Float f;
        Intrinsics.m21617b(cVar, "obj");
        Intrinsics.m21617b(file, "cacheDir");
        this.f17244b = new C3712m(0.0d, 0.0d, 0.0d, 0.0d);
        this.f17245c = 15;
        this.f17249g = file;
        MovieParams dVar = cVar.f17035c;
        if (dVar != null) {
            MovieParams dVar2 = dVar;
            Float f2 = dVar2.f17048f;
            float f3 = 0.0f;
            this.f17244b = new C3712m(0.0d, 0.0d, f2 != null ? f2.floatValue() : 0.0f, dVar2.f17049g != null ? f.floatValue() : f3);
            Integer num = dVar2.f17050h;
            this.f17245c = num != null ? num.intValue() : 20;
            Integer num2 = dVar2.f17051i;
            this.f17246d = num2 != null ? num2.intValue() : 0;
            Unit cVar2 = Unit.f4363a;
        }
        m6842a(cVar);
        m6838b(cVar);
    }

    /* renamed from: a */
    private final void m6841a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject = jSONObject.optJSONObject("images");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String str = this.f17249g.getAbsolutePath() + "/" + jSONObject2.get(next);
                Bitmap bitmap = null;
                Bitmap decodeFile = new File(str).exists() ? BitmapFactory.decodeFile(str) : null;
                if (decodeFile != null) {
                    this.f17248f.put(next, decodeFile);
                } else {
                    String str2 = this.f17249g.getAbsolutePath() + "/" + next + ".png";
                    if (str2 != null) {
                        if (!new File(str2).exists()) {
                            str2 = null;
                        }
                        String str3 = str2;
                        if (str3 != null) {
                            Bitmap decodeFile2 = BitmapFactory.decodeFile(str3);
                            if (decodeFile2 != null) {
                                bitmap = this.f17248f.put(next, decodeFile2);
                            }
                        }
                    }
                }
            }
            Unit cVar = Unit.f4363a;
        }
    }

    /* renamed from: a */
    private final void m6842a(MovieEntity cVar) {
        Set<Map.Entry<String, ByteString>> entrySet;
        Map<String, ByteString> map = cVar.f17036d;
        if (map != null && (entrySet = map.entrySet()) != null) {
            Iterator<T> it2 = entrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(((ByteString) entry.getValue()).mo186h(), 0, ((ByteString) entry.getValue()).mo187g());
                if (decodeByteArray != null) {
                    this.f17248f.put(str, decodeByteArray);
                } else {
                    String a = ((ByteString) entry.getValue()).mo199a();
                    if (a != null) {
                        String str2 = this.f17249g.getAbsolutePath() + "/" + a;
                        Bitmap bitmap = null;
                        Bitmap decodeFile = new File(str2).exists() ? BitmapFactory.decodeFile(str2) : null;
                        if (decodeFile != null) {
                            bitmap = this.f17248f.put(str, decodeFile);
                        } else {
                            String str3 = this.f17249g.getAbsolutePath() + "/" + str + ".png";
                            if (str3 != null) {
                                if (!new File(str3).exists()) {
                                    str3 = null;
                                }
                                String str4 = str3;
                                if (str4 != null) {
                                    Bitmap decodeFile2 = BitmapFactory.decodeFile(str4);
                                    if (decodeFile2 != null) {
                                        bitmap = this.f17248f.put(str, decodeFile2);
                                    }
                                    bitmap = bitmap;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private final void m6837b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("sprites");
        if (optJSONArray != null) {
            JSONArray jSONArray = optJSONArray;
            Ranges b = C0815d.m21604b(0, jSONArray.length());
            int a = b.m21614a();
            int b2 = b.m21613b();
            if (a <= b2) {
                while (true) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(a);
                    if (optJSONObject != null) {
                        arrayList.add(new SVGAVideoSpriteEntity(optJSONObject));
                    }
                    if (a == b2) {
                        break;
                    }
                    a++;
                }
            }
            Unit cVar = Unit.f4363a;
        }
        this.f17247e = C0805f.m21641b((Iterable) arrayList);
    }

    /* renamed from: b */
    private final void m6838b(MovieEntity cVar) {
        ArrayList arrayList;
        List<SpriteEntity> list = cVar.f17037e;
        if (list != null) {
            List<SpriteEntity> list2 = list;
            ArrayList arrayList2 = new ArrayList(C0805f.m21647a(list2, 10));
            for (SpriteEntity fVar : list2) {
                Intrinsics.m21621a((Object) fVar, "it");
                arrayList2.add(new SVGAVideoSpriteEntity(fVar));
            }
            arrayList = arrayList2;
        } else {
            arrayList = C0805f.m21652a();
        }
        this.f17247e = arrayList;
    }
}
