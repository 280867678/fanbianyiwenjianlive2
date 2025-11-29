package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3214d;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.p209d.C3117a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@KeepForSdk
@KeepName
@SafeParcelable.Class(creator = "DataHolderCreator", validate = true)
/* loaded from: classes.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    @KeepForSdk
    public static final Parcelable.Creator<DataHolder> CREATOR = new C3134o();

    /* renamed from: k */
    private static final C3118a f21312k = new C3133n(new String[0], null);
    @SafeParcelable.VersionField(m21350id = 1000)

    /* renamed from: a */
    private final int f21313a;
    @SafeParcelable.Field(getter = "getColumns", m21352id = 1)

    /* renamed from: b */
    private final String[] f21314b;

    /* renamed from: c */
    private Bundle f21315c;
    @SafeParcelable.Field(getter = "getWindows", m21352id = 2)

    /* renamed from: d */
    private final CursorWindow[] f21316d;
    @SafeParcelable.Field(getter = "getStatusCode", m21352id = 3)

    /* renamed from: e */
    private final int f21317e;
    @SafeParcelable.Field(getter = "getMetadata", m21352id = 4)

    /* renamed from: f */
    private final Bundle f21318f;

    /* renamed from: g */
    private int[] f21319g;

    /* renamed from: h */
    private int f21320h;

    /* renamed from: i */
    private boolean f21321i;

    /* renamed from: j */
    private boolean f21322j;

    /* loaded from: classes.dex */
    public static class zaa extends RuntimeException {
        public zaa(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public DataHolder(@SafeParcelable.Param(m21351id = 1000) int i, @SafeParcelable.Param(m21351id = 1) String[] strArr, @SafeParcelable.Param(m21351id = 2) CursorWindow[] cursorWindowArr, @SafeParcelable.Param(m21351id = 3) int i2, @SafeParcelable.Param(m21351id = 4) Bundle bundle) {
        this.f21321i = false;
        this.f21322j = true;
        this.f21313a = i;
        this.f21314b = strArr;
        this.f21316d = cursorWindowArr;
        this.f21317e = i2;
        this.f21318f = bundle;
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.data.DataHolder$a */
    /* loaded from: classes.dex */
    public static class C3118a {

        /* renamed from: a */
        private final String[] f21323a;

        /* renamed from: b */
        private final ArrayList<HashMap<String, Object>> f21324b;

        /* renamed from: c */
        private final String f21325c;

        /* renamed from: d */
        private final HashMap<Object, Integer> f21326d;

        /* renamed from: e */
        private boolean f21327e;

        /* renamed from: f */
        private String f21328f;

        private C3118a(String[] strArr, String str) {
            this.f21323a = (String[]) C3156aa.m21635a(strArr);
            this.f21324b = new ArrayList<>();
            this.f21325c = str;
            this.f21326d = new HashMap<>();
            this.f21327e = false;
            this.f21328f = null;
        }

        /* renamed from: a */
        public C3118a mo21785a(HashMap<String, Object> hashMap) {
            int i;
            C3214d.m21578b(hashMap);
            String str = this.f21325c;
            if (str == null) {
                i = -1;
            } else {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    i = -1;
                } else {
                    Integer num = this.f21326d.get(obj);
                    if (num == null) {
                        this.f21326d.put(obj, Integer.valueOf(this.f21324b.size()));
                        i = -1;
                    } else {
                        i = num.intValue();
                    }
                }
            }
            if (i == -1) {
                this.f21324b.add(hashMap);
            } else {
                this.f21324b.remove(i);
                this.f21324b.add(i, hashMap);
            }
            this.f21327e = false;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3118a mo21786a(ContentValues contentValues) {
            C3214d.m21578b(contentValues);
            HashMap<String, Object> hashMap = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            return mo21785a(hashMap);
        }

        @KeepForSdk
        /* renamed from: a */
        public DataHolder m21837a(int i) {
            return new DataHolder(this, i, (Bundle) null, (C3133n) null);
        }

        @KeepForSdk
        /* renamed from: a */
        public DataHolder m21836a(int i, Bundle bundle) {
            return new DataHolder(this, i, bundle, -1, (C3133n) null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ C3118a(String[] strArr, String str, C3133n nVar) {
            this(strArr, null);
        }
    }

    @KeepForSdk
    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        this.f21321i = false;
        this.f21322j = true;
        this.f21313a = 1;
        this.f21314b = (String[]) C3156aa.m21635a(strArr);
        this.f21316d = (CursorWindow[]) C3156aa.m21635a(cursorWindowArr);
        this.f21317e = i;
        this.f21318f = bundle;
        m21858a();
    }

    private DataHolder(C3117a aVar, int i, Bundle bundle) {
        this(aVar.getColumnNames(), m21856a(aVar), i, bundle);
    }

    @KeepForSdk
    public DataHolder(Cursor cursor, int i, Bundle bundle) {
        this(new C3117a(cursor), i, bundle);
    }

    private DataHolder(C3118a aVar, int i, Bundle bundle) {
        this(aVar.f21323a, m21855a(aVar, -1), i, (Bundle) null);
    }

    private DataHolder(C3118a aVar, int i, Bundle bundle, int i2) {
        this(aVar.f21323a, m21855a(aVar, -1), i, bundle);
    }

    /* renamed from: a */
    public final void m21858a() {
        this.f21315c = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.f21314b;
            if (i2 >= strArr.length) {
                break;
            }
            this.f21315c.putInt(strArr[i2], i2);
            i2++;
        }
        this.f21319g = new int[this.f21316d.length];
        int i3 = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.f21316d;
            if (i < cursorWindowArr.length) {
                this.f21319g[i] = i3;
                i3 += this.f21316d[i].getNumRows() - (i3 - cursorWindowArr[i].getStartPosition());
                i++;
            } else {
                this.f21320h = i3;
                return;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21313a(parcel, 1, this.f21314b, false);
        C3253a.m21314a(parcel, 2, (Parcelable[]) this.f21316d, i, false);
        C3253a.m21343a(parcel, 3, m21849b());
        C3253a.m21341a(parcel, 4, m21846c(), false);
        C3253a.m21343a(parcel, 1000, this.f21313a);
        C3253a.m21348a(parcel, a);
        if ((i & 1) != 0) {
            close();
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public final int m21849b() {
        return this.f21317e;
    }

    @KeepForSdk
    /* renamed from: c */
    public final Bundle m21846c() {
        return this.f21318f;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private static CursorWindow[] m21856a(C3117a aVar) {
        int i;
        ArrayList arrayList = new ArrayList();
        try {
            int count = aVar.getCount();
            CursorWindow window = aVar.getWindow();
            if (window == null || window.getStartPosition() != 0) {
                i = 0;
            } else {
                window.acquireReference();
                aVar.m21864a(null);
                arrayList.add(window);
                i = window.getNumRows();
            }
            while (i < count) {
                if (aVar.moveToPosition(i)) {
                    CursorWindow window2 = aVar.getWindow();
                    if (window2 != null) {
                        window2.acquireReference();
                        aVar.m21864a(null);
                    } else {
                        window2 = new CursorWindow(false);
                        window2.setStartPosition(i);
                        aVar.fillWindow(i, window2);
                    }
                    if (window2.getNumRows() == 0) {
                        break;
                    }
                    arrayList.add(window2);
                    i = window2.getStartPosition() + window2.getNumRows();
                } else {
                    break;
                }
            }
            aVar.close();
            return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
        } catch (Throwable th) {
            aVar.close();
            throw th;
        }
    }

    /* renamed from: a */
    private static CursorWindow[] m21855a(C3118a aVar, int i) {
        if (aVar.f21323a.length == 0) {
            return new CursorWindow[0];
        }
        List subList = (i < 0 || i >= aVar.f21324b.size()) ? aVar.f21324b : aVar.f21324b.subList(0, i);
        int size = subList.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow);
        cursorWindow.setNumColumns(aVar.f21323a.length);
        CursorWindow cursorWindow2 = cursorWindow;
        int i2 = 0;
        boolean z = false;
        while (i2 < size) {
            try {
                if (!cursorWindow2.allocRow()) {
                    StringBuilder sb = new StringBuilder(72);
                    sb.append("Allocating additional cursor window for large data set (row ");
                    sb.append(i2);
                    sb.append(")");
                    Log.d("DataHolder", sb.toString());
                    cursorWindow2 = new CursorWindow(false);
                    cursorWindow2.setStartPosition(i2);
                    cursorWindow2.setNumColumns(aVar.f21323a.length);
                    arrayList.add(cursorWindow2);
                    if (!cursorWindow2.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList.remove(cursorWindow2);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) subList.get(i2);
                boolean z2 = true;
                for (int i3 = 0; i3 < aVar.f21323a.length && z2; i3++) {
                    String str = aVar.f21323a[i3];
                    Object obj = map.get(str);
                    if (obj == null) {
                        z2 = cursorWindow2.putNull(i2, i3);
                    } else if (obj instanceof String) {
                        z2 = cursorWindow2.putString((String) obj, i2, i3);
                    } else if (obj instanceof Long) {
                        z2 = cursorWindow2.putLong(((Long) obj).longValue(), i2, i3);
                    } else if (obj instanceof Integer) {
                        z2 = cursorWindow2.putLong(((Integer) obj).intValue(), i2, i3);
                    } else if (obj instanceof Boolean) {
                        z2 = cursorWindow2.putLong(((Boolean) obj).booleanValue() ? 1L : 0L, i2, i3);
                    } else if (obj instanceof byte[]) {
                        z2 = cursorWindow2.putBlob((byte[]) obj, i2, i3);
                    } else if (obj instanceof Double) {
                        z2 = cursorWindow2.putDouble(((Double) obj).doubleValue(), i2, i3);
                    } else if (obj instanceof Float) {
                        z2 = cursorWindow2.putDouble(((Float) obj).floatValue(), i2, i3);
                    } else {
                        String valueOf = String.valueOf(obj);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(valueOf).length());
                        sb2.append("Unsupported object for column ");
                        sb2.append(str);
                        sb2.append(": ");
                        sb2.append(valueOf);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                }
                if (z2) {
                    z = false;
                } else if (!z) {
                    StringBuilder sb3 = new StringBuilder(74);
                    sb3.append("Couldn't populate window data for row ");
                    sb3.append(i2);
                    sb3.append(" - allocating new window.");
                    Log.d("DataHolder", sb3.toString());
                    cursorWindow2.freeLastRow();
                    cursorWindow2 = new CursorWindow(false);
                    cursorWindow2.setStartPosition(i2);
                    cursorWindow2.setNumColumns(aVar.f21323a.length);
                    arrayList.add(cursorWindow2);
                    i2--;
                    z = true;
                } else {
                    throw new zaa("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                }
                i2++;
            } catch (RuntimeException e) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((CursorWindow) arrayList.get(i4)).close();
                }
                throw e;
            }
        }
        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
    }

    /* renamed from: a */
    private final void m21853a(String str, int i) {
        Bundle bundle = this.f21315c;
        if (bundle == null || !bundle.containsKey(str)) {
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "No such column: ".concat(valueOf) : new String("No such column: "));
        } else if (m21842e()) {
            throw new IllegalArgumentException("Buffer is closed.");
        } else if (i < 0 || i >= this.f21320h) {
            throw new CursorIndexOutOfBoundsException(i, this.f21320h);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final boolean m21854a(String str) {
        return this.f21315c.containsKey(str);
    }

    @KeepForSdk
    /* renamed from: a */
    public final long m21852a(String str, int i, int i2) {
        m21853a(str, i);
        return this.f21316d[i2].getLong(i, this.f21315c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: b */
    public final int m21847b(String str, int i, int i2) {
        m21853a(str, i);
        return this.f21316d[i2].getInt(i, this.f21315c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: c */
    public final String m21845c(String str, int i, int i2) {
        m21853a(str, i);
        return this.f21316d[i2].getString(i, this.f21315c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: d */
    public final boolean m21843d(String str, int i, int i2) {
        m21853a(str, i);
        return Long.valueOf(this.f21316d[i2].getLong(i, this.f21315c.getInt(str))).longValue() == 1;
    }

    /* renamed from: e */
    public final float m21841e(String str, int i, int i2) {
        m21853a(str, i);
        return this.f21316d[i2].getFloat(i, this.f21315c.getInt(str));
    }

    /* renamed from: f */
    public final double m21840f(String str, int i, int i2) {
        m21853a(str, i);
        return this.f21316d[i2].getDouble(i, this.f21315c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: g */
    public final byte[] m21839g(String str, int i, int i2) {
        m21853a(str, i);
        return this.f21316d[i2].getBlob(i, this.f21315c.getInt(str));
    }

    /* renamed from: a */
    public final void m21851a(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        m21853a(str, i);
        this.f21316d[i2].copyStringToBuffer(i, this.f21315c.getInt(str), charArrayBuffer);
    }

    @KeepForSdk
    /* renamed from: h */
    public final boolean m21838h(String str, int i, int i2) {
        m21853a(str, i);
        return this.f21316d[i2].isNull(i, this.f21315c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: d */
    public final int m21844d() {
        return this.f21320h;
    }

    @KeepForSdk
    /* renamed from: a */
    public final int m21857a(int i) {
        int i2 = 0;
        C3156aa.m21631a(i >= 0 && i < this.f21320h);
        while (true) {
            int[] iArr = this.f21319g;
            if (i2 >= iArr.length) {
                break;
            } else if (i < iArr[i2]) {
                i2--;
                break;
            } else {
                i2++;
            }
        }
        return i2 == this.f21319g.length ? i2 - 1 : i2;
    }

    @KeepForSdk
    /* renamed from: e */
    public final boolean m21842e() {
        boolean z;
        synchronized (this) {
            z = this.f21321i;
        }
        return z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @KeepForSdk
    public final void close() {
        synchronized (this) {
            if (!this.f21321i) {
                this.f21321i = true;
                for (int i = 0; i < this.f21316d.length; i++) {
                    this.f21316d[i].close();
                }
            }
        }
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.f21322j && this.f21316d.length > 0 && !m21842e()) {
                close();
                String obj = toString();
                StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 178);
                sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb.append(obj);
                sb.append(")");
                Log.e("DataBuffer", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static C3118a m21850a(String[] strArr) {
        return new C3118a(strArr, null, null);
    }

    @KeepForSdk
    /* renamed from: b */
    public static DataHolder m21848b(int i) {
        return new DataHolder(f21312k, i, (Bundle) null);
    }

    /* synthetic */ DataHolder(C3118a aVar, int i, Bundle bundle, C3133n nVar) {
        this(aVar, i, (Bundle) null);
    }

    /* synthetic */ DataHolder(C3118a aVar, int i, Bundle bundle, int i2, C3133n nVar) {
        this(aVar, i, bundle, -1);
    }
}
