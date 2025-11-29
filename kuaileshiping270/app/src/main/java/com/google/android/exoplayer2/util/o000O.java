package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import androidx.multidex.MultiDexExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* loaded from: classes3.dex */
public class o000O {
    public static final Map<String, o00O000o<o000O0O0>> OooO00o = new HashMap();
    public static final byte[] OooO0O0 = {80, 75, 3, 4};

    /* loaded from: classes3.dex */
    public class OooO implements Callable<o00O000<o000O0O0>> {
        public final /* synthetic */ WeakReference OooO00o;
        public final /* synthetic */ Context OooO0O0;
        public final /* synthetic */ int OooO0OO;
        public final /* synthetic */ String OooO0Oo;

        public OooO(WeakReference weakReference, Context context, int i, String str) {
            this.OooO00o = weakReference;
            this.OooO0O0 = context;
            this.OooO0OO = i;
            this.OooO0Oo = str;
        }

        /* renamed from: OooO00o */
        public o00O000<o000O0O0> call() {
            Context context = (Context) this.OooO00o.get();
            if (context == null) {
                context = this.OooO0O0;
            }
            return o000O.OooOOOo(context, this.OooO0OO, this.OooO0Oo);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO00o implements o00<o000O0O0> {
        public final /* synthetic */ String OooO00o;

        public OooO00o(String str) {
            this.OooO00o = str;
        }

        /* renamed from: OooO0O0 */
        public void OooO00o(o000O0O0 o000o0o0) {
            o000O.OooO00o.remove(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 implements o00<Throwable> {
        public final /* synthetic */ String OooO00o;

        public OooO0O0(String str) {
            this.OooO00o = str;
        }

        /* renamed from: OooO0O0 */
        public void OooO00o(Throwable th) {
            o000O.OooO00o.remove(this.OooO00o);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0OO implements Callable<o00O000<o000O0O0>> {
        public final /* synthetic */ Context OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ String OooO0OO;

        public OooO0OO(Context context, String str, String str2) {
            this.OooO00o = context;
            this.OooO0O0 = str;
            this.OooO0OO = str2;
        }

        /* renamed from: OooO00o */
        public o00O000<o000O0O0> call() {
            o00O000<o000O0O0> OooO0OO = o000OO0O.OooO0Oo(this.OooO00o).OooO0OO(this.OooO0O0, this.OooO0OO);
            if (!(this.OooO0OO == null || OooO0OO.OooO0O0() == null)) {
                o0O00o00.OooO0O0().OooO0OO(this.OooO0OO, OooO0OO.OooO0O0());
            }
            return OooO0OO;
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0o implements Callable<o00O000<o000O0O0>> {
        public final /* synthetic */ Context OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ String OooO0OO;

        public OooO0o(Context context, String str, String str2) {
            this.OooO00o = context;
            this.OooO0O0 = str;
            this.OooO0OO = str2;
        }

        /* renamed from: OooO00o */
        public o00O000<o000O0O0> call() {
            return o000O.OooO0oO(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    /* loaded from: classes3.dex */
    public class OooOO0 implements Callable<o00O000<o000O0O0>> {
        public final /* synthetic */ InputStream OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooOO0(InputStream inputStream, String str) {
            this.OooO00o = inputStream;
            this.OooO0O0 = str;
        }

        /* renamed from: OooO00o */
        public o00O000<o000O0O0> call() {
            return o000O.OooO(this.OooO00o, this.OooO0O0);
        }
    }

    /* loaded from: classes3.dex */
    public class OooOO0O implements Callable<o00O000<o000O0O0>> {
        public final /* synthetic */ o000O0O0 OooO00o;

        public OooOO0O(o000O0O0 o000o0o0) {
            this.OooO00o = o000o0o0;
        }

        /* renamed from: OooO00o */
        public o00O000<o000O0O0> call() {
            return new o00O000<>(this.OooO00o);
        }
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooO(InputStream inputStream, @Nullable String str) {
        return OooOO0(inputStream, str, true);
    }

    public static o00O000o<o000O0O0> OooO0O0(@Nullable String str, Callable<o00O000<o000O0O0>> callable) {
        o000O0O0 OooO00o2 = str == null ? null : o0O00o00.OooO0O0().OooO00o(str);
        if (OooO00o2 != null) {
            return new o00O000o<>(new OooOO0O(OooO00o2));
        }
        if (str != null && OooO00o.containsKey(str)) {
            return OooO00o.get(str);
        }
        o00O000o<o000O0O0> o00o000o = new o00O000o<>(callable);
        if (str != null) {
            o00o000o.OooO0o(new OooO00o(str));
            o00o000o.OooO0o0(new OooO0O0(str));
            OooO00o.put(str, o00o000o);
        }
        return o00o000o;
    }

    @Nullable
    public static o000OOo0 OooO0OO(o000O0O0 o000o0o0, String str) {
        for (o000OOo0 o000ooo0 : o000o0o0.OooOO0().values()) {
            if (o000ooo0.OooO0O0().equals(str)) {
                return o000ooo0;
            }
        }
        return null;
    }

    public static o00O000o<o000O0O0> OooO0Oo(Context context, String str) {
        return OooO0o0(context, str, "asset_" + str);
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooO0o(Context context, String str) {
        return OooO0oO(context, str, "asset_" + str);
    }

    public static o00O000o<o000O0O0> OooO0o0(Context context, String str, @Nullable String str2) {
        return OooO0O0(str2, new OooO0o(context.getApplicationContext(), str, str2));
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooO0oO(Context context, String str, @Nullable String str2) {
        try {
            if (!str.endsWith(MultiDexExtractor.EXTRACTED_SUFFIX) && !str.endsWith(".lottie")) {
                return OooO(context.getAssets().open(str), str2);
            }
            return OooOOoo(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new o00O000<>(e);
        }
    }

    public static o00O000o<o000O0O0> OooO0oo(InputStream inputStream, @Nullable String str) {
        return OooO0O0(str, new OooOO0(inputStream, str));
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooOO0(InputStream inputStream, @Nullable String str, boolean z) {
        try {
            return OooOO0O(oO0O0Oo0.OooOOOo(Okio.buffer(Okio.source(inputStream))), str);
        } finally {
            if (z) {
                oOo00o00.OooO0OO(inputStream);
            }
        }
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooOO0O(oO0O0Oo0 oo0o0oo0, @Nullable String str) {
        return OooOO0o(oo0o0oo0, str, true);
    }

    public static o00O000<o000O0O0> OooOO0o(oO0O0Oo0 oo0o0oo0, @Nullable String str, boolean z) {
        try {
            try {
                o000O0O0 OooO00o2 = oO00o00O.OooO00o(oo0o0oo0);
                if (str != null) {
                    o0O00o00.OooO0O0().OooO0OO(str, OooO00o2);
                }
                o00O000<o000O0O0> o00o000 = new o00O000<>(OooO00o2);
                if (z) {
                    oOo00o00.OooO0OO(oo0o0oo0);
                }
                return o00o000;
            } catch (Exception e) {
                o00O000<o000O0O0> o00o0002 = new o00O000<>(e);
                if (z) {
                    oOo00o00.OooO0OO(oo0o0oo0);
                }
                return o00o0002;
            }
        } catch (Throwable th) {
            if (z) {
                oOo00o00.OooO0OO(oo0o0oo0);
            }
            throw th;
        }
    }

    public static o00O000o<o000O0O0> OooOOO(Context context, @RawRes int i, @Nullable String str) {
        return OooO0O0(str, new OooO(new WeakReference(context), context.getApplicationContext(), i, str));
    }

    public static o00O000o<o000O0O0> OooOOO0(Context context, @RawRes int i) {
        return OooOOO(context, i, OooOo0o(context, i));
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooOOOO(Context context, @RawRes int i) {
        return OooOOOo(context, i, OooOo0o(context, i));
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooOOOo(Context context, @RawRes int i, @Nullable String str) {
        try {
            BufferedSource buffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            if (OooOo0O(buffer).booleanValue()) {
                return OooOOoo(new ZipInputStream(buffer.inputStream()), str);
            }
            return OooO(buffer.inputStream(), str);
        } catch (Resources.NotFoundException e) {
            return new o00O000<>(e);
        }
    }

    public static o00O000o<o000O0O0> OooOOo(Context context, String str, @Nullable String str2) {
        return OooO0O0(str2, new OooO0OO(context, str, str2));
    }

    public static o00O000o<o000O0O0> OooOOo0(Context context, String str) {
        return OooOOo(context, str, "url_" + str);
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooOOoo(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return OooOo00(zipInputStream, str);
        } finally {
            oOo00o00.OooO0OO(zipInputStream);
        }
    }

    public static boolean OooOo0(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    @WorkerThread
    public static o00O000<o000O0O0> OooOo00(ZipInputStream zipInputStream, @Nullable String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            o000O0O0 o000o0o0 = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    o000o0o0 = OooOO0o(oO0O0Oo0.OooOOOo(Okio.buffer(Okio.source(zipInputStream))), null, false).OooO0O0();
                } else {
                    if (!name.contains(".png") && !name.contains(".webp") && !name.contains(".jpg") && !name.contains(".jpeg")) {
                        zipInputStream.closeEntry();
                    }
                    hashMap.put(name.split("/")[split.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (o000o0o0 == null) {
                return new o00O000<>(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                o000OOo0 OooO0OO2 = OooO0OO(o000o0o0, (String) entry.getKey());
                if (OooO0OO2 != null) {
                    OooO0OO2.OooO0o(oOo00o00.OooOO0o((Bitmap) entry.getValue(), OooO0OO2.OooO0o0(), OooO0OO2.OooO0OO()));
                }
            }
            for (Map.Entry<String, o000OOo0> entry2 : o000o0o0.OooOO0().entrySet()) {
                if (entry2.getValue().OooO00o() == null) {
                    return new o00O000<>(new IllegalStateException("There is no image for " + entry2.getValue().OooO0O0()));
                }
            }
            if (str != null) {
                o0O00o00.OooO0O0().OooO0OO(str, o000o0o0);
            }
            return new o00O000<>(o000o0o0);
        } catch (IOException e) {
            return new o00O000<>(e);
        }
    }

    public static Boolean OooOo0O(BufferedSource bufferedSource) {
        try {
            BufferedSource peek = bufferedSource.peek();
            for (byte b : OooO0O0) {
                if (peek.readByte() != b) {
                    return Boolean.FALSE;
                }
            }
            peek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            oO0OO0O.OooO0O0("Failed to check zip file header", e);
            return Boolean.FALSE;
        }
    }

    public static String OooOo0o(Context context, @RawRes int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(OooOo0(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }
}
