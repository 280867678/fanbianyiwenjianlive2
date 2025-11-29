package androidx.lifecycle;

import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.savedstate.SavedStateRegistry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class SavedStateHandle {

    /* renamed from: a */
    public static final Class[] f4653a;

    /* renamed from: b */
    public final Map<String, Object> f4654b;

    /* renamed from: c */
    public final Map<String, SavedStateRegistry.SavedStateProvider> f4655c;

    /* renamed from: d */
    public final Map<String, SavingStateLiveData<?>> f4656d;

    /* renamed from: e */
    public final SavedStateRegistry.SavedStateProvider f4657e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavingStateLiveData<T> extends MutableLiveData<T> {

        /* renamed from: l */
        public String f4658l;

        /* renamed from: m */
        public SavedStateHandle f4659m;

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        /* renamed from: b */
        public void mo38162b(T t) {
            SavedStateHandle savedStateHandle = this.f4659m;
            if (savedStateHandle != null) {
                savedStateHandle.f4654b.put(this.f4658l, t);
            }
            super.mo38162b((SavingStateLiveData<T>) t);
        }
    }

    static {
        Class[] clsArr = new Class[29];
        clsArr[0] = Boolean.TYPE;
        clsArr[1] = boolean[].class;
        clsArr[2] = Double.TYPE;
        clsArr[3] = double[].class;
        clsArr[4] = Integer.TYPE;
        clsArr[5] = int[].class;
        clsArr[6] = Long.TYPE;
        clsArr[7] = long[].class;
        clsArr[8] = String.class;
        clsArr[9] = String[].class;
        clsArr[10] = Binder.class;
        clsArr[11] = Bundle.class;
        clsArr[12] = Byte.TYPE;
        clsArr[13] = byte[].class;
        clsArr[14] = Character.TYPE;
        clsArr[15] = char[].class;
        clsArr[16] = CharSequence.class;
        clsArr[17] = CharSequence[].class;
        clsArr[18] = ArrayList.class;
        clsArr[19] = Float.TYPE;
        clsArr[20] = float[].class;
        clsArr[21] = Parcelable.class;
        clsArr[22] = Parcelable[].class;
        clsArr[23] = Serializable.class;
        clsArr[24] = Short.TYPE;
        clsArr[25] = short[].class;
        clsArr[26] = SparseArray.class;
        clsArr[27] = Build.VERSION.SDK_INT >= 21 ? Size.class : Integer.TYPE;
        clsArr[28] = Build.VERSION.SDK_INT >= 21 ? SizeF.class : Integer.TYPE;
        f4653a = clsArr;
    }

    public SavedStateHandle(@NonNull Map<String, Object> map) {
        this.f4655c = new HashMap();
        this.f4656d = new HashMap();
        this.f4657e = new SavedStateRegistry.SavedStateProvider() { // from class: androidx.lifecycle.SavedStateHandle.1
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            @NonNull
            /* renamed from: a */
            public Bundle mo36798a() {
                for (Map.Entry entry : new HashMap(SavedStateHandle.this.f4655c).entrySet()) {
                    SavedStateHandle.this.m38194a((String) entry.getKey(), (String) ((SavedStateRegistry.SavedStateProvider) entry.getValue()).mo36798a());
                }
                Set<String> keySet = SavedStateHandle.this.f4654b.keySet();
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(keySet.size());
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
                for (String str : keySet) {
                    arrayList.add(str);
                    arrayList2.add(SavedStateHandle.this.f4654b.get(str));
                }
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("keys", arrayList);
                bundle.putParcelableArrayList("values", arrayList2);
                return bundle;
            }
        };
        this.f4654b = new HashMap(map);
    }

    /* renamed from: a */
    public static SavedStateHandle m38196a(@Nullable Bundle bundle, @Nullable Bundle bundle2) {
        if (bundle == null && bundle2 == null) {
            return new SavedStateHandle();
        }
        HashMap hashMap = new HashMap();
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                hashMap.put(str, bundle2.get(str));
            }
        }
        if (bundle == null) {
            return new SavedStateHandle(hashMap);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        for (int i = 0; i < parcelableArrayList.size(); i++) {
            hashMap.put((String) parcelableArrayList.get(i), parcelableArrayList2.get(i));
        }
        return new SavedStateHandle(hashMap);
    }

    public SavedStateHandle() {
        this.f4655c = new HashMap();
        this.f4656d = new HashMap();
        this.f4657e = new SavedStateRegistry.SavedStateProvider() { // from class: androidx.lifecycle.SavedStateHandle.1
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            @NonNull
            /* renamed from: a */
            public Bundle mo36798a() {
                for (Map.Entry entry : new HashMap(SavedStateHandle.this.f4655c).entrySet()) {
                    SavedStateHandle.this.m38194a((String) entry.getKey(), (String) ((SavedStateRegistry.SavedStateProvider) entry.getValue()).mo36798a());
                }
                Set<String> keySet = SavedStateHandle.this.f4654b.keySet();
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(keySet.size());
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
                for (String str : keySet) {
                    arrayList.add(str);
                    arrayList2.add(SavedStateHandle.this.f4654b.get(str));
                }
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("keys", arrayList);
                bundle.putParcelableArrayList("values", arrayList2);
                return bundle;
            }
        };
        this.f4654b = new HashMap();
    }

    @NonNull
    /* renamed from: a */
    public SavedStateRegistry.SavedStateProvider m38197a() {
        return this.f4657e;
    }

    @MainThread
    /* renamed from: a */
    public <T> void m38194a(@NonNull String str, @Nullable T t) {
        m38195a(t);
        SavingStateLiveData<?> savingStateLiveData = this.f4656d.get(str);
        if (savingStateLiveData != null) {
            savingStateLiveData.mo38162b((SavingStateLiveData<?>) t);
        } else {
            this.f4654b.put(str, t);
        }
    }

    /* renamed from: a */
    public static void m38195a(Object obj) {
        if (obj != null) {
            for (Class cls : f4653a) {
                if (cls.isInstance(obj)) {
                    return;
                }
            }
            throw new IllegalArgumentException("Can't put value with type " + obj.getClass() + " into saved state");
        }
    }
}
