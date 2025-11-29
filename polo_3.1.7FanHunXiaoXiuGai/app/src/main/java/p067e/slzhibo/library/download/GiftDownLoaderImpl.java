package p067e.slzhibo.library.download;

import android.text.TextUtils;
import com.slzhibo.library.download.GiftConfig;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.io.File;
import java.util.List;
import okhttp3.ResponseBody;
import p067e.slzhibo.library.utils.C6014k;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;

/* renamed from: e.t.a.f.l */
/* loaded from: classes2.dex */
public class GiftDownLoaderImpl implements IGiftDownLoader {

    /* compiled from: GiftDownLoaderImpl.java */
    /* renamed from: e.t.a.f.l$a */
    /* loaded from: classes2.dex */
    public class C4817a extends FileDownLoadObserver<File> {

        /* renamed from: c */
        public final /* synthetic */ GiftDownloadItemEntity f17627c;

        public C4817a(GiftDownloadItemEntity giftDownloadItemEntity) {
            this.f17627c = giftDownloadItemEntity;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo4377a(File file) {
            GiftDownLoaderImpl.this.m4383a(this.f17627c);
        }

        @Override // p067e.p304t.p305a.p312f.FileDownLoadObserver
        /* renamed from: a */
        public void mo4376a(Throwable th) {
            GiftDownLoadManager g = GiftDownLoadManager.m4388g();
            GiftDownloadItemEntity giftDownloadItemEntity = this.f17627c;
            g.m4406a(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 0);
        }
    }

    /* compiled from: GiftDownLoaderImpl.java */
    /* renamed from: e.t.a.f.l$b */
    /* loaded from: classes2.dex */
    public class C4818b implements Function<ResponseBody, File> {

        /* renamed from: b */
        public final /* synthetic */ String f17629b;

        /* renamed from: c */
        public final /* synthetic */ String f17630c;

        public C4818b(GiftDownLoaderImpl lVar, String str, String str2) {
            this.f17629b = str;
            this.f17630c = str2;
        }

        /* renamed from: a */
        public File apply(ResponseBody responseBody) throws Exception {
            return C6014k.m1351a(responseBody, this.f17629b, this.f17630c);
        }
    }

    /* compiled from: GiftDownLoaderImpl.java */
    /* renamed from: e.t.a.f.l$c */
    /* loaded from: classes2.dex */
    public static class C4819c {

        /* renamed from: a */
        public static final GiftDownLoaderImpl f17631a = new GiftDownLoaderImpl(null);
    }

    public /* synthetic */ GiftDownLoaderImpl(C4817a aVar) {
        this();
    }

    public GiftDownLoaderImpl() {
    }

    /* renamed from: a */
    public static GiftDownLoaderImpl m4384a() {
        return C4819c.f17631a;
    }

    /* renamed from: a */
    public void m4379a(List<GiftDownloadItemEntity> list) {
        if (!(list == null || list.isEmpty())) {
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (giftDownloadItemEntity != null && !TextUtils.isEmpty(giftDownloadItemEntity.animalUrl)) {
                    m4380a(giftDownloadItemEntity.animalUrl, GiftConfig.INSTANCE.animResRootPath, C6014k.m1343d(giftDownloadItemEntity.getLocalDirName()), giftDownloadItemEntity);
                }
            }
        }
    }

    /* renamed from: a */
    public synchronized void m4380a(String str, String str2, String str3, GiftDownloadItemEntity giftDownloadItemEntity) {
        if (AppUtils.isDownloadService()) {
            GiftDownLoadManager.m4388g().m4406a(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 1);
            DownLoadRetrofit.m4414c().m4417a().downLoadFile(GlideUtils.formatDownUrl(str)).m484c(new C4818b(this, str2, str3)).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C4817a(giftDownloadItemEntity));
        }
    }

    /* renamed from: a */
    public final void m4383a(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            giftDownloadItemEntity.giftDirPath = C6014k.m1343d(m4381a(giftDownloadItemEntity.getLocalDirName()));
            GiftDownLoadManager.m4388g().m4406a(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 2);
        }
    }

    /* renamed from: a */
    public final String m4381a(String str) {
        return GiftConfig.INSTANCE.animResRootPath + str;
    }
}
