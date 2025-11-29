package p067e.slzhibo.library.download;

import android.support.multidex.MultiDexExtractor;
import android.text.TextUtils;
import com.slzhibo.library.download.GiftConfig;
import com.slzhibo.library.model.SysParamsInfoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.io.File;
import java.util.concurrent.TimeUnit;
import okhttp3.ResponseBody;
import p067e.blankj.utilcode.util.FileUtils;
import p067e.slzhibo.library.utils.C6014k;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;

/* renamed from: e.t.a.f.o */
/* loaded from: classes2.dex */
public class ResHotLoadManager {

    /* renamed from: a */
    public final String f17641a;

    /* compiled from: ResHotLoadManager.java */
    /* renamed from: e.t.a.f.o$a */
    /* loaded from: classes2.dex */
    public class C4830a extends SimpleRxObserver<File> {
        public C4830a() {
        }

        /* renamed from: a */
        public void accept(File file) {
            ResHotLoadManager.this.m4347a(file);
        }
    }

    /* compiled from: ResHotLoadManager.java */
    /* renamed from: e.t.a.f.o$b */
    /* loaded from: classes2.dex */
    public class C4831b extends SimpleRxObserver<Long> {

        /* renamed from: b */
        public final /* synthetic */ String f17643b;

        public C4831b(ResHotLoadManager oVar, String str) {
            this.f17643b = str;
        }

        /* renamed from: a */
        public void accept(Long l) {
            C6014k.m1345c(this.f17643b);
        }
    }

    /* compiled from: ResHotLoadManager.java */
    /* renamed from: e.t.a.f.o$c */
    /* loaded from: classes2.dex */
    public static class C4832c {

        /* renamed from: a */
        public static final ResHotLoadManager f17644a = new ResHotLoadManager(null);
    }

    public /* synthetic */ ResHotLoadManager(C4830a aVar) {
        this();
    }

    /* renamed from: b */
    public static ResHotLoadManager m4344b() {
        return C4832c.f17644a;
    }

    /* renamed from: c */
    public void m4342c(String str) {
        try {
            if (C6014k.m1336j(str) && C6014k.m1352a(str, this.f17641a)) {
                Observable.m477e(5L, TimeUnit.SECONDS).mo118a(new C4831b(this, str));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResHotLoadManager() {
        this.f17641a = GiftConfig.INSTANCE.resHotLoadRootPath;
    }

    /* renamed from: a */
    public void m4349a(SysParamsInfoEntity sysParamsInfoEntity) {
        if (!TextUtils.equals(SysConfigInfoManager.getInstance().getLocalResourceVersion(), sysParamsInfoEntity.resourceVersion)) {
            SysConfigInfoManager.getInstance().setLocalResourceVersion(sysParamsInfoEntity.resourceVersion);
            SysConfigInfoManager.getInstance().setLocalResUrl(sysParamsInfoEntity.resourceDownloadUrl);
            m4343b(sysParamsInfoEntity.resourceDownloadUrl);
        }
    }

    /* renamed from: b */
    public final void m4343b(String str) {
        if (AppUtils.isDownloadService() && !TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(FileUtils.m10346c(str));
            stringBuffer.append(MultiDexExtractor.EXTRACTED_SUFFIX);
            final String stringBuffer2 = stringBuffer.toString();
            DownLoadRetrofit.m4414c().m4417a().downLoadFile(GlideUtils.formatDownUrl(str)).m484c(new Function() { // from class: e.t.a.f.f
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return ResHotLoadManager.this.m4345a(stringBuffer2, (ResponseBody) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C4830a());
        }
    }

    /* renamed from: a */
    public void m4350a() {
        m4343b(SysConfigInfoManager.getInstance().getLocalResUrl());
    }

    /* renamed from: a */
    public /* synthetic */ File m4345a(String str, ResponseBody responseBody) throws Exception {
        return C6014k.m1351a(responseBody, this.f17641a, str);
    }

    /* renamed from: a */
    public final void m4347a(File file) {
        if (file != null) {
            m4342c(file.getAbsolutePath());
        }
    }

    /* renamed from: a */
    public String m4346a(String str) {
        return this.f17641a + str;
    }
}
