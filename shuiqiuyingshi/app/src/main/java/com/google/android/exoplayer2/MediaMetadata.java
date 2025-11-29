package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Util;

/* loaded from: classes7.dex */
public final class MediaMetadata {
    public final String title;

    /* loaded from: classes7.dex */
    public static final class Builder {
        private String title;

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public MediaMetadata build() {
            return new MediaMetadata(this.title);
        }
    }

    private MediaMetadata(String str) {
        this.title = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Util.areEqual(this.title, ((MediaMetadata) obj).title);
        }
        return false;
    }

    public int hashCode() {
        String str = this.title;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
