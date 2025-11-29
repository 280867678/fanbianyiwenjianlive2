package org.eclipse.jetty.util;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;
import org.apache.commons.cli.HelpFormatter;

public class StringMap extends AbstractMap implements Externalizable {
    public static final boolean CASE_INSENSTIVE = true;
    protected static final int __HASH_WIDTH = 17;
    protected HashSet _entrySet;
    protected boolean _ignoreCase;
    protected NullEntry _nullEntry;
    protected Object _nullValue;
    protected Node _root;
    protected Set _umEntrySet;
    protected int _width;

    private static class Node implements Entry {
        char[] _char;
        Node[] _children;
        String _key;
        Node _next;
        char[] _ochar;
        Object _value;

        Node() {
        }

        Node(boolean z, String str, int i) {
            int length = str.length() - i;
            this._char = new char[length];
            this._ochar = new char[length];
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i + i2);
                this._char[i2] = charAt;
                if (z) {
                    if (Character.isUpperCase(charAt)) {
                        charAt = Character.toLowerCase(charAt);
                    } else if (Character.isLowerCase(charAt)) {
                        charAt = Character.toUpperCase(charAt);
                    }
                    this._ochar[i2] = charAt;
                }
            }
        }

        Node split(StringMap stringMap, int i) {
            Node node = new Node();
            Object obj = this._char;
            int length = obj.length - i;
            this._char = new char[i];
            node._char = new char[length];
            System.arraycopy(obj, 0, this._char, 0, i);
            System.arraycopy(obj, i, node._char, 0, length);
            obj = this._ochar;
            if (obj != null) {
                this._ochar = new char[i];
                node._ochar = new char[length];
                System.arraycopy(obj, 0, this._ochar, 0, i);
                System.arraycopy(obj, i, node._ochar, 0, length);
            }
            node._key = this._key;
            node._value = this._value;
            this._key = null;
            this._value = null;
            if (stringMap._entrySet.remove(this) != 0) {
                stringMap._entrySet.add(node);
            }
            node._children = this._children;
            stringMap = stringMap._width;
            this._children = new Node[stringMap];
            i = this._children;
            i[node._char[0] % stringMap] = node;
            char[] cArr = node._ochar;
            if (!(cArr == null || i[cArr[0] % stringMap] == node)) {
                i[cArr[0] % stringMap] = node;
            }
            return node;
        }

        public Object getKey() {
            return this._key;
        }

        public Object getValue() {
            return this._value;
        }

        public Object setValue(Object obj) {
            Object obj2 = this._value;
            this._value = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            toString(stringBuilder);
            return stringBuilder.toString();
        }

        private void toString(StringBuilder stringBuilder) {
            stringBuilder.append("{[");
            if (this._char != null) {
                int i = 0;
                while (true) {
                    char[] cArr = this._char;
                    if (i >= cArr.length) {
                        break;
                    }
                    stringBuilder.append(cArr[i]);
                    i++;
                }
            } else {
                stringBuilder.append('-');
            }
            stringBuilder.append(':');
            stringBuilder.append(this._key);
            stringBuilder.append('=');
            stringBuilder.append(this._value);
            stringBuilder.append(']');
            if (this._children != null) {
                for (int i2 = 0; i2 < this._children.length; i2++) {
                    stringBuilder.append('|');
                    Node[] nodeArr = this._children;
                    if (nodeArr[i2] != null) {
                        nodeArr[i2].toString(stringBuilder);
                    } else {
                        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                    }
                }
            }
            stringBuilder.append('}');
            if (this._next != null) {
                stringBuilder.append(",\n");
                this._next.toString(stringBuilder);
            }
        }
    }

    private class NullEntry implements Entry {
        public Object getKey() {
            return null;
        }

        private NullEntry() {
        }

        public Object getValue() {
            return StringMap.this._nullValue;
        }

        public Object setValue(Object obj) {
            StringMap stringMap = StringMap.this;
            Object obj2 = stringMap._nullValue;
            stringMap._nullValue = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[:null=");
            stringBuilder.append(StringMap.this._nullValue);
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
    }

    public StringMap() {
        this._width = 17;
        this._root = new Node();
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
        if (this._root._children == null) {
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

    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            return put((String) null, obj2);
        }
        return put(obj.toString(), obj2);
    }

    public Object put(String str, Object obj) {
        Object obj2 = null;
        if (str == null) {
            str = this._nullValue;
            this._nullValue = obj;
            if (this._nullEntry == null) {
                this._nullEntry = new NullEntry();
                this._entrySet.add(this._nullEntry);
            }
            return str;
        }
        Node node = null;
        Node node2 = node;
        Node node3 = this._root;
        int i = 0;
        int i2 = -1;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (i2 == -1) {
                Node[] nodeArr = node3._children;
                node = null;
                node2 = node3;
                node3 = nodeArr == null ? null : nodeArr[charAt % this._width];
                i2 = 0;
            }
            while (node3 != null) {
                if (node3._char[i2] != charAt) {
                    if (!this._ignoreCase || node3._ochar[i2] != charAt) {
                        if (i2 == 0) {
                            node = node3;
                            node3 = node3._next;
                        } else {
                            node3.split(this, i2);
                            i--;
                            i2 = -1;
                            i++;
                        }
                    }
                }
                i2++;
                if (i2 == node3._char.length) {
                    node = null;
                    i2 = -1;
                    i++;
                } else {
                    node = null;
                    i++;
                }
            }
            node3 = new Node(this._ignoreCase, str, i);
            if (node != null) {
                node._next = node3;
            } else if (node2 != null) {
                if (node2._children == null) {
                    node2._children = new Node[this._width];
                }
                Node[] nodeArr2 = node2._children;
                int i3 = this._width;
                nodeArr2[charAt % i3] = node3;
                char[] cArr = node3._ochar;
                int i4 = cArr[0] % i3;
                if (!(cArr == null || node3._char[0] % i3 == i4)) {
                    if (nodeArr2[i4] == null) {
                        nodeArr2[i4] = node3;
                    } else {
                        Node node4 = nodeArr2[i4];
                        while (true) {
                            Node node5 = node4._next;
                            if (node5 == null) {
                                break;
                            }
                            node4 = node5;
                        }
                        node4._next = node3;
                    }
                }
            } else {
                this._root = node3;
            }
            if (node3 != null) {
                if (i2 > 0) {
                    node3.split(this, i2);
                }
                obj2 = node3._value;
                node3._key = str;
                node3._value = obj;
                this._entrySet.add(node3);
            }
            return obj2;
        }
        if (node3 != null) {
            if (i2 > 0) {
                node3.split(this, i2);
            }
            obj2 = node3._value;
            node3._key = str;
            node3._value = obj;
            this._entrySet.add(node3);
        }
        return obj2;
    }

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
        str = getEntry(str, 0, str.length());
        if (str == null) {
            return null;
        }
        return str.getValue();
    }

    public Entry getEntry(String str, int i, int i2) {
        if (str == null) {
            return this._nullEntry;
        }
        Entry entry = this._root;
        int i3 = 0;
        int i4 = -1;
        while (i3 < i2) {
            char charAt = str.charAt(i + i3);
            if (i4 == -1) {
                Node[] nodeArr = entry._children;
                entry = nodeArr == null ? null : nodeArr[charAt % this._width];
                i4 = 0;
            }
            while (entry != null) {
                if (entry._char[i4] != charAt) {
                    if (!this._ignoreCase || entry._ochar[i4] != charAt) {
                        if (i4 > 0) {
                            return null;
                        }
                        entry = entry._next;
                    }
                }
                i4++;
                if (i4 == entry._char.length) {
                    i4 = -1;
                }
                i3++;
            }
            return null;
        }
        if (i4 > 0) {
            return null;
        }
        if (entry == null || entry._key != null) {
            return entry;
        }
        return null;
    }

    public Entry getEntry(char[] cArr, int i, int i2) {
        if (cArr == null) {
            return this._nullEntry;
        }
        Entry entry = this._root;
        int i3 = 0;
        int i4 = -1;
        while (i3 < i2) {
            char c = cArr[i + i3];
            if (i4 == -1) {
                Node[] nodeArr = entry._children;
                entry = nodeArr == null ? null : nodeArr[c % this._width];
                i4 = 0;
            }
            while (entry != null) {
                if (entry._char[i4] != c) {
                    if (!this._ignoreCase || entry._ochar[i4] != c) {
                        if (i4 > 0) {
                            return null;
                        }
                        entry = entry._next;
                    }
                }
                i4++;
                if (i4 == entry._char.length) {
                    i4 = -1;
                }
                i3++;
            }
            return null;
        }
        if (i4 > 0) {
            return null;
        }
        if (entry == null || entry._key != null) {
            return entry;
        }
        return null;
    }

    public Entry getBestEntry(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            return this._nullEntry;
        }
        Entry entry = this._root;
        int i3 = 0;
        int i4 = -1;
        while (i3 < i2) {
            char c = (char) bArr[i + i3];
            if (i4 == -1) {
                Node[] nodeArr = entry._children;
                Entry entry2 = nodeArr == null ? null : nodeArr[c % this._width];
                if (entry2 == null && i3 > 0) {
                    return entry;
                }
                entry = entry2;
                i4 = 0;
            }
            while (entry != null) {
                if (entry._char[i4] != c) {
                    if (!this._ignoreCase || entry._ochar[i4] != c) {
                        if (i4 > 0) {
                            return null;
                        }
                        entry = entry._next;
                    }
                }
                i4++;
                if (i4 == entry._char.length) {
                    i4 = -1;
                }
                i3++;
            }
            return null;
        }
        if (i4 > 0) {
            return null;
        }
        if (entry == null || entry._key != null) {
            return entry;
        }
        return null;
    }

    public Object remove(Object obj) {
        if (obj == null) {
            return remove((String) null);
        }
        return remove(obj.toString());
    }

    public Object remove(String str) {
        if (str == null) {
            str = this._nullValue;
            NullEntry nullEntry = this._nullEntry;
            if (nullEntry != null) {
                this._entrySet.remove(nullEntry);
                this._nullEntry = null;
                this._nullValue = null;
            }
            return str;
        }
        Node node = this._root;
        int i = 0;
        int i2 = -1;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (i2 == -1) {
                Node[] nodeArr = node._children;
                node = nodeArr == null ? null : nodeArr[charAt % this._width];
                i2 = 0;
            }
            while (node != null) {
                if (node._char[i2] != charAt) {
                    if (!this._ignoreCase || node._ochar[i2] != charAt) {
                        if (i2 > 0) {
                            return null;
                        }
                        node = node._next;
                    }
                }
                i2++;
                if (i2 == node._char.length) {
                    i2 = -1;
                }
                i++;
            }
            return null;
        }
        if (i2 > 0) {
            return null;
        }
        if (node != null && node._key == null) {
            return null;
        }
        str = node._value;
        this._entrySet.remove(node);
        node._value = null;
        node._key = null;
        return str;
    }

    public Set entrySet() {
        return this._umEntrySet;
    }

    public int size() {
        return this._entrySet.size();
    }

    public boolean isEmpty() {
        return this._entrySet.isEmpty();
    }

    public boolean containsKey(Object obj) {
        boolean z = true;
        if (obj == null) {
            if (this._nullEntry == null) {
                z = false;
            }
            return z;
        }
        if (getEntry(obj.toString(), 0, obj == null ? null : obj.toString().length()) == null) {
            z = false;
        }
        return z;
    }

    public void clear() {
        this._root = new Node();
        this._nullEntry = null;
        this._nullValue = null;
        this._entrySet.clear();
    }

    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        HashMap hashMap = new HashMap(this);
        objectOutput.writeBoolean(this._ignoreCase);
        objectOutput.writeObject(hashMap);
    }

    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        boolean readBoolean = objectInput.readBoolean();
        HashMap hashMap = (HashMap) objectInput.readObject();
        setIgnoreCase(readBoolean);
        putAll(hashMap);
    }
}
