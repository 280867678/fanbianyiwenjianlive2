package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry;
import androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

@RequiresApi(26)
@RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {
    private static final String ABORT_CREATION_METHOD = "abortCreation";
    private static final String ADD_FONT_FROM_ASSET_MANAGER_METHOD = "addFontFromAssetManager";
    private static final String ADD_FONT_FROM_BUFFER_METHOD = "addFontFromBuffer";
    private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    private static final String FREEZE_METHOD = "freeze";
    private static final int RESOLVE_BY_FONT_TABLE = -1;
    private static final String TAG = "TypefaceCompatApi26Impl";
    protected final Method mAbortCreation;
    protected final Method mAddFontFromAssetManager;
    protected final Method mAddFontFromBuffer;
    protected final Method mCreateFromFamiliesWithDefault;
    protected final Class<?> mFontFamily;
    protected final Constructor<?> mFontFamilyCtor;
    protected final Method mFreeze;

    public TypefaceCompatApi26Impl() {
        Constructor obtainFontFamilyCtor;
        Method obtainAddFontFromAssetManagerMethod;
        Method obtainAddFontFromBufferMethod;
        Method obtainFreezeMethod;
        Method obtainAbortCreationMethod;
        Method method;
        Throwable e;
        StringBuilder stringBuilder;
        Class cls = null;
        try {
            Class obtainFontFamily = obtainFontFamily();
            obtainFontFamilyCtor = obtainFontFamilyCtor(obtainFontFamily);
            obtainAddFontFromAssetManagerMethod = obtainAddFontFromAssetManagerMethod(obtainFontFamily);
            obtainAddFontFromBufferMethod = obtainAddFontFromBufferMethod(obtainFontFamily);
            obtainFreezeMethod = obtainFreezeMethod(obtainFontFamily);
            obtainAbortCreationMethod = obtainAbortCreationMethod(obtainFontFamily);
            cls = obtainCreateFromFamiliesWithDefaultMethod(obtainFontFamily);
            Class cls2 = obtainFontFamily;
            method = cls;
            cls = cls2;
        } catch (ClassNotFoundException e2) {
            e = e2;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to collect necessary methods for class ");
            stringBuilder.append(e.getClass().getName());
            Log.e(TAG, stringBuilder.toString(), e);
            method = cls;
            obtainFontFamilyCtor = method;
            obtainAddFontFromAssetManagerMethod = obtainFontFamilyCtor;
            obtainAddFontFromBufferMethod = obtainAddFontFromAssetManagerMethod;
            obtainFreezeMethod = obtainAddFontFromBufferMethod;
            obtainAbortCreationMethod = obtainFreezeMethod;
            this.mFontFamily = cls;
            this.mFontFamilyCtor = obtainFontFamilyCtor;
            this.mAddFontFromAssetManager = obtainAddFontFromAssetManagerMethod;
            this.mAddFontFromBuffer = obtainAddFontFromBufferMethod;
            this.mFreeze = obtainFreezeMethod;
            this.mAbortCreation = obtainAbortCreationMethod;
            this.mCreateFromFamiliesWithDefault = method;
        } catch (NoSuchMethodException e3) {
            e = e3;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to collect necessary methods for class ");
            stringBuilder.append(e.getClass().getName());
            Log.e(TAG, stringBuilder.toString(), e);
            method = cls;
            obtainFontFamilyCtor = method;
            obtainAddFontFromAssetManagerMethod = obtainFontFamilyCtor;
            obtainAddFontFromBufferMethod = obtainAddFontFromAssetManagerMethod;
            obtainFreezeMethod = obtainAddFontFromBufferMethod;
            obtainAbortCreationMethod = obtainFreezeMethod;
            this.mFontFamily = cls;
            this.mFontFamilyCtor = obtainFontFamilyCtor;
            this.mAddFontFromAssetManager = obtainAddFontFromAssetManagerMethod;
            this.mAddFontFromBuffer = obtainAddFontFromBufferMethod;
            this.mFreeze = obtainFreezeMethod;
            this.mAbortCreation = obtainAbortCreationMethod;
            this.mCreateFromFamiliesWithDefault = method;
        }
        this.mFontFamily = cls;
        this.mFontFamilyCtor = obtainFontFamilyCtor;
        this.mAddFontFromAssetManager = obtainAddFontFromAssetManagerMethod;
        this.mAddFontFromBuffer = obtainAddFontFromBufferMethod;
        this.mFreeze = obtainFreezeMethod;
        this.mAbortCreation = obtainAbortCreationMethod;
        this.mCreateFromFamiliesWithDefault = method;
    }

    private boolean isFontFamilyPrivateAPIAvailable() {
        if (this.mAddFontFromAssetManager == null) {
            Log.w(TAG, "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.mAddFontFromAssetManager != null;
    }

    @androidx.annotation.Nullable
    private java.lang.Object newFamily() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mFontFamilyCtor;	 Catch:{ IllegalAccessException -> 0x000a, IllegalAccessException -> 0x000a, IllegalAccessException -> 0x000a }
        r1 = 0;	 Catch:{ IllegalAccessException -> 0x000a, IllegalAccessException -> 0x000a, IllegalAccessException -> 0x000a }
        r1 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x000a, IllegalAccessException -> 0x000a, IllegalAccessException -> 0x000a }
        r0 = r0.newInstance(r1);	 Catch:{ IllegalAccessException -> 0x000a, IllegalAccessException -> 0x000a, IllegalAccessException -> 0x000a }
        return r0;
    L_0x000a:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi26Impl.newFamily():java.lang.Object");
    }

    private boolean addFontFromAssetManager(android.content.Context r4, java.lang.Object r5, java.lang.String r6, int r7, int r8, int r9, @androidx.annotation.Nullable android.graphics.fonts.FontVariationAxis[] r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = r3.mAddFontFromAssetManager;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2 = 8;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2 = new java.lang.Object[r2];	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = r4.getAssets();	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2[r0] = r4;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = 1;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2[r4] = r6;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = 2;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r6 = java.lang.Integer.valueOf(r0);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2[r4] = r6;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = 3;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r6 = java.lang.Boolean.valueOf(r0);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2[r4] = r6;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = 4;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r6 = java.lang.Integer.valueOf(r7);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2[r4] = r6;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = 5;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r6 = java.lang.Integer.valueOf(r8);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2[r4] = r6;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = 6;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r6 = java.lang.Integer.valueOf(r9);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2[r4] = r6;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = 7;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r2[r4] = r10;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = r1.invoke(r5, r2);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        r4 = r4.booleanValue();	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041 }
        return r4;
    L_0x0041:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi26Impl.addFontFromAssetManager(android.content.Context, java.lang.Object, java.lang.String, int, int, int, android.graphics.fonts.FontVariationAxis[]):boolean");
    }

    private boolean addFontFromBuffer(java.lang.Object r4, java.nio.ByteBuffer r5, int r6, int r7, int r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = r3.mAddFontFromBuffer;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r2 = 5;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r2 = new java.lang.Object[r2];	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r2[r0] = r5;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r5 = 1;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r6 = java.lang.Integer.valueOf(r6);	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r2[r5] = r6;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r5 = 2;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r6 = 0;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r2[r5] = r6;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r5 = 3;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r6 = java.lang.Integer.valueOf(r7);	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r2[r5] = r6;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r5 = 4;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r6 = java.lang.Integer.valueOf(r8);	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r2[r5] = r6;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r4 = r1.invoke(r4, r2);	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r4 = (java.lang.Boolean) r4;	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        r4 = r4.booleanValue();	 Catch:{ IllegalAccessException -> 0x002c, IllegalAccessException -> 0x002c }
        return r4;
    L_0x002c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi26Impl.addFontFromBuffer(java.lang.Object, java.nio.ByteBuffer, int, int, int):boolean");
    }

    @androidx.annotation.Nullable
    protected android.graphics.Typeface createFromFamiliesWithDefault(java.lang.Object r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = 0;
        r1 = r5.mFontFamily;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r2 = 1;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r1 = java.lang.reflect.Array.newInstance(r1, r2);	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r3 = 0;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        java.lang.reflect.Array.set(r1, r3, r6);	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r6 = r5.mCreateFromFamiliesWithDefault;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r4 = 3;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r4 = new java.lang.Object[r4];	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r4[r3] = r1;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r1 = -1;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r3 = java.lang.Integer.valueOf(r1);	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r4[r2] = r3;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r2 = 2;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r4[r2] = r1;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r6 = r6.invoke(r0, r4);	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        r6 = (android.graphics.Typeface) r6;	 Catch:{ IllegalAccessException -> 0x0028, IllegalAccessException -> 0x0028 }
        return r6;
    L_0x0028:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi26Impl.createFromFamiliesWithDefault(java.lang.Object):android.graphics.Typeface");
    }

    private boolean freeze(java.lang.Object r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = r3.mFreeze;	 Catch:{ IllegalAccessException -> 0x0010, IllegalAccessException -> 0x0010 }
        r2 = new java.lang.Object[r0];	 Catch:{ IllegalAccessException -> 0x0010, IllegalAccessException -> 0x0010 }
        r4 = r1.invoke(r4, r2);	 Catch:{ IllegalAccessException -> 0x0010, IllegalAccessException -> 0x0010 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ IllegalAccessException -> 0x0010, IllegalAccessException -> 0x0010 }
        r4 = r4.booleanValue();	 Catch:{ IllegalAccessException -> 0x0010, IllegalAccessException -> 0x0010 }
        return r4;
    L_0x0010:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi26Impl.freeze(java.lang.Object):boolean");
    }

    private void abortCreation(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mAbortCreation;	 Catch:{ IllegalAccessException -> 0x0008, IllegalAccessException -> 0x0008 }
        r1 = 0;	 Catch:{ IllegalAccessException -> 0x0008, IllegalAccessException -> 0x0008 }
        r1 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x0008, IllegalAccessException -> 0x0008 }
        r0.invoke(r3, r1);	 Catch:{ IllegalAccessException -> 0x0008, IllegalAccessException -> 0x0008 }
    L_0x0008:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi26Impl.abortCreation(java.lang.Object):void");
    }

    @Nullable
    public Typeface createFromFontFamilyFilesResourceEntry(Context context, FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        if (!isFontFamilyPrivateAPIAvailable()) {
            return super.createFromFontFamilyFilesResourceEntry(context, fontFamilyFilesResourceEntry, resources, i);
        }
        resources = newFamily();
        if (resources == null) {
            return null;
        }
        fontFamilyFilesResourceEntry = fontFamilyFilesResourceEntry.getEntries();
        int length = fontFamilyFilesResourceEntry.length;
        int i2 = 0;
        while (i2 < length) {
            FontFileResourceEntry fontFileResourceEntry = fontFamilyFilesResourceEntry[i2];
            if (addFontFromAssetManager(context, resources, fontFileResourceEntry.getFileName(), fontFileResourceEntry.getTtcIndex(), fontFileResourceEntry.getWeight(), fontFileResourceEntry.isItalic(), FontVariationAxis.fromFontVariationSettings(fontFileResourceEntry.getVariationSettings()))) {
                i2++;
            } else {
                abortCreation(resources);
                return null;
            }
        }
        if (freeze(resources) == null) {
            return null;
        }
        return createFromFamiliesWithDefault(resources);
    }

    @androidx.annotation.Nullable
    public android.graphics.Typeface createFromFontInfo(android.content.Context r11, @androidx.annotation.Nullable android.os.CancellationSignal r12, @androidx.annotation.NonNull androidx.core.provider.FontsContractCompat.FontInfo[] r13, int r14) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = r13.length;
        r1 = 1;
        r2 = 0;
        if (r0 >= r1) goto L_0x0006;
    L_0x0005:
        return r2;
    L_0x0006:
        r0 = r10.isFontFamilyPrivateAPIAvailable();
        if (r0 != 0) goto L_0x0056;
    L_0x000c:
        r13 = r10.findBestInfo(r13, r14);
        r11 = r11.getContentResolver();
        r14 = r13.getUri();	 Catch:{ IOException -> 0x0055 }
        r0 = "r";	 Catch:{ IOException -> 0x0055 }
        r11 = r11.openFileDescriptor(r14, r0, r12);	 Catch:{ IOException -> 0x0055 }
        if (r11 != 0) goto L_0x0026;	 Catch:{ IOException -> 0x0055 }
    L_0x0020:
        if (r11 == 0) goto L_0x0025;	 Catch:{ IOException -> 0x0055 }
    L_0x0022:
        r11.close();	 Catch:{ IOException -> 0x0055 }
    L_0x0025:
        return r2;
    L_0x0026:
        r12 = new android.graphics.Typeface$Builder;	 Catch:{ all -> 0x0049 }
        r14 = r11.getFileDescriptor();	 Catch:{ all -> 0x0049 }
        r12.<init>(r14);	 Catch:{ all -> 0x0049 }
        r14 = r13.getWeight();	 Catch:{ all -> 0x0049 }
        r12 = r12.setWeight(r14);	 Catch:{ all -> 0x0049 }
        r13 = r13.isItalic();	 Catch:{ all -> 0x0049 }
        r12 = r12.setItalic(r13);	 Catch:{ all -> 0x0049 }
        r12 = r12.build();	 Catch:{ all -> 0x0049 }
        if (r11 == 0) goto L_0x0048;
    L_0x0045:
        r11.close();	 Catch:{ IOException -> 0x0055 }
    L_0x0048:
        return r12;
    L_0x0049:
        r12 = move-exception;
        if (r11 == 0) goto L_0x0054;
    L_0x004c:
        r11.close();	 Catch:{ all -> 0x0050 }
        goto L_0x0054;
    L_0x0050:
        r11 = move-exception;
        r12.addSuppressed(r11);	 Catch:{ IOException -> 0x0055 }
    L_0x0054:
        throw r12;	 Catch:{ IOException -> 0x0055 }
    L_0x0055:
        return r2;
    L_0x0056:
        r11 = androidx.core.provider.FontsContractCompat.prepareFontData(r11, r13, r12);
        r12 = r10.newFamily();
        if (r12 != 0) goto L_0x0061;
    L_0x0060:
        return r2;
    L_0x0061:
        r0 = r13.length;
        r3 = 0;
        r9 = 0;
    L_0x0064:
        if (r9 >= r0) goto L_0x0091;
    L_0x0066:
        r4 = r13[r9];
        r5 = r4.getUri();
        r5 = r11.get(r5);
        r5 = (java.nio.ByteBuffer) r5;
        if (r5 != 0) goto L_0x0075;
    L_0x0074:
        goto L_0x008e;
    L_0x0075:
        r6 = r4.getTtcIndex();
        r7 = r4.getWeight();
        r8 = r4.isItalic();
        r3 = r10;
        r4 = r12;
        r3 = r3.addFontFromBuffer(r4, r5, r6, r7, r8);
        if (r3 != 0) goto L_0x008d;
    L_0x0089:
        r10.abortCreation(r12);
        return r2;
    L_0x008d:
        r3 = 1;
    L_0x008e:
        r9 = r9 + 1;
        goto L_0x0064;
    L_0x0091:
        if (r3 != 0) goto L_0x0097;
    L_0x0093:
        r10.abortCreation(r12);
        return r2;
    L_0x0097:
        r11 = r10.freeze(r12);
        if (r11 != 0) goto L_0x009e;
    L_0x009d:
        return r2;
    L_0x009e:
        r11 = r10.createFromFamiliesWithDefault(r12);
        if (r11 != 0) goto L_0x00a5;
    L_0x00a4:
        return r2;
    L_0x00a5:
        r11 = android.graphics.Typeface.create(r11, r14);
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi26Impl.createFromFontInfo(android.content.Context, android.os.CancellationSignal, androidx.core.provider.FontsContractCompat$FontInfo[], int):android.graphics.Typeface");
    }

    @Nullable
    public Typeface createFromResourcesFontFile(Context context, Resources resources, int i, String str, int i2) {
        if (!isFontFamilyPrivateAPIAvailable()) {
            return super.createFromResourcesFontFile(context, resources, i, str, i2);
        }
        resources = newFamily();
        if (resources == null) {
            return null;
        }
        if (addFontFromAssetManager(context, resources, str, 0, -1, -1, null) == null) {
            abortCreation(resources);
            return null;
        } else if (freeze(resources) == null) {
            return null;
        } else {
            return createFromFamiliesWithDefault(resources);
        }
    }

    protected Class<?> obtainFontFamily() throws ClassNotFoundException {
        return Class.forName(FONT_FAMILY_CLASS);
    }

    protected Constructor<?> obtainFontFamilyCtor(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    protected Method obtainAddFontFromAssetManagerMethod(Class<?> cls) throws NoSuchMethodException {
        r0 = new Class[8];
        Class cls2 = Integer.TYPE;
        r0[4] = cls2;
        r0[5] = cls2;
        r0[6] = cls2;
        r0[7] = FontVariationAxis[].class;
        return cls.getMethod(ADD_FONT_FROM_ASSET_MANAGER_METHOD, r0);
    }

    protected Method obtainAddFontFromBufferMethod(Class<?> cls) throws NoSuchMethodException {
        r0 = new Class[5];
        Class cls2 = Integer.TYPE;
        r0[1] = cls2;
        r0[2] = FontVariationAxis[].class;
        r0[3] = cls2;
        r0[4] = cls2;
        return cls.getMethod(ADD_FONT_FROM_BUFFER_METHOD, r0);
    }

    protected Method obtainFreezeMethod(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(FREEZE_METHOD, new Class[0]);
    }

    protected Method obtainAbortCreationMethod(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(ABORT_CREATION_METHOD, new Class[0]);
    }

    protected Method obtainCreateFromFamiliesWithDefaultMethod(Class<?> cls) throws NoSuchMethodException {
        r2 = new Class[3];
        cls = Integer.TYPE;
        r2[1] = cls;
        r2[2] = cls;
        cls = Typeface.class.getDeclaredMethod(CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD, r2);
        cls.setAccessible(true);
        return cls;
    }
}
