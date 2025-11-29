package tencent.p274i2;

import android.content.ContentResolver;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.List;
import tencent.p336k2.ArrayPool;

/* renamed from: tencent.i2.d */
/* loaded from: classes.dex */
public class ThumbnailStreamOpener {

    /* renamed from: e */
    public static final FileService f10501e = new FileService();

    /* renamed from: a */
    public final ThumbnailQuery f10502a;

    /* renamed from: b */
    public final ArrayPool f10503b;

    /* renamed from: c */
    public final ContentResolver f10504c;

    /* renamed from: d */
    public final List<ImageHeaderParser> f10505d;

    public ThumbnailStreamOpener(List<ImageHeaderParser> list, ThumbnailQuery cVar, ArrayPool bVar, ContentResolver contentResolver) {
        this.f10502a = cVar;
        this.f10503b = bVar;
        this.f10504c = contentResolver;
        this.f10505d = list;
    }
}
