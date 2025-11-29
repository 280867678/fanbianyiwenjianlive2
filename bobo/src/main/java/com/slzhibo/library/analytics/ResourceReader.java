package com.slzhibo.library.analytics;

import android.R;
import android.content.Context;
import android.util.SparseArray;
import com.eclipsesource.v8.Platform;
import com.microsoft.appcenter.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

public abstract class ResourceReader implements ResourceIds {
    private static final String TAG = "SA.ResourceReader";
    private final Context mContext;
    private final Map<String, Integer> mIdNameToId = new HashMap();
    private final SparseArray<String> mIdToIdName = new SparseArray<>();

    /* access modifiers changed from: protected */
    public abstract String getLocalClassName(Context context);

    /* access modifiers changed from: protected */
    public abstract Class<?> getSystemClass();

    protected ResourceReader(Context context) {
        this.mContext = context;
    }

    private static void readClassIds(Class<?> cls, String str, Map<String, Integer> map) {
        try {
            Field[] fields = cls.getFields();
            for (Field field : fields) {
                if (Modifier.isStatic(field.getModifiers()) && field.getType() == Integer.TYPE) {
                    String name = field.getName();
                    int i = field.getInt(null);
                    if (str != null) {
                        name = str + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + name;
                    }
                    map.put(name, Integer.valueOf(i));
                }
            }
        } catch (IllegalAccessException unused) {
        }
    }

    @Override // com.slzhibo.library.analytics.ResourceIds
    public boolean knownIdName(String str) {
        return this.mIdNameToId.containsKey(str);
    }

    @Override // com.slzhibo.library.analytics.ResourceIds
    public int idFromName(String str) {
        return this.mIdNameToId.get(str).intValue();
    }

    @Override // com.slzhibo.library.analytics.ResourceIds
    public String nameForId(int i) {
        return this.mIdToIdName.get(i);
    }

    /* access modifiers changed from: protected */
    public void initialize() {
        this.mIdNameToId.clear();
        this.mIdToIdName.clear();
        readClassIds(getSystemClass(), Platform.ANDROID, this.mIdNameToId);
        try {
            readClassIds(Class.forName(getLocalClassName(this.mContext)), null, this.mIdNameToId);
        } catch (ClassNotFoundException unused) {
        }
        for (Map.Entry<String, Integer> entry : this.mIdNameToId.entrySet()) {
            this.mIdToIdName.put(entry.getValue().intValue(), entry.getKey());
        }
    }

    public static class Ids extends ResourceReader {
        private final String mResourcePackageName;

        public Ids(String str, Context context) {
            super(context);
            this.mResourcePackageName = str;
            initialize();
        }

        /* access modifiers changed from: protected */
        @Override // com.slzhibo.library.analytics.ResourceReader
        public Class<?> getSystemClass() {
            return R.id.class;
        }

        /* access modifiers changed from: protected */
        @Override // com.slzhibo.library.analytics.ResourceReader
        public String getLocalClassName(Context context) {
            return this.mResourcePackageName + ".R$id";
        }
    }

    public static class Drawables extends ResourceReader {
        private final String mResourcePackageName;

        protected Drawables(String str, Context context) {
            super(context);
            this.mResourcePackageName = str;
            initialize();
        }

        /* access modifiers changed from: protected */
        @Override // com.slzhibo.library.analytics.ResourceReader
        public Class<?> getSystemClass() {
            return R.drawable.class;
        }

        /* access modifiers changed from: protected */
        @Override // com.slzhibo.library.analytics.ResourceReader
        public String getLocalClassName(Context context) {
            return this.mResourcePackageName + ".R$drawable";
        }
    }
}
