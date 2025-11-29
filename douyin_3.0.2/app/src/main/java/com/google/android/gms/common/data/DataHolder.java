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
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2851d;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.p189d.C2754a;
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
    public static final Parcelable.Creator<DataHolder> CREATOR = new C2771o();

    /* renamed from: k */
    private static final C2755a f19286k = new C2770n(new String[0], null);
    @SafeParcelable.VersionField(m18765id = 1000)

    /* renamed from: a */
    private final int f19287a;
    @SafeParcelable.Field(getter = "getColumns", m18767id = 1)

    /* renamed from: b */
    private final String[] f19288b;

    /* renamed from: c */
    private Bundle f19289c;
    @SafeParcelable.Field(getter = "getWindows", m18767id = 2)

    /* renamed from: d */
    private final CursorWindow[] f19290d;
    @SafeParcelable.Field(getter = "getStatusCode", m18767id = 3)

    /* renamed from: e */
    private final int f19291e;
    @SafeParcelable.Field(getter = "getMetadata", m18767id = 4)

    /* renamed from: f */
    private final Bundle f19292f;

    /* renamed from: g */
    private int[] f19293g;

    /* renamed from: h */
    private int f19294h;

    /* renamed from: i */
    private boolean f19295i;

    /* renamed from: j */
    private boolean f19296j;

    /* loaded from: classes.dex */
    public static class zaa extends RuntimeException {
        public zaa(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public DataHolder(@SafeParcelable.Param(m18766id = 1000) int i, @SafeParcelable.Param(m18766id = 1) String[] strArr, @SafeParcelable.Param(m18766id = 2) CursorWindow[] cursorWindowArr, @SafeParcelable.Param(m18766id = 3) int i2, @SafeParcelable.Param(m18766id = 4) Bundle bundle) {
        this.f19295i = false;
        this.f19296j = true;
        this.f19287a = i;
        this.f19288b = strArr;
        this.f19290d = cursorWindowArr;
        this.f19291e = i2;
        this.f19292f = bundle;
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.data.DataHolder$a */
    /* loaded from: classes.dex */
    public static class C2755a {

        /* renamed from: a */
        private final String[] f19297a;

        /* renamed from: b */
        private final ArrayList<HashMap<String, Object>> f19298b;

        /* renamed from: c */
        private final String f19299c;

        /* renamed from: d */
        private final HashMap<Object, Integer> f19300d;

        /* renamed from: e */
        private boolean f19301e;

        /* renamed from: f */
        private String f19302f;

        private C2755a(String[] strArr, String str) {
            this.f19297a = (String[]) C2793aa.m19050a(strArr);
            this.f19298b = new ArrayList<>();
            this.f19299c = str;
            this.f19300d = new HashMap<>();
            this.f19301e = false;
            this.f19302f = null;
        }

        /* renamed from: a */
        public C2755a mo19200a(HashMap<String, Object> hashMap) {
            int i;
            C2851d.m18993b(hashMap);
            String str = this.f19299c;
            if (str == null) {
                i = -1;
            } else {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    i = -1;
                } else {
                    Integer num = this.f19300d.get(obj);
                    if (num == null) {
                        this.f19300d.put(obj, Integer.valueOf(this.f19298b.size()));
                        i = -1;
                    } else {
                        i = num.intValue();
                    }
                }
            }
            if (i == -1) {
                this.f19298b.add(hashMap);
            } else {
                this.f19298b.remove(i);
                this.f19298b.add(i, hashMap);
            }
            this.f19301e = false;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2755a mo19201a(ContentValues contentValues) {
            C2851d.m18993b(contentValues);
            HashMap<String, Object> hashMap = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            return mo19200a(hashMap);
        }

        @KeepForSdk
        /* renamed from: a */
        public DataHolder m19252a(int i) {
            return new DataHolder(this, i, (Bundle) null, (C2770n) null);
        }

        @KeepForSdk
        /* renamed from: a */
        public DataHolder m19251a(int i, Bundle bundle) {
            return new DataHolder(this, i, bundle, -1, (C2770n) null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ C2755a(String[] strArr, String str, C2770n nVar) {
            this(strArr, null);
        }
    }

    @KeepForSdk
    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        this.f19295i = false;
        this.f19296j = true;
        this.f19287a = 1;
        this.f19288b = (String[]) C2793aa.m19050a(strArr);
        this.f19290d = (CursorWindow[]) C2793aa.m19050a(cursorWindowArr);
        this.f19291e = i;
        this.f19292f = bundle;
        m19273a();
    }

    private DataHolder(C2754a aVar, int i, Bundle bundle) {
        this(aVar.getColumnNames(), m19271a(aVar), i, bundle);
    }

    @KeepForSdk
    public DataHolder(Cursor cursor, int i, Bundle bundle) {
        this(new C2754a(cursor), i, bundle);
    }

    private DataHolder(C2755a aVar, int i, Bundle bundle) {
        this(aVar.f19297a, m19270a(aVar, -1), i, (Bundle) null);
    }

    private DataHolder(C2755a aVar, int i, Bundle bundle, int i2) {
        this(aVar.f19297a, m19270a(aVar, -1), i, bundle);
    }

    /* renamed from: a */
    public final void m19273a() {
        this.f19289c = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.f19288b;
            if (i2 >= strArr.length) {
                break;
            }
            this.f19289c.putInt(strArr[i2], i2);
            i2++;
        }
        this.f19293g = new int[this.f19290d.length];
        int i3 = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.f19290d;
            if (i < cursorWindowArr.length) {
                this.f19293g[i] = i3;
                i3 += this.f19290d[i].getNumRows() - (i3 - cursorWindowArr[i].getStartPosition());
                i++;
            } else {
                this.f19294h = i3;
                return;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18728a(parcel, 1, this.f19288b, false);
        C2890a.m18729a(parcel, 2, (Parcelable[]) this.f19290d, i, false);
        C2890a.m18758a(parcel, 3, m19264b());
        C2890a.m18756a(parcel, 4, m19261c(), false);
        C2890a.m18758a(parcel, 1000, this.f19287a);
        C2890a.m18763a(parcel, a);
        if ((i & 1) != 0) {
            close();
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public final int m19264b() {
        return this.f19291e;
    }

    @KeepForSdk
    /* renamed from: c */
    public final Bundle m19261c() {
        return this.f19292f;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private static CursorWindow[] m19271a(C2754a aVar) {
        int i;
        ArrayList arrayList = new ArrayList();
        try {
            int count = aVar.getCount();
            CursorWindow window = aVar.getWindow();
            if (window == null || window.getStartPosition() != 0) {
                i = 0;
            } else {
                window.acquireReference();
                aVar.m19279a(null);
                arrayList.add(window);
                i = window.getNumRows();
            }
            while (i < count) {
                if (aVar.moveToPosition(i)) {
                    CursorWindow window2 = aVar.getWindow();
                    if (window2 != null) {
                        window2.acquireReference();
                        aVar.m19279a(null);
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
    private static CursorWindow[] m19270a(C2755a aVar, int i) {
        if (aVar.f19297a.length == 0) {
            return new CursorWindow[0];
        }
        List subList = (i < 0 || i >= aVar.f19298b.size()) ? aVar.f19298b : aVar.f19298b.subList(0, i);
        int size = subList.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow);
        cursorWindow.setNumColumns(aVar.f19297a.length);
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
                    cursorWindow2.setNumColumns(aVar.f19297a.length);
                    arrayList.add(cursorWindow2);
                    if (!cursorWindow2.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList.remove(cursorWindow2);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) subList.get(i2);
                boolean z2 = true;
                for (int i3 = 0; i3 < aVar.f19297a.length && z2; i3++) {
                    String str = aVar.f19297a[i3];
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
                    cursorWindow2.setNumColumns(aVar.f19297a.length);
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
    private final void m19268a(String str, int i) {
        Bundle bundle = this.f19289c;
        if (bundle == null || !bundle.containsKey(str)) {
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "No such column: ".concat(valueOf) : new String("No such column: "));
        } else if (m19257e()) {
            throw new IllegalArgumentException("Buffer is closed.");
        } else if (i < 0 || i >= this.f19294h) {
            throw new CursorIndexOutOfBoundsException(i, this.f19294h);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final boolean m19269a(String str) {
        return this.f19289c.containsKey(str);
    }

    @KeepForSdk
    /* renamed from: a */
    public final long m19267a(String str, int i, int i2) {
        m19268a(str, i);
        return this.f19290d[i2].getLong(i, this.f19289c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: b */
    public final int m19262b(String str, int i, int i2) {
        m19268a(str, i);
        return this.f19290d[i2].getInt(i, this.f19289c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: c */
    public final String m19260c(String str, int i, int i2) {
        m19268a(str, i);
        return this.f19290d[i2].getString(i, this.f19289c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: d */
    public final boolean m19258d(String str, int i, int i2) {
        m19268a(str, i);
        return Long.valueOf(this.f19290d[i2].getLong(i, this.f19289c.getInt(str))).longValue() == 1;
    }

    /* renamed from: e */
    public final float m19256e(String str, int i, int i2) {
        m19268a(str, i);
        return this.f19290d[i2].getFloat(i, this.f19289c.getInt(str));
    }

    /* renamed from: f */
    public final double m19255f(String str, int i, int i2) {
        m19268a(str, i);
        return this.f19290d[i2].getDouble(i, this.f19289c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: g */
    public final byte[] m19254g(String str, int i, int i2) {
        m19268a(str, i);
        return this.f19290d[i2].getBlob(i, this.f19289c.getInt(str));
    }

    /* renamed from: a */
    public final void m19266a(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        m19268a(str, i);
        this.f19290d[i2].copyStringToBuffer(i, this.f19289c.getInt(str), charArrayBuffer);
    }

    @KeepForSdk
    /* renamed from: h */
    public final boolean m19253h(String str, int i, int i2) {
        m19268a(str, i);
        return this.f19290d[i2].isNull(i, this.f19289c.getInt(str));
    }

    @KeepForSdk
    /* renamed from: d */
    public final int m19259d() {
        return this.f19294h;
    }

    @KeepForSdk
    /* renamed from: a */
    public final int m19272a(int i) {
        int i2 = 0;
        C2793aa.m19046a(i >= 0 && i < this.f19294h);
        while (true) {
            int[] iArr = this.f19293g;
            if (i2 >= iArr.length) {
                break;
            } else if (i < iArr[i2]) {
                i2--;
                break;
            } else {
                i2++;
            }
        }
        return i2 == this.f19293g.length ? i2 - 1 : i2;
    }

    @KeepForSdk
    /* renamed from: e */
    public final boolean m19257e() {
        boolean z;
        synchronized (this) {
            z = this.f19295i;
        }
        return z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @KeepForSdk
    public final void close() {
        synchronized (this) {
            if (!this.f19295i) {
                this.f19295i = true;
                for (int i = 0; i < this.f19290d.length; i++) {
                    this.f19290d[i].close();
                }
            }
        }
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.f19296j && this.f19290d.length > 0 && !m19257e()) {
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
    public static C2755a m19265a(String[] strArr) {
        return new C2755a(strArr, null, null);
    }

    @KeepForSdk
    /* renamed from: b */
    public static DataHolder m19263b(int i) {
        return new DataHolder(f19286k, i, (Bundle) null);
    }

    /* synthetic */ DataHolder(C2755a aVar, int i, Bundle bundle, C2770n nVar) {
        this(aVar, i, (Bundle) null);
    }

    /* synthetic */ DataHolder(C2755a aVar, int i, Bundle bundle, int i2, C2770n nVar) {
        this(aVar, i, bundle, -1);
    }
}
