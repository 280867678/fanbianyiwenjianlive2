package org.jsoup.nodes;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.text.Typography;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document.OutputSettings;
import org.jsoup.parser.ParseSettings;

public class Attributes implements Iterable<Attribute>, Cloneable {
    private static final String[] Empty = new String[0];
    private static final String EmptyString = "";
    private static final int GrowthFactor = 2;
    private static final int InitialCapacity = 2;
    static final char InternalPrefix = '/';
    static final int NotFound = -1;
    protected static final String dataPrefix = "data-";
    String[] keys;
    private int size = 0;
    String[] vals;

    private static class Dataset extends AbstractMap<String, String> {
        private final Attributes attributes;

        private class DatasetIterator implements Iterator<Entry<String, String>> {
            private Attribute attr;
            private Iterator<Attribute> attrIter;

            private DatasetIterator() {
                this.attrIter = Dataset.this.attributes.iterator();
            }

            public boolean hasNext() {
                while (this.attrIter.hasNext()) {
                    this.attr = (Attribute) this.attrIter.next();
                    if (this.attr.isDataAttribute()) {
                        return true;
                    }
                }
                return false;
            }

            public Entry<String, String> next() {
                return new Attribute(this.attr.getKey().substring(5), this.attr.getValue());
            }

            public void remove() {
                Dataset.this.attributes.remove(this.attr.getKey());
            }
        }

        private class EntrySet extends AbstractSet<Entry<String, String>> {
            private EntrySet() {
            }

            public Iterator<Entry<String, String>> iterator() {
                return new DatasetIterator();
            }

            public int size() {
                int i = 0;
                while (new DatasetIterator().hasNext()) {
                    i++;
                }
                return i;
            }
        }

        private Dataset(Attributes attributes) {
            this.attributes = attributes;
        }

        public Set<Entry<String, String>> entrySet() {
            return new EntrySet();
        }

        public String put(String str, String str2) {
            str = Attributes.dataKey(str);
            String str3 = this.attributes.hasKey(str) ? this.attributes.get(str) : null;
            this.attributes.put(str, str2);
            return str3;
        }
    }

    static String checkNotNull(String str) {
        return str == null ? "" : str;
    }

    public Attributes() {
        String[] strArr = Empty;
        this.keys = strArr;
        this.vals = strArr;
    }

    private void checkCapacity(int i) {
        Validate.isTrue(i >= this.size);
        int length = this.keys.length;
        if (length < i) {
            length = length >= 2 ? this.size * 2 : 2;
            if (i <= length) {
                i = length;
            }
            this.keys = copyOf(this.keys, i);
            this.vals = copyOf(this.vals, i);
        }
    }

    private static String[] copyOf(String[] strArr, int i) {
        Object obj = new String[i];
        System.arraycopy(strArr, 0, obj, 0, Math.min(strArr.length, i));
        return obj;
    }

    int indexOfKey(String str) {
        Validate.notNull(str);
        for (int i = 0; i < this.size; i++) {
            if (str.equals(this.keys[i])) {
                return i;
            }
        }
        return -1;
    }

    private int indexOfKeyIgnoreCase(String str) {
        Validate.notNull(str);
        for (int i = 0; i < this.size; i++) {
            if (str.equalsIgnoreCase(this.keys[i])) {
                return i;
            }
        }
        return -1;
    }

    public String get(String str) {
        str = indexOfKey(str);
        if (str == -1) {
            return "";
        }
        return checkNotNull(this.vals[str]);
    }

    public String getIgnoreCase(String str) {
        str = indexOfKeyIgnoreCase(str);
        if (str == -1) {
            return "";
        }
        return checkNotNull(this.vals[str]);
    }

    public Attributes add(String str, String str2) {
        checkCapacity(this.size + 1);
        String[] strArr = this.keys;
        int i = this.size;
        strArr[i] = str;
        this.vals[i] = str2;
        this.size = i + 1;
        return this;
    }

    public Attributes put(String str, String str2) {
        Validate.notNull(str);
        int indexOfKey = indexOfKey(str);
        if (indexOfKey != -1) {
            this.vals[indexOfKey] = str2;
        } else {
            add(str, str2);
        }
        return this;
    }

    void putIgnoreCase(String str, String str2) {
        int indexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (indexOfKeyIgnoreCase != -1) {
            this.vals[indexOfKeyIgnoreCase] = str2;
            if (this.keys[indexOfKeyIgnoreCase].equals(str) == null) {
                this.keys[indexOfKeyIgnoreCase] = str;
                return;
            }
            return;
        }
        add(str, str2);
    }

    public Attributes put(String str, boolean z) {
        if (z) {
            putIgnoreCase(str, false);
        } else {
            remove(str);
        }
        return this;
    }

    public Attributes put(Attribute attribute) {
        Validate.notNull(attribute);
        put(attribute.getKey(), attribute.getValue());
        attribute.parent = this;
        return this;
    }

    private void remove(int i) {
        Validate.isFalse(i >= this.size);
        int i2 = (this.size - i) - 1;
        if (i2 > 0) {
            Object obj = this.keys;
            int i3 = i + 1;
            System.arraycopy(obj, i3, obj, i, i2);
            obj = this.vals;
            System.arraycopy(obj, i3, obj, i, i2);
        }
        this.size--;
        i = this.keys;
        i2 = this.size;
        i[i2] = null;
        this.vals[i2] = null;
    }

    public void remove(String str) {
        int indexOfKey = indexOfKey(str);
        if (indexOfKey != -1) {
            remove(indexOfKey);
        }
    }

    public void removeIgnoreCase(String str) {
        int indexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (indexOfKeyIgnoreCase != -1) {
            remove(indexOfKeyIgnoreCase);
        }
    }

    public boolean hasKey(String str) {
        return indexOfKey(str) != -1 ? true : null;
    }

    public boolean hasKeyIgnoreCase(String str) {
        return indexOfKeyIgnoreCase(str) != -1 ? true : null;
    }

    public boolean hasDeclaredValueForKey(String str) {
        str = indexOfKey(str);
        return (str == -1 || this.vals[str] == null) ? null : true;
    }

    public boolean hasDeclaredValueForKeyIgnoreCase(String str) {
        str = indexOfKeyIgnoreCase(str);
        return (str == -1 || this.vals[str] == null) ? null : true;
    }

    public int size() {
        int i = 0;
        for (int i2 = 0; i2 < this.size; i2++) {
            if (!isInternalKey(this.keys[i2])) {
                i++;
            }
        }
        return i;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void addAll(Attributes attributes) {
        if (attributes.size() != 0) {
            checkCapacity(this.size + attributes.size);
            attributes = attributes.iterator();
            while (attributes.hasNext()) {
                put((Attribute) attributes.next());
            }
        }
    }

    public Iterator<Attribute> iterator() {
        return new Iterator<Attribute>() {
            int i = null;

            public boolean hasNext() {
                while (this.i < Attributes.this.size) {
                    Attributes attributes = Attributes.this;
                    if (!attributes.isInternalKey(attributes.keys[this.i])) {
                        break;
                    }
                    this.i++;
                }
                if (this.i < Attributes.this.size) {
                    return true;
                }
                return false;
            }

            public Attribute next() {
                Attributes attributes = Attributes.this;
                String[] strArr = attributes.keys;
                int i = this.i;
                Attribute attribute = new Attribute(strArr[i], attributes.vals[i], attributes);
                this.i++;
                return attribute;
            }

            public void remove() {
                Attributes attributes = Attributes.this;
                int i = this.i - 1;
                this.i = i;
                attributes.remove(i);
            }
        };
    }

    public List<Attribute> asList() {
        List arrayList = new ArrayList(this.size);
        for (int i = 0; i < this.size; i++) {
            if (!isInternalKey(this.keys[i])) {
                arrayList.add(new Attribute(this.keys[i], this.vals[i], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Map<String, String> dataset() {
        return new Dataset();
    }

    public String html() {
        Appendable borrowBuilder = StringUtil.borrowBuilder();
        try {
            html(borrowBuilder, new Document("").outputSettings());
            return StringUtil.releaseBuilder(borrowBuilder);
        } catch (Throwable e) {
            throw new SerializationException(e);
        }
    }

    final void html(Appendable appendable, OutputSettings outputSettings) throws IOException {
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (!isInternalKey(this.keys[i2])) {
                Object obj = this.keys[i2];
                String str = this.vals[i2];
                appendable.append(' ').append(obj);
                if (!Attribute.shouldCollapseAttribute(obj, str, outputSettings)) {
                    appendable.append("=\"");
                    if (str == null) {
                        str = "";
                    }
                    Entities.escape(appendable, str, outputSettings, true, false, false);
                    appendable.append(Typography.quote);
                }
            }
        }
    }

    public String toString() {
        return html();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (Attributes.class == obj.getClass()) {
                Attributes attributes = (Attributes) obj;
                if (this.size == attributes.size && Arrays.equals(this.keys, attributes.keys)) {
                    return Arrays.equals(this.vals, attributes.vals);
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.size * 31) + Arrays.hashCode(this.keys)) * 31) + Arrays.hashCode(this.vals);
    }

    public Attributes clone() {
        try {
            Attributes attributes = (Attributes) super.clone();
            attributes.size = this.size;
            this.keys = copyOf(this.keys, this.size);
            this.vals = copyOf(this.vals, this.size);
            return attributes;
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void normalize() {
        for (int i = 0; i < this.size; i++) {
            String[] strArr = this.keys;
            strArr[i] = Normalizer.lowerCase(strArr[i]);
        }
    }

    public int deduplicate(ParseSettings parseSettings) {
        int i = 0;
        if (isEmpty()) {
            return 0;
        }
        parseSettings = parseSettings.preserveAttributeCase();
        int i2 = 0;
        while (i < this.keys.length) {
            int i3 = i + 1;
            int i4 = i2;
            i2 = i3;
            while (true) {
                String[] strArr = this.keys;
                if (i2 >= strArr.length) {
                    break;
                } else if (strArr[i2] == null) {
                    break;
                } else {
                    if (parseSettings == null || !strArr[i].equals(strArr[i2])) {
                        if (parseSettings == null) {
                            strArr = this.keys;
                            if (!strArr[i].equalsIgnoreCase(strArr[i2])) {
                            }
                        }
                        i2++;
                    }
                    i4++;
                    remove(i2);
                    i2--;
                    i2++;
                }
            }
            i = i3;
            i2 = i4;
        }
        return i2;
    }

    private static String dataKey(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(dataPrefix);
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    static String internalKey(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('/');
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    private boolean isInternalKey(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == 47;
    }
}
