package org.jsoup.safety;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.bouncycastle.i18n.ErrorBundle;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Element;

public class Whitelist {
    private Map<TagName, Set<AttributeKey>> attributes = new HashMap();
    private Map<TagName, Map<AttributeKey, AttributeValue>> enforcedAttributes = new HashMap();
    private boolean preserveRelativeLinks = false;
    private Map<TagName, Map<AttributeKey, Set<Protocol>>> protocols = new HashMap();
    private Set<TagName> tagNames = new HashSet();

    static abstract class TypedValue {
        private String value;

        TypedValue(String str) {
            Validate.notNull(str);
            this.value = str;
        }

        public int hashCode() {
            String str = this.value;
            return 31 + (str == null ? 0 : str.hashCode());
        }

        public boolean equals(Object obj) {
            boolean z = true;
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            TypedValue typedValue = (TypedValue) obj;
            String str = this.value;
            if (str != null) {
                return str.equals(typedValue.value);
            }
            if (typedValue.value != null) {
                z = false;
            }
            return z;
        }

        public String toString() {
            return this.value;
        }
    }

    static class AttributeKey extends TypedValue {
        AttributeKey(String str) {
            super(str);
        }

        static AttributeKey valueOf(String str) {
            return new AttributeKey(str);
        }
    }

    static class AttributeValue extends TypedValue {
        AttributeValue(String str) {
            super(str);
        }

        static AttributeValue valueOf(String str) {
            return new AttributeValue(str);
        }
    }

    static class Protocol extends TypedValue {
        Protocol(String str) {
            super(str);
        }

        static Protocol valueOf(String str) {
            return new Protocol(str);
        }
    }

    static class TagName extends TypedValue {
        TagName(String str) {
            super(str);
        }

        static TagName valueOf(String str) {
            return new TagName(str);
        }
    }

    public static Whitelist none() {
        return new Whitelist();
    }

    public static Whitelist simpleText() {
        return new Whitelist().addTags("b", "em", "i", "strong", "u");
    }

    public static Whitelist basic() {
        String str = "href";
        String str2 = "a";
        String str3 = "cite";
        String str4 = "blockquote";
        String str5 = "q";
        Whitelist addAttributes = new Whitelist().addTags("a", "b", "blockquote", TtmlNode.TAG_BR, "cite", "code", "dd", "dl", "dt", "em", "i", "li", "ol", "p", "pre", "q", "small", TtmlNode.TAG_SPAN, "strike", "strong", "sub", "sup", "u", "ul").addAttributes(str2, str).addAttributes(str4, str3).addAttributes(str5, str3);
        String str6 = "https";
        str5 = "http";
        return addAttributes.addProtocols(str2, str, "ftp", str5, str6, "mailto").addProtocols(str4, str3, str5, str6).addProtocols(str3, str3, str5, str6).addEnforcedAttribute(str2, "rel", "nofollow");
    }

    public static Whitelist basicWithImages() {
        String str = "img";
        return basic().addTags(str).addAttributes(str, "align", "alt", "height", "src", "title", "width").addProtocols(str, "src", "http", "https");
    }

    public static Whitelist relaxed() {
        String str = "href";
        String str2 = "a";
        String str3 = "cite";
        String str4 = "blockquote";
        Whitelist addAttributes = new Whitelist().addTags("a", "b", "blockquote", TtmlNode.TAG_BR, "caption", "cite", "code", "col", "colgroup", "dd", TtmlNode.TAG_DIV, "dl", "dt", "em", "h1", "h2", "h3", "h4", "h5", "h6", "i", "img", "li", "ol", "p", "pre", "q", "small", TtmlNode.TAG_SPAN, "strike", "strong", "sub", "sup", "table", "tbody", "td", "tfoot", "th", "thead", "tr", "u", "ul").addAttributes(str2, str, "title").addAttributes(str4, str3);
        String str5 = TtmlNode.TAG_SPAN;
        String str6 = "width";
        String str7 = "colgroup";
        str7 = "img";
        addAttributes = addAttributes.addAttributes("col", str5, str6).addAttributes(str7, str5, str6).addAttributes(str7, "align", "alt", "height", "src", "title", "width");
        str5 = "type";
        String str8 = "q";
        String str9 = "table";
        addAttributes = addAttributes.addAttributes("ol", TtmlNode.START, str5).addAttributes(str8, str3).addAttributes(str9, ErrorBundle.SUMMARY_ENTRY, str6);
        String[] strArr = new String[]{"abbr", "axis", "colspan", "rowspan", str6};
        str6 = "ul";
        addAttributes = addAttributes.addAttributes("td", strArr).addAttributes("th", "abbr", "axis", "colspan", "rowspan", "scope", "width").addAttributes(str6, str5);
        str5 = "https";
        str6 = "http";
        return addAttributes.addProtocols(str2, str, "ftp", str6, str5, "mailto").addProtocols(str4, str3, str6, str5).addProtocols(str3, str3, str6, str5).addProtocols(str7, "src", str6, str5).addProtocols(str8, str3, str6, str5);
    }

    public Whitelist addTags(String... strArr) {
        Validate.notNull(strArr);
        for (String str : strArr) {
            Validate.notEmpty(str);
            this.tagNames.add(TagName.valueOf(str));
        }
        return this;
    }

    public Whitelist removeTags(String... strArr) {
        Validate.notNull(strArr);
        for (String str : strArr) {
            Validate.notEmpty(str);
            TagName valueOf = TagName.valueOf(str);
            if (this.tagNames.remove(valueOf)) {
                this.attributes.remove(valueOf);
                this.enforcedAttributes.remove(valueOf);
                this.protocols.remove(valueOf);
            }
        }
        return this;
    }

    public Whitelist addAttributes(String str, String... strArr) {
        Validate.notEmpty(str);
        Validate.notNull(strArr);
        Validate.isTrue(strArr.length > 0, "No attribute names supplied.");
        str = TagName.valueOf(str);
        this.tagNames.add(str);
        Collection hashSet = new HashSet();
        for (String str2 : strArr) {
            Validate.notEmpty(str2);
            hashSet.add(AttributeKey.valueOf(str2));
        }
        if (this.attributes.containsKey(str) != null) {
            ((Set) this.attributes.get(str)).addAll(hashSet);
        } else {
            this.attributes.put(str, hashSet);
        }
        return this;
    }

    public Whitelist removeAttributes(String str, String... strArr) {
        Validate.notEmpty(str);
        Validate.notNull(strArr);
        Validate.isTrue(strArr.length > 0, "No attribute names supplied.");
        TagName valueOf = TagName.valueOf(str);
        Collection hashSet = new HashSet();
        for (String str2 : strArr) {
            Validate.notEmpty(str2);
            hashSet.add(AttributeKey.valueOf(str2));
        }
        if (!(this.tagNames.contains(valueOf) == null || this.attributes.containsKey(valueOf) == null)) {
            Set set = (Set) this.attributes.get(valueOf);
            set.removeAll(hashSet);
            if (set.isEmpty() != null) {
                this.attributes.remove(valueOf);
            }
        }
        if (str.equals(":all") != null) {
            for (TagName tagName : this.attributes.keySet()) {
                Set set2 = (Set) this.attributes.get(tagName);
                set2.removeAll(hashSet);
                if (set2.isEmpty()) {
                    this.attributes.remove(tagName);
                }
            }
        }
        return this;
    }

    public Whitelist addEnforcedAttribute(String str, String str2, String str3) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        Validate.notEmpty(str3);
        str = TagName.valueOf(str);
        this.tagNames.add(str);
        str2 = AttributeKey.valueOf(str2);
        str3 = AttributeValue.valueOf(str3);
        if (this.enforcedAttributes.containsKey(str)) {
            ((Map) this.enforcedAttributes.get(str)).put(str2, str3);
        } else {
            Map hashMap = new HashMap();
            hashMap.put(str2, str3);
            this.enforcedAttributes.put(str, hashMap);
        }
        return this;
    }

    public Whitelist removeEnforcedAttribute(String str, String str2) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        str = TagName.valueOf(str);
        if (this.tagNames.contains(str) && this.enforcedAttributes.containsKey(str)) {
            Map map = (Map) this.enforcedAttributes.get(str);
            map.remove(AttributeKey.valueOf(str2));
            if (map.isEmpty() != null) {
                this.enforcedAttributes.remove(str);
            }
        }
        return this;
    }

    public Whitelist preserveRelativeLinks(boolean z) {
        this.preserveRelativeLinks = z;
        return this;
    }

    public Whitelist addProtocols(String str, String str2, String... strArr) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        Validate.notNull(strArr);
        str = TagName.valueOf(str);
        str2 = AttributeKey.valueOf(str2);
        if (this.protocols.containsKey(str)) {
            str = (Map) this.protocols.get(str);
        } else {
            HashMap hashMap = new HashMap();
            this.protocols.put(str, hashMap);
            str = hashMap;
        }
        if (str.containsKey(str2)) {
            str = (Set) str.get(str2);
        } else {
            HashSet hashSet = new HashSet();
            str.put(str2, hashSet);
            str = hashSet;
        }
        for (String str3 : strArr) {
            Validate.notEmpty(str3);
            str.add(Protocol.valueOf(str3));
        }
        return this;
    }

    public Whitelist removeProtocols(String str, String str2, String... strArr) {
        Validate.notEmpty(str);
        Validate.notEmpty(str2);
        Validate.notNull(strArr);
        str = TagName.valueOf(str);
        str2 = AttributeKey.valueOf(str2);
        String str3 = "Cannot remove a protocol that is not set.";
        Validate.isTrue(this.protocols.containsKey(str), str3);
        Map map = (Map) this.protocols.get(str);
        Validate.isTrue(map.containsKey(str2), str3);
        Set set = (Set) map.get(str2);
        for (String str4 : strArr) {
            Validate.notEmpty(str4);
            set.remove(Protocol.valueOf(str4));
        }
        if (set.isEmpty() != null) {
            map.remove(str2);
            if (map.isEmpty() != null) {
                this.protocols.remove(str);
            }
        }
        return this;
    }

    protected boolean isSafeTag(String str) {
        return this.tagNames.contains(TagName.valueOf(str));
    }

    protected boolean isSafeAttribute(String str, Element element, Attribute attribute) {
        TagName valueOf = TagName.valueOf(str);
        AttributeKey valueOf2 = AttributeKey.valueOf(attribute.getKey());
        Set set = (Set) this.attributes.get(valueOf);
        boolean z = false;
        if (set == null || !set.contains(valueOf2)) {
            if (((Map) this.enforcedAttributes.get(valueOf)) != null) {
                Attributes enforcedAttributes = getEnforcedAttributes(str);
                String key = attribute.getKey();
                if (enforcedAttributes.hasKeyIgnoreCase(key)) {
                    return enforcedAttributes.getIgnoreCase(key).equals(attribute.getValue());
                }
            }
            String str2 = ":all";
            if (str.equals(str2) == null && isSafeAttribute(str2, element, attribute) != null) {
                z = true;
            }
            return z;
        } else if (this.protocols.containsKey(valueOf) == null) {
            return true;
        } else {
            Map map = (Map) this.protocols.get(valueOf);
            if (!(map.containsKey(valueOf2) && testValidProtocol(element, attribute, (Set) map.get(valueOf2)) == null)) {
                z = true;
            }
            return z;
        }
    }

    private boolean testValidProtocol(Element element, Attribute attribute, Set<Protocol> set) {
        String absUrl = element.absUrl(attribute.getKey());
        if (absUrl.length() == 0) {
            absUrl = attribute.getValue();
        }
        if (!this.preserveRelativeLinks) {
            attribute.setValue(absUrl);
        }
        for (Protocol typedValue : set) {
            set = typedValue.toString();
            if (!set.equals("#")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(set);
                stringBuilder.append(":");
                if (Normalizer.lowerCase(absUrl).startsWith(stringBuilder.toString()) != null) {
                    return true;
                }
            } else if (isValidAnchor(absUrl) != null) {
                return true;
            }
        }
        return null;
    }

    private boolean isValidAnchor(String str) {
        return (str.startsWith("#") && str.matches(".*\\s.*") == null) ? true : null;
    }

    Attributes getEnforcedAttributes(String str) {
        Attributes attributes = new Attributes();
        str = TagName.valueOf(str);
        if (this.enforcedAttributes.containsKey(str)) {
            for (Entry entry : ((Map) this.enforcedAttributes.get(str)).entrySet()) {
                attributes.put(((AttributeKey) entry.getKey()).toString(), ((AttributeValue) entry.getValue()).toString());
            }
        }
        return attributes;
    }
}
