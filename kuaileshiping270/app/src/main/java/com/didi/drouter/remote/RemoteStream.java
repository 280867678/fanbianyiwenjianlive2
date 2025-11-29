package com.didi.drouter.remote;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import com.google.android.exoplayer2.util.AbstractC1883t6;
import com.google.android.exoplayer2.util.AbstractC1954v6;
import com.google.android.exoplayer2.util.C1277c8;
import com.google.android.exoplayer2.util.C1314d8;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1810r6;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class RemoteStream {
    public static boolean OooO0O0(Object obj) {
        return obj == null || (obj instanceof Boolean) || (obj instanceof boolean[]) || (obj instanceof Byte) || (obj instanceof byte[]) || (obj instanceof Character) || (obj instanceof char[]) || (obj instanceof Short) || (obj instanceof short[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Float) || (obj instanceof float[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof CharSequence) || (obj instanceof CharSequence[]) || (obj instanceof Parcelable) || (obj instanceof Parcelable[]) || (obj instanceof Class) || (obj instanceof IBinder);
    }

    public static Object OooO0OO(Object obj) {
        if (obj instanceof ArrayParcelable) {
            return ((ArrayParcelable) obj).OooO00o();
        }
        if (obj instanceof MapParcelable) {
            return ((MapParcelable) obj).OooO00o();
        }
        if (obj instanceof CollectionParcelable) {
            return ((CollectionParcelable) obj).OooO00o();
        }
        if (obj instanceof ObjectParcelable) {
            return ((ObjectParcelable) obj).OooO00o();
        }
        return obj instanceof RemoteCallbackParcelable ? ((RemoteCallbackParcelable) obj).OooO00o() : obj;
    }

    public static Object OooO0Oo(Object obj) {
        if (OooO0O0(obj)) {
            return obj;
        }
        if (obj.getClass().isArray()) {
            return new ArrayParcelable(obj);
        }
        if (obj instanceof Map) {
            return new MapParcelable(obj);
        }
        if (obj instanceof Collection) {
            return new CollectionParcelable(obj);
        }
        if (obj instanceof AbstractC1954v6) {
            return new RemoteCallbackParcelable(obj);
        }
        return new ObjectParcelable(obj);
    }

    public static void OooO0o0(Parcel parcel, Class<?> cls) {
        if ((!cls.isLocalClass() && !cls.isMemberClass() && !cls.isAnonymousClass()) || (cls.getModifiers() & 8) != 0) {
            parcel.writeSerializable(cls);
            return;
        }
        throw new IllegalArgumentException(String.format("non static inner class \"%s\" can not be serialized", cls.getName()));
    }

    /* loaded from: classes6.dex */
    public static class ArrayParcelable implements Parcelable {
        public static final Parcelable.Creator<ArrayParcelable> CREATOR = new OooO00o();
        public Object[] OooO0Oo;

        /* loaded from: classes6.dex */
        public static class OooO00o implements Parcelable.Creator<ArrayParcelable> {
            /* renamed from: OooO00o */
            public ArrayParcelable createFromParcel(Parcel parcel) {
                return new ArrayParcelable(parcel);
            }

            /* renamed from: OooO0O0 */
            public ArrayParcelable[] newArray(int i) {
                return new ArrayParcelable[i];
            }
        }

        public ArrayParcelable(Object obj) {
            this.OooO0Oo = (Object[]) obj;
        }

        public Object[] OooO00o() {
            return this.OooO0Oo;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Object[] objArr = new Object[this.OooO0Oo.length];
            int i2 = 0;
            while (true) {
                Object[] objArr2 = this.OooO0Oo;
                if (i2 < objArr2.length) {
                    objArr[i2] = RemoteStream.OooO0Oo(objArr2[i2]);
                    i2++;
                } else {
                    RemoteStream.OooO0o0(parcel, objArr2.getClass().getComponentType());
                    parcel.writeArray(objArr);
                    return;
                }
            }
        }

        public ArrayParcelable(Parcel parcel) {
            Object[] readArray = parcel.readArray(ArrayParcelable.class.getClassLoader());
            this.OooO0Oo = (Object[]) Array.newInstance((Class) parcel.readSerializable(), readArray.length);
            for (int i = 0; i < readArray.length; i++) {
                this.OooO0Oo[i] = RemoteStream.OooO0OO(readArray[i]);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class CollectionParcelable implements Parcelable {
        public static final Parcelable.Creator<CollectionParcelable> CREATOR = new OooO00o();
        public Collection<Object> OooO0Oo;

        /* loaded from: classes6.dex */
        public static class OooO00o implements Parcelable.Creator<CollectionParcelable> {
            /* renamed from: OooO00o */
            public CollectionParcelable createFromParcel(Parcel parcel) {
                return new CollectionParcelable(parcel);
            }

            /* renamed from: OooO0O0 */
            public CollectionParcelable[] newArray(int i) {
                return new CollectionParcelable[i];
            }
        }

        public CollectionParcelable(Object obj) {
            this.OooO0Oo = (Collection) obj;
        }

        public Collection<Object> OooO00o() {
            return this.OooO0Oo;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Class<?> cls = this.OooO0Oo.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : this.OooO0Oo) {
                arrayList.add(RemoteStream.OooO0Oo(obj));
            }
            RemoteStream.OooO0o0(parcel, cls);
            parcel.writeList(arrayList);
        }

        public CollectionParcelable(Parcel parcel) {
            Class cls = (Class) parcel.readSerializable();
            if (cls == ArrayList.class) {
                this.OooO0Oo = new ArrayList();
            } else if (cls == HashSet.class) {
                this.OooO0Oo = new HashSet();
            } else if (cls == ArraySet.class) {
                this.OooO0Oo = new ArraySet();
            } else if (cls == LinkedList.class) {
                this.OooO0Oo = new LinkedList();
            } else {
                this.OooO0Oo = (Collection) C1314d8.OooO00o(cls, new Object[0]);
            }
            for (Object obj : parcel.readArrayList(CollectionParcelable.class.getClassLoader())) {
                this.OooO0Oo.add(RemoteStream.OooO0OO(obj));
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class MapParcelable implements Parcelable {
        public static final Parcelable.Creator<MapParcelable> CREATOR = new OooO00o();
        public Map<Object, Object> OooO0Oo;

        /* loaded from: classes6.dex */
        public static class OooO00o implements Parcelable.Creator<MapParcelable> {
            /* renamed from: OooO00o */
            public MapParcelable createFromParcel(Parcel parcel) {
                return new MapParcelable(parcel);
            }

            /* renamed from: OooO0O0 */
            public MapParcelable[] newArray(int i) {
                return new MapParcelable[i];
            }
        }

        public MapParcelable(Object obj) {
            this.OooO0Oo = (Map) obj;
        }

        public Map<Object, Object> OooO00o() {
            return this.OooO0Oo;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Class<?> cls = this.OooO0Oo.getClass();
            HashMap hashMap = new HashMap();
            for (Map.Entry<Object, Object> entry : this.OooO0Oo.entrySet()) {
                hashMap.put(RemoteStream.OooO0Oo(entry.getKey()), RemoteStream.OooO0Oo(entry.getValue()));
            }
            RemoteStream.OooO0o0(parcel, cls);
            parcel.writeMap(hashMap);
        }

        public MapParcelable(Parcel parcel) {
            Class cls = (Class) parcel.readSerializable();
            if (cls == HashMap.class) {
                this.OooO0Oo = new HashMap();
            } else if (cls == ArrayMap.class) {
                this.OooO0Oo = new ArrayMap();
            } else if (cls == ConcurrentHashMap.class) {
                this.OooO0Oo = new ConcurrentHashMap();
            } else {
                this.OooO0Oo = (Map) C1314d8.OooO00o(cls, new Object[0]);
            }
            for (Map.Entry entry : parcel.readHashMap(MapParcelable.class.getClassLoader()).entrySet()) {
                this.OooO0Oo.put(RemoteStream.OooO0OO(entry.getKey()), RemoteStream.OooO0OO(entry.getValue()));
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class ObjectParcelable implements Parcelable {
        public static final Parcelable.Creator<ObjectParcelable> CREATOR = new OooO00o();
        public Object OooO0Oo;

        /* loaded from: classes6.dex */
        public static class OooO00o implements Parcelable.Creator<ObjectParcelable> {
            /* renamed from: OooO00o */
            public ObjectParcelable createFromParcel(Parcel parcel) {
                return new ObjectParcelable(parcel);
            }

            /* renamed from: OooO0O0 */
            public ObjectParcelable[] newArray(int i) {
                return new ObjectParcelable[i];
            }
        }

        public ObjectParcelable(Object obj) {
            this.OooO0Oo = obj;
        }

        public Object OooO00o() {
            return this.OooO0Oo;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            if (this.OooO0Oo instanceof Context) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            RemoteStream.OooO0o0(parcel, this.OooO0Oo.getClass());
            parcel.writeString(C1277c8.OooO0OO(this.OooO0Oo));
        }

        public ObjectParcelable(Parcel parcel) {
            if (parcel.readInt() == 0) {
                this.OooO0Oo = C1810r6.OooO0OO();
                return;
            }
            this.OooO0Oo = C1277c8.OooO0O0(parcel.readString(), (Class) parcel.readSerializable());
        }
    }

    /* loaded from: classes6.dex */
    public static class RemoteCallbackParcelable implements Parcelable {
        public IBinder OooO0Oo;
        public static Map<AbstractC1954v6, AbstractC1883t6> OooO0o0 = Collections.synchronizedMap(new WeakHashMap());
        public static final Parcelable.Creator<RemoteCallbackParcelable> CREATOR = new OooO0OO();

        /* loaded from: classes6.dex */
        public class OooO00o extends AbstractC1883t6.OooO00o {
            public final /* synthetic */ WeakReference OooO0Oo;

            public OooO00o(WeakReference weakReference) {
                this.OooO0Oo = weakReference;
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1883t6
            public RemoteResult OooO0oO(RemoteCommand remoteCommand) throws RemoteException {
                C1387f8.OooO0o0().OooO0O0("[Client] receive server callback from binder", new Object[0]);
                AbstractC1954v6 v6Var = (AbstractC1954v6) this.OooO0Oo.get();
                if (v6Var == null) {
                    return null;
                }
                v6Var.OooO00o(remoteCommand.OooOo00);
                return null;
            }
        }

        /* loaded from: classes6.dex */
        public class OooO0O0 implements AbstractC1954v6 {
            public final /* synthetic */ AbstractC1883t6 OooO00o;

            public OooO0O0(AbstractC1883t6 t6Var) {
                this.OooO00o = t6Var;
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1954v6
            public void OooO00o(Object... objArr) throws RemoteException {
                if (objArr == null) {
                    objArr = new Object[]{null};
                }
                C1387f8.OooO0o0().OooO0oO("[Server] IRemoteCallback start callback invoke", new Object[0]);
                RemoteCommand remoteCommand = new RemoteCommand(3);
                remoteCommand.OooOo00 = objArr;
                try {
                    this.OooO00o.OooO0oO(remoteCommand);
                } catch (RemoteException e) {
                    C1387f8.OooO0o0().OooO0OO("[Server] IRemoteCallback invoke Exception %s", e);
                    throw e;
                }
            }
        }

        /* loaded from: classes6.dex */
        public static class OooO0OO implements Parcelable.Creator<RemoteCallbackParcelable> {
            /* renamed from: OooO00o */
            public RemoteCallbackParcelable createFromParcel(Parcel parcel) {
                return new RemoteCallbackParcelable(parcel);
            }

            /* renamed from: OooO0O0 */
            public RemoteCallbackParcelable[] newArray(int i) {
                return new RemoteCallbackParcelable[i];
            }
        }

        public RemoteCallbackParcelable(Object obj) {
            AbstractC1954v6 v6Var = (AbstractC1954v6) obj;
            AbstractC1883t6 t6Var = OooO0o0.get(v6Var);
            if (t6Var == null) {
                OooO00o oooO00o = new OooO00o(new WeakReference(v6Var));
                OooO0o0.put(v6Var, oooO00o);
                t6Var = oooO00o;
            }
            this.OooO0Oo = t6Var.asBinder();
        }

        public Object OooO00o() {
            for (Map.Entry<AbstractC1954v6, AbstractC1883t6> entry : OooO0o0.entrySet()) {
                if (entry.getValue().asBinder() == this.OooO0Oo) {
                    return entry.getKey();
                }
            }
            AbstractC1883t6 OooOOoo = AbstractC1883t6.OooO00o.OooOOoo(this.OooO0Oo);
            OooO0O0 oooO0O0 = new OooO0O0(OooOOoo);
            OooO0o0.put(oooO0O0, OooOOoo);
            return oooO0O0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeStrongBinder(this.OooO0Oo);
        }

        public RemoteCallbackParcelable(Parcel parcel) {
            this.OooO0Oo = parcel.readStrongBinder();
        }
    }
}
