package org.seamless.xhtml;

import com.slzhibo.library.utils.ConstantUtils;
import java.net.URI;

/* loaded from: classes14.dex */
public class Href {
    private URI uri;

    public Href(URI uri) {
        this.uri = uri;
    }

    public URI getURI() {
        return this.uri;
    }

    public static Href fromString(String str) {
        if (str == null) {
            return null;
        }
        return new Href(URI.create(str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, "%20")));
    }

    public String toString() {
        return getURI().toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Href.class == obj.getClass() && this.uri.equals(((Href) obj).uri);
    }

    public int hashCode() {
        return this.uri.hashCode();
    }
}
