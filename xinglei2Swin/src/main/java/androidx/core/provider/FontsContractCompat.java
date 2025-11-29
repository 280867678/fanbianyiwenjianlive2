package androidx.core.provider;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.net.Uri.Builder;
import android.os.Build.VERSION;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.ResourcesCompat.FontCallback;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.provider.SelfDestructiveThread.ReplyCallback;
import androidx.core.util.Preconditions;
import com.facebook.common.util.UriUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

public class FontsContractCompat {
    private static final int BACKGROUND_THREAD_KEEP_ALIVE_DURATION_MS = 10000;
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static final String PARCEL_FONT_RESULTS = "font_results";
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    static final int RESULT_CODE_PROVIDER_NOT_FOUND = -1;
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    static final int RESULT_CODE_WRONG_CERTIFICATES = -2;
    private static final SelfDestructiveThread sBackgroundThread = new SelfDestructiveThread("fonts", 10, 10000);
    private static final Comparator<byte[]> sByteArrayComparator = new Comparator<byte[]>() {
        public int compare(byte[] bArr, byte[] bArr2) {
            if (bArr.length != bArr2.length) {
                bArr = bArr.length;
                bArr2 = bArr2.length;
            } else {
                int i = 0;
                while (i < bArr.length) {
                    if (bArr[i] != bArr2[i]) {
                        bArr = bArr[i];
                        bArr2 = bArr2[i];
                    } else {
                        i++;
                    }
                }
                return 0;
            }
            return bArr - bArr2;
        }
    };
    static final Object sLock = new Object();
    @GuardedBy("sLock")
    static final SimpleArrayMap<String, ArrayList<ReplyCallback<TypefaceResult>>> sPendingReplies = new SimpleArrayMap();
    static final LruCache<String, Typeface> sTypefaceCache = new LruCache(16);

    /* renamed from: androidx.core.provider.FontsContractCompat$1 */
    class AnonymousClass1 implements Callable<TypefaceResult> {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$id;
        final /* synthetic */ FontRequest val$request;
        final /* synthetic */ int val$style;

        AnonymousClass1(Context context, FontRequest fontRequest, int i, String str) {
            this.val$context = context;
            this.val$request = fontRequest;
            this.val$style = i;
            this.val$id = str;
        }

        public TypefaceResult call() throws Exception {
            TypefaceResult fontInternal = FontsContractCompat.getFontInternal(this.val$context, this.val$request, this.val$style);
            Typeface typeface = fontInternal.mTypeface;
            if (typeface != null) {
                FontsContractCompat.sTypefaceCache.put(this.val$id, typeface);
            }
            return fontInternal;
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$2 */
    class AnonymousClass2 implements ReplyCallback<TypefaceResult> {
        final /* synthetic */ FontCallback val$fontCallback;
        final /* synthetic */ Handler val$handler;

        AnonymousClass2(FontCallback fontCallback, Handler handler) {
            this.val$fontCallback = fontCallback;
            this.val$handler = handler;
        }

        public void onReply(TypefaceResult typefaceResult) {
            if (typefaceResult == null) {
                this.val$fontCallback.callbackFailAsync(1, this.val$handler);
                return;
            }
            int i = typefaceResult.mResult;
            if (i == 0) {
                this.val$fontCallback.callbackSuccessAsync(typefaceResult.mTypeface, this.val$handler);
            } else {
                this.val$fontCallback.callbackFailAsync(i, this.val$handler);
            }
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$3 */
    class AnonymousClass3 implements ReplyCallback<TypefaceResult> {
        final /* synthetic */ String val$id;

        AnonymousClass3(String str) {
            this.val$id = str;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onReply(androidx.core.provider.FontsContractCompat.TypefaceResult r5) {
            /*
            r4 = this;
            r0 = androidx.core.provider.FontsContractCompat.sLock;
            monitor-enter(r0);
            r1 = androidx.core.provider.FontsContractCompat.sPendingReplies;	 Catch:{ all -> 0x002d }
            r2 = r4.val$id;	 Catch:{ all -> 0x002d }
            r1 = r1.get(r2);	 Catch:{ all -> 0x002d }
            r1 = (java.util.ArrayList) r1;	 Catch:{ all -> 0x002d }
            if (r1 != 0) goto L_0x0011;
        L_0x000f:
            monitor-exit(r0);	 Catch:{ all -> 0x002d }
            return;
        L_0x0011:
            r2 = androidx.core.provider.FontsContractCompat.sPendingReplies;	 Catch:{ all -> 0x002d }
            r3 = r4.val$id;	 Catch:{ all -> 0x002d }
            r2.remove(r3);	 Catch:{ all -> 0x002d }
            monitor-exit(r0);	 Catch:{ all -> 0x002d }
            r0 = 0;
        L_0x001a:
            r2 = r1.size();
            if (r0 >= r2) goto L_0x002c;
        L_0x0020:
            r2 = r1.get(r0);
            r2 = (androidx.core.provider.SelfDestructiveThread.ReplyCallback) r2;
            r2.onReply(r5);
            r0 = r0 + 1;
            goto L_0x001a;
        L_0x002c:
            return;
        L_0x002d:
            r5 = move-exception;
            monitor-exit(r0);	 Catch:{ all -> 0x002d }
            goto L_0x0031;
        L_0x0030:
            throw r5;
        L_0x0031:
            goto L_0x0030;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontsContractCompat.3.onReply(androidx.core.provider.FontsContractCompat$TypefaceResult):void");
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$4 */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ FontRequestCallback val$callback;
        final /* synthetic */ Handler val$callerThreadHandler;
        final /* synthetic */ FontRequest val$request;

        AnonymousClass4(Context context, FontRequest fontRequest, Handler handler, FontRequestCallback fontRequestCallback) {
            this.val$appContext = context;
            this.val$request = fontRequest;
            this.val$callerThreadHandler = handler;
            this.val$callback = fontRequestCallback;
        }

        public void run() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r6 = this;
            r0 = r6.val$appContext;	 Catch:{ NameNotFoundException -> 0x0098 }
            r1 = r6.val$request;	 Catch:{ NameNotFoundException -> 0x0098 }
            r2 = 0;	 Catch:{ NameNotFoundException -> 0x0098 }
            r0 = androidx.core.provider.FontsContractCompat.fetchFonts(r0, r2, r1);	 Catch:{ NameNotFoundException -> 0x0098 }
            r1 = r0.getStatusCode();
            if (r1 == 0) goto L_0x003a;
        L_0x000f:
            r0 = r0.getStatusCode();
            r1 = 1;
            if (r0 == r1) goto L_0x002f;
        L_0x0016:
            r1 = 2;
            if (r0 == r1) goto L_0x0024;
        L_0x0019:
            r0 = r6.val$callerThreadHandler;
            r1 = new androidx.core.provider.FontsContractCompat$4$4;
            r1.<init>();
            r0.post(r1);
            return;
        L_0x0024:
            r0 = r6.val$callerThreadHandler;
            r1 = new androidx.core.provider.FontsContractCompat$4$3;
            r1.<init>();
            r0.post(r1);
            return;
        L_0x002f:
            r0 = r6.val$callerThreadHandler;
            r1 = new androidx.core.provider.FontsContractCompat$4$2;
            r1.<init>();
            r0.post(r1);
            return;
        L_0x003a:
            r0 = r0.getFonts();
            if (r0 == 0) goto L_0x008d;
        L_0x0040:
            r1 = r0.length;
            if (r1 != 0) goto L_0x0044;
        L_0x0043:
            goto L_0x008d;
        L_0x0044:
            r1 = r0.length;
            r3 = 0;
        L_0x0046:
            if (r3 >= r1) goto L_0x006f;
        L_0x0048:
            r4 = r0[r3];
            r5 = r4.getResultCode();
            if (r5 == 0) goto L_0x006c;
        L_0x0050:
            r0 = r4.getResultCode();
            if (r0 >= 0) goto L_0x0061;
        L_0x0056:
            r0 = r6.val$callerThreadHandler;
            r1 = new androidx.core.provider.FontsContractCompat$4$6;
            r1.<init>();
            r0.post(r1);
            goto L_0x006b;
        L_0x0061:
            r1 = r6.val$callerThreadHandler;
            r2 = new androidx.core.provider.FontsContractCompat$4$7;
            r2.<init>(r0);
            r1.post(r2);
        L_0x006b:
            return;
        L_0x006c:
            r3 = r3 + 1;
            goto L_0x0046;
        L_0x006f:
            r1 = r6.val$appContext;
            r0 = androidx.core.provider.FontsContractCompat.buildTypeface(r1, r2, r0);
            if (r0 != 0) goto L_0x0082;
        L_0x0077:
            r0 = r6.val$callerThreadHandler;
            r1 = new androidx.core.provider.FontsContractCompat$4$8;
            r1.<init>();
            r0.post(r1);
            return;
        L_0x0082:
            r1 = r6.val$callerThreadHandler;
            r2 = new androidx.core.provider.FontsContractCompat$4$9;
            r2.<init>(r0);
            r1.post(r2);
            return;
        L_0x008d:
            r0 = r6.val$callerThreadHandler;
            r1 = new androidx.core.provider.FontsContractCompat$4$5;
            r1.<init>();
            r0.post(r1);
            return;
        L_0x0098:
            r0 = r6.val$callerThreadHandler;
            r1 = new androidx.core.provider.FontsContractCompat$4$1;
            r1.<init>();
            r0.post(r1);
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontsContractCompat.4.run():void");
        }
    }

    public static final class Columns implements BaseColumns {
        public static final String FILE_ID = "file_id";
        public static final String ITALIC = "font_italic";
        public static final String RESULT_CODE = "result_code";
        public static final int RESULT_CODE_FONT_NOT_FOUND = 1;
        public static final int RESULT_CODE_FONT_UNAVAILABLE = 2;
        public static final int RESULT_CODE_MALFORMED_QUERY = 3;
        public static final int RESULT_CODE_OK = 0;
        public static final String TTC_INDEX = "font_ttc_index";
        public static final String VARIATION_SETTINGS = "font_variation_settings";
        public static final String WEIGHT = "font_weight";
    }

    public static class FontFamilyResult {
        public static final int STATUS_OK = 0;
        public static final int STATUS_UNEXPECTED_DATA_PROVIDED = 2;
        public static final int STATUS_WRONG_CERTIFICATES = 1;
        private final FontInfo[] mFonts;
        private final int mStatusCode;

        @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
        public FontFamilyResult(int i, @Nullable FontInfo[] fontInfoArr) {
            this.mStatusCode = i;
            this.mFonts = fontInfoArr;
        }

        public int getStatusCode() {
            return this.mStatusCode;
        }

        public FontInfo[] getFonts() {
            return this.mFonts;
        }
    }

    public static class FontInfo {
        private final boolean mItalic;
        private final int mResultCode;
        private final int mTtcIndex;
        private final Uri mUri;
        private final int mWeight;

        @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
        public FontInfo(@NonNull Uri uri, @IntRange(from = 0) int i, @IntRange(from = 1, to = 1000) int i2, boolean z, int i3) {
            this.mUri = (Uri) Preconditions.checkNotNull(uri);
            this.mTtcIndex = i;
            this.mWeight = i2;
            this.mItalic = z;
            this.mResultCode = i3;
        }

        @NonNull
        public Uri getUri() {
            return this.mUri;
        }

        @IntRange(from = 0)
        public int getTtcIndex() {
            return this.mTtcIndex;
        }

        @IntRange(from = 1, to = 1000)
        public int getWeight() {
            return this.mWeight;
        }

        public boolean isItalic() {
            return this.mItalic;
        }

        public int getResultCode() {
            return this.mResultCode;
        }
    }

    public static class FontRequestCallback {
        public static final int FAIL_REASON_FONT_LOAD_ERROR = -3;
        public static final int FAIL_REASON_FONT_NOT_FOUND = 1;
        public static final int FAIL_REASON_FONT_UNAVAILABLE = 2;
        public static final int FAIL_REASON_MALFORMED_QUERY = 3;
        public static final int FAIL_REASON_PROVIDER_NOT_FOUND = -1;
        public static final int FAIL_REASON_SECURITY_VIOLATION = -4;
        public static final int FAIL_REASON_WRONG_CERTIFICATES = -2;
        @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
        public static final int RESULT_OK = 0;

        @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
        @Retention(RetentionPolicy.SOURCE)
        public @interface FontRequestFailReason {
        }

        public void onTypefaceRequestFailed(int i) {
        }

        public void onTypefaceRetrieved(Typeface typeface) {
        }
    }

    private static final class TypefaceResult {
        final int mResult;
        final Typeface mTypeface;

        TypefaceResult(@Nullable Typeface typeface, int i) {
            this.mTypeface = typeface;
            this.mResult = i;
        }
    }

    private FontsContractCompat() {
    }

    @androidx.annotation.NonNull
    static androidx.core.provider.FontsContractCompat.TypefaceResult getFontInternal(android.content.Context r3, androidx.core.provider.FontRequest r4, int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r4 = fetchFonts(r3, r0, r4);	 Catch:{ NameNotFoundException -> 0x002b }
        r1 = r4.getStatusCode();
        r2 = -3;
        if (r1 != 0) goto L_0x001d;
    L_0x000c:
        r4 = r4.getFonts();
        r3 = androidx.core.graphics.TypefaceCompat.createFromFontInfo(r3, r0, r4, r5);
        r4 = new androidx.core.provider.FontsContractCompat$TypefaceResult;
        if (r3 == 0) goto L_0x0019;
    L_0x0018:
        r2 = 0;
    L_0x0019:
        r4.<init>(r3, r2);
        return r4;
    L_0x001d:
        r3 = r4.getStatusCode();
        r4 = 1;
        if (r3 != r4) goto L_0x0025;
    L_0x0024:
        r2 = -2;
    L_0x0025:
        r3 = new androidx.core.provider.FontsContractCompat$TypefaceResult;
        r3.<init>(r0, r2);
        return r3;
    L_0x002b:
        r3 = new androidx.core.provider.FontsContractCompat$TypefaceResult;
        r4 = -1;
        r3.<init>(r0, r4);
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontsContractCompat.getFontInternal(android.content.Context, androidx.core.provider.FontRequest, int):androidx.core.provider.FontsContractCompat$TypefaceResult");
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static void resetCache() {
        sTypefaceCache.evictAll();
    }

    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static android.graphics.Typeface getFontSync(android.content.Context r2, androidx.core.provider.FontRequest r3, @androidx.annotation.Nullable androidx.core.content.res.ResourcesCompat.FontCallback r4, @androidx.annotation.Nullable android.os.Handler r5, boolean r6, int r7, int r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r3.getIdentifier();
        r0.append(r1);
        r1 = "-";
        r0.append(r1);
        r0.append(r8);
        r0 = r0.toString();
        r1 = sTypefaceCache;
        r1 = r1.get(r0);
        r1 = (android.graphics.Typeface) r1;
        if (r1 == 0) goto L_0x0028;
    L_0x0022:
        if (r4 == 0) goto L_0x0027;
    L_0x0024:
        r4.onFontRetrieved(r1);
    L_0x0027:
        return r1;
    L_0x0028:
        if (r6 == 0) goto L_0x0043;
    L_0x002a:
        r1 = -1;
        if (r7 != r1) goto L_0x0043;
    L_0x002d:
        r2 = getFontInternal(r2, r3, r8);
        if (r4 == 0) goto L_0x0040;
    L_0x0033:
        r3 = r2.mResult;
        if (r3 != 0) goto L_0x003d;
    L_0x0037:
        r3 = r2.mTypeface;
        r4.callbackSuccessAsync(r3, r5);
        goto L_0x0040;
    L_0x003d:
        r4.callbackFailAsync(r3, r5);
    L_0x0040:
        r2 = r2.mTypeface;
        return r2;
    L_0x0043:
        r1 = new androidx.core.provider.FontsContractCompat$1;
        r1.<init>(r2, r3, r8, r0);
        r2 = 0;
        if (r6 == 0) goto L_0x0056;
    L_0x004b:
        r3 = sBackgroundThread;	 Catch:{ InterruptedException -> 0x0055 }
        r3 = r3.postAndWait(r1, r7);	 Catch:{ InterruptedException -> 0x0055 }
        r3 = (androidx.core.provider.FontsContractCompat.TypefaceResult) r3;	 Catch:{ InterruptedException -> 0x0055 }
        r2 = r3.mTypeface;	 Catch:{ InterruptedException -> 0x0055 }
    L_0x0055:
        return r2;
    L_0x0056:
        if (r4 != 0) goto L_0x005a;
    L_0x0058:
        r3 = r2;
        goto L_0x005f;
    L_0x005a:
        r3 = new androidx.core.provider.FontsContractCompat$2;
        r3.<init>(r4, r5);
    L_0x005f:
        r4 = sLock;
        monitor-enter(r4);
        r5 = sPendingReplies;	 Catch:{ all -> 0x008e }
        r5 = r5.get(r0);	 Catch:{ all -> 0x008e }
        r5 = (java.util.ArrayList) r5;	 Catch:{ all -> 0x008e }
        if (r5 == 0) goto L_0x0073;	 Catch:{ all -> 0x008e }
    L_0x006c:
        if (r3 == 0) goto L_0x0071;	 Catch:{ all -> 0x008e }
    L_0x006e:
        r5.add(r3);	 Catch:{ all -> 0x008e }
    L_0x0071:
        monitor-exit(r4);	 Catch:{ all -> 0x008e }
        return r2;	 Catch:{ all -> 0x008e }
    L_0x0073:
        if (r3 == 0) goto L_0x0082;	 Catch:{ all -> 0x008e }
    L_0x0075:
        r5 = new java.util.ArrayList;	 Catch:{ all -> 0x008e }
        r5.<init>();	 Catch:{ all -> 0x008e }
        r5.add(r3);	 Catch:{ all -> 0x008e }
        r3 = sPendingReplies;	 Catch:{ all -> 0x008e }
        r3.put(r0, r5);	 Catch:{ all -> 0x008e }
    L_0x0082:
        monitor-exit(r4);	 Catch:{ all -> 0x008e }
        r3 = sBackgroundThread;
        r4 = new androidx.core.provider.FontsContractCompat$3;
        r4.<init>(r0);
        r3.postAndReply(r1, r4);
        return r2;
    L_0x008e:
        r2 = move-exception;
        monitor-exit(r4);	 Catch:{ all -> 0x008e }
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontsContractCompat.getFontSync(android.content.Context, androidx.core.provider.FontRequest, androidx.core.content.res.ResourcesCompat$FontCallback, android.os.Handler, boolean, int, int):android.graphics.Typeface");
    }

    public static void requestFont(@NonNull Context context, @NonNull FontRequest fontRequest, @NonNull FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        requestFontInternal(context.getApplicationContext(), fontRequest, fontRequestCallback, handler);
    }

    private static void requestFontInternal(@NonNull Context context, @NonNull FontRequest fontRequest, @NonNull FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        handler.post(new AnonymousClass4(context, fontRequest, new Handler(), fontRequestCallback));
    }

    @Nullable
    public static Typeface buildTypeface(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontInfo[] fontInfoArr) {
        return TypefaceCompat.createFromFontInfo(context, cancellationSignal, fontInfoArr, 0);
    }

    @RequiresApi(19)
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static Map<Uri, ByteBuffer> prepareFontData(Context context, FontInfo[] fontInfoArr, CancellationSignal cancellationSignal) {
        Map hashMap = new HashMap();
        for (FontInfo fontInfo : fontInfoArr) {
            if (fontInfo.getResultCode() == 0) {
                Uri uri = fontInfo.getUri();
                if (!hashMap.containsKey(uri)) {
                    hashMap.put(uri, TypefaceCompatUtil.mmap(context, cancellationSignal, uri));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    @NonNull
    public static FontFamilyResult fetchFonts(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontRequest fontRequest) throws NameNotFoundException {
        ProviderInfo provider = getProvider(context.getPackageManager(), fontRequest, context.getResources());
        if (provider == null) {
            return new FontFamilyResult(1, null);
        }
        return new FontFamilyResult(null, getFontFromProvider(context, fontRequest, provider.authority, cancellationSignal));
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    public static ProviderInfo getProvider(@NonNull PackageManager packageManager, @NonNull FontRequest fontRequest, @Nullable Resources resources) throws NameNotFoundException {
        String providerAuthority = fontRequest.getProviderAuthority();
        int i = 0;
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(providerAuthority, 0);
        if (resolveContentProvider == null) {
            fontRequest = new StringBuilder();
            fontRequest.append("No package found for authority: ");
            fontRequest.append(providerAuthority);
            throw new NameNotFoundException(fontRequest.toString());
        } else if (resolveContentProvider.packageName.equals(fontRequest.getProviderPackage())) {
            packageManager = convertToByteArrayList(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(packageManager, sByteArrayComparator);
            fontRequest = getCertificates(fontRequest, resources);
            while (i < fontRequest.size()) {
                resources = new ArrayList((Collection) fontRequest.get(i));
                Collections.sort(resources, sByteArrayComparator);
                if (equalsByteArrayList(packageManager, resources) != null) {
                    return resolveContentProvider;
                }
                i++;
            }
            return null;
        } else {
            resources = new StringBuilder();
            resources.append("Found content provider ");
            resources.append(providerAuthority);
            resources.append(", but package was not ");
            resources.append(fontRequest.getProviderPackage());
            throw new NameNotFoundException(resources.toString());
        }
    }

    private static List<List<byte[]>> getCertificates(FontRequest fontRequest, Resources resources) {
        if (fontRequest.getCertificates() != null) {
            return fontRequest.getCertificates();
        }
        return FontResourcesParserCompat.readCerts(resources, fontRequest.getCertificatesArrayResId());
    }

    private static boolean equalsByteArrayList(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static List<byte[]> convertToByteArrayList(Signature[] signatureArr) {
        List<byte[]> arrayList = new ArrayList();
        for (Signature toByteArray : signatureArr) {
            arrayList.add(toByteArray.toByteArray());
        }
        return arrayList;
    }

    @VisibleForTesting
    @NonNull
    static FontInfo[] getFontFromProvider(Context context, FontRequest fontRequest, String str, CancellationSignal cancellationSignal) {
        String str2 = str;
        ArrayList arrayList = new ArrayList();
        Builder builder = new Builder();
        String str3 = UriUtil.LOCAL_CONTENT_SCHEME;
        Uri build = builder.scheme(str3).authority(str2).build();
        Uri build2 = new Builder().scheme(str3).authority(str2).appendPath("file").build();
        Cursor cursor = null;
        try {
            if (VERSION.SDK_INT > 16) {
                cursor = context.getContentResolver().query(build, new String[]{TransferTable.COLUMN_ID, Columns.FILE_ID, Columns.TTC_INDEX, Columns.VARIATION_SETTINGS, Columns.WEIGHT, Columns.ITALIC, Columns.RESULT_CODE}, "query = ?", new String[]{fontRequest.getQuery()}, null, cancellationSignal);
            } else {
                cursor = context.getContentResolver().query(build, new String[]{TransferTable.COLUMN_ID, Columns.FILE_ID, Columns.TTC_INDEX, Columns.VARIATION_SETTINGS, Columns.WEIGHT, Columns.ITALIC, Columns.RESULT_CODE}, "query = ?", new String[]{fontRequest.getQuery()}, null);
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex(Columns.RESULT_CODE);
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex(TransferTable.COLUMN_ID);
                int columnIndex3 = cursor.getColumnIndex(Columns.FILE_ID);
                int columnIndex4 = cursor.getColumnIndex(Columns.TTC_INDEX);
                int columnIndex5 = cursor.getColumnIndex(Columns.WEIGHT);
                int columnIndex6 = cursor.getColumnIndex(Columns.ITALIC);
                while (cursor.moveToNext()) {
                    Uri withAppendedId;
                    int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    int i2 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                    if (columnIndex3 == -1) {
                        withAppendedId = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                    } else {
                        withAppendedId = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                    }
                    Uri uri = withAppendedId;
                    int i3 = columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400;
                    boolean z = columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1;
                    arrayList2.add(new FontInfo(uri, i2, i3, z, i));
                }
                arrayList = arrayList2;
            }
            if (cursor != null) {
                cursor.close();
            }
            return (FontInfo[]) arrayList.toArray(new FontInfo[0]);
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
