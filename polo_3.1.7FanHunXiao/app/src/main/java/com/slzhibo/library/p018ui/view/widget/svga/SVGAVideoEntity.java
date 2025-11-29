package com.slzhibo.library.p018ui.view.widget.svga;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import com.slzhibo.library.p018ui.view.widget.svga.proto.AudioEntity;
import com.slzhibo.library.p018ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.p018ui.view.widget.svga.proto.MovieParams;
import com.slzhibo.library.p018ui.view.widget.svga.proto.SpriteEntity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Ref$IntRef;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p358g.SVGABitmapByteArrayDecoder;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p358g.SVGABitmapFileDecoder;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i.SVGAAudioEntity;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i.SVGAVideoSpriteEntity;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.C5802c;
import p509g.C6223e;
import p509g.p510f.Collections;
import p509g.p510f.Iterables;
import p509g.p510f._Arrays;
import p509g.p510f._Collections;
import p509g.p513h.Closeable;
import p509g.p514i.p515a.AbstractC6236a;
import p509g.p514i.p516b.Intrinsics;
import p509g.p518j.C6248j;
import p509g.p518j._Ranges;
import p509g.p521m.StringsJVM;

/* compiled from: SVGAVideoEntity.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity */
/* loaded from: classes2.dex */
public final class SVGAVideoEntity {

    /* renamed from: b */
    public MovieEntity f9398b;

    /* renamed from: e */
    public int f9401e;

    /* renamed from: h */
    public SoundPool f9404h;

    /* renamed from: j */
    public File f9406j;

    /* renamed from: k */
    public int f9407k;

    /* renamed from: l */
    public int f9408l;

    /* renamed from: a */
    public boolean f9397a = true;

    /* renamed from: c */
    public C5802c f9399c = new C5802c(0.0d, 0.0d, 0.0d, 0.0d);

    /* renamed from: d */
    public int f9400d = 15;

    /* renamed from: f */
    public List<SVGAVideoSpriteEntity> f9402f = Collections.m413a();

    /* renamed from: g */
    public List<SVGAAudioEntity> f9403g = Collections.m413a();

    /* renamed from: i */
    public HashMap<String, Bitmap> f9405i = new HashMap<>();

    /* compiled from: SVGAVideoEntity.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity$a */
    /* loaded from: classes2.dex */
    public static final class C3044a implements SoundPool.OnLoadCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ Ref$IntRef f9409a;

        /* renamed from: b */
        public final /* synthetic */ MovieEntity f9410b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC6236a f9411c;

        public C3044a(Ref$IntRef ref$IntRef, MovieEntity movieEntity, AbstractC6236a aVar) {
            this.f9409a = ref$IntRef;
            this.f9410b = movieEntity;
            this.f9411c = aVar;
        }

        @Override // android.media.SoundPool.OnLoadCompleteListener
        public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
            Ref$IntRef ref$IntRef = this.f9409a;
            ref$IntRef.element++;
            int i3 = ref$IntRef.element;
            List<AudioEntity> list = this.f9410b.audios;
            Intrinsics.m377a((Object) list, "entity.audios");
            if (i3 >= list.size()) {
                this.f9411c.invoke();
            }
        }
    }

    public SVGAVideoEntity(JSONObject jSONObject, File file, int i, int i2) {
        Intrinsics.m373b(jSONObject, "json");
        Intrinsics.m373b(file, "cacheDir");
        this.f9408l = i;
        this.f9407k = i2;
        this.f9406j = file;
        JSONObject optJSONObject = jSONObject.optJSONObject("movie");
        if (optJSONObject != null) {
            m13321c(optJSONObject);
            try {
                m13330a(jSONObject);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
            m13324b(jSONObject);
        }
    }

    /* renamed from: a */
    public final void m13329a(boolean z) {
        this.f9397a = z;
    }

    /* renamed from: b */
    public final boolean m13327b() {
        return this.f9397a;
    }

    /* renamed from: c */
    public final List<SVGAAudioEntity> m13323c() {
        return this.f9403g;
    }

    /* renamed from: d */
    public final int m13320d() {
        return this.f9400d;
    }

    /* renamed from: e */
    public final int m13318e() {
        return this.f9401e;
    }

    /* renamed from: f */
    public final HashMap<String, Bitmap> m13316f() {
        return this.f9405i;
    }

    /* renamed from: g */
    public final SoundPool m13315g() {
        return this.f9404h;
    }

    /* renamed from: h */
    public final List<SVGAVideoSpriteEntity> m13314h() {
        return this.f9402f;
    }

    /* renamed from: i */
    public final C5802c m13313i() {
        return this.f9399c;
    }

    /* renamed from: a */
    public final void m13335a(MovieParams movieParams) {
        Float f = movieParams.viewBoxWidth;
        float f2 = 0.0f;
        double floatValue = f != null ? f.floatValue() : 0.0f;
        Float f3 = movieParams.viewBoxHeight;
        if (f3 != null) {
            f2 = f3.floatValue();
        }
        this.f9399c = new C5802c(0.0d, 0.0d, floatValue, f2);
        Integer num = movieParams.fps;
        this.f9400d = num != null ? num.intValue() : 20;
        Integer num2 = movieParams.frames;
        this.f9401e = num2 != null ? num2.intValue() : 0;
    }

    /* renamed from: b */
    public final void m13324b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("sprites");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new SVGAVideoSpriteEntity(optJSONObject));
                }
            }
        }
        this.f9402f = _Collections.m402b((Iterable) arrayList);
    }

    /* renamed from: c */
    public final void m13321c(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("viewBox");
        if (optJSONObject != null) {
            this.f9399c = new C5802c(0.0d, 0.0d, optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        this.f9400d = jSONObject.optInt("fps", 20);
        this.f9401e = jSONObject.optInt("frames", 0);
    }

    /* renamed from: d */
    public final void m13319d(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        Map<String, ByteString> map = movieEntity.images;
        if (map != null && (entrySet = map.entrySet()) != null) {
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                Intrinsics.m377a((Object) byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List<Byte> a = _Arrays.m422a(byteArray, new C6248j(0, 3));
                    if (a.get(0).byteValue() != 73 || a.get(1).byteValue() != 68 || a.get(2).byteValue() != 51) {
                        String utf8 = ((ByteString) entry.getValue()).utf8();
                        Intrinsics.m377a((Object) utf8, "entry.value.utf8()");
                        Object key = entry.getKey();
                        Intrinsics.m377a(key, "entry.key");
                        Bitmap a2 = m13328a(byteArray, m13331a(utf8, (String) key));
                        if (a2 != null) {
                            AbstractMap abstractMap = this.f9405i;
                            Object key2 = entry.getKey();
                            Intrinsics.m377a(key2, "entry.key");
                            abstractMap.put(key2, a2);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public final void m13317e(MovieEntity movieEntity) {
        List<SVGAVideoSpriteEntity> list;
        List<SpriteEntity> list2 = movieEntity.sprites;
        if (list2 != null) {
            list = new ArrayList<>(Iterables.m409a(list2, 10));
            for (SpriteEntity spriteEntity : list2) {
                Intrinsics.m377a((Object) spriteEntity, "it");
                list.add(new SVGAVideoSpriteEntity(spriteEntity));
            }
        } else {
            list = Collections.m413a();
        }
        this.f9402f = list;
    }

    /* renamed from: a */
    public final void m13334a(AbstractC6236a<C6223e> aVar) {
        Intrinsics.m373b(aVar, "callback");
        MovieEntity movieEntity = this.f9398b;
        if (movieEntity == null) {
            aVar.invoke();
        } else if (movieEntity != null) {
            m13336a(movieEntity, new SVGAVideoEntity$prepare$1(aVar));
        } else {
            Intrinsics.m379a();
            throw null;
        }
    }

    /* renamed from: b */
    public final HashMap<String, byte[]> m13326b(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        HashMap<String, byte[]> hashMap = new HashMap<>();
        Map<String, ByteString> map = movieEntity.images;
        if (!(map == null || (entrySet = map.entrySet()) == null)) {
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                Intrinsics.m377a((Object) byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List<Byte> a = _Arrays.m422a(byteArray, new C6248j(0, 3));
                    if (a.get(0).byteValue() == 73 && a.get(1).byteValue() == 68 && a.get(2).byteValue() == 51) {
                        Intrinsics.m377a((Object) str, "imageKey");
                        hashMap.put(str, byteArray);
                    }
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public final SoundPool m13322c(MovieEntity movieEntity) {
        if (Build.VERSION.SDK_INT >= 21) {
            SoundPool.Builder audioAttributes = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build());
            List<AudioEntity> list = movieEntity.audios;
            Intrinsics.m377a((Object) list, "entity.audios");
            return audioAttributes.setMaxStreams(_Ranges.m350b(12, list.size())).build();
        }
        List<AudioEntity> list2 = movieEntity.audios;
        Intrinsics.m377a((Object) list2, "entity.audios");
        return new SoundPool(_Ranges.m350b(12, list2.size()), 3, 0);
    }

    /* renamed from: a */
    public final void m13330a(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("images");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            Intrinsics.m377a((Object) keys, "imgJson.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                String obj = optJSONObject.get(next).toString();
                Intrinsics.m377a((Object) next, "imgKey");
                String a = m13331a(obj, next);
                if (!(a.length() == 0)) {
                    String a2 = StringsJVM.m332a(next, ".matte", "", false, 4, (Object) null);
                    Bitmap a3 = m13332a(a);
                    if (a3 != null) {
                        this.f9405i.put(a2, a3);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public SVGAVideoEntity(MovieEntity movieEntity, File file, int i, int i2) {
        Intrinsics.m373b(movieEntity, "entity");
        Intrinsics.m373b(file, "cacheDir");
        this.f9408l = i;
        this.f9407k = i2;
        this.f9406j = file;
        this.f9398b = movieEntity;
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            m13335a(movieParams);
        }
        try {
            m13319d(movieEntity);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        m13317e(movieEntity);
    }

    /* renamed from: b */
    public final void m13325b(MovieEntity movieEntity, AbstractC6236a<C6223e> aVar) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = 0;
        this.f9404h = m13322c(movieEntity);
        SoundPool soundPool = this.f9404h;
        if (soundPool != null) {
            soundPool.setOnLoadCompleteListener(new C3044a(ref$IntRef, movieEntity, aVar));
        }
    }

    /* renamed from: a */
    public final String m13331a(String str, String str2) {
        String str3 = this.f9406j.getAbsolutePath() + "/" + str;
        String str4 = str3 + ".png";
        String str5 = this.f9406j.getAbsolutePath() + "/" + str2 + ".png";
        return new File(str3).exists() ? str3 : new File(str4).exists() ? str4 : new File(str5).exists() ? str5 : "";
    }

    /* renamed from: a */
    public final Bitmap m13332a(String str) {
        return SVGABitmapFileDecoder.f19091a.m2803a(str, this.f9408l, this.f9407k);
    }

    /* renamed from: a */
    public final Bitmap m13328a(byte[] bArr, String str) {
        Bitmap a = SVGABitmapByteArrayDecoder.f19090a.m2803a(bArr, this.f9408l, this.f9407k);
        return a != null ? a : m13332a(str);
    }

    /* renamed from: a */
    public final void m13336a(MovieEntity movieEntity, AbstractC6236a<C6223e> aVar) {
        List<AudioEntity> list = movieEntity.audios;
        if (list == null || list.isEmpty()) {
            aVar.invoke();
            return;
        }
        m13325b(movieEntity, aVar);
        HashMap<String, File> a = m13337a(movieEntity);
        List<AudioEntity> list2 = movieEntity.audios;
        ArrayList arrayList = new ArrayList(Iterables.m409a(list2, 10));
        for (AudioEntity audioEntity : list2) {
            Intrinsics.m377a((Object) audioEntity, "audio");
            arrayList.add(m13338a(audioEntity, a));
        }
        this.f9403g = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    /* renamed from: a */
    public final SVGAAudioEntity m13338a(AudioEntity audioEntity, HashMap<String, File> hashMap) {
        File file;
        Throwable th;
        SVGAAudioEntity aVar = new SVGAAudioEntity(audioEntity);
        Integer num = audioEntity.startTime;
        int i = 0;
        double intValue = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.totalTime;
        if (num2 != null) {
            i = num2.intValue();
        }
        double d = i;
        if (!(((int) d) == 0 || (file = hashMap.get(audioEntity.audioKey)) == null)) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                double available = fileInputStream.available();
                Double.isNaN(intValue);
                Double.isNaN(d);
                Double.isNaN(available);
                long j = (long) ((intValue / d) * available);
                try {
                    SoundPool soundPool = this.f9404h;
                    th = 0;
                    aVar.m2770b(soundPool != null ? Integer.valueOf(soundPool.load(fileInputStream.getFD(), j, (long) available, 1)) : th);
                    C6223e eVar = C6223e.f20863a;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } finally {
                        Closeable.m385a(fileInputStream, th);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public final File m13333a(File file, byte[] bArr) {
        file.createNewFile();
        new FileOutputStream(file).write(bArr);
        return file;
    }

    /* renamed from: a */
    public final HashMap<String, File> m13337a(MovieEntity movieEntity) {
        HashMap<String, byte[]> b = m13326b(movieEntity);
        HashMap<String, File> hashMap = new HashMap<>();
        if (b.size() > 0) {
            for (Map.Entry<String, byte[]> entry : b.entrySet()) {
                File a = SVGACache.f9342c.m13395a(entry.getKey());
                String key = entry.getKey();
                File file = a.exists() ? a : null;
                if (file != null) {
                    a = file;
                } else {
                    m13333a(a, entry.getValue());
                }
                hashMap.put(key, a);
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public final void m13339a() {
        SoundPool soundPool = this.f9404h;
        if (soundPool != null) {
            soundPool.release();
        }
        this.f9404h = null;
        this.f9403g = Collections.m413a();
        this.f9402f = Collections.m413a();
        this.f9405i.clear();
    }
}
