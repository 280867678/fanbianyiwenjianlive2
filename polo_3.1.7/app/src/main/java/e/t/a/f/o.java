package e.t.a.f;

import android.support.multidex.MultiDexExtractor;
import android.text.TextUtils;
import com.slzhibo.library.download.GiftConfig;
import com.slzhibo.library.model.SysParamsInfoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.b.a.b.f;
import e.t.a.i.k;
import f.a.a0.h;
import f.a.m;
import f.a.r;
import java.io.File;
import java.util.concurrent.TimeUnit;
import okhttp3.ResponseBody;

/* compiled from: ResHotLoadManager.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public final String f11849a;

    /* compiled from: ResHotLoadManager.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<File> {
        public a() {
        }

        /* renamed from: a */
        public void accept(File file) {
            o.this.a(file);
        }
    }

    /* compiled from: ResHotLoadManager.java */
    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f11851b;

        public b(o oVar, String str) {
            this.f11851b = str;
        }

        /* renamed from: a */
        public void accept(Long l) {
            k.c(this.f11851b);
        }
    }

    /* compiled from: ResHotLoadManager.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final o f11852a = new o(null);
    }

    public /* synthetic */ o(a aVar) {
        this();
    }

    public static o b() {
        return c.f11852a;
    }

    public void c(String str) {
        try {
            if (k.j(str) && k.a(str, this.f11849a)) {
                m.e(5L, TimeUnit.SECONDS).a(new b(this, str));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public o() {
        this.f11849a = GiftConfig.INSTANCE.resHotLoadRootPath;
    }

    public void a(SysParamsInfoEntity sysParamsInfoEntity) {
        if (!TextUtils.equals(SysConfigInfoManager.getInstance().getLocalResourceVersion(), sysParamsInfoEntity.resourceVersion)) {
            SysConfigInfoManager.getInstance().setLocalResourceVersion(sysParamsInfoEntity.resourceVersion);
            SysConfigInfoManager.getInstance().setLocalResUrl(sysParamsInfoEntity.resourceDownloadUrl);
            b(sysParamsInfoEntity.resourceDownloadUrl);
        }
    }

    public final void b(String str) {
        if (AppUtils.isDownloadService() && !TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(f.c(str));
            stringBuffer.append(MultiDexExtractor.EXTRACTED_SUFFIX);
            final String stringBuffer2 = stringBuffer.toString();
            i.c().a().downLoadFile(GlideUtils.formatDownUrl(str)).c(new h() { // from class: e.t.a.f.f
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return o.this.a(stringBuffer2, (ResponseBody) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new a());
        }
    }

    public void a() {
        b(SysConfigInfoManager.getInstance().getLocalResUrl());
    }

    public /* synthetic */ File a(String str, ResponseBody responseBody) throws Exception {
        return k.a(responseBody, this.f11849a, str);
    }

    public final void a(File file) {
        if (file != null) {
            c(file.getAbsolutePath());
        }
    }

    public String a(String str) {
        return this.f11849a + str;
    }
}
