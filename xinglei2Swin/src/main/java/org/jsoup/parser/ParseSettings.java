package org.jsoup.parser;

import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attributes;

public class ParseSettings {
    public static final ParseSettings htmlDefault = new ParseSettings(false, false);
    public static final ParseSettings preserveCase = new ParseSettings(true, true);
    private final boolean preserveAttributeCase;
    private final boolean preserveTagCase;

    public boolean preserveTagCase() {
        return this.preserveTagCase;
    }

    public boolean preserveAttributeCase() {
        return this.preserveAttributeCase;
    }

    public ParseSettings(boolean z, boolean z2) {
        this.preserveTagCase = z;
        this.preserveAttributeCase = z2;
    }

    public String normalizeTag(String str) {
        str = str.trim();
        return !this.preserveTagCase ? Normalizer.lowerCase(str) : str;
    }

    public String normalizeAttribute(String str) {
        str = str.trim();
        return !this.preserveAttributeCase ? Normalizer.lowerCase(str) : str;
    }

    Attributes normalizeAttributes(Attributes attributes) {
        if (!(attributes == null || this.preserveAttributeCase)) {
            attributes.normalize();
        }
        return attributes;
    }
}
