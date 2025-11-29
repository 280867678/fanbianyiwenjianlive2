package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import com.google.android.exoplayer2.source.hls.C6482d;
import com.one.cucumber.utils.C10723w;
import com.opensource.svgaplayer.entities.C11168a;
import com.opensource.svgaplayer.entities.C11173f;
import com.opensource.svgaplayer.p307b.C11161c;
import com.opensource.svgaplayer.proto.AudioEntity;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.opensource.svgaplayer.proto.MovieParams;
import com.opensource.svgaplayer.proto.SpriteEntity;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.collections.C19273l;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.p505i.C19448k;
import kotlin.text.C19769o;
import okio.ByteString;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;
import org.json.JSONArray;
import org.json.JSONObject;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\b\u0010=\u001a\u00020>H\u0004J\u001b\u0010?\u001a\u00020>2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020>0AH\u0000¢\u0006\u0002\bBJ\u001e\u0010C\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u00072\f\u0010D\u001a\b\u0012\u0004\u0012\u00020>0AH\u0002J\u0010\u0010E\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u0007H\u0002J\u0010\u0010E\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010F\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u0007H\u0002J\u0010\u0010F\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u000fR&\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u00103\u001a\b\u0012\u0004\u0012\u0002040\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR$\u00108\u001a\u0002072\u0006\u0010\t\u001a\u000207@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006G"}, m10020e = {"Lcom/opensource/svgaplayer/SVGAVideoEntity;", "", "obj", "Lorg/json/JSONObject;", "cacheDir", "Ljava/io/File;", "(Lorg/json/JSONObject;Ljava/io/File;)V", "Lcom/opensource/svgaplayer/proto/MovieEntity;", "(Lcom/opensource/svgaplayer/proto/MovieEntity;Ljava/io/File;)V", "<set-?>", "", "FPS", "getFPS", "()I", "setFPS", "(I)V", "antiAlias", "", "getAntiAlias", "()Z", "setAntiAlias", "(Z)V", "audios", "", "Lcom/opensource/svgaplayer/entities/SVGAAudioEntity;", "getAudios$library_release", "()Ljava/util/List;", "setAudios$library_release", "(Ljava/util/List;)V", "frames", "getFrames", "setFrames", C10723w.f36405d, "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "getImages$library_release", "()Ljava/util/HashMap;", "setImages$library_release", "(Ljava/util/HashMap;)V", "movieItem", "getMovieItem", "()Lcom/opensource/svgaplayer/proto/MovieEntity;", "setMovieItem", "(Lcom/opensource/svgaplayer/proto/MovieEntity;)V", "soundPool", "Landroid/media/SoundPool;", "getSoundPool$library_release", "()Landroid/media/SoundPool;", "setSoundPool$library_release", "(Landroid/media/SoundPool;)V", "sprites", "Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteEntity;", "getSprites$library_release", "setSprites$library_release", "Lcom/opensource/svgaplayer/utils/SVGARect;", "videoSize", "getVideoSize", "()Lcom/opensource/svgaplayer/utils/SVGARect;", "setVideoSize", "(Lcom/opensource/svgaplayer/utils/SVGARect;)V", "finalize", "", "prepare", "callback", "Lkotlin/Function0;", "prepare$library_release", "resetAudios", "completionBlock", "resetImages", "resetSprites", "library_release"})
/* renamed from: com.opensource.svgaplayer.i */
/* loaded from: classes4.dex */
public final class C11190i {
    @AbstractC21186d

    /* renamed from: b */
    private C11161c f38248b;

    /* renamed from: c */
    private int f38249c;

    /* renamed from: d */
    private int f38250d;
    @AbstractC21187e

    /* renamed from: g */
    private SoundPool f38253g;

    /* renamed from: i */
    private File f38255i;
    @AbstractC21187e

    /* renamed from: j */
    private MovieEntity f38256j;

    /* renamed from: a */
    private boolean f38247a = true;
    @AbstractC21186d

    /* renamed from: e */
    private List<C11173f> f38251e = C19309u.m11549a();
    @AbstractC21186d

    /* renamed from: f */
    private List<C11168a> f38252f = C19309u.m11549a();
    @AbstractC21186d

    /* renamed from: h */
    private HashMap<String, Bitmap> f38254h = new HashMap<>();

    protected final void finalize() {
        SoundPool soundPool = this.f38253g;
        if (soundPool != null) {
            soundPool.release();
        }
        this.f38253g = null;
        this.f38254h.clear();
    }

    /* renamed from: a */
    public final void m34320a(boolean z) {
        this.f38247a = z;
    }

    /* renamed from: a */
    public final boolean m34330a() {
        return this.f38247a;
    }

    /* renamed from: a */
    private final void m34327a(C11161c cVar) {
        this.f38248b = cVar;
    }

    @AbstractC21186d
    /* renamed from: b */
    public final C11161c m34319b() {
        return this.f38248b;
    }

    /* renamed from: a */
    private final void m34329a(int i) {
        this.f38249c = i;
    }

    /* renamed from: c */
    public final int m34314c() {
        return this.f38249c;
    }

    /* renamed from: b */
    private final void m34318b(int i) {
        this.f38250d = i;
    }

    /* renamed from: d */
    public final int m34312d() {
        return this.f38250d;
    }

    /* renamed from: a */
    public final void m34323a(@AbstractC21186d List<C11173f> list) {
        C19563ae.m10736f(list, "<set-?>");
        this.f38251e = list;
    }

    @AbstractC21186d
    /* renamed from: e */
    public final List<C11173f> m34311e() {
        return this.f38251e;
    }

    /* renamed from: b */
    public final void m34316b(@AbstractC21186d List<C11168a> list) {
        C19563ae.m10736f(list, "<set-?>");
        this.f38252f = list;
    }

    @AbstractC21186d
    /* renamed from: f */
    public final List<C11168a> m34310f() {
        return this.f38252f;
    }

    /* renamed from: a */
    public final void m34328a(@AbstractC21187e SoundPool soundPool) {
        this.f38253g = soundPool;
    }

    @AbstractC21187e
    /* renamed from: g */
    public final SoundPool m34309g() {
        return this.f38253g;
    }

    /* renamed from: a */
    public final void m34324a(@AbstractC21186d HashMap<String, Bitmap> hashMap) {
        C19563ae.m10736f(hashMap, "<set-?>");
        this.f38254h = hashMap;
    }

    @AbstractC21186d
    /* renamed from: h */
    public final HashMap<String, Bitmap> m34308h() {
        return this.f38254h;
    }

    public C11190i(@AbstractC21186d JSONObject obj, @AbstractC21186d File cacheDir) {
        C19563ae.m10736f(obj, "obj");
        C19563ae.m10736f(cacheDir, "cacheDir");
        this.f38248b = new C11161c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f38249c = 15;
        this.f38255i = cacheDir;
        JSONObject optJSONObject = obj.optJSONObject("movie");
        if (optJSONObject != null) {
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("viewBox");
            if (optJSONObject2 != null) {
                this.f38248b = new C11161c(0.0d, 0.0d, optJSONObject2.optDouble("width", 0.0d), optJSONObject2.optDouble("height", 0.0d));
            }
            this.f38249c = optJSONObject.optInt("fps", 20);
            this.f38250d = optJSONObject.optInt("frames", 0);
        }
        try {
            m34321a(obj);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        m34315b(obj);
    }

    /* renamed from: a */
    public final void m34326a(@AbstractC21187e MovieEntity movieEntity) {
        this.f38256j = movieEntity;
    }

    @AbstractC21187e
    /* renamed from: i */
    public final MovieEntity m34307i() {
        return this.f38256j;
    }

    public C11190i(@AbstractC21186d MovieEntity obj, @AbstractC21186d File cacheDir) {
        Float f;
        C19563ae.m10736f(obj, "obj");
        C19563ae.m10736f(cacheDir, "cacheDir");
        this.f38248b = new C11161c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f38249c = 15;
        this.f38256j = obj;
        this.f38255i = cacheDir;
        MovieParams movieParams = obj.params;
        if (movieParams != null) {
            Float f2 = movieParams.viewBoxWidth;
            float f3 = 0.0f;
            this.f38248b = new C11161c(0.0d, 0.0d, f2 != null ? f2.floatValue() : 0.0f, movieParams.viewBoxHeight != null ? f.floatValue() : f3);
            Integer num = movieParams.fps;
            this.f38249c = num != null ? num.intValue() : 20;
            Integer num2 = movieParams.frames;
            this.f38250d = num2 != null ? num2.intValue() : 0;
        }
        try {
            m34317b(obj);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        m34313c(obj);
    }

    /* renamed from: a */
    public final void m34322a(@AbstractC21186d AbstractC19517a<C19193bi> callback) {
        C19563ae.m10736f(callback, "callback");
        MovieEntity movieEntity = this.f38256j;
        if (movieEntity != null) {
            m34325a(movieEntity, new SVGAVideoEntity$prepare$$inlined$let$lambda$1(this, callback));
        } else {
            callback.invoke();
        }
    }

    /* renamed from: a */
    private final void m34321a(JSONObject jSONObject) {
        BitmapFactory.Options options;
        Bitmap bitmap;
        Bitmap bitmap2;
        BitmapFactory.Options options2;
        BitmapFactory.Options options3;
        BitmapFactory.Options options4;
        JSONObject optJSONObject = jSONObject.optJSONObject(C10723w.f36405d);
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            C19563ae.m10749b(keys, "imgObjects.keys()");
            while (keys.hasNext()) {
                String imageKey = keys.next();
                options = C11192j.f38262a;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                String str = this.f38255i.getAbsolutePath() + "/" + optJSONObject.get(imageKey);
                if (new File(str).exists()) {
                    options4 = C11192j.f38262a;
                    bitmap = BitmapFactory.decodeFile(str, options4);
                } else {
                    bitmap = null;
                }
                C19563ae.m10749b(imageKey, "imageKey");
                String a = C19769o.m9794a(imageKey, ".matte", "", false, 4, (Object) null);
                if (bitmap != null) {
                    this.f38254h.put(a, bitmap);
                } else {
                    String str2 = this.f38255i.getAbsolutePath() + "/" + optJSONObject.get(imageKey) + ".png";
                    if (new File(str2).exists()) {
                        options3 = C11192j.f38262a;
                        bitmap2 = BitmapFactory.decodeFile(str2, options3);
                    } else {
                        bitmap2 = null;
                    }
                    if (bitmap2 != null) {
                        this.f38254h.put(a, bitmap2);
                    } else {
                        String str3 = this.f38255i.getAbsolutePath() + "/" + imageKey + ".png";
                        if (!new File(str3).exists()) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            options2 = C11192j.f38262a;
                            Bitmap decodeFile = BitmapFactory.decodeFile(str3, options2);
                            if (decodeFile != null) {
                                this.f38254h.put(a, decodeFile);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private final void m34317b(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        Bitmap bitmap;
        BitmapFactory.Options options3;
        BitmapFactory.Options options4;
        Map<String, ByteString> map = movieEntity.images;
        if (map != null && (entrySet = map.entrySet()) != null) {
            Iterator<T> it2 = entrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String imageKey = (String) entry.getKey();
                options = C11192j.f38262a;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                C19563ae.m10749b(byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List<Byte> a = C19273l.m13045a(byteArray, new C19448k(0, 3));
                    if (a.get(0).byteValue() != 73 || a.get(1).byteValue() != 68 || a.get(2).byteValue() != 51) {
                        int length = byteArray.length;
                        options2 = C11192j.f38262a;
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, length, options2);
                        if (decodeByteArray != null) {
                            C19563ae.m10749b(imageKey, "imageKey");
                            this.f38254h.put(imageKey, decodeByteArray);
                        } else {
                            String utf8 = ((ByteString) entry.getValue()).utf8();
                            if (utf8 != null) {
                                String str = this.f38255i.getAbsolutePath() + "/" + utf8;
                                if (new File(str).exists()) {
                                    options4 = C11192j.f38262a;
                                    bitmap = BitmapFactory.decodeFile(str, options4);
                                } else {
                                    bitmap = null;
                                }
                                if (bitmap != null) {
                                    this.f38254h.put(imageKey, bitmap);
                                } else {
                                    String str2 = this.f38255i.getAbsolutePath() + "/" + imageKey + ".png";
                                    if (!new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (str2 != null) {
                                        options3 = C11192j.f38262a;
                                        Bitmap decodeFile = BitmapFactory.decodeFile(str2, options3);
                                        if (decodeFile != null) {
                                            this.f38254h.put(imageKey, decodeFile);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private final void m34315b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("sprites");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new C11173f(optJSONObject));
                }
            }
        }
        this.f38251e = C19309u.m13828s((Iterable) arrayList);
    }

    /* renamed from: c */
    private final void m34313c(MovieEntity movieEntity) {
        ArrayList arrayList;
        List<SpriteEntity> list = movieEntity.sprites;
        if (list != null) {
            List<SpriteEntity> list2 = list;
            ArrayList arrayList2 = new ArrayList(C19309u.m11516a((Iterable) list2, 10));
            for (SpriteEntity it2 : list2) {
                C19563ae.m10749b(it2, "it");
                arrayList2.add(new C11173f(it2));
            }
            arrayList = arrayList2;
        } else {
            arrayList = C19309u.m11549a();
        }
        this.f38251e = arrayList;
    }

    /* renamed from: a */
    private final void m34325a(MovieEntity movieEntity, AbstractC19517a<C19193bi> aVar) {
        SoundPool soundPool;
        HashMap hashMap;
        SoundPool soundPool2;
        Set<Map.Entry<String, ByteString>> entrySet;
        List<AudioEntity> list = movieEntity.audios;
        if (list != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            List<AudioEntity> list2 = list;
            if (list2 != null) {
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 0;
                if (Build.VERSION.SDK_INT >= 21) {
                    soundPool = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build()).setMaxStreams(Math.min(12, list2.size())).build();
                } else {
                    soundPool = new SoundPool(Math.min(12, list2.size()), 3, 0);
                }
                HashMap hashMap2 = new HashMap();
                soundPool.setOnLoadCompleteListener(new C11191a(intRef, list2, this, aVar, movieEntity));
                HashMap hashMap3 = new HashMap();
                Map<String, ByteString> map = movieEntity.images;
                if (!(map == null || (entrySet = map.entrySet()) == null)) {
                    Iterator<T> it2 = entrySet.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        String imageKey = (String) entry.getKey();
                        byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                        C19563ae.m10749b(byteArray, "byteArray");
                        if (byteArray.length >= 4) {
                            List<Byte> a = C19273l.m13045a(byteArray, new C19448k(0, 3));
                            if (a.get(0).byteValue() == 73 && a.get(1).byteValue() == 68 && a.get(2).byteValue() == 51) {
                                C19563ae.m10749b(imageKey, "imageKey");
                                hashMap3.put(imageKey, byteArray);
                            }
                        }
                    }
                }
                HashMap hashMap4 = hashMap3;
                if (hashMap4.size() > 0) {
                    for (Map.Entry entry2 : hashMap4.entrySet()) {
                        File tmpFile = File.createTempFile((String) entry2.getKey(), C6482d.f20430d);
                        FileOutputStream fileOutputStream = new FileOutputStream(tmpFile);
                        fileOutputStream.write((byte[]) entry2.getValue());
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        Object key = entry2.getKey();
                        C19563ae.m10749b(tmpFile, "tmpFile");
                        hashMap2.put(key, tmpFile);
                    }
                }
                List<AudioEntity> list3 = list2;
                ArrayList arrayList = new ArrayList(C19309u.m11516a((Iterable) list3, 10));
                for (AudioEntity audio : list3) {
                    C19563ae.m10749b(audio, "audio");
                    C11168a aVar2 = new C11168a(audio);
                    File file = (File) hashMap2.get(audio.audioKey);
                    if (file != null) {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        FileDescriptor fd = fileInputStream.getFD();
                        Integer num = audio.startTime;
                        double intValue = num != null ? num.intValue() : 0;
                        Integer num2 = audio.totalTime;
                        double intValue2 = num2 != null ? num2.intValue() : 0;
                        Double.isNaN(intValue);
                        Double.isNaN(intValue2);
                        double d = intValue / intValue2;
                        double available = fileInputStream.available();
                        Double.isNaN(available);
                        soundPool2 = soundPool;
                        hashMap = hashMap2;
                        aVar2.m34431a(Integer.valueOf(soundPool.load(fd, (long) (d * available), fileInputStream.available(), 1)));
                        fileInputStream.close();
                    } else {
                        soundPool2 = soundPool;
                        hashMap = hashMap2;
                    }
                    arrayList.add(aVar2);
                    soundPool = soundPool2;
                    hashMap2 = hashMap;
                }
                this.f38252f = arrayList;
                this.f38253g = soundPool;
                return;
            }
        }
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b¨\u0006\t"}, m10020e = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/media/SoundPool;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "<anonymous parameter 2>", "onLoadComplete", "com/opensource/svgaplayer/SVGAVideoEntity$resetAudios$2$1"})
    /* renamed from: com.opensource.svgaplayer.i$a */
    /* loaded from: classes4.dex */
    public static final class C11191a implements SoundPool.OnLoadCompleteListener {

        /* renamed from: a */
        final /* synthetic */ Ref.IntRef f38257a;

        /* renamed from: b */
        final /* synthetic */ List f38258b;

        /* renamed from: c */
        final /* synthetic */ C11190i f38259c;

        /* renamed from: d */
        final /* synthetic */ AbstractC19517a f38260d;

        /* renamed from: e */
        final /* synthetic */ MovieEntity f38261e;

        C11191a(Ref.IntRef intRef, List list, C11190i iVar, AbstractC19517a aVar, MovieEntity movieEntity) {
            this.f38257a = intRef;
            this.f38258b = list;
            this.f38259c = iVar;
            this.f38260d = aVar;
            this.f38261e = movieEntity;
        }

        @Override // android.media.SoundPool.OnLoadCompleteListener
        public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
            this.f38257a.element++;
            if (this.f38257a.element >= this.f38258b.size()) {
                this.f38260d.invoke();
            }
        }
    }
}
