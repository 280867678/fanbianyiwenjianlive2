package org.eclipse.jetty.util;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class StringMap extends AbstractMap implements Externalizable {
    public static final boolean CASE_INSENSTIVE = true;
    protected static final int __HASH_WIDTH = 17;
    protected HashSet _entrySet;
    protected boolean _ignoreCase;
    protected C20857b _nullEntry;
    protected Object _nullValue;
    protected C20856a _root;
    protected Set _umEntrySet;
    protected int _width;

    public StringMap() {
        this._width = 17;
        this._root = new C20856a();
        this._ignoreCase = false;
        this._nullEntry = null;
        this._nullValue = null;
        this._entrySet = new HashSet(3);
        this._umEntrySet = Collections.unmodifiableSet(this._entrySet);
    }

    public StringMap(boolean z) {
        this();
        this._ignoreCase = z;
    }

    public StringMap(boolean z, int i) {
        this();
        this._ignoreCase = z;
        this._width = i;
    }

    public void setIgnoreCase(boolean z) {
        if (this._root.f64988d == null) {
            this._ignoreCase = z;
            return;
        }
        throw new IllegalStateException("Must be set before first put");
    }

    public boolean isIgnoreCase() {
        return this._ignoreCase;
    }

    public void setWidth(int i) {
        this._width = i;
    }

    public int getWidth() {
        return this._width;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            return put((String) null, obj2);
        }
        return put(obj.toString(), obj2);
    }

    public Object put(String str, Object obj) {
        if (str == null) {
            Object obj2 = this._nullValue;
            this._nullValue = obj;
            if (this._nullEntry == null) {
                this._nullEntry = new C20857b();
                this._entrySet.add(this._nullEntry);
            }
            return obj2;
        }
        C20856a aVar = null;
        C20856a aVar2 = null;
        C20856a aVar3 = this._root;
        int i = 0;
        int i2 = -1;
        while (true) {
            if (i >= str.length()) {
                break;
            }
            char charAt = str.charAt(i);
            if (i2 == -1) {
                aVar = null;
                aVar2 = aVar3;
                aVar3 = aVar3.f64988d == null ? null : aVar3.f64988d[charAt % this._width];
                i2 = 0;
            }
            while (aVar3 != null) {
                if (aVar3.f64985a[i2] == charAt || (this._ignoreCase && aVar3.f64986b[i2] == charAt)) {
                    i2++;
                    if (i2 == aVar3.f64985a.length) {
                        aVar = null;
                    } else {
                        aVar = null;
                        i++;
                    }
                } else if (i2 == 0) {
                    aVar = aVar3;
                    aVar3 = aVar3.f64987c;
                } else {
                    aVar3.m3611a(this, i2);
                    i--;
                }
                i2 = -1;
                i++;
            }
            aVar3 = new C20856a(this._ignoreCase, str, i);
            if (aVar != null) {
                aVar.f64987c = aVar3;
            } else if (aVar2 != null) {
                if (aVar2.f64988d == null) {
                    aVar2.f64988d = new C20856a[this._width];
                }
                aVar2.f64988d[charAt % this._width] = aVar3;
                int i3 = aVar3.f64986b[0] % this._width;
                if (aVar3.f64986b != null && aVar3.f64985a[0] % this._width != i3) {
                    if (aVar2.f64988d[i3] == null) {
                        aVar2.f64988d[i3] = aVar3;
                    } else {
                        C20856a aVar4 = aVar2.f64988d[i3];
                        while (aVar4.f64987c != null) {
                            aVar4 = aVar4.f64987c;
                        }
                        aVar4.f64987c = aVar3;
                    }
                }
            } else {
                this._root = aVar3;
            }
        }
        if (aVar3 == null) {
            return null;
        }
        if (i2 > 0) {
            aVar3.m3611a(this, i2);
        }
        Object obj3 = aVar3.f64990f;
        aVar3.f64989e = str;
        aVar3.f64990f = obj;
        this._entrySet.add(aVar3);
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return this._nullValue;
        }
        if (obj instanceof String) {
            return get((String) obj);
        }
        return get(obj.toString());
    }

    public Object get(String str) {
        if (str == null) {
            return this._nullValue;
        }
        Map.Entry entry = getEntry(str, 0, str.length());
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    public Map.Entry getEntry(String str, int i, int i2) {
        if (str == null) {
            return this._nullEntry;
        }
        C20856a aVar = this._root;
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            char charAt = str.charAt(i + i4);
            if (i3 == -1) {
                aVar = aVar.f64988d == null ? null : aVar.f64988d[charAt % this._width];
                i3 = 0;
            }
            while (aVar != null) {
                if (aVar.f64985a[i3] == charAt || (this._ignoreCase && aVar.f64986b[i3] == charAt)) {
                    i3++;
                    if (i3 == aVar.f64985a.length) {
                        i3 = -1;
                    }
                } else if (i3 > 0) {
                    return null;
                } else {
                    aVar = aVar.f64987c;
                }
            }
            return null;
        }
        if (i3 > 0) {
            return null;
        }
        if (aVar == null || aVar.f64989e != null) {
            return aVar;
        }
        return null;
    }

    public Map.Entry getEntry(char[] cArr, int i, int i2) {
        if (cArr == null) {
            return this._nullEntry;
        }
        C20856a aVar = this._root;
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            char c = cArr[i + i4];
            if (i3 == -1) {
                aVar = aVar.f64988d == null ? null : aVar.f64988d[c % this._width];
                i3 = 0;
            }
            while (aVar != null) {
                if (aVar.f64985a[i3] == c || (this._ignoreCase && aVar.f64986b[i3] == c)) {
                    i3++;
                    if (i3 == aVar.f64985a.length) {
                        i3 = -1;
                    }
                } else if (i3 > 0) {
                    return null;
                } else {
                    aVar = aVar.f64987c;
                }
            }
            return null;
        }
        if (i3 > 0) {
            return null;
        }
        if (aVar == null || aVar.f64989e != null) {
            return aVar;
        }
        return null;
    }

    public Map.Entry getBestEntry(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            return this._nullEntry;
        }
        C20856a aVar = this._root;
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            char c = (char) bArr[i + i4];
            if (i3 == -1) {
                C20856a aVar2 = aVar.f64988d == null ? null : aVar.f64988d[c % this._width];
                if (aVar2 == null && i4 > 0) {
                    return aVar;
                }
                aVar = aVar2;
                i3 = 0;
            }
            while (aVar != null) {
                if (aVar.f64985a[i3] == c || (this._ignoreCase && aVar.f64986b[i3] == c)) {
                    i3++;
                    if (i3 == aVar.f64985a.length) {
                        i3 = -1;
                    }
                } else if (i3 > 0) {
                    return null;
                } else {
                    aVar = aVar.f64987c;
                }
            }
            return null;
        }
        if (i3 > 0) {
            return null;
        }
        if (aVar == null || aVar.f64989e != null) {
            return aVar;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj == null) {
            return remove((String) null);
        }
        return remove(obj.toString());
    }

    public Object remove(String str) {
        if (str == null) {
            Object obj = this._nullValue;
            C20857b bVar = this._nullEntry;
            if (bVar != null) {
                this._entrySet.remove(bVar);
                this._nullEntry = null;
                this._nullValue = null;
            }
            return obj;
        }
        C20856a aVar = this._root;
        int i = -1;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (i == -1) {
                aVar = aVar.f64988d == null ? null : aVar.f64988d[charAt % this._width];
                i = 0;
            }
            while (aVar != null) {
                if (aVar.f64985a[i] == charAt || (this._ignoreCase && aVar.f64986b[i] == charAt)) {
                    i++;
                    if (i == aVar.f64985a.length) {
                        i = -1;
                    }
                } else if (i > 0) {
                    return null;
                } else {
                    aVar = aVar.f64987c;
                }
            }
            return null;
        }
        if (i > 0) {
            return null;
        }
        if (aVar != null && aVar.f64989e == null) {
            return null;
        }
        Object obj2 = aVar.f64990f;
        this._entrySet.remove(aVar);
        aVar.f64990f = null;
        aVar.f64989e = null;
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return this._umEntrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this._entrySet.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this._entrySet.isEmpty();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return this._nullEntry != null;
        }
        return getEntry(obj.toString(), 0, obj == null ? 0 : obj.toString().length()) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this._root = new C20856a();
        this._nullEntry = null;
        this._nullValue = null;
        this._entrySet.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.util.StringMap$a */
    /* loaded from: classes.dex */
    public static class C20856a implements Map.Entry {

        /* renamed from: a */
        char[] f64985a;

        /* renamed from: b */
        char[] f64986b;

        /* renamed from: c */
        C20856a f64987c;

        /* renamed from: d */
        C20856a[] f64988d;

        /* renamed from: e */
        String f64989e;

        /* renamed from: f */
        Object f64990f;

        C20856a() {
        }

        C20856a(boolean z, String str, int i) {
            int length = str.length() - i;
            this.f64985a = new char[length];
            this.f64986b = new char[length];
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i + i2);
                this.f64985a[i2] = charAt;
                if (z) {
                    if (Character.isUpperCase(charAt)) {
                        charAt = Character.toLowerCase(charAt);
                    } else if (Character.isLowerCase(charAt)) {
                        charAt = Character.toUpperCase(charAt);
                    }
                    this.f64986b[i2] = charAt;
                }
            }
        }

        /* renamed from: a */
        C20856a m3611a(StringMap stringMap, int i) {
            C20856a aVar = new C20856a();
            char[] cArr = this.f64985a;
            int length = cArr.length - i;
            this.f64985a = new char[i];
            aVar.f64985a = new char[length];
            System.arraycopy(cArr, 0, this.f64985a, 0, i);
            System.arraycopy(cArr, i, aVar.f64985a, 0, length);
            char[] cArr2 = this.f64986b;
            if (cArr2 != null) {
                this.f64986b = new char[i];
                aVar.f64986b = new char[length];
                System.arraycopy(cArr2, 0, this.f64986b, 0, i);
                System.arraycopy(cArr2, i, aVar.f64986b, 0, length);
            }
            aVar.f64989e = this.f64989e;
            aVar.f64990f = this.f64990f;
            this.f64989e = null;
            this.f64990f = null;
            if (stringMap._entrySet.remove(this)) {
                stringMap._entrySet.add(aVar);
            }
            aVar.f64988d = this.f64988d;
            this.f64988d = new C20856a[stringMap._width];
            this.f64988d[aVar.f64985a[0] % stringMap._width] = aVar;
            char[] cArr3 = aVar.f64986b;
            if (!(cArr3 == null || this.f64988d[cArr3[0] % stringMap._width] == aVar)) {
                this.f64988d[aVar.f64986b[0] % stringMap._width] = aVar;
            }
            return aVar;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f64989e;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f64990f;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f64990f;
            this.f64990f = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            m3612a(sb);
            return sb.toString();
        }

        /* renamed from: a */
        private void m3612a(StringBuilder sb) {
            sb.append("{[");
            if (this.f64985a != null) {
                int i = 0;
                while (true) {
                    char[] cArr = this.f64985a;
                    if (i >= cArr.length) {
                        break;
                    }
                    sb.append(cArr[i]);
                    i++;
                }
            } else {
                sb.append('-');
            }
            sb.append(':');
            sb.append(this.f64989e);
            sb.append('=');
            sb.append(this.f64990f);
            sb.append(']');
            if (this.f64988d != null) {
                for (int i2 = 0; i2 < this.f64988d.length; i2++) {
                    sb.append('|');
                    C20856a[] aVarArr = this.f64988d;
                    if (aVarArr[i2] != null) {
                        aVarArr[i2].m3612a(sb);
                    } else {
                        sb.append(C16737c.f52603s);
                    }
                }
            }
            sb.append('}');
            if (this.f64987c != null) {
                sb.append(",\n");
                this.f64987c.m3612a(sb);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.util.StringMap$b */
    /* loaded from: classes.dex */
    public class C20857b implements Map.Entry {
        @Override // java.util.Map.Entry
        public Object getKey() {
            return null;
        }

        private C20857b() {
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return StringMap.this._nullValue;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = StringMap.this._nullValue;
            StringMap.this._nullValue = obj;
            return obj2;
        }

        public String toString() {
            return "[:null=" + StringMap.this._nullValue + "]";
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        HashMap hashMap = new HashMap(this);
        objectOutput.writeBoolean(this._ignoreCase);
        objectOutput.writeObject(hashMap);
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        setIgnoreCase(objectInput.readBoolean());
        putAll((HashMap) objectInput.readObject());
    }
}
