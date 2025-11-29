package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map.Entry;
import kotlin.text.Typography;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document.OutputSettings;
import org.jsoup.nodes.Document.OutputSettings.Syntax;

public class Attribute implements Entry<String, String>, Cloneable {
    private static final String[] booleanAttributes = new String[]{"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    private String key;
    Attributes parent;
    private String val;

    public Attribute(String str, String str2) {
        this(str, str2, null);
    }

    public Attribute(String str, String str2, Attributes attributes) {
        Validate.notNull(str);
        str = str.trim();
        Validate.notEmpty(str);
        this.key = str;
        this.val = str2;
        this.parent = attributes;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        Validate.notNull(str);
        str = str.trim();
        Validate.notEmpty(str);
        Attributes attributes = this.parent;
        if (attributes != null) {
            int indexOfKey = attributes.indexOfKey(this.key);
            if (indexOfKey != -1) {
                this.parent.keys[indexOfKey] = str;
            }
        }
        this.key = str;
    }

    public String getValue() {
        return Attributes.checkNotNull(this.val);
    }

    public boolean hasDeclaredValue() {
        return this.val != null;
    }

    public String setValue(String str) {
        String str2 = this.val;
        Attributes attributes = this.parent;
        if (attributes != null) {
            str2 = attributes.get(this.key);
            int indexOfKey = this.parent.indexOfKey(this.key);
            if (indexOfKey != -1) {
                this.parent.vals[indexOfKey] = str;
            }
        }
        this.val = str;
        return Attributes.checkNotNull(str2);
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

    protected static void html(String str, String str2, Appendable appendable, OutputSettings outputSettings) throws IOException {
        appendable.append(str);
        if (shouldCollapseAttribute(str, str2, outputSettings) == null) {
            appendable.append("=\"");
            Entities.escape(appendable, Attributes.checkNotNull(str2), outputSettings, true, false, false);
            appendable.append(Typography.quote);
        }
    }

    protected void html(Appendable appendable, OutputSettings outputSettings) throws IOException {
        html(this.key, this.val, appendable, outputSettings);
    }

    public String toString() {
        return html();
    }

    public static Attribute createFromEncoded(String str, String str2) {
        return new Attribute(str, Entities.unescape(str2, true), null);
    }

    protected boolean isDataAttribute() {
        return isDataAttribute(this.key);
    }

    protected static boolean isDataAttribute(String str) {
        return (!str.startsWith("data-") || str.length() <= 5) ? null : true;
    }

    protected final boolean shouldCollapseAttribute(OutputSettings outputSettings) {
        return shouldCollapseAttribute(this.key, this.val, outputSettings);
    }

    protected static boolean shouldCollapseAttribute(String str, String str2, OutputSettings outputSettings) {
        return (outputSettings.syntax() != Syntax.html || (str2 != null && (("".equals(str2) == null && str2.equalsIgnoreCase(str) == null) || isBooleanAttribute(str) == null))) ? null : true;
    }

    protected static boolean isBooleanAttribute(String str) {
        return Arrays.binarySearch(booleanAttributes, str) >= null ? true : null;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
        r4 = this;
        r0 = 1;
        if (r4 != r5) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 0;
        if (r5 == 0) goto L_0x0034;
    L_0x0007:
        r2 = org.jsoup.nodes.Attribute.class;
        r3 = r5.getClass();
        if (r2 == r3) goto L_0x0010;
    L_0x000f:
        goto L_0x0034;
    L_0x0010:
        r5 = (org.jsoup.nodes.Attribute) r5;
        r2 = r4.key;
        if (r2 == 0) goto L_0x001f;
    L_0x0016:
        r3 = r5.key;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x0024;
    L_0x001e:
        goto L_0x0023;
    L_0x001f:
        r2 = r5.key;
        if (r2 == 0) goto L_0x0024;
    L_0x0023:
        return r1;
    L_0x0024:
        r2 = r4.val;
        r5 = r5.val;
        if (r2 == 0) goto L_0x002f;
    L_0x002a:
        r0 = r2.equals(r5);
        goto L_0x0033;
    L_0x002f:
        if (r5 != 0) goto L_0x0032;
    L_0x0031:
        goto L_0x0033;
    L_0x0032:
        r0 = 0;
    L_0x0033:
        return r0;
    L_0x0034:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.Attribute.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        String str = this.key;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.val;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public Attribute clone() {
        try {
            return (Attribute) super.clone();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
