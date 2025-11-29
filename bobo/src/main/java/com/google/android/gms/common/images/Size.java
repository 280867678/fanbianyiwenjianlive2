package com.google.android.gms.common.images;

import com.gg.ssp.video.a.x;

public final class Size {
    private final int zzalv;
    private final int zzalw;

    public Size(int i, int i2) {
        this.zzalv = i;
        this.zzalw = i2;
    }

    public static Size parseSize(String str) throws NumberFormatException {
        if (str != null) {
            int indexOf = str.indexOf(42);
            if (indexOf < 0) {
                indexOf = str.indexOf(120);
            }
            if (indexOf >= 0) {
                try {
                    return new Size(Integer.parseInt(str.substring(0, indexOf)), Integer.parseInt(str.substring(indexOf + 1)));
                } catch (NumberFormatException unused) {
                    throw zzgd(str);
                }
            } else {
                throw zzgd(str);
            }
        } else {
            throw new IllegalArgumentException("string must not be null");
        }
    }

    private static NumberFormatException zzgd(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16);
        sb.append("Invalid Size: \"");
        sb.append(str);
        sb.append("\"");
        throw new NumberFormatException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            return this.zzalv == size.zzalv && this.zzalw == size.zzalw;
        }
    }

    public final int getHeight() {
        return this.zzalw;
    }

    public final int getWidth() {
        return this.zzalv;
    }

    public final int hashCode() {
        int i = this.zzalw;
        int i2 = this.zzalv;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    public final String toString() {
        int i = this.zzalv;
        int i2 = this.zzalw;
        StringBuilder sb = new StringBuilder(23);
        sb.append(i);
        sb.append(x.a);
        sb.append(i2);
        return sb.toString();
    }
}
