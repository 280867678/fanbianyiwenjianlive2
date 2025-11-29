package com.duoduo.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: MediaFile.java */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private final File f5129a;

    /* renamed from: b  reason: collision with root package name */
    private final ContentResolver f5130b;

    /* renamed from: c  reason: collision with root package name */
    private Uri f5131c;

    /* renamed from: d  reason: collision with root package name */
    private final Uri f5132d;

    public z(ContentResolver contentResolver, File file) {
        this.f5131c = null;
        this.f5129a = file;
        this.f5130b = contentResolver;
        if (Build.VERSION.SDK_INT >= 11) {
            this.f5131c = MediaStore.Files.getContentUri(m4206("葳ⴙ삊ﾚ葤ⴏ삟ﾓ").intern());
        }
        this.f5132d = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    }

    /* renamed from: ٌٌٍٍٍَََُِّّْٖٟٟٕٟٖٕٗٛٝٔٗٚٞٚٙٚٛٞٝٞٙٓٚٗٔٞ  reason: not valid java name and contains not printable characters */
    private static int m4205(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2049799197;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍٍَََُُُُِّّّْْْٜٜٖٟٖٖٚٓٔٚٝ٘ٙ٘ٗٝٝٛٝ  reason: not valid java name and contains not printable characters */
    private static String m4206(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33814));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11617));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49406));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public boolean a() throws IOException {
        String[] list;
        if (!this.f5129a.exists()) {
            return true;
        }
        if (this.f5129a.isDirectory() && (list = this.f5129a.list()) != null && list.length > 0) {
            return false;
        }
        String intern = m4206("葉ⴅ삟ﾋ葷ⵜ상").intern();
        String[] strArr = {this.f5129a.getAbsolutePath()};
        this.f5130b.delete(this.f5131c, intern, strArr);
        if (this.f5129a.exists()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(m4206("葉ⴅ삟ﾋ葷").intern(), this.f5129a.getAbsolutePath());
            this.f5130b.insert(this.f5132d, contentValues);
            this.f5130b.delete(this.f5131c, intern, strArr);
        }
        return !this.f5129a.exists();
    }

    public File b() {
        return this.f5129a;
    }

    public boolean c() throws IOException {
        if (this.f5129a.exists()) {
            return this.f5129a.isDirectory();
        }
        ContentValues contentValues = new ContentValues();
        String absolutePath = this.f5129a.getAbsolutePath();
        String intern = m4206("葉ⴅ삟ﾋ葷").intern();
        contentValues.put(intern, absolutePath);
        this.f5130b.insert(this.f5131c, contentValues);
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put(intern, this.f5129a.getAbsolutePath() + m4206("萹ⴕ삛ﾒ葦ⵏ삔ﾏ葱").intern());
        this.f5130b.delete(this.f5130b.insert(this.f5132d, contentValues2), null, null);
        return this.f5129a.exists();
    }

    public OutputStream d() throws IOException {
        if (!this.f5129a.exists() || !this.f5129a.isDirectory()) {
            this.f5130b.delete(this.f5131c, m4206("葉ⴅ삟ﾋ葷ⵜ상").intern(), new String[]{this.f5129a.getAbsolutePath()});
            ContentValues contentValues = new ContentValues();
            contentValues.put(m4206("葉ⴅ삟ﾋ葷").intern(), this.f5129a.getAbsolutePath());
            Uri insert = this.f5130b.insert(this.f5131c, contentValues);
            if (insert != null) {
                return this.f5130b.openOutputStream(insert);
            }
            throw new IOException(m4206("葟ⴏ삊ﾚ葤ⴏ삟ﾓ萶ⴄ삌ﾍ葹ⴓ샐").intern());
        }
        throw new IOException(m4206("葐ⴈ삒ﾚ萶ⴄ삆ﾖ葥ⴕ삍\uffdf葷ⴏ삚\uffdf葿ⴒ샞ﾞ萶ⴅ삗ﾍ葳ⴂ삊ﾐ葤ⴘ샐").intern());
    }
}
