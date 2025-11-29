package com.seven.movie.im.mvp.model.db;

import android.os.Parcelable;
import com.common.use.util.PathUtils;
import com.common.use.util.StringUtils;
import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVHandler;
import com.tencent.mmkv.MMKVLogLevel;
import com.tencent.mmkv.MMKVRecoverStrategic;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\f\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u0010\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J/\u0010\u0013\u001a\u0002H\u0014\"\n\b\u0000\u0010\u0014*\u0004\u0018\u00010\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0017¢\u0006\u0002\u0010\u0018J9\u0010\u0013\u001a\u0004\u0018\u0001H\u0014\"\b\b\u0000\u0010\u0014*\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00172\b\u0010\u0012\u001a\u0004\u0018\u0001H\u0014¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001c\u001a\u00020\u001d2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u001c\u001a\u00020\u001d2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004J\b\u0010 \u001a\u00020\tH\u0002J8\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u00042\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0016J\u0014\u0010(\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010\u0004H\u0016J\u0014\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010+\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010,\u001a\u0004\u0018\u00010\u0015J\u0018\u0010+\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010-\u001a\u00020\u0011J\u0018\u0010+\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010,\u001a\u00020\u001bJ\u0018\u0010+\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020\u001dJ\u0018\u0010+\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010,\u001a\u00020\u001fJ\u001a\u0010+\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010-\u001a\u0004\u0018\u00010\u0004J\b\u0010/\u001a\u00020\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/IMDB;", "Lcom/tencent/mmkv/MMKVHandler;", "()V", "CRYPT_KEY", "", "MMKV_ID", "mmkv", "Lcom/tencent/mmkv/MMKV;", "clean", "", "clearAllCommonKey", "cacheKey", "clearCommonKey", "fetchCommonKey", "", "commonKeyPrefix", "getCommonBoolCache", "", "defaultValue", "getCommonCache", "T", "Landroid/os/Parcelable;", "tClass", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;", "(Ljava/lang/String;Ljava/lang/Class;Landroid/os/Parcelable;)Landroid/os/Parcelable;", "getCommonDoubleCache", "", "getCommonIntegerCache", "", "getCommonLongCache", "", "initDB", "mmkvLog", "p0", "Lcom/tencent/mmkv/MMKVLogLevel;", "p1", "p2", "p3", "p4", "onMMKVCRCCheckFail", "Lcom/tencent/mmkv/MMKVRecoverStrategic;", "onMMKVFileLengthError", "putCommonCache", "value", "cacheValue", "type", "wantLogRedirecting", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IMDB implements MMKVHandler {
    private static final String CRYPT_KEY = "asdfasfxciouopjklk";
    public static final IMDB INSTANCE;
    private static final String MMKV_ID = "im_mmkv_id";
    private static MMKV mmkv;

    public void mmkvLog(@Nullable MMKVLogLevel mMKVLogLevel, @Nullable String str, int i, @Nullable String str2, @Nullable String str3) {
    }

    @Nullable
    public MMKVRecoverStrategic onMMKVCRCCheckFail(@Nullable String str) {
        return null;
    }

    @Nullable
    public MMKVRecoverStrategic onMMKVFileLengthError(@Nullable String str) {
        return null;
    }

    public boolean wantLogRedirecting() {
        return false;
    }

    static {
        IMDB imdb = new IMDB();
        INSTANCE = imdb;
        imdb.initDB();
    }

    private IMDB() {
    }

    private final void initDB() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getInternalAppCachePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("im_db.session");
        MMKV.initialize(stringBuilder.toString());
        mmkv = MMKV.mmkvWithID(MMKV_ID, 1, CRYPT_KEY);
        MMKV.setLogLevel(MMKVLogLevel.LevelDebug);
        MMKV.registerHandler(this);
    }

    public final void putCommonCache(@Nullable String str, @Nullable String str2) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        mmkv.encode(str, str2);
    }

    public final void putCommonCache(@Nullable String str, int i) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        mmkv.encode(str, i);
    }

    public final void putCommonCache(@Nullable String str, boolean z) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        mmkv.encode(str, z);
    }

    public final void putCommonCache(@Nullable String str, double d) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        mmkv.encode(str, d);
    }

    public final void putCommonCache(@Nullable String str, long j) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        mmkv.encode(str, j);
    }

    public final boolean putCommonCache(@Nullable String str, @Nullable Parcelable parcelable) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.encode(str, parcelable);
    }

    @Nullable
    public final String getCommonCache(@Nullable String str) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeString(str);
    }

    public final <T extends Parcelable> T getCommonCache(@Nullable String str, @NotNull Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "tClass");
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeParcelable(str, cls);
    }

    @Nullable
    public final <T extends Parcelable> T getCommonCache(@Nullable String str, @NotNull Class<T> cls, @Nullable T t) {
        Intrinsics.checkNotNullParameter(cls, "tClass");
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeParcelable(str, cls, t);
    }

    public final int getCommonIntegerCache(@Nullable String str) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeInt(str);
    }

    public final int getCommonIntegerCache(@Nullable String str, int i) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeInt(str, i);
    }

    public final boolean getCommonBoolCache(@Nullable String str) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeBool(str);
    }

    public final boolean getCommonBoolCache(@Nullable String str, boolean z) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeBool(str, z);
    }

    public final double getCommonDoubleCache(@Nullable String str) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeDouble(str);
    }

    public final long getCommonLongCache(@Nullable String str) {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        return mmkv.decodeLong(str);
    }

    @Nullable
    public final Set<String> fetchCommonKey(@Nullable String str) {
        Set<String> hashSet = new HashSet();
        if (StringUtils.isEmpty(str)) {
            return hashSet;
        }
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        String[] allKeys = mmkv.allKeys();
        if (allKeys != null) {
            for (Object obj : allKeys) {
                if (StringUtils.isNotEmpty(obj)) {
                    Intrinsics.checkNotNullExpressionValue(obj, "cacheKey");
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.startsWith$default(obj, str, false, 2, null)) {
                        hashSet.add(obj);
                    }
                }
            }
        }
        return hashSet;
    }

    public final void clearCommonKey(@Nullable String str) {
        if (!StringUtils.isEmpty(str)) {
            MMKV mmkv = mmkv;
            Intrinsics.checkNotNull(mmkv);
            mmkv.remove(str);
        }
    }

    public final void clearAllCommonKey(@Nullable String str) {
        if (!StringUtils.isEmpty(str)) {
            String<String> fetchCommonKey = fetchCommonKey(str);
            if (fetchCommonKey != null) {
                for (String clearCommonKey : fetchCommonKey) {
                    clearCommonKey(clearCommonKey);
                }
            }
        }
    }

    public final void clean() {
        MMKV mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        mmkv.clearMemoryCache();
        mmkv = mmkv;
        Intrinsics.checkNotNull(mmkv);
        mmkv.clearAll();
    }
}
