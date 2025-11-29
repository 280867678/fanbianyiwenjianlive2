package com.zhihu.matisse;

import android.content.ContentResolver;
import android.net.Uri;
import android.support.p019v4.util.ArraySet;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.google.android.exoplayer2.util.C6828n;
import com.zhihu.matisse.internal.p455a.C17391e;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Set;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;

/* loaded from: classes3.dex */
public enum MimeType {
    JPEG(DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG, m18597a("jpg", "jpeg")),
    PNG(DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_PNG, m18597a("png")),
    GIF("image/gif", m18597a("gif")),
    BMP("image/x-ms-bmp", m18597a("bmp")),
    WEBP("image/webp", m18597a("webp")),
    MPEG("video/mpeg", m18597a("mpeg", "mpg")),
    MP4("video/mp4", m18597a("mp4", "m4v")),
    QUICKTIME("video/quicktime", m18597a("mov")),
    THREEGPP("video/3gpp", m18597a("3gp", "3gpp")),
    THREEGPP2("video/3gpp2", m18597a("3g2", "3gpp2")),
    MKV(DLNAProfiles.DLNAMimeTypes.MIME_VIDEO_MATROSKA, m18597a("mkv")),
    WEBM(C6828n.f22577f, m18597a("webm")),
    TS("video/mp2ts", m18597a("ts")),
    AVI(DLNAProfiles.DLNAMimeTypes.MIME_VIDEO_AVI, m18597a("avi"));
    
    private final Set<String> mExtensions;
    private final String mMimeTypeName;

    MimeType(String str, Set set) {
        this.mMimeTypeName = str;
        this.mExtensions = set;
    }

    public static Set<MimeType> ofAll() {
        return EnumSet.allOf(MimeType.class);
    }

    /* renamed from: of */
    public static Set<MimeType> m18596of(MimeType mimeType, MimeType... mimeTypeArr) {
        return EnumSet.of(mimeType, mimeTypeArr);
    }

    public static Set<MimeType> ofImage() {
        return EnumSet.of(JPEG, PNG, GIF, BMP, WEBP);
    }

    public static Set<MimeType> ofVideo() {
        return EnumSet.of(MPEG, MP4, QUICKTIME, THREEGPP, THREEGPP2, MKV, WEBM, TS, AVI);
    }

    /* renamed from: a */
    private static Set<String> m18597a(String... strArr) {
        return new ArraySet(Arrays.asList(strArr));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mMimeTypeName;
    }

    public boolean checkType(ContentResolver contentResolver, Uri uri) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        if (uri == null) {
            return false;
        }
        String extensionFromMimeType = singleton.getExtensionFromMimeType(contentResolver.getType(uri));
        String str = null;
        boolean z = false;
        for (String str2 : this.mExtensions) {
            if (str2.equals(extensionFromMimeType)) {
                return true;
            }
            if (!z) {
                String c = C17391e.m18477c(contentResolver, uri);
                if (!TextUtils.isEmpty(c)) {
                    c = c.toLowerCase(Locale.US);
                }
                str = c;
                z = true;
            }
            if (str != null && str.endsWith(str2)) {
                return true;
            }
        }
        return false;
    }
}
