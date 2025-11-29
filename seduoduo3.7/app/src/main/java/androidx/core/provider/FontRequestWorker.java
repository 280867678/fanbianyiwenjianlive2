package androidx.core.provider;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.Consumer;
import de.robv.android.xposed.callbacks.XCallback;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class FontRequestWorker {

    /* renamed from: a */
    public static final LruCache<String, Typeface> f3405a = new LruCache<>(16);

    /* renamed from: b */
    public static final ExecutorService f3406b = RequestExecutor.m39846a("fonts-androidx", 10, (int) XCallback.PRIORITY_HIGHEST);

    /* renamed from: c */
    public static final Object f3407c = new Object();

    /* renamed from: d */
    public static final SimpleArrayMap<String, ArrayList<Consumer<TypefaceResult>>> f3408d = new SimpleArrayMap<>();

    /* renamed from: a */
    public static Typeface m39865a(@NonNull final Context context, @NonNull final FontRequest fontRequest, @NonNull CallbackWithHandler callbackWithHandler, final int i, int i2) {
        final String a = m39864a(fontRequest, i);
        Typeface b = f3405a.m41452b(a);
        if (b != null) {
            callbackWithHandler.m39882a(new TypefaceResult(b));
            return b;
        } else if (i2 == -1) {
            TypefaceResult a2 = m39862a(a, context, fontRequest, i);
            callbackWithHandler.m39882a(a2);
            return a2.f3419a;
        } else {
            try {
                TypefaceResult typefaceResult = (TypefaceResult) RequestExecutor.m39844a(f3406b, new Callable<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.util.concurrent.Callable
                    public TypefaceResult call() {
                        return FontRequestWorker.m39862a(a, context, fontRequest, i);
                    }
                }, i2);
                callbackWithHandler.m39882a(typefaceResult);
                return typefaceResult.f3419a;
            } catch (InterruptedException unused) {
                callbackWithHandler.m39882a(new TypefaceResult(-3));
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class TypefaceResult {

        /* renamed from: a */
        public final Typeface f3419a;

        /* renamed from: b */
        public final int f3420b;

        public TypefaceResult(int i) {
            this.f3419a = null;
            this.f3420b = i;
        }

        @SuppressLint({"WrongConstant"})
        /* renamed from: a */
        public boolean m39859a() {
            return this.f3420b == 0;
        }

        @SuppressLint({"WrongConstant"})
        public TypefaceResult(@NonNull Typeface typeface) {
            this.f3419a = typeface;
            this.f3420b = 0;
        }
    }

    /* renamed from: a */
    public static Typeface m39866a(@NonNull final Context context, @NonNull final FontRequest fontRequest, final int i, @Nullable Executor executor, @NonNull final CallbackWithHandler callbackWithHandler) {
        final String a = m39864a(fontRequest, i);
        Typeface b = f3405a.m41452b(a);
        if (b != null) {
            callbackWithHandler.m39882a(new TypefaceResult(b));
            return b;
        }
        Consumer<TypefaceResult> consumer = new Consumer<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.2
            /* renamed from: a */
            public void accept(TypefaceResult typefaceResult) {
                CallbackWithHandler.this.m39882a(typefaceResult);
            }
        };
        synchronized (f3407c) {
            ArrayList<Consumer<TypefaceResult>> arrayList = f3408d.get(a);
            if (arrayList != null) {
                arrayList.add(consumer);
                return null;
            }
            ArrayList<Consumer<TypefaceResult>> arrayList2 = new ArrayList<>();
            arrayList2.add(consumer);
            f3408d.put(a, arrayList2);
            Callable<TypefaceResult> callable = new Callable<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public TypefaceResult call() {
                    return FontRequestWorker.m39862a(a, context, fontRequest, i);
                }
            };
            if (executor == null) {
                executor = f3406b;
            }
            RequestExecutor.m39845a(executor, callable, new Consumer<TypefaceResult>() { // from class: androidx.core.provider.FontRequestWorker.4
                /* renamed from: a */
                public void accept(TypefaceResult typefaceResult) {
                    synchronized (FontRequestWorker.f3407c) {
                        ArrayList<Consumer<TypefaceResult>> arrayList3 = FontRequestWorker.f3408d.get(a);
                        if (arrayList3 != null) {
                            FontRequestWorker.f3408d.remove(a);
                            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                                arrayList3.get(i2).accept(typefaceResult);
                            }
                        }
                    }
                }
            });
            return null;
        }
    }

    /* renamed from: a */
    public static String m39864a(@NonNull FontRequest fontRequest, int i) {
        return fontRequest.m39870c() + "-" + i;
    }

    @NonNull
    /* renamed from: a */
    public static TypefaceResult m39862a(@NonNull String str, @NonNull Context context, @NonNull FontRequest fontRequest, int i) {
        Typeface b = f3405a.m41452b(str);
        if (b != null) {
            return new TypefaceResult(b);
        }
        try {
            FontsContractCompat.FontFamilyResult a = FontProvider.m39880a(context, fontRequest, (CancellationSignal) null);
            int a2 = m39863a(a);
            if (a2 != 0) {
                return new TypefaceResult(a2);
            }
            Typeface a3 = TypefaceCompat.m40023a(context, null, a.m39857a(), i);
            if (a3 == null) {
                return new TypefaceResult(-3);
            }
            f3405a.m41454a(str, a3);
            return new TypefaceResult(a3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new TypefaceResult(-1);
        }
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public static int m39863a(@NonNull FontsContractCompat.FontFamilyResult fontFamilyResult) {
        int i = 1;
        if (fontFamilyResult.m39855b() != 0) {
            return fontFamilyResult.m39855b() != 1 ? -3 : -2;
        }
        FontsContractCompat.FontInfo[] a = fontFamilyResult.m39857a();
        if (!(a == null || a.length == 0)) {
            i = 0;
            for (FontsContractCompat.FontInfo fontInfo : a) {
                int a2 = fontInfo.m39854a();
                if (a2 != 0) {
                    if (a2 < 0) {
                        return -3;
                    } else {
                        return a2;
                    }
                }
            }
        }
        return i;
    }
}
