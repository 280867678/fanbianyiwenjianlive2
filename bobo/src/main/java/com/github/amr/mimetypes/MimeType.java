package com.github.amr.mimetypes;

import java.util.Arrays;
import java.util.Objects;

public class MimeType {
    private String[] extensions;
    private String mimeType;

    public MimeType(String str, String... strArr) {
        this.mimeType = str;
        this.extensions = strArr;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String[] getExtensions() {
        return this.extensions;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MimeType)) {
            return false;
        }
        MimeType mimeType2 = (MimeType) obj;
        if (!Objects.equals(this.mimeType, mimeType2.mimeType) || !Arrays.equals(this.extensions, mimeType2.extensions)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.mimeType.hashCode() * 47) + Arrays.hashCode(this.extensions);
    }
}
