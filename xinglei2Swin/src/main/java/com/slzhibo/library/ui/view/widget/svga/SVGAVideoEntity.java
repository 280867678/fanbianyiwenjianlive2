package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.media.SoundPool.Builder;
import android.os.Build.VERSION;
import com.slzhibo.library.ui.view.widget.svga.bitmap.SVGABitmapByteArrayDecoder;
import com.slzhibo.library.ui.view.widget.svga.bitmap.SVGABitmapFileDecoder;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAAudioEntity;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoSpriteEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.AudioEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieParams;
import com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.SVGARect;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okio.ByteString;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nB\u0017\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\rB'\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\u000eJ\u0006\u0010@\u001a\u00020AJ\u001a\u0010B\u001a\u0004\u0018\u00010%2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020$H\u0002J\u0012\u0010B\u001a\u0004\u0018\u00010%2\u0006\u0010E\u001a\u00020$H\u0002J$\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020H2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00050#H\u0002J\u0018\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u00052\u0006\u0010L\u001a\u00020DH\u0002J\u001c\u0010M\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001c\u0010N\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020D0#2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020$2\u0006\u0010Q\u001a\u00020$H\u0002J\u0018\u0010R\u001a\n S*\u0004\u0018\u000103032\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010T\u001a\u00020A2\u0006\u0010U\u001a\u00020\fH\u0002J\u0010\u0010T\u001a\u00020A2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001b\u0010V\u001a\u00020A2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020A0XH\u0000¢\u0006\u0002\bYJ\u0010\u0010Z\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010Z\u001a\u00020A2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001e\u0010[\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020A0XH\u0002J\u0010\u0010]\u001a\u00020A2\u0006\u0010^\u001a\u00020\u0003H\u0002J\u0010\u0010_\u001a\u00020A2\u0006\u0010`\u001a\u00020aH\u0002J\u001e\u0010b\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020A0XH\u0002R\u001e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0012R&\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010-\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R \u00108\u001a\b\u0012\u0004\u0012\u0002090\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR\u001e\u0010=\u001a\u00020<2\u0006\u0010\u000f\u001a\u00020<@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?¨\u0006c"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "", "json", "Lorg/json/JSONObject;", "cacheDir", "Ljava/io/File;", "(Lorg/json/JSONObject;Ljava/io/File;)V", "frameWidth", "", "frameHeight", "(Lorg/json/JSONObject;Ljava/io/File;II)V", "entity", "Lcom/slzhibo/library/ui/view/widget/svga/proto/MovieEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/proto/MovieEntity;Ljava/io/File;)V", "(Lcom/slzhibo/library/ui/view/widget/svga/proto/MovieEntity;Ljava/io/File;II)V", "<set-?>", "FPS", "getFPS", "()I", "antiAlias", "", "getAntiAlias", "()Z", "setAntiAlias", "(Z)V", "audioList", "", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAAudioEntity;", "getAudioList$TomatoLiveLibrary_zmRelease", "()Ljava/util/List;", "setAudioList$TomatoLiveLibrary_zmRelease", "(Ljava/util/List;)V", "frames", "getFrames", "imageMap", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "getImageMap$TomatoLiveLibrary_zmRelease", "()Ljava/util/HashMap;", "setImageMap$TomatoLiveLibrary_zmRelease", "(Ljava/util/HashMap;)V", "mCacheDir", "mFrameHeight", "mFrameWidth", "movieItem", "getMovieItem", "()Lcom/slzhibo/library/ui/view/widget/svga/proto/MovieEntity;", "setMovieItem", "(Lcom/slzhibo/library/ui/view/widget/svga/proto/MovieEntity;)V", "soundPool", "Landroid/media/SoundPool;", "getSoundPool$TomatoLiveLibrary_zmRelease", "()Landroid/media/SoundPool;", "setSoundPool$TomatoLiveLibrary_zmRelease", "(Landroid/media/SoundPool;)V", "spriteList", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoSpriteEntity;", "getSpriteList$TomatoLiveLibrary_zmRelease", "setSpriteList$TomatoLiveLibrary_zmRelease", "Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARect;", "videoSize", "getVideoSize", "()Lcom/slzhibo/library/ui/view/widget/svga/utils/SVGARect;", "clear", "", "createBitmap", "byteArray", "", "filePath", "createSvgaAudioEntity", "audio", "Lcom/slzhibo/library/ui/view/widget/svga/proto/AudioEntity;", "audiosFileMap", "generateAudioFile", "audioCache", "value", "generateAudioFileMap", "generateAudioMap", "generateBitmapFilePath", "imgName", "imgKey", "generateSoundPool", "kotlin.jvm.PlatformType", "parserImages", "obj", "prepare", "callback", "Lkotlin/Function0;", "prepare$TomatoLiveLibrary_zmRelease", "resetSprites", "setupAudios", "completionBlock", "setupByJson", "movieObject", "setupByMovie", "movieParams", "Lcom/slzhibo/library/ui/view/widget/svga/proto/MovieParams;", "setupSoundPool", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGAVideoEntity {
    private int FPS;
    private boolean antiAlias;
    @NotNull
    private List<SVGAAudioEntity> audioList;
    private int frames;
    @NotNull
    private HashMap<String, Bitmap> imageMap;
    private File mCacheDir;
    private int mFrameHeight;
    private int mFrameWidth;
    @Nullable
    private MovieEntity movieItem;
    @Nullable
    private SoundPool soundPool;
    @NotNull
    private List<SVGAVideoSpriteEntity> spriteList;
    @NotNull
    private SVGARect videoSize;

    public final boolean getAntiAlias() {
        return this.antiAlias;
    }

    public final void setAntiAlias(boolean z) {
        this.antiAlias = z;
    }

    @Nullable
    public final MovieEntity getMovieItem() {
        return this.movieItem;
    }

    public final void setMovieItem(@Nullable MovieEntity movieEntity) {
        this.movieItem = movieEntity;
    }

    @NotNull
    public final SVGARect getVideoSize() {
        return this.videoSize;
    }

    public final int getFPS() {
        return this.FPS;
    }

    public final int getFrames() {
        return this.frames;
    }

    @NotNull
    public final List<SVGAVideoSpriteEntity> getSpriteList$TomatoLiveLibrary_zmRelease() {
        return this.spriteList;
    }

    public final void setSpriteList$TomatoLiveLibrary_zmRelease(@NotNull List<SVGAVideoSpriteEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.spriteList = list;
    }

    @NotNull
    public final List<SVGAAudioEntity> getAudioList$TomatoLiveLibrary_zmRelease() {
        return this.audioList;
    }

    public final void setAudioList$TomatoLiveLibrary_zmRelease(@NotNull List<SVGAAudioEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioList = list;
    }

    @Nullable
    public final SoundPool getSoundPool$TomatoLiveLibrary_zmRelease() {
        return this.soundPool;
    }

    public final void setSoundPool$TomatoLiveLibrary_zmRelease(@Nullable SoundPool soundPool) {
        this.soundPool = soundPool;
    }

    @NotNull
    public final HashMap<String, Bitmap> getImageMap$TomatoLiveLibrary_zmRelease() {
        return this.imageMap;
    }

    public final void setImageMap$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, Bitmap> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.imageMap = hashMap;
    }

    public SVGAVideoEntity(@NotNull JSONObject jSONObject, @NotNull File file) {
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        Intrinsics.checkNotNullParameter(file, "cacheDir");
        this(jSONObject, file, 0, 0);
    }

    public SVGAVideoEntity(@NotNull JSONObject jSONObject, @NotNull File file, int i, int i2) {
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        Intrinsics.checkNotNullParameter(file, "cacheDir");
        this.antiAlias = true;
        this.videoSize = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
        this.FPS = 15;
        this.spriteList = CollectionsKt.emptyList();
        this.audioList = CollectionsKt.emptyList();
        this.imageMap = new HashMap();
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
        this.mCacheDir = file;
        file = jSONObject.optJSONObject("movie");
        if (file != null) {
            setupByJson(file);
            try {
                parserImages(jSONObject);
            } catch (File file2) {
                file2.printStackTrace();
            } catch (File file22) {
                file22.printStackTrace();
            }
            resetSprites(jSONObject);
        }
    }

    private final void setupByJson(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("viewBox");
        if (optJSONObject != null) {
            this.videoSize = new SVGARect(0.0d, 0.0d, optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        this.FPS = jSONObject.optInt("fps", 20);
        this.frames = jSONObject.optInt("frames", 0);
    }

    public SVGAVideoEntity(@NotNull MovieEntity movieEntity, @NotNull File file) {
        Intrinsics.checkNotNullParameter(movieEntity, "entity");
        Intrinsics.checkNotNullParameter(file, "cacheDir");
        this(movieEntity, file, 0, 0);
    }

    public SVGAVideoEntity(@NotNull MovieEntity movieEntity, @NotNull File file, int i, int i2) {
        Intrinsics.checkNotNullParameter(movieEntity, "entity");
        Intrinsics.checkNotNullParameter(file, "cacheDir");
        this.antiAlias = true;
        this.videoSize = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
        this.FPS = 15;
        this.spriteList = CollectionsKt.emptyList();
        this.audioList = CollectionsKt.emptyList();
        this.imageMap = new HashMap();
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
        this.mCacheDir = file;
        this.movieItem = movieEntity;
        file = movieEntity.params;
        if (file != null) {
            setupByMovie(file);
        }
        try {
            parserImages(movieEntity);
        } catch (File file2) {
            file2.printStackTrace();
        } catch (File file22) {
            file22.printStackTrace();
        }
        resetSprites(movieEntity);
    }

    private final void setupByMovie(MovieParams movieParams) {
        Float f = movieParams.viewBoxWidth;
        float f2 = 0.0f;
        double floatValue = (double) (f != null ? f.floatValue() : 0.0f);
        f = movieParams.viewBoxHeight;
        if (f != null) {
            f2 = f.floatValue();
        }
        this.videoSize = new SVGARect(0.0d, 0.0d, floatValue, (double) f2);
        Integer num = movieParams.fps;
        this.FPS = num != null ? num.intValue() : 20;
        movieParams = movieParams.frames;
        this.frames = movieParams != null ? movieParams.intValue() : null;
    }

    public final void prepare$TomatoLiveLibrary_zmRelease(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "callback");
        MovieEntity movieEntity = this.movieItem;
        if (movieEntity == null) {
            function0.invoke();
            return;
        }
        Intrinsics.checkNotNull(movieEntity);
        setupAudios(movieEntity, new SVGAVideoEntity$prepare$1(function0));
    }

    private final void parserImages(JSONObject jSONObject) {
        jSONObject = jSONObject.optJSONObject("images");
        if (jSONObject != null) {
            Iterator keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "imgJson.keys()");
            while (keys.hasNext()) {
                String str = (String) keys.next();
                String obj = jSONObject.get(str).toString();
                Intrinsics.checkNotNullExpressionValue(str, "imgKey");
                Object generateBitmapFilePath = generateBitmapFilePath(obj, str);
                if ((generateBitmapFilePath.length() == 0 ? 1 : null) == null) {
                    str = StringsKt.replace$default(str, ".matte", "", false, 4, null);
                    Bitmap createBitmap = createBitmap(generateBitmapFilePath);
                    if (createBitmap != null) {
                        this.imageMap.put(str, createBitmap);
                    }
                } else {
                    return;
                }
            }
        }
    }

    private final String generateBitmapFilePath(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mCacheDir.getAbsolutePath());
        String str3 = "/";
        stringBuilder.append(str3);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        String str4 = ".png";
        stringBuilder.append(str4);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.mCacheDir.getAbsolutePath());
        stringBuilder3.append(str3);
        stringBuilder3.append(str2);
        stringBuilder3.append(str4);
        str2 = stringBuilder3.toString();
        if (new File(str).exists()) {
            return str;
        }
        if (new File(stringBuilder2).exists() != null) {
            return stringBuilder2;
        }
        return new File(str2).exists() != null ? str2 : "";
    }

    private final Bitmap createBitmap(String str) {
        return SVGABitmapFileDecoder.INSTANCE.decodeBitmapFrom(str, this.mFrameWidth, this.mFrameHeight);
    }

    private final void parserImages(MovieEntity movieEntity) {
        movieEntity = movieEntity.images;
        if (movieEntity != null) {
            MovieEntity<Entry> entrySet = movieEntity.entrySet();
            if (entrySet != null) {
                for (Entry entry : entrySet) {
                    Object toByteArray = ((ByteString) entry.getValue()).toByteArray();
                    Intrinsics.checkNotNullExpressionValue(toByteArray, "byteArray");
                    if (toByteArray.length >= 4) {
                        List slice = ArraysKt.slice(toByteArray, new IntRange(0, 3));
                        if (((Number) slice.get(0)).byteValue() != (byte) 73 || ((Number) slice.get(1)).byteValue() != (byte) 68 || ((Number) slice.get(2)).byteValue() != TarConstants.LF_CHR) {
                            String utf8 = ((ByteString) entry.getValue()).utf8();
                            Intrinsics.checkNotNullExpressionValue(utf8, "entry.value.utf8()");
                            Object key = entry.getKey();
                            String str = "entry.key";
                            Intrinsics.checkNotNullExpressionValue(key, str);
                            Bitmap createBitmap = createBitmap(toByteArray, generateBitmapFilePath(utf8, (String) key));
                            if (createBitmap != null) {
                                Map map = this.imageMap;
                                Object key2 = entry.getKey();
                                Intrinsics.checkNotNullExpressionValue(key2, str);
                                map.put(key2, createBitmap);
                            }
                        }
                    }
                }
            }
        }
    }

    private final Bitmap createBitmap(byte[] bArr, String str) {
        bArr = SVGABitmapByteArrayDecoder.INSTANCE.decodeBitmapFrom(bArr, this.mFrameWidth, this.mFrameHeight);
        return bArr != null ? bArr : createBitmap(str);
    }

    private final void resetSprites(JSONObject jSONObject) {
        Iterable arrayList = new ArrayList();
        jSONObject = jSONObject.optJSONArray("sprites");
        if (jSONObject != null) {
            int length = jSONObject.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONObject.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new SVGAVideoSpriteEntity(optJSONObject));
                }
            }
        }
        this.spriteList = CollectionsKt.toList(arrayList);
    }

    private final void resetSprites(MovieEntity movieEntity) {
        List arrayList;
        MovieEntity<SpriteEntity> movieEntity2 = movieEntity.sprites;
        if (movieEntity2 != null) {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(movieEntity2, 10));
            for (SpriteEntity spriteEntity : movieEntity2) {
                Intrinsics.checkNotNullExpressionValue(spriteEntity, "it");
                arrayList.add(new SVGAVideoSpriteEntity(spriteEntity));
            }
        } else {
            arrayList = CollectionsKt.emptyList();
        }
        this.spriteList = arrayList;
    }

    private final void setupAudios(MovieEntity movieEntity, Function0<Unit> function0) {
        List list = movieEntity.audios;
        if (list != null) {
            if (!list.isEmpty()) {
                setupSoundPool(movieEntity, function0);
                function0 = generateAudioFileMap(movieEntity);
                MovieEntity<AudioEntity> movieEntity2 = movieEntity.audios;
                Object arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(movieEntity2, 10));
                for (AudioEntity audioEntity : movieEntity2) {
                    Intrinsics.checkNotNullExpressionValue(audioEntity, "audio");
                    arrayList.add(createSvgaAudioEntity(audioEntity, function0));
                }
                this.audioList = arrayList;
                return;
            }
        }
        function0.invoke();
    }

    private final SVGAAudioEntity createSvgaAudioEntity(AudioEntity audioEntity, HashMap<String, File> hashMap) {
        Throwable th;
        Throwable th2;
        SVGAVideoEntity sVGAVideoEntity;
        AudioEntity audioEntity2 = audioEntity;
        SVGAAudioEntity sVGAAudioEntity = new SVGAAudioEntity(audioEntity2);
        Integer num = audioEntity2.startTime;
        int i = 0;
        double intValue = (double) (num != null ? num.intValue() : 0);
        num = audioEntity2.totalTime;
        if (num != null) {
            i = num.intValue();
        }
        double d = (double) i;
        if (((int) d) == 0) {
            return sVGAAudioEntity;
        }
        File file = (File) hashMap.get(audioEntity2.audioKey);
        if (file != null) {
            Closeable fileInputStream = new FileInputStream(file);
            try {
                double available = (double) fileInputStream.available();
                Double.isNaN(intValue);
                Double.isNaN(d);
                intValue /= d;
                Double.isNaN(available);
                long j = (long) (intValue * available);
                try {
                    SoundPool soundPool = this.soundPool;
                    sVGAAudioEntity.setSoundID(soundPool != null ? Integer.valueOf(soundPool.load(fileInputStream.getFD(), j, (long) available, 1)) : null);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        Throwable th5 = th4;
                        CloseableKt.closeFinally(fileInputStream, th2);
                    }
                }
            } catch (Throwable th6) {
                th4 = th6;
                sVGAVideoEntity = this;
                th2 = th4;
                throw th2;
            }
        } else {
            sVGAVideoEntity = this;
        }
        return sVGAAudioEntity;
    }

    private final File generateAudioFile(File file, byte[] bArr) {
        file.createNewFile();
        new FileOutputStream(file).write(bArr);
        return file;
    }

    private final HashMap<String, File> generateAudioFileMap(MovieEntity movieEntity) {
        movieEntity = generateAudioMap(movieEntity);
        Object hashMap = new HashMap();
        if (movieEntity.size() > 0) {
            for (Entry entry : movieEntity.entrySet()) {
                File buildAudioFile = SVGACache.INSTANCE.buildAudioFile((String) entry.getKey());
                Object key = entry.getKey();
                Object obj = buildAudioFile.exists() ? buildAudioFile : null;
                if (obj == null) {
                    obj = generateAudioFile(buildAudioFile, (byte[]) entry.getValue());
                }
                hashMap.put(key, obj);
            }
        }
        return hashMap;
    }

    private final HashMap<String, byte[]> generateAudioMap(MovieEntity movieEntity) {
        Object hashMap = new HashMap();
        movieEntity = movieEntity.images;
        if (movieEntity != null) {
            MovieEntity<Entry> entrySet = movieEntity.entrySet();
            if (entrySet != null) {
                for (Entry entry : entrySet) {
                    String str = (String) entry.getKey();
                    Object toByteArray = ((ByteString) entry.getValue()).toByteArray();
                    Intrinsics.checkNotNullExpressionValue(toByteArray, "byteArray");
                    if (toByteArray.length >= 4) {
                        List slice = ArraysKt.slice(toByteArray, new IntRange(0, 3));
                        if (((Number) slice.get(0)).byteValue() == (byte) 73 && ((Number) slice.get(1)).byteValue() == (byte) 68 && ((Number) slice.get(2)).byteValue() == TarConstants.LF_CHR) {
                            Intrinsics.checkNotNullExpressionValue(str, "imageKey");
                            hashMap.put(str, toByteArray);
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    private final void setupSoundPool(MovieEntity movieEntity, Function0<Unit> function0) {
        IntRef intRef = new IntRef();
        intRef.element = 0;
        this.soundPool = generateSoundPool(movieEntity);
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.setOnLoadCompleteListener(new SVGAVideoEntity$setupSoundPool$1(intRef, movieEntity, function0));
        }
    }

    private final SoundPool generateSoundPool(MovieEntity movieEntity) {
        String str = "entity.audios";
        if (VERSION.SDK_INT >= 21) {
            Builder audioAttributes = new Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build());
            movieEntity = movieEntity.audios;
            Intrinsics.checkNotNullExpressionValue(movieEntity, str);
            return audioAttributes.setMaxStreams(RangesKt.coerceAtMost(12, movieEntity.size())).build();
        }
        movieEntity = movieEntity.audios;
        Intrinsics.checkNotNullExpressionValue(movieEntity, str);
        return new SoundPool(RangesKt.coerceAtMost(12, movieEntity.size()), 3, 0);
    }

    public final void clear() {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
        }
        this.soundPool = null;
        this.audioList = CollectionsKt.emptyList();
        this.spriteList = CollectionsKt.emptyList();
        this.imageMap.clear();
    }
}
