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
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.d;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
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
    public static final Parcelable.Creator<DataHolder> CREATOR = new o();
    private static final a y0 = new n(new String[0], null);
    @SafeParcelable.VersionField(id = 1000)
    private final int o0;
    @SafeParcelable.Field(getter = "getColumns", id = 1)
    private final String[] p0;
    private Bundle q0;
    @SafeParcelable.Field(getter = "getWindows", id = 2)
    private final CursorWindow[] r0;
    @SafeParcelable.Field(getter = "getStatusCode", id = 3)
    private final int s0;
    @SafeParcelable.Field(getter = "getMetadata", id = 4)
    private final Bundle t0;
    private int[] u0;
    private int v0;
    private boolean w0;
    private boolean x0;

    /* loaded from: classes.dex */
    public static class zaa extends RuntimeException {
        public zaa(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public DataHolder(@SafeParcelable.Param(id = 1000) int i, @SafeParcelable.Param(id = 1) String[] strArr, @SafeParcelable.Param(id = 2) CursorWindow[] cursorWindowArr, @SafeParcelable.Param(id = 3) int i2, @SafeParcelable.Param(id = 4) Bundle bundle) {
        this.w0 = false;
        this.x0 = true;
        this.o0 = i;
        this.p0 = strArr;
        this.r0 = cursorWindowArr;
        this.s0 = i2;
        this.t0 = bundle;
    }

    /* JADX WARN: Finally extract failed */
    private static CursorWindow[] a(com.google.android.gms.common.o.a aVar) {
        int i;
        ArrayList arrayList = new ArrayList();
        try {
            int count = aVar.getCount();
            CursorWindow window = aVar.getWindow();
            if (window == null || window.getStartPosition() != 0) {
                i = 0;
            } else {
                window.acquireReference();
                aVar.a(null);
                arrayList.add(window);
                i = window.getNumRows();
            }
            while (i < count) {
                if (aVar.moveToPosition(i)) {
                    CursorWindow window2 = aVar.getWindow();
                    if (window2 != null) {
                        window2.acquireReference();
                        aVar.a(null);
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

    @KeepForSdk
    public static DataHolder k(int i) {
        return new DataHolder(y0, i, (Bundle) null);
    }

    @KeepForSdk
    public final int X() {
        return this.s0;
    }

    public final void Y() {
        this.q0 = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.p0;
            if (i2 >= strArr.length) {
                break;
            }
            this.q0.putInt(strArr[i2], i2);
            i2++;
        }
        this.u0 = new int[this.r0.length];
        int i3 = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.r0;
            if (i < cursorWindowArr.length) {
                this.u0[i] = i3;
                i3 += this.r0[i].getNumRows() - (i3 - cursorWindowArr[i].getStartPosition());
                i++;
            } else {
                this.v0 = i3;
                return;
            }
        }
    }

    @KeepForSdk
    public final boolean b(String str, int i, int i2) {
        a(str, i);
        return Long.valueOf(this.r0[i2].getLong(i, this.q0.getInt(str))).longValue() == 1;
    }

    @KeepForSdk
    public final byte[] c(String str, int i, int i2) {
        a(str, i);
        return this.r0[i2].getBlob(i, this.q0.getInt(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @KeepForSdk
    public final void close() {
        synchronized (this) {
            if (!this.w0) {
                this.w0 = true;
                for (int i = 0; i < this.r0.length; i++) {
                    this.r0[i].close();
                }
            }
        }
    }

    @KeepForSdk
    public final int d(String str, int i, int i2) {
        a(str, i);
        return this.r0[i2].getInt(i, this.q0.getInt(str));
    }

    @KeepForSdk
    public final boolean e(String str) {
        return this.q0.containsKey(str);
    }

    @KeepForSdk
    public final String f(String str, int i, int i2) {
        a(str, i);
        return this.r0[i2].getString(i, this.q0.getInt(str));
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.x0 && this.r0.length > 0 && !isClosed()) {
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
    public final boolean g(String str, int i, int i2) {
        a(str, i);
        return this.r0[i2].isNull(i, this.q0.getInt(str));
    }

    @KeepForSdk
    public final int getCount() {
        return this.v0;
    }

    @KeepForSdk
    public final Bundle getMetadata() {
        return this.t0;
    }

    public final float h(String str, int i, int i2) {
        a(str, i);
        return this.r0[i2].getFloat(i, this.q0.getInt(str));
    }

    public final double i(String str, int i, int i2) {
        a(str, i);
        return this.r0[i2].getDouble(i, this.q0.getInt(str));
    }

    @KeepForSdk
    public final boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.w0;
        }
        return z;
    }

    @KeepForSdk
    public final int j(int i) {
        int i2 = 0;
        a0.b(i >= 0 && i < this.v0);
        while (true) {
            int[] iArr = this.u0;
            if (i2 >= iArr.length) {
                break;
            } else if (i < iArr[i2]) {
                i2--;
                break;
            } else {
                i2++;
            }
        }
        return i2 == this.u0.length ? i2 - 1 : i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 1, this.p0, false);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 2, (Parcelable[]) this.r0, i, false);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 3, X());
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 4, getMetadata(), false);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 1000, this.o0);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, a2);
        if ((i & 1) != 0) {
            close();
        }
    }

    @KeepForSdk
    public final long e(String str, int i, int i2) {
        a(str, i);
        return this.r0[i2].getLong(i, this.q0.getInt(str));
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String[] f5934a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<HashMap<String, Object>> f5935b;

        /* renamed from: c  reason: collision with root package name */
        private final String f5936c;

        /* renamed from: d  reason: collision with root package name */
        private final HashMap<Object, Integer> f5937d;
        private boolean e;
        private String f;

        private a(String[] strArr, String str) {
            this.f5934a = (String[]) a0.a(strArr);
            this.f5935b = new ArrayList<>();
            this.f5936c = str;
            this.f5937d = new HashMap<>();
            this.e = false;
            this.f = null;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.android.gms.common.data.DataHolder.a a(java.util.HashMap<java.lang.String, java.lang.Object> r5) {
            /*
                r4 = this;
                com.google.android.gms.common.internal.d.a(r5)
                java.lang.String r0 = r4.f5936c
                r1 = -1
                if (r0 != 0) goto L_0x000a
            L_0x0008:
                r0 = -1
                goto L_0x002f
            L_0x000a:
                java.lang.Object r0 = r5.get(r0)
                if (r0 != 0) goto L_0x0011
                goto L_0x0008
            L_0x0011:
                java.util.HashMap<java.lang.Object, java.lang.Integer> r2 = r4.f5937d
                java.lang.Object r2 = r2.get(r0)
                java.lang.Integer r2 = (java.lang.Integer) r2
                if (r2 != 0) goto L_0x002b
                java.util.HashMap<java.lang.Object, java.lang.Integer> r2 = r4.f5937d
                java.util.ArrayList<java.util.HashMap<java.lang.String, java.lang.Object>> r3 = r4.f5935b
                int r3 = r3.size()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.put(r0, r3)
                goto L_0x0008
            L_0x002b:
                int r0 = r2.intValue()
            L_0x002f:
                if (r0 != r1) goto L_0x0037
                java.util.ArrayList<java.util.HashMap<java.lang.String, java.lang.Object>> r0 = r4.f5935b
                r0.add(r5)
                goto L_0x0041
            L_0x0037:
                java.util.ArrayList<java.util.HashMap<java.lang.String, java.lang.Object>> r1 = r4.f5935b
                r1.remove(r0)
                java.util.ArrayList<java.util.HashMap<java.lang.String, java.lang.Object>> r1 = r4.f5935b
                r1.add(r0, r5)
            L_0x0041:
                r5 = 0
                r4.e = r5
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.DataHolder.a.a(java.util.HashMap):com.google.android.gms.common.data.DataHolder$a");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ a(String[] strArr, String str, n nVar) {
            this(strArr, null);
        }

        @KeepForSdk
        public a a(ContentValues contentValues) {
            d.a(contentValues);
            HashMap<String, Object> hashMap = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            return a(hashMap);
        }

        @KeepForSdk
        public DataHolder a(int i) {
            return new DataHolder(this, i, (Bundle) null, (n) null);
        }

        @KeepForSdk
        public DataHolder a(int i, Bundle bundle) {
            return new DataHolder(this, i, bundle, -1, (n) null);
        }
    }

    @KeepForSdk
    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        this.w0 = false;
        this.x0 = true;
        this.o0 = 1;
        this.p0 = (String[]) a0.a(strArr);
        this.r0 = (CursorWindow[]) a0.a(cursorWindowArr);
        this.s0 = i;
        this.t0 = bundle;
        Y();
    }

    private DataHolder(com.google.android.gms.common.o.a aVar, int i, Bundle bundle) {
        this(aVar.getColumnNames(), a(aVar), i, bundle);
    }

    @KeepForSdk
    public DataHolder(Cursor cursor, int i, Bundle bundle) {
        this(new com.google.android.gms.common.o.a(cursor), i, bundle);
    }

    private DataHolder(a aVar, int i, Bundle bundle) {
        this(aVar.f5934a, a(aVar, -1), i, (Bundle) null);
    }

    private DataHolder(a aVar, int i, Bundle bundle, int i2) {
        this(aVar.f5934a, a(aVar, -1), i, bundle);
    }

    /* synthetic */ DataHolder(a aVar, int i, Bundle bundle, n nVar) {
        this(aVar, i, (Bundle) null);
    }

    private static CursorWindow[] a(a aVar, int i) {
        if (aVar.f5934a.length == 0) {
            return new CursorWindow[0];
        }
        List subList = (i < 0 || i >= aVar.f5935b.size()) ? aVar.f5935b : aVar.f5935b.subList(0, i);
        int size = subList.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow);
        cursorWindow.setNumColumns(aVar.f5934a.length);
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
                    cursorWindow2.setNumColumns(aVar.f5934a.length);
                    arrayList.add(cursorWindow2);
                    if (!cursorWindow2.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList.remove(cursorWindow2);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) subList.get(i2);
                boolean z2 = true;
                for (int i3 = 0; i3 < aVar.f5934a.length && z2; i3++) {
                    String str = aVar.f5934a[i3];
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
                    cursorWindow2.setNumColumns(aVar.f5934a.length);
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

    /* synthetic */ DataHolder(a aVar, int i, Bundle bundle, int i2, n nVar) {
        this(aVar, i, bundle, -1);
    }

    private final void a(String str, int i) {
        Bundle bundle = this.q0;
        if (bundle == null || !bundle.containsKey(str)) {
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "No such column: ".concat(valueOf) : new String("No such column: "));
        } else if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        } else if (i < 0 || i >= this.v0) {
            throw new CursorIndexOutOfBoundsException(i, this.v0);
        }
    }

    public final void a(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        a(str, i);
        this.r0[i2].copyStringToBuffer(i, this.q0.getInt(str), charArrayBuffer);
    }

    @KeepForSdk
    public static a a(String[] strArr) {
        return new a(strArr, null, null);
    }
}
