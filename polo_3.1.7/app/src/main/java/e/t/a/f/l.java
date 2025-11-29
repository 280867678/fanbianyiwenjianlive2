package e.t.a.f;

import android.text.TextUtils;
import com.slzhibo.library.download.GiftConfig;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.i.k;
import f.a.a0.h;
import f.a.r;
import java.io.File;
import java.util.List;
import okhttp3.ResponseBody;

/* compiled from: GiftDownLoaderImpl.java */
/* loaded from: classes2.dex */
public class l implements m {

    /* compiled from: GiftDownLoaderImpl.java */
    /* loaded from: classes2.dex */
    public class a extends j<File> {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ GiftDownloadItemEntity f11835c;

        public a(GiftDownloadItemEntity giftDownloadItemEntity) {
            this.f11835c = giftDownloadItemEntity;
        }

        public void a(File file) {
            l.this.a(this.f11835c);
        }

        @Override // e.t.a.f.j
        public void a(Throwable th) {
            k g2 = k.g();
            GiftDownloadItemEntity giftDownloadItemEntity = this.f11835c;
            g2.a(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 0);
        }
    }

    /* compiled from: GiftDownLoaderImpl.java */
    /* loaded from: classes2.dex */
    public class b implements h<ResponseBody, File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f11837b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f11838c;

        public b(l lVar, String str, String str2) {
            this.f11837b = str;
            this.f11838c = str2;
        }

        /* renamed from: a */
        public File apply(ResponseBody responseBody) throws Exception {
            return k.a(responseBody, this.f11837b, this.f11838c);
        }
    }

    /* compiled from: GiftDownLoaderImpl.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final l f11839a = new l(null);
    }

    public /* synthetic */ l(a aVar) {
        this();
    }

    public l() {
    }

    public static l a() {
        return c.f11839a;
    }

    public void a(List<GiftDownloadItemEntity> list) {
        if (!(list == null || list.isEmpty())) {
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (giftDownloadItemEntity != null && !TextUtils.isEmpty(giftDownloadItemEntity.animalUrl)) {
                    a(giftDownloadItemEntity.animalUrl, GiftConfig.INSTANCE.animResRootPath, k.d(giftDownloadItemEntity.getLocalDirName()), giftDownloadItemEntity);
                }
            }
        }
    }

    public synchronized void a(String str, String str2, String str3, GiftDownloadItemEntity giftDownloadItemEntity) {
        if (AppUtils.isDownloadService()) {
            k.g().a(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 1);
            i.c().a().downLoadFile(GlideUtils.formatDownUrl(str)).c(new b(this, str2, str3)).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new a(giftDownloadItemEntity));
        }
    }

    public final void a(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            giftDownloadItemEntity.giftDirPath = k.d(a(giftDownloadItemEntity.getLocalDirName()));
            k.g().a(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 2);
        }
    }

    public final String a(String str) {
        return GiftConfig.INSTANCE.animResRootPath + str;
    }
}
