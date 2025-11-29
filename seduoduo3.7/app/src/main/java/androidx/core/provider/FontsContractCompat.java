package androidx.core.provider;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class FontsContractCompat {

    /* loaded from: classes.dex */
    public static final class Columns implements BaseColumns {
    }

    /* loaded from: classes.dex */
    public static class FontFamilyResult {

        /* renamed from: a */
        public final int f3421a;

        /* renamed from: b */
        public final FontInfo[] f3422b;

        @Deprecated
        public FontFamilyResult(int i, @Nullable FontInfo[] fontInfoArr) {
            this.f3421a = i;
            this.f3422b = fontInfoArr;
        }

        /* renamed from: a */
        public FontInfo[] m39857a() {
            return this.f3422b;
        }

        /* renamed from: b */
        public int m39855b() {
            return this.f3421a;
        }

        /* renamed from: a */
        public static FontFamilyResult m39856a(int i, @Nullable FontInfo[] fontInfoArr) {
            return new FontFamilyResult(i, fontInfoArr);
        }
    }

    /* loaded from: classes.dex */
    public static class FontInfo {

        /* renamed from: a */
        public final Uri f3423a;

        /* renamed from: b */
        public final int f3424b;

        /* renamed from: c */
        public final int f3425c;

        /* renamed from: d */
        public final boolean f3426d;

        /* renamed from: e */
        public final int f3427e;

        @Deprecated
        public FontInfo(@NonNull Uri uri, @IntRange(from = 0) int i, @IntRange(from = 1, to = 1000) int i2, boolean z, int i3) {
            Preconditions.m39784a(uri);
            this.f3423a = uri;
            this.f3424b = i;
            this.f3425c = i2;
            this.f3426d = z;
            this.f3427e = i3;
        }

        /* renamed from: a */
        public static FontInfo m39853a(@NonNull Uri uri, @IntRange(from = 0) int i, @IntRange(from = 1, to = 1000) int i2, boolean z, int i3) {
            return new FontInfo(uri, i, i2, z, i3);
        }

        /* renamed from: b */
        public int m39852b() {
            return this.f3424b;
        }

        @NonNull
        /* renamed from: c */
        public Uri m39851c() {
            return this.f3423a;
        }

        /* renamed from: d */
        public int m39850d() {
            return this.f3425c;
        }

        /* renamed from: e */
        public boolean m39849e() {
            return this.f3426d;
        }

        /* renamed from: a */
        public int m39854a() {
            return this.f3427e;
        }
    }

    /* loaded from: classes.dex */
    public static class FontRequestCallback {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface FontRequestFailReason {
        }

        /* renamed from: a */
        public void mo39848a(int i) {
        }

        /* renamed from: a */
        public void mo39847a(Typeface typeface) {
        }
    }

    @Nullable
    /* renamed from: a */
    public static Typeface m39858a(@NonNull Context context, @NonNull FontRequest fontRequest, int i, boolean z, @IntRange(from = 0) int i2, @NonNull Handler handler, @NonNull FontRequestCallback fontRequestCallback) {
        CallbackWithHandler callbackWithHandler = new CallbackWithHandler(fontRequestCallback, handler);
        if (z) {
            return FontRequestWorker.m39865a(context, fontRequest, callbackWithHandler, i, i2);
        }
        return FontRequestWorker.m39866a(context, fontRequest, i, (Executor) null, callbackWithHandler);
    }
}
